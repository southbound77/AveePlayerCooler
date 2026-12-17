package com.southbound.aveecooler

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.SearchView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.appcompat.widget.PopupMenu
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AlertDialog
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext

/** Intent extra: open the side drawer when coming back from the visualizer. */
const val EXTRA_OPEN_DRAWER = "openDrawer"

/** Intent extra: an [AppDrawer.Dest] name to show when coming from the visualizer's menu. */
const val EXTRA_DEST = "dest"

@UnstableApi
class MainActivity : AppCompatActivity() {

    private enum class Section { LIBRARY, QUEUE, SETTINGS, EQUALIZER }

    /** StatusBarUtils.q/t: Android's own status bar height, read once when the screen is made and kept when the phone turns. */
    private val statusHeight by lazy {
        val id = resources.getIdentifier("status_bar_height", "dimen", "android")
        if (id > 0) resources.getDimensionPixelSize(id) else 0
    }
    private lateinit var b: ActivityMainBinding
    private lateinit var adapter: LibraryAdapter
    private lateinit var layoutManager: LinearLayoutManager
    // the Queue page has its own list
    private lateinit var qAdapter: LibraryAdapter
    private lateinit var qLayout: LinearLayoutManager
    private lateinit var visPage: VisualizerPage
    /** 0 Library, 1 Queue, 2 Visualizer — like 1.2's ViewPager. */
    private var page = 0
    private var libTab: CharSequence = ""
    private lateinit var aveeTheme: AveeTheme
    private val libraryStack = ArrayDeque<LibList>()
    private var section = Section.LIBRARY
    private var lastBackPress = 0L

    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private val handler = Handler(Looper.getMainLooper())
    lateinit var controls: MediaControls
    private val playerListener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) {
            updateNowPlaying()
            if (events.containsAny(Player.EVENT_TIMELINE_CHANGED, Player.EVENT_SHUFFLE_MODE_ENABLED_CHANGED)
            ) showQueue(keepScroll = true)
        }
    }

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { loadLibrary() }

    /** Page to come back to after a rotation (the screen is rebuilt, like 1.2's). */
    private var restoredPage: Int? = null

    /**
     * Like 1.2 (its manifest handles orientation/screenSize itself, MainActivity.onConfigurationChanged -> O0):
     * the screen is NOT rebuilt when the phone turns. Only the player bar re-inflates itself for the new
     * orientation (1.2's MediaControlsView.onConfigurationChanged -> c()); everything else just lays out again.
     */
    override fun onConfigurationChanged(newConfig: android.content.res.Configuration) {
        super.onConfigurationChanged(newConfig)
        if (!::controls.isInitialized) return
        val listAtTop = !b.list.canScrollVertically(-1)
        val queueAtTop = !b.queueList.canScrollVertically(-1)
        controls.stop()
        val host = b.mediaControlsHost
        host.removeAllViews()
        val v = layoutInflater.inflate(R.layout.media_controls_view, host, false)
        host.addView(v)
        controls = makeControls(v)
        controls.applyTheme(aveeTheme)
        controls.refresh()
        if (controller != null) controls.start()
        // 1.2: the freshly inflated bar shows in full (its fullscreen mode is not re-applied)
        controls.setMode(if (page == 0) 1 else 2)
        host.requestApplyInsets()
        b.root.post {
            // keep a list that was at its top at its top (the bars change height when the phone turns)
            if (listAtTop) b.list.scrollToPosition(0)
            if (queueAtTop) b.queueList.scrollToPosition(0)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("page", page)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        restoredPage = savedInstanceState?.getInt("page")
        setTheme(AveeTheme.styleRes(this)) // 1.2 sets its theme style before creating the screen
        com.daaw.avee.comp.Visualizer.Elements.Segment.SegmentDataProviderFactory.extrasEnabled = Prefs.bool(this, Prefs.EXTRAS)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        // 1.2 leaves the camera notch to Android (up to Android 14 the window keeps clear of it, later ones go around it)
        if (Build.VERSION.SDK_INT >= 28) window.attributes = window.attributes.apply {
            layoutInDisplayCutoutMode = android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_DEFAULT
        }
        super.onCreate(savedInstanceState)
        com.daaw.avee.a.set(this)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // draw behind the system bars, but keep content out from under them
        ViewCompat.setOnApplyWindowInsetsListener(b.drawerLayout) { _, insets ->
            // 1.2 keeps the same size when the visualizer hides the phone's bars (its GL surface is never resized
            // for fullscreen), so the bars are measured as if they always showed
            val bars = insets.getInsetsIgnoringVisibility(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val top = if (statusHeight > 0) statusHeight else bars.top
            b.statusStrip.layoutParams = b.statusStrip.layoutParams.apply { height = top }
            // 1.2's rootView (fitsSystemWindows, black): everything ends above the navigation bar
            // and, like any window that makes room for the keyboard, above the keyboard
            val keys = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            b.content.updatePadding(left = bars.left, right = bars.right, bottom = maxOf(bars.bottom, keys))
            val bar = top + resources.getDimensionPixelSize(R.dimen.actionbar_height)
            for (v in listOf(b.libBarBg, b.queueBarBg)) v.layoutParams = v.layoutParams.apply { height = bar }
            (b.appBarShadow.layoutParams as ViewGroup.MarginLayoutParams).topMargin = bar
            b.appBarShadow.requestLayout()
            visPage.setTopInset(top)
            // 1.2's DrawerLayout is fitsSystemWindows: its side menu lies between the status and the navigation bar
            b.drawer.layoutParams = (b.drawer.layoutParams as ViewGroup.MarginLayoutParams).apply { topMargin = bars.top; bottomMargin = bars.bottom }
            insets
        }

        adapter = LibraryAdapter(lifecycleScope, ::onRowClick, ::onSlide, ::onRowLongClick, ::onHeaderAction, ::onRowMore, { queueDrag.startDrag(it) })
        layoutManager = LinearLayoutManager(this)
        b.list.layoutManager = layoutManager
        b.list.adapter = adapter
        qAdapter = LibraryAdapter(lifecycleScope, ::onRowClick, ::onSlide, ::onRowLongClick, ::onHeaderAction, ::onRowMore, { queueDrag.startDrag(it) })
        qLayout = LinearLayoutManager(this)
        b.queueList.layoutManager = qLayout
        b.queueList.adapter = qAdapter
        queueDrag.attachToRecyclerView(b.queueList)
        setupPager()

        controls = makeControls(b.mediaControls.root)
        setSupportActionBar(b.toolbar)
        b.toolbar.setNavigationOnClickListener { b.drawerLayout.openDrawer(Gravity.START) }
        b.navView.getHeaderView(0).findViewById<TextView>(R.id.nav_version_name).text = versionName()
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = onBack()
        })

        applyOrientationLock()
        applyTheme(AveeTheme.current(this))
        buildLibraryRoot()
        showSection(Section.LIBRARY)
        handleDestExtra(intent)
        if (hasAudioPermission()) loadLibrary() else requestPermissions()
        if (savedInstanceState == null) runSmokeTestIfAsked()
    }

    /**
     * Automated check used by the GitHub emulator test (debug builds only):
     * play the library, open the visualizer, and log whether audio reaches it.
     */
    private fun runSmokeTestIfAsked() {
        val debuggable = (applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0
        if (!debuggable || !intent.getBooleanExtra("smokeTest", false)) return
        handler.postDelayed({
            val songs = MusicLibrary.songs
            android.util.Log.i("SMOKE", "library songs=${songs.size} controller=${controller != null}")
            if (songs.isNotEmpty()) play(songs, 0)
        }, 9000)
        val shots = java.io.File(getExternalFilesDir(null), "smoke").apply { deleteRecursively(); mkdirs() }
        fun snap(v: View, name: String) {
            try {
                val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                v.draw(android.graphics.Canvas(bmp))
                java.io.File(shots, "$name.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
            } catch (e: Exception) { android.util.Log.e("SMOKE", "snap $name failed", e) }
        }
        handler.postDelayed({ b.drawerLayout.openDrawer(Gravity.START) }, 5000)
        handler.postDelayed({ snap(window.decorView, "ui_1_drawer"); b.drawerLayout.closeDrawer(Gravity.START) }, 6500)
        handler.postDelayed({ showSection(Section.QUEUE) }, 10000)
        handler.postDelayed({ snap(window.decorView, "ui_2_queue") }, 10800)
        var eq: androidx.appcompat.app.AlertDialog? = null
        handler.postDelayed({ eq = EqualizerDialog.show(this) }, 11000)
        handler.postDelayed({
            eq?.window?.decorView?.let { snap(it, "ui_3_equalizer") }
            android.util.Log.i("SMOKE", "eq dialog shown=${eq?.isShowing} bands=${AudioFx.bandCount}")
            eq?.dismiss()
        }, 12000)
        handler.postDelayed({ goPage(2, smooth = false); visPage.runSmokeTemplates() }, 13000)
        handler.postDelayed({
            val age = System.currentTimeMillis() - AudioTap.lastWriteMs
            android.util.Log.i("SMOKE", "audioTap lastWriteAgeMs=$age sampleRate=${AudioTap.sampleRate}")
        }, 20000)
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getBooleanExtra(EXTRA_OPEN_DRAWER, false)) b.drawerLayout.openDrawer(Gravity.START)
        handleDestExtra(intent)
    }

    override fun onStart() {
        super.onStart()
        val token = SessionToken(this, ComponentName(this, PlaybackService::class.java))
        val future = MediaController.Builder(this, token).buildAsync()
        controllerFuture = future
        future.addListener({
            val c = try { future.get() } catch (e: Exception) { return@addListener }
            controller = c
            c.addListener(playerListener)
            updateNowPlaying()
            fillQueue()
            showQueue(keepScroll = true)
            controls.start()
        }, ContextCompat.getMainExecutor(this))
    }

    override fun onStop() {
        controls.stop()
        controller?.removeListener(playerListener)
        controller = null
        controllerFuture?.let { MediaController.releaseFuture(it) }
        controllerFuture = null
        super.onStop()
    }

    private fun onBack() {
        when {
            closeSearch() -> Unit // 1.2: Back closes the search before anything else
            b.drawerLayout.isDrawerOpen(Gravity.START) -> b.drawerLayout.closeDrawer(Gravity.START)
            page == 2 && visPage.onBack() -> Unit
            page > 0 -> goPage(page - 1)
            section == Section.LIBRARY && libraryStack.size > 1 -> {
                libraryStack.removeAt(libraryStack.lastIndex)
                showLibraryTop()
            }
            section != Section.LIBRARY -> showSection(Section.LIBRARY)
            Prefs.bool(this, Prefs.BACK_CLOSES_APP) -> {
                val now = System.currentTimeMillis()
                if (now - lastBackPress < 2000) {
                    controller?.stop()
                    finishAndRemoveTask()
                } else {
                    lastBackPress = now
                    toast(R.string.press_back_again)
                }
            }
            else -> moveTaskToBack(true) // keep playing, like Avee
        }
    }

    // ---------------- theme ----------------

    private fun applyTheme(t: AveeTheme) {
        aveeTheme = t
        for (v in listOf(b.libBarBg, b.tabStrip, b.tabStripDivider, b.queueBarBg)) v.setBackgroundColor(t.primary)
        tabColor = ContextCompat.getColor(this, R.color.action_bar_fg)
        b.content.setBackgroundColor(Color.BLACK) // 1.2's rootView
        b.pageLibrary.setBackgroundColor(t.background)
        b.pageQueue.setBackgroundColor(t.background)
        for (l in listOf(b.list, b.queueList)) {
            while (l.itemDecorationCount > 0) l.removeItemDecorationAt(0)
            l.addItemDecoration(com.daaw.DividerItemDecoration(1, t.divider))
        }

        controls.applyTheme(t)

        for (a in listOf(adapter, qAdapter)) {
            a.showQueueArt = Prefs.bool(this, Prefs.QUEUE_SHOW_ART)
            a.toolTexts = Prefs.bool(this, Prefs.TOOL_BUTTON_TEXTS)
            a.listSize = Prefs.int(this, Prefs.LIST_SIZE, 1)
            a.followOn = Prefs.bool(this, Prefs.FOLLOW_CURRENT)
            a.theme = t
        }
        buildDrawer()
    }

    // ---------------- drawer ----------------

    private fun buildDrawer() {
        AppDrawer.build(this, b.navView) { dest ->
            closeDrawerThen { go(dest) }
        }
    }

    private fun go(dest: AppDrawer.Dest) = when (dest) {
        AppDrawer.Dest.LIBRARY -> showSection(Section.LIBRARY)
        AppDrawer.Dest.QUEUE -> showSection(Section.QUEUE)
        AppDrawer.Dest.VISUALIZER -> goPage(2)
        AppDrawer.Dest.EQUALIZER -> { EqualizerDialog.show(this); Unit }
        AppDrawer.Dest.SETTINGS -> showSection(Section.SETTINGS)
    }

    /** The visualizer's side menu sends us here to show a page. */
    private fun handleDestExtra(i: android.content.Intent?) {
        val name = i?.getStringExtra(EXTRA_DEST) ?: return
        i.removeExtra(EXTRA_DEST)
        runCatching { AppDrawer.Dest.valueOf(name) }.getOrNull()?.let { go(it) }
    }

    private fun closeDrawerThen(action: () -> Unit) {
        b.drawerLayout.closeDrawer(Gravity.START)
        action()
    }

    private fun applyOrientationLock() = AppDrawer.applyOrientationLock(this)

    // ---------------- sections ----------------

    private fun showSection(s: Section) {
        if (s == Section.QUEUE) { goPage(1); return }
        goPage(0)
        if (section == Section.LIBRARY && s != Section.LIBRARY) {
            libraryStack.lastOrNull()?.scroll = layoutManager.onSaveInstanceState()
        }
        section = s
        when (s) {
            Section.LIBRARY -> showLibraryTop()
            Section.QUEUE -> Unit
            Section.SETTINGS -> showSettings()
            Section.EQUALIZER -> showEqualizer()
        }
        updateSearch()
    }

    // ---------------- pages (Library | Queue | Visualizer, swiped like 1.2) ----------------

    private fun setupPager() {
        visPage = VisualizerPage(this, openMenu = { b.drawerLayout.openDrawer(Gravity.START) }, leave = { goPage(1) })
        visPage.create()
        b.pageStore.removeView(b.pageLibrary)
        b.pageStore.removeView(b.pageQueue)
        b.pager.adapter = SwipePager.Pages(listOf(b.pageLibrary, b.pageQueue, visPage.b.root))
        b.pager.offscreenPageLimit = 2
        restoredPage?.let { b.pager.setCurrentItem(it, false); page = it }
        b.pager.canSwipe = { !visPage.blocksSwipe }
        b.pager.addOnPageChangeListener(object : androidx.viewpager.widget.ViewPager.OnPageChangeListener {
            override fun onPageScrolled(position: Int, offset: Float, px: Int) = onPagerMoved(position + offset)
            override fun onPageSelected(position: Int) {
                page = position
                controlsForPage()
                updateSearch()
                if (position == 1) {
                    showQueue(keepScroll = true)
                    val i = controller?.currentMediaItemIndex ?: -1
                    // 1.2 scrolls its queue before it is first laid out, so it opens with the current song at the top, under no buttons
                    if (!queueSeen && i >= 0 && Prefs.bool(this@MainActivity, Prefs.FOLLOW_CURRENT)) b.queueList.post { qLayout.scrollToPositionWithOffset(i + 1, 0) }
                    queueSeen = true
                }
            }
            override fun onPageScrollStateChanged(state: Int) {}
        })
        onPagerMoved(page.toFloat())
        b.root.post { onPagerMoved(page.toFloat()); controlsForPage() }
    }

    /**
     * Like 1.2, the top and bottom bars belong to Library/Queue and slide away with the Queue page
     * when the visualizer page comes in (they don't fade over it).
     */
    private fun onPagerMoved(pos: Float) {
        val out = (pos - 1f).coerceIn(0f, 1f)
        val dx = -out * b.pager.width
        for (v in listOf(b.appBar, b.appBarShadow)) {
            v.translationX = dx
            v.alpha = 1f
            v.visibility = if (out >= 0.999f) View.INVISIBLE else View.VISIBLE
        }
        visPage.setPageVisible(pos > 1.001f)
    }

    private fun makeControls(root: View) = MediaControls(
        root, player = { controller }, openEq = { EqualizerDialog.show(this) },
        onPopup = { visPage.onControlsPopup(it) },
    )

    /** 1.2 (yw0.a): Library gets the narrow bar, the other pages the full one. */
    fun controlsForPage() {
        if (!::controls.isInitialized || !::visPage.isInitialized) return
        controls.setMode(if (visPage.fullscreen && page == 2) 0 else if (page == 0) 1 else 2)
    }

    fun smokeShowLibrary() = goPage(0, smooth = false)

    private fun goPage(p: Int, smooth: Boolean = true) {
        if (b.pager.currentItem != p) b.pager.setCurrentItem(p, smooth)
        page = p
    }

    private fun setLibTab(t: CharSequence) {
        libTab = t
        setTabs(listOf(t))
    }

    private var tabColor = android.graphics.Color.WHITE

    /** 1.2's path tab strip: one tab per level ("Library | Everything"); the last one is underlined. */
    private fun setTabs(titles: List<CharSequence>) {
        val box = b.tabsBox
        box.removeAllViews()
        titles.forEachIndexed { i, title ->
            val last = i == titles.lastIndex
            val tab = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT)
                setBackgroundResource(android.R.drawable.list_selector_background)
            }
            // PagerSlidingTabStrip: 12dp beside the text, every tab the same colour (LibraryFragment sets
            // text, selected text and indicator to action_bar_fg), 2dp indicator under the current one
            val tv = layoutInflater.inflate(R.layout.psts_tab, tab, false) as TextView
            tv.text = title
            tv.setTextColor(tabColor)
            tv.setPadding(dp(12), 0, dp(12), 0)
            tv.layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, 0, 1f)
            tab.addView(tv)
            tab.addView(View(this).apply {
                setBackgroundColor(tabColor)
                visibility = if (last) View.VISIBLE else View.INVISIBLE
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(2))
            })
            // tapping a tab goes back up to that level
            if (!last && section == Section.LIBRARY) tab.setOnClickListener { popLibraryTo(i) }
            box.addView(tab)
        }
        b.tabStrip.post { b.tabStrip.fullScroll(View.FOCUS_RIGHT) }
    }

    private fun popLibraryTo(level: Int) {
        while (libraryStack.size > level + 1) libraryStack.removeAt(libraryStack.lastIndex)
        showLibraryTop()
    }

    // ---------------- library ----------------

    private fun audioPermission() =
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_AUDIO
        else Manifest.permission.READ_EXTERNAL_STORAGE

    private fun hasAudioPermission() =
        ContextCompat.checkSelfPermission(this, audioPermission()) == PackageManager.PERMISSION_GRANTED

    private fun requestPermissions() {
        val perms = mutableListOf(audioPermission())
        if (Build.VERSION.SDK_INT >= 33) perms += Manifest.permission.POST_NOTIFICATIONS
        permissionLauncher.launch(perms.toTypedArray())
    }

    private fun loadLibrary() {
        if (!hasAudioPermission()) {
            buildLibraryRoot()
            if (section == Section.LIBRARY) showLibraryTop()
            return
        }
        lifecycleScope.launch {
            withContext(Dispatchers.IO) { MusicLibrary.load(this@MainActivity); AveePlaylists.moveOld(this@MainActivity) }
            buildLibraryRoot()
            if (section == Section.LIBRARY) showLibraryTop()
            fillQueue()
            showQueue(keepScroll = true)
        }
    }

    /** 1.2 (Lr): "More…" swaps itself for the Icecast and SHOUTcast directories. */
    private var libraryMoreOpen = false

    /** 1.2's Lr: the Library's own list. */
    private inner class RootList : LibList(getString(R.string.tab_library), "") {
        override fun rows(c: Context): List<Row> {
            val rows = mutableListOf<Row>(Row.Header(R.layout.header_plain_gone_item))
            if (!hasAudioPermission()) rows += Row.Message(getString(R.string.permission_needed))
            rows += Row.Category(R.drawable.ic_playlist4, getString(R.string.cat_everything), "everything")
            rows += Row.Category(R.drawable.ic_playlist4_time, getString(R.string.cat_recent), "recent")
            rows += Row.Category(R.drawable.ic_album4, getString(R.string.cat_albums), "albums")
            rows += Row.Category(R.drawable.ic_artist4, getString(R.string.cat_artists), "artists")
            rows += Row.Category(R.drawable.ic_music_book2, getString(R.string.cat_genres), "genres")
            rows += Row.Category(R.drawable.ic_playlist4, getString(R.string.cat_playlists), "playlists")
            rows += Row.Category(R.drawable.ic_folder4, getString(R.string.cat_folders), "folders")
            if (libraryMoreOpen) {
                rows += Row.Category(R.drawable.ic_stream0, getString(R.string.icecast_name), "icecast", "dir.xiph.org")
                rows += Row.Category(R.drawable.ic_stream0, getString(R.string.shoutcast_name), "shoutcast", "www.shoutcast.com")
            } else {
                rows += Row.Category(R.drawable.ic_expand2, getString(R.string.libContainer_More), "more", faded = true)
            }
            return rows + Row.Footer(rows.count { it is Row.Category })
        }
    }

    private fun buildLibraryRoot() {
        libraryStack.clear()
        libraryStack.addLast(RootList())
    }

    private fun pushLibrary(list: LibList) {
        libraryStack.lastOrNull()?.scroll = layoutManager.onSaveInstanceState()
        libraryStack.addLast(list)
        showLibraryTop()
        b.list.scrollToPosition(0)
    }

    private fun showLibraryTop() {
        val list = libraryStack.last()
        libTab = list.title
        setTabs(libraryStack.map { it.title })
        fillLibrary(list)
        list.scroll?.let { layoutManager.onRestoreInstanceState(it) }
        updateSearch()
    }

    /** 1.2's LibraryFragment.B(): asks the shown list for its rows again. */
    private fun refreshLibrary() {
        if (section != Section.LIBRARY) return
        val at = layoutManager.onSaveInstanceState()
        fillLibrary(libraryStack.lastOrNull() ?: return)
        layoutManager.onRestoreInstanceState(at)
    }

    private var fileSearch: Job? = null

    private fun fillLibrary(list: LibList) {
        fileSearch?.cancel()
        if (list is FolderList && list.query.isNotEmpty()) {
            // looks through every folder below this one, so not on the screen's own thread (1.2: AsyncTaskC5100hO0)
            adapter.rows = listOf(Row.SongsHeader(emptyList()), Row.Footer(0, searching = true))
            fileSearch = lifecycleScope.launch {
                val rows = runInterruptible(Dispatchers.IO) { list.rows(this@MainActivity) }
                if (section == Section.LIBRARY && libraryStack.lastOrNull() === list) adapter.rows = rows
            }
            return
        }
        adapter.rows = list.rows(this)
    }

    // ---------------- toolbar search (1.2: main_menu + MainActivity.L1 / X0) ----------------

    private var searchItem: MenuItem? = null
    private var queueQuery = ""
    private var settingSearch = false

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        searchItem = menu.findItem(R.id.action_bar_search)
        (searchItem?.actionView as? SearchView)?.let { v ->
            v.setIconifiedByDefault(true)
            v.isSubmitButtonEnabled = false
            v.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextChange(s: String): Boolean { if (!settingSearch) search(s); return true }
                override fun onQueryTextSubmit(s: String): Boolean { v.clearFocus(); search(s); return true }
            })
            // 1.2's StatusBarUtils.u
            paint(v, ContextCompat.getColor(this, R.color.white_alpha_1), ContextCompat.getColor(this, R.color.text_color_m2))
        }
        updateSearch()
        return super.onCreateOptionsMenu(menu)
    }

    private fun paint(v: View, colour: Int, hint: Int) {
        if (v is ViewGroup) for (i in 0 until v.childCount) paint(v.getChildAt(i), colour, hint)
        if (v is TextView) { v.setTextColor(colour); v.setHintTextColor(hint); v.setLinkTextColor(hint) }
        else if (v is ImageView) v.setColorFilter(colour)
    }

    private fun search(text: String) {
        if (page == 1) {
            if (queueQuery == text) return
            queueQuery = text
            showQueue(keepScroll = true)
        } else if (page == 0 && section == Section.LIBRARY) {
            val list = libraryStack.lastOrNull() ?: return
            if (list.query == text) return
            list.query = text
            refreshLibrary()
        }
    }

    /** L1: each list has its own search text and hint; lists without a search hide the button. */
    private fun updateSearch() {
        val item = searchItem ?: return
        val v = item.actionView as? SearchView ?: return
        val list = libraryStack.lastOrNull()
        val (hint, text) = when {
            page == 1 -> R.string.libContainer_Queue_search to queueQuery
            page == 0 && section == Section.LIBRARY && list?.searchHint != null -> list.searchHint to list.query
            else -> null to ""
        }
        settingSearch = true
        if (hint == null) {
            item.isVisible = false
            v.queryHint = ""
        } else {
            item.isVisible = true
            v.setQuery(text, false)
            if (text.isNotEmpty() && v.isIconified) v.isIconified = false
            v.queryHint = getString(hint)
        }
        settingSearch = false
    }

    /** X0: true if a search was open. */
    private fun closeSearch(): Boolean {
        val v = searchItem?.actionView as? SearchView ?: return false
        if (v.isIconified) return false
        v.setQuery("", false)
        v.isIconified = true
        return true
    }

    // ---------------- "N selected" (1.2: ItemActionRegistry) ----------------

    private val picked = LinkedHashMap<String, Row>()
    private var pickMode: ActionMode? = null

    private val pickCallback = object : ActionMode.Callback {
        private var shown = emptyList<ItemAction>()

        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(R.menu.contextual_menu, menu)
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode, menu: Menu) = false

        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
            if (item.itemId == R.id.action_overflow) {
                val sub = item.subMenu ?: return true
                sub.clear()
                val rows = picked.values
                // what every picked item can do, and that is meant for one / for several
                shown = ItemAction.entries.filter { a -> canDo(a) && rows.all { a in it.actions } && if (rows.size == 1) a.single else a.multi }
                shown.forEachIndexed { i, a -> sub.add(0, i + 10, a.order, a.text) }
                return true
            }
            val a = shown.getOrNull(item.itemId - 10) ?: return false
            perform(a, picked.values.toList())
            mode.finish()
            return true
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            pickMode = null
            picked.clear()
            showPicked()
        }
    }

    private fun canDo(a: ItemAction) = a != ItemAction.HOW_TO_REORDER || Prefs.bool(this, Prefs.TIP_REORDER)

    private fun togglePick(row: Row) {
        val key = row.pickKey ?: return
        if (picked.remove(key) == null) picked[key] = row
        showPicked()
        if (picked.isEmpty()) { pickMode?.finish(); return }
        if (pickMode == null) pickMode = startSupportActionMode(pickCallback)
        pickMode?.title = getString(R.string.selected, picked.size)
    }

    private fun showPicked() {
        val keys = picked.keys.toSet()
        for (a in listOf(adapter, qAdapter)) if (a.picked != keys) a.picked = keys
    }

    // ---------------- queue ----------------

    /** 1.2 (C0612Db0.b, on every start): an empty queue is filled with Everything, opened at the first song, not playing. */
    private fun fillQueue() {
        val c = controller ?: return
        if (c.mediaItemCount > 0 || !hasAudioPermission() || MusicLibrary.songs.isEmpty()) return
        c.setMediaItems(EverythingList.all(this).map(::toMediaItem), 0, 0L)
    }

    /** Holding ⋮ on a queue row moves it (1.2: ItemTouchHelper on its queue list). */
    private val queueDrag = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(ItemTouchHelper.UP or ItemTouchHelper.DOWN, 0) {
        private var from = -1
        private var to = -1
        override fun isLongPressDragEnabled() = false
        override fun onMove(rv: RecyclerView, a: RecyclerView.ViewHolder, z: RecyclerView.ViewHolder): Boolean {
            val x = a.bindingAdapterPosition
            val y = z.bindingAdapterPosition
            if (queueQuery.isNotEmpty() || qAdapter.rows.getOrNull(x) !is Row.SongItem || qAdapter.rows.getOrNull(y) !is Row.SongItem) return false
            if (from < 0) from = x
            to = y
            qAdapter.move(x, y)
            return true
        }
        override fun onSwiped(v: RecyclerView.ViewHolder, d: Int) {}
        override fun clearView(rv: RecyclerView, v: RecyclerView.ViewHolder) {
            super.clearView(rv, v)
            val c = controller
            if (from > 0 && to > 0 && from != to && c != null && maxOf(from, to) <= c.mediaItemCount) c.moveMediaItem(from - 1, to - 1)
            from = -1
            to = -1
        }
    })

    /** "Add by URL": plays a stream or file link from the internet. */
    private fun addByUrl() {
        val input = android.widget.EditText(this).apply {
            hint = getString(R.string.add_url_hint)
            isSingleLine = true
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_URI
        }
        val box = android.widget.FrameLayout(this).apply { setPadding(dp(20), dp(8), dp(20), 0); addView(input) }
        AlertDialog.Builder(this)
            .setTitle(R.string.add_url_title)
            .setView(box)
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val url = input.text.toString().trim()
                if (url.isEmpty()) return@setPositiveButton
                val item = androidx.media3.common.MediaItem.Builder()
                    .setMediaId("url:$url")
                    .setUri(url)
                    .setRequestMetadata(androidx.media3.common.MediaItem.RequestMetadata.Builder().setMediaUri(android.net.Uri.parse(url)).build())
                    .setMediaMetadata(androidx.media3.common.MediaMetadata.Builder().setTitle(url.substringAfterLast('/').ifEmpty { url }).build())
                    .build()
                controller?.addMediaItem(item)
                toast(R.string.added_to_queue)
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    /** The queue's songs (what isn't in the library keeps its name and address). */
    private fun queueSongs(): List<Song> {
        val c = controller ?: return emptyList()
        return (0 until c.mediaItemCount).map { i ->
            val item = c.getMediaItemAt(i)
            val id = item.mediaId.toLongOrNull() ?: -1L
            MusicLibrary.song(id) ?: Song(
                id = id,
                title = item.mediaMetadata.title?.toString() ?: item.mediaId,
                artist = item.mediaMetadata.artist?.toString() ?: "",
                album = "", albumId = 0, durationMs = 0, dateAdded = 0, folder = "", genre = "",
                ownUri = item.requestMetadata.mediaUri,
            )
        }
    }

    private fun showQueue(keepScroll: Boolean) {
        val c = controller
        val state = if (keepScroll) qLayout.onSaveInstanceState() else null
        val songs = queueSongs()
        val q = queueQuery.lowercase()
        val rows = songs.mapIndexed { i, s -> Row.SongItem(s, i, songs, queueIndex = i, list = "queue") }
            .filter { q.isEmpty() || it.song.artist.lowercase().contains(q) || it.song.title.lowercase().contains(q) }
        qAdapter.rows = listOf(Row.QueueHeader) + rows + Row.Footer(rows.size)
        if (state != null) qLayout.onRestoreInstanceState(state)
        else if (c != null) b.queueList.scrollToPosition(c.currentMediaItemIndex.coerceAtLeast(0) + 1)
    }

    // ---------------- settings (same sections as Avee 1.2) ----------------

    private fun toggle(key: String, title: Int, summary: Int) =
        Row.Toggle(key, getString(title), getString(summary), Prefs.bool(this, key))

    private fun showSettings(keepScroll: Boolean = false) {
        setLibTab(getString(R.string.menu_settings))
        val state = if (keepScroll) layoutManager.onSaveInstanceState() else null
        adapter.rows = listOf(
            Row.Section(getString(R.string.section_interface)),
            Row.Action("theme", getString(R.string.pref_appTheme), aveeTheme.name),
            toggle(Prefs.TOOL_BUTTON_TEXTS, R.string.pref_toolButtonsShowTexts, R.string.pref_toolButtonsShowTexts2),
            toggle(Prefs.SPLASH, R.string.pref_showSplash, R.string.pref_showSplash2),

            Row.Section(getString(R.string.section_behaviour)),
            toggle(Prefs.HEADSET_RESUME, R.string.pref_resumeWhenHeadsetPluggedIn, R.string.pref_resumeWhenHeadsetPluggedIn2),
            toggle(Prefs.VIS_AUTO_MAXIMIZE, R.string.pref_visControlsTimeout, R.string.pref_visControlsTimeout2),
            toggle(Prefs.FADE_AUDIO, R.string.pref_fadePlayPause, R.string.pref_fadePlayPause2),
            toggle(Prefs.BACK_CLOSES_APP, R.string.pref_hold_exit, R.string.pref_hold_exit2),
            toggle(Prefs.RESUME_AFTER_CALL, R.string.pref_resumeAfterFocus, R.string.pref_resumeAfterFocus2),
            toggle(Prefs.KEEP_PLAYING_WHEN_CLOSED, R.string.pref_keepPlaying, R.string.pref_keepPlaying2),

            Row.Section(getString(R.string.section_visualizer)),
            toggle(Prefs.HIDE_APP_LOGO, R.string.pref_alwaysHideAppLogo, R.string.pref_alwaysHideAppLogo2),
            toggle(Prefs.HQ_BLUR, R.string.pref_highQualityBlur, R.string.pref_highQualityBlur2),
            toggle(Prefs.QUALITY_EDGES, R.string.pref_alwaysQualityEdges, R.string.pref_alwaysQualityEdges2),

            Row.Section(getString(R.string.section_troubleshooting)),
            Row.Action(Prefs.VIS_AUDIO_OFFSET, getString(R.string.pref_audioVisOffset),
                Prefs.int(this, Prefs.VIS_AUDIO_OFFSET, 10).toString()),
            toggle(Prefs.NEWEST_FEATURES, R.string.pref_enableNewestFeatures, R.string.pref_enableNewestFeatures2),
            Row.Action("resetTips", getString(R.string.pref_resetTips), getString(R.string.pref_resetTips2)),
            Row.Action("clearCache", getString(R.string.pref_clearCache), getString(R.string.pref_clearCache2)),
            Row.Action("reset", getString(R.string.pref_resetToDefault), getString(R.string.pref_resetToDefault2)),

            // Vizee only (not in 1.2): everything that is not Avee 1.2.252 sits behind this switch
            Row.Section(getString(R.string.section_vizee_extras)),
            toggle(Prefs.EXTRAS, R.string.pref_extras, R.string.pref_extras2),

            Row.Section(getString(R.string.section_about)),
            Row.Action("licenses", getString(R.string.pref_licenses), ""),
            Row.Action("version", getString(R.string.app_name), versionName()),
        )
        if (state != null) layoutManager.onRestoreInstanceState(state)
    }

    private fun onSettingAction(key: String) {
        when (key) {
            "theme" -> pickTheme()
            Prefs.VIS_AUDIO_OFFSET -> {
                val input = EditText(this).apply {
                    inputType = android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
                    setText(Prefs.int(this@MainActivity, Prefs.VIS_AUDIO_OFFSET, 10).toString())
                }
                AlertDialog.Builder(this)
                    .setTitle(R.string.pref_audioVisOffset)
                    .setView(FrameLayout(this).apply { setPadding(dp(22), dp(8), dp(22), 0); addView(input) })
                    .setPositiveButton(R.string.save) { _, _ ->
                        input.text.toString().toIntOrNull()?.let { Prefs.setInt(this, Prefs.VIS_AUDIO_OFFSET, it) }
                        showSettings(keepScroll = true)
                    }
                    .setNegativeButton(R.string.cancel, null)
                    .show()
            }
            "resetTips" -> toast(R.string.tips_reset)
            "clearCache" -> {
                lifecycleScope.launch(Dispatchers.IO) { cacheDir.listFiles()?.forEach { it.deleteRecursively() } }
                toast(R.string.cache_cleared)
            }
            "reset" -> {
                Prefs.resetAll(this)
                applyOrientationLock()
                recreate()
                toast(R.string.settings_reset)
            }
            "licenses" -> AlertDialog.Builder(this)
                .setTitle(R.string.pref_licenses)
                .setMessage(R.string.licenses_text)
                .setPositiveButton(android.R.string.ok, null)
                .show()
        }
    }

    private fun pickTheme() {
        val themes = AveeTheme.ALL
        val names = themes.map { it.name }.toTypedArray()
        AlertDialog.Builder(this)
            .setTitle(R.string.pref_appTheme)
            .setSingleChoiceItems(names, themes.indexOf(aveeTheme)) { dialog, which ->
                AveeTheme.save(this, themes[which])
                dialog.dismiss()
                recreate() // 1.2 restarts the screen with the new theme style
            }
            .show()
    }

    // ---------------- equalizer ----------------

    private fun showEqualizer() {
        setLibTab(getString(R.string.menu_equalizer))
        if (!AudioFx.available) {
            adapter.rows = listOf(Row.Message(getString(R.string.eq_unavailable)))
            return
        }
        val (min, max) = AudioFx.levelRange
        val db = { v: Int -> "%+.1f dB".format(v / 100f) }
        val pct = { v: Int -> "${v / 10}%" }
        val rows = mutableListOf<Row>(
            Row.Toggle("eq_enabled", getString(R.string.eq_enabled), getString(R.string.eq_enabled2), AudioFx.enabled),
            Row.Action("eq_preset", getString(R.string.eq_preset), getString(R.string.eq_preset2)),
        )
        for (band in 0 until AudioFx.bandCount) {
            rows += Row.Slider("band_$band", AudioFx.bandLabel(band), AudioFx.bandLevel(band), min, max, db)
        }
        rows += Row.Slider("bass", getString(R.string.eq_bass), AudioFx.bassStrength, 0, 1000, pct)
        rows += Row.Slider("virt", getString(R.string.eq_virtualizer), AudioFx.virtualizerStrength, 0, 1000, pct)
        val state = layoutManager.onSaveInstanceState()
        adapter.rows = rows
        layoutManager.onRestoreInstanceState(state)
    }

    private fun onSlide(row: Row.Slider, value: Int) {
        when {
            row.key.startsWith("band_") -> AudioFx.setBandLevel(row.key.removePrefix("band_").toInt(), value)
            row.key == "bass" -> AudioFx.bassStrength = value
            row.key == "virt" -> AudioFx.virtualizerStrength = value
        }
    }

    // ---------------- clicks ----------------

    private fun onRowClick(row: Row) {
        if (pickMode != null && (row.pickKey != null || row is Row.Category)) { togglePick(row); return }
        when (row) {
            is Row.Message -> if (section == Section.LIBRARY && !hasAudioPermission()) requestPermissions()
            is Row.Category -> when (row.key) {
                "everything" -> pushLibrary(EverythingList(this, "/-1"))
                "recent" -> pushLibrary(RecentList(this, "/0"))
                "albums" -> pushLibrary(AlbumsList(this, "/1"))
                "artists" -> pushLibrary(ArtistsList(this, "/2"))
                "genres" -> pushLibrary(GenresList(this, "/3"))
                "playlists" -> pushLibrary(PlaylistsList(this, "/4"))
                "folders" -> pushLibrary(FoldersList(this, "/5"))
                "more" -> {
                    libraryMoreOpen = true
                    refreshLibrary()
                }
                "icecast", "shoutcast" -> toast(R.string.radio_not_yet)
            }
            is Row.Item -> pushLibrary(row.open(this))
            is Row.SongItem -> perform(if (row.queueIndex >= 0) ItemAction.PLAY_QUEUE else ItemAction.PLAY_ALL, listOf(row))
            is Row.Setting -> Unit
            is Row.Toggle -> {
                if (section == Section.EQUALIZER) {
                    AudioFx.enabled = !AudioFx.enabled
                    showEqualizer()
                } else {
                    Prefs.setBool(this, row.key, !row.on)
                    if (row.key == Prefs.EXTRAS) {
                        com.daaw.avee.comp.Visualizer.Elements.Segment.SegmentDataProviderFactory.extrasEnabled = !row.on
                    }
                    if (row.key == Prefs.TOOL_BUTTON_TEXTS) {
                        adapter.toolTexts = !row.on
                        qAdapter.toolTexts = !row.on
                    }
                    showSettings(keepScroll = true)
                }
            }
            is Row.Action -> if (row.key == "eq_preset") pickPreset() else onSettingAction(row.key)
            else -> Unit
        }
    }

    private fun onRowLongClick(row: Row) = togglePick(row)

    /** Tool buttons in 1.2's list headers. */
    private fun onHeaderAction(row: Row, action: String, button: View) {
        val c = controller
        when (action) {
            "playAll" -> (row as? Row.SongsHeader)?.songs?.let { play(it, 0) }
            "enqueueAll" -> (row as? Row.SongsHeader)?.songs?.let { enqueue(it, next = false) }
            "sort" -> SortPopup(button) { refreshLibrary() }
            "view" -> ViewPopup(button, Prefs.int(this, Prefs.LIST_SIZE, 1), Prefs.bool(this, Prefs.QUEUE_SHOW_ART)) { size, art ->
                Prefs.setInt(this, Prefs.LIST_SIZE, size)
                Prefs.setBool(this, Prefs.QUEUE_SHOW_ART, art)
                for (a in listOf(adapter, qAdapter)) { a.listSize = size; a.showQueueArt = art }
            }
            "showArt" -> {
                val on = !Prefs.bool(this, Prefs.QUEUE_SHOW_ART)
                Prefs.setBool(this, Prefs.QUEUE_SHOW_ART, on)
                adapter.showQueueArt = on
                qAdapter.showQueueArt = on
            }
            "fold" -> (row as? Row.Fold)?.let { Prefs.setBool(this, it.key, !it.open); refreshLibrary() }
            "createPlaylist" -> LibraryDialogs.createPlaylist(this, null, ::refreshLibrary)
            "scanPlaylists" -> scanPlaylists()
            "addFolder" -> LibraryDialogs.pickFolder(this) { FoldersList.add(this, listOf(it)); refreshLibrary() }
            "addLink" -> addByUrl()
            "save" -> LibraryDialogs.pickPlaylist(this, queueSongs(), queue = true, ::refreshLibrary)
            "shuffle" -> c?.let {
                it.shuffleModeEnabled = !it.shuffleModeEnabled
                // PlaybackQueueManager.U: what comes after the current song is shuffled
                val n = (it.mediaItemCount - 1 - it.currentMediaItemIndex).coerceAtLeast(0)
                LibraryDialogs.toast(this, if (it.shuffleModeEnabled) resources.getQuantityString(R.plurals.x_items_shuffled, n, n)
                    else getString(R.string.playback_shuffle_off))
            }
            "follow" -> {
                val on = !Prefs.bool(this, Prefs.FOLLOW_CURRENT)
                Prefs.setBool(this, Prefs.FOLLOW_CURRENT, on)
                qAdapter.followOn = on
            }
            "clear" -> toast(R.string.hold_to_clear_queue)
            "clearNow" -> c?.clearMediaItems()
        }
    }

    private fun scanPlaylists() {
        var job: Job? = null
        val (text, dialog) = LibraryDialogs.scanning(this) { job?.cancel() }
        job = lifecycleScope.launch {
            val found = runInterruptible(Dispatchers.IO) { AveePlaylists.scan { dir -> text.post { text.text = dir } } }
            dialog.dismiss()
            LibraryDialogs.scanDone(this@MainActivity, found, ::refreshLibrary)
        }
    }

    /** ⋮ on a row: 1.2 shows what the item can do as a pop-up menu by the button (C6363ls.f). */
    private fun onRowMore(row: Row, anchor: View) {
        if (pickMode != null && row is Row.SongItem && row.queueIndex >= 0) return
        val can = row.actions.filter { it.single && canDo(it) }
        PopupMenu(this, anchor).apply {
            can.forEachIndexed { i, a -> menu.add(0, i, a.order, a.text) }
            setOnMenuItemClickListener { perform(can[it.itemId], listOf(row)); true }
        }.show()
    }

    /** Does one of 1.2's item actions for one row or for the picked ones. */
    private fun perform(action: ItemAction, rows: List<Row>) {
        val c = controller
        fun songs() = rows.flatMap { if (it is Row.SongItem) listOf(it.song) else (it as? Row.Item)?.songs?.invoke(this) ?: emptyList() }
        val item = rows.lastOrNull() as? Row.Item
        when (action) {
            ItemAction.PLAY, ItemAction.PLAY_ALL_MULTI -> play(songs(), 0)
            ItemAction.PLAY_ALL -> (rows.lastOrNull() as? Row.SongItem)?.let(::playFrom)
            ItemAction.PLAY_QUEUE -> (rows.lastOrNull() as? Row.SongItem)?.let { c?.run { seekTo(it.queueIndex, 0L); start(this) } }
            ItemAction.ENQUEUE -> enqueue(songs(), next = false)
            ItemAction.ENQUEUE_NEXT -> enqueue(songs(), next = true)
            ItemAction.ADD_TO_PLAYLIST -> LibraryDialogs.pickPlaylist(this, songs(), queue = false, ::refreshLibrary)
            ItemAction.ADD_TO_FOLDERS -> { FoldersList.add(this, rows.mapNotNull { (it as? Row.Item)?.file }); refreshLibrary() }
            ItemAction.REMOVE_FOLDER -> item?.let { FoldersList.remove(this, it.key); refreshLibrary() }
            ItemAction.RENAME_PLAYLIST -> item?.let { LibraryDialogs.rename(this, it.key.toLong(), it.label, ::refreshLibrary) }
            ItemAction.DELETE_PLAYLIST -> item?.let {
                if (AveePlaylists.delete(this, it.key.toLong())) toast(R.string.playlist_deleted)
                refreshLibrary()
            }
            ItemAction.REMOVE_PLAYLIST_FILE -> item?.let { AveePlaylists.forget(this, it.key.removePrefix("f")); refreshLibrary() }
            ItemAction.REMOVE_FROM_QUEUE -> for (i in rows.mapNotNull { (it as? Row.SongItem)?.queueIndex }.sortedDescending())
                if (c != null && i in 0 until c.mediaItemCount) c.removeMediaItem(i)
            ItemAction.HOW_TO_REORDER -> LibraryDialogs.tipReorder(this)
            ItemAction.DETAILS -> (rows.lastOrNull() as? Row.SongItem)?.let { LibraryDialogs.details(this, it.song) }
            ItemAction.RINGTONE -> (rows.firstOrNull() as? Row.SongItem)?.let { setRingtone(it.song) }
        }
    }

    /** 1.2's C9839yJ0 + AbstractC10118zJ0. On today's Android it can only say why it didn't work, here as in 1.2. */
    private fun setRingtone(song: Song) {
        if (checkSelfPermission(Manifest.permission.WRITE_SETTINGS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.WRITE_SETTINGS), 3)
            return toast(R.string.ringtone_failed_set_no_permission)
        }
        val path = song.uri.takeIf { it.scheme == "file" }?.path
        if (path.isNullOrEmpty()) return toast(R.string.ringtone_failed_set_not_useable)
        try {
            val table = android.provider.MediaStore.Audio.Media.getContentUriForPath(path)!!
            val values = android.content.ContentValues().apply {
                put("_data", path); put("title", song.title); put("artist", song.artist)
                put("is_ringtone", true); put("is_notification", false); put("is_alarm", false); put("is_music", false)
            }
            contentResolver.delete(table, "_data=?", arrayOf(path))
            android.media.RingtoneManager.setActualDefaultRingtoneUri(this, 1, contentResolver.insert(table, values))
            toast(R.string.ringtone_set)
        } catch (e: Exception) { toast(R.string.ringtone_failed_set) }
    }

    private fun pickPreset() {
        val names = AudioFx.presetNames
        if (names.isEmpty()) return
        AlertDialog.Builder(this)
            .setTitle(R.string.eq_preset)
            .setItems(names.toTypedArray()) { _, which ->
                AudioFx.usePreset(which)
                showEqualizer()
            }
            .show()
    }

    // ---------------- playback ----------------

    private fun toMediaItem(s: Song): MediaItem =
        MediaItem.Builder()
            .setMediaId(s.id.toString())
            .setUri(s.uri)
            .setRequestMetadata(MediaItem.RequestMetadata.Builder().setMediaUri(s.uri).build())
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(s.title)
                    .setArtist(s.artist.ifBlank { null })
                    .setAlbumTitle(s.album)
                    .setArtworkUri(s.albumArtUri)
                    .build()
            )
            .build()

    private fun play(queue: List<Song>, index: Int) {
        val c = controller ?: return
        if (queue.isEmpty()) return
        playingList = null
        c.setMediaItems(queue.map(::toMediaItem), index, 0L)
        start(c)
    }

    /** The list the queue was last played from. */
    private var playingList: String? = null

    /** C2267Sr.j: tapping a song plays its list from there; if the queue still is that list, it only jumps to the song. */
    private fun playFrom(row: Row.SongItem) {
        val c = controller ?: return
        if (playingList == row.list && row.index < c.mediaItemCount && c.getMediaItemAt(row.index).mediaId == row.song.id.toString()) {
            c.seekTo(row.index, 0L)
            start(c)
            return
        }
        play(row.queue, row.index)
        playingList = row.list
    }

    private fun start(c: Player) {
        if (c.playbackState == Player.STATE_IDLE) c.prepare()
        c.play()
    }

    /** Adds songs after the last one, or after the current one (PlaybackQueueManager.d). */
    private fun enqueue(songs: List<Song>, next: Boolean) {
        val c = controller ?: return
        if (songs.isEmpty()) return
        val items = songs.map(::toMediaItem)
        if (next) c.addMediaItems((c.currentMediaItemIndex + 1).coerceAtMost(c.mediaItemCount), items) else c.addMediaItems(items)
        LibraryDialogs.toast(this, resources.getQuantityString(R.plurals.x_items_added_to_queue, songs.size, songs.size))
    }

    private fun updateNowPlaying() {
        val c = controller ?: return
        // 1.2 MainActivity.H1: title = the song, subtitle = its artist (when it has one)
        val title = c.mediaMetadata.title?.toString()
        val artist = c.mediaMetadata.artist?.toString()
        if (QueueStore.opened) { // until a song has been opened 1.2 keeps the app's name there
            supportActionBar?.title = title ?: getString(R.string.app_name)
            supportActionBar?.subtitle = artist ?: ""
        }
        controls.refresh()
        adapter.currentSongId = c.currentMediaItem?.mediaId?.toLongOrNull() ?: -1L
        qAdapter.currentSongId = adapter.currentSongId
        qAdapter.shuffleOn = c.shuffleModeEnabled
        val now = "${c.currentMediaItemIndex}/${c.currentMediaItem?.mediaId}/${QueueStore.opened}"
        if (now != followed) { followed = now; b.queueList.post { followCurrent() } }
    }

    private var followed = ""
    private var queueSeen = false

    /** 1.2's PlaylistFragment.u: with Follow Current on, the queue jumps to a newly opened song, above the player bar. */
    private fun followCurrent() {
        val i = controller?.currentMediaItemIndex ?: return
        if (!Prefs.bool(this, Prefs.FOLLOW_CURRENT) || queueQuery.isNotEmpty() || i < 0 || i >= qAdapter.itemCount - 2) return
        val bar = resources.getInteger(R.integer.player_controls_height_in_items)
        val below = i >= maxOf(qLayout.findLastVisibleItemPosition() - (bar + 1), 0)
        b.queueList.scrollToPosition((if (below) i + bar else i) + 1)
    }

    // ---------------- helpers ----------------

    private fun versionName(): String = try {
        packageManager.getPackageInfo(packageName, 0).versionName ?: ""
    } catch (e: Exception) {
        ""
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun toast(res: Int) = Toast.makeText(this, res, Toast.LENGTH_SHORT).show()
}
