package com.southbound.aveecooler

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Parcelable
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.RawResourceDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.appcompat.app.AlertDialog
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityMainBinding
import com.southbound.aveecooler.databinding.ItemToolBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Intent extra: open the side drawer when coming back from the visualizer. */
const val EXTRA_OPEN_DRAWER = "openDrawer"

/** Intent extra: an [AppDrawer.Dest] name to show when coming from the visualizer's menu. */
const val EXTRA_DEST = "dest"

@UnstableApi
class MainActivity : AppCompatActivity() {

    private enum class Section { LIBRARY, QUEUE, SETTINGS, EQUALIZER, SEARCH }

    private class Screen(val title: String, val rows: List<Row>, val isPlaylists: Boolean = false) {
        var scrollState: Parcelable? = null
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
    private val libraryStack = ArrayDeque<Screen>()
    private var section = Section.LIBRARY
    private var lastBackPress = 0L

    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private val handler = Handler(Looper.getMainLooper())
    lateinit var controls: MediaControls
    private var navBottom = 0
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
        // list padding depends on the bars' new heights
        b.root.post {
            padLists()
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
        super.onCreate(savedInstanceState)
        com.daaw.avee.a.set(this)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // draw behind the system bars, but keep content out from under them
        ViewCompat.setOnApplyWindowInsetsListener(b.drawerLayout) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            b.statusStrip.layoutParams = b.statusStrip.layoutParams.apply { height = bars.top }
            b.mediaControlsHost.updatePadding(bottom = bars.bottom, left = bars.left, right = bars.right)
            navBottom = bars.bottom
            padLists()
            b.appBar.updatePadding(left = bars.left, right = bars.right)
            b.list.updatePadding(left = bars.left, right = bars.right)
            b.pageQueue.updatePadding(left = bars.left, right = bars.right)
            // 1.2's DrawerLayout is fitsSystemWindows, so its NavigationView header starts below the
            // status bar; here the app draws behind the bars, so give nav_header that room (its own 16dp + bar)
            b.navView.getHeaderView(0)?.updatePadding(top = bars.top + dp(16))
            b.drawer.updatePadding(bottom = bars.bottom)
            insets
        }

        adapter = LibraryAdapter(lifecycleScope, ::onRowClick, ::onSlide, ::onRowLongClick, ::onHeaderAction, ::onRowMore)
        layoutManager = LinearLayoutManager(this)
        b.list.layoutManager = layoutManager
        b.list.adapter = adapter
        qAdapter = LibraryAdapter(lifecycleScope, ::onRowClick, ::onSlide, ::onRowLongClick, ::onHeaderAction, ::onRowMore)
        qLayout = LinearLayoutManager(this)
        b.queueList.layoutManager = qLayout
        b.queueList.adapter = qAdapter
        setupPager()

        controls = makeControls(b.mediaControls.root)
        b.btnMenu.setOnClickListener { b.drawerLayout.openDrawer(Gravity.START) }
        b.btnSearch.setOnClickListener { toggleSearch() }
        b.navView.getHeaderView(0).findViewById<TextView>(R.id.nav_version_name).text = versionName()
        b.searchField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, a: Int, c: Int, d: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, c: Int, d: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (b.searchField.visibility == View.VISIBLE) showSearch(s?.toString() ?: "")
            }
        })

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = onBack()
        })

        applyOrientationLock()
        applyTheme(AveeTheme.current(this))
        buildLibraryRoot()
        showSection(Section.LIBRARY)
        handleDestExtra(intent)
        if (hasAudioPermission()) loadLibrary() else requestPermissions()
        if (savedInstanceState == null && Prefs.bool(this, Prefs.SPLASH)) showSplash()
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
            b.drawerLayout.isDrawerOpen(Gravity.START) -> b.drawerLayout.closeDrawer(Gravity.START)
            page == 2 && visPage.onBack() -> Unit
            page > 0 -> goPage(page - 1)
            b.searchField.visibility == View.VISIBLE -> toggleSearch()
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

    // ---------------- launch animation (Avee's splash_cat) ----------------

    private fun showSplash() {
        val decor = window.decorView as ViewGroup
        val overlay = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
            isClickable = true
        }
        val surface = SurfaceView(this)
        overlay.addView(surface)
        decor.addView(overlay, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        overlay.post {
            // square, 60% of the width, slightly above centre (same as Avee's activity_splash.xml)
            val size = (minOf(overlay.width, overlay.height) * 0.6f).toInt()
            surface.layoutParams = FrameLayout.LayoutParams(size, size).apply {
                gravity = Gravity.CENTER_HORIZONTAL or Gravity.TOP
                topMargin = ((overlay.height - size) * 0.4f).toInt()
            }
        }
        val player = ExoPlayer.Builder(this).build()
        var finished = false
        fun finish() {
            if (finished) return
            finished = true
            overlay.animate().alpha(0f).setDuration(300).withEndAction {
                decor.removeView(overlay)
                player.release()
            }.start()
        }
        player.setVideoSurfaceView(surface)
        player.setMediaItem(MediaItem.fromUri(RawResourceDataSource.buildRawResourceUri(R.raw.splash_cat)))
        player.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_ENDED) finish()
            }
            override fun onPlayerError(error: androidx.media3.common.PlaybackException) = finish()
        })
        overlay.setOnClickListener { finish() }
        player.prepare()
        player.play()
        handler.postDelayed({ finish() }, 6000) // never get stuck on the splash
    }

    // ---------------- theme ----------------

    private fun applyTheme(t: AveeTheme) {
        aveeTheme = t
        val onPrimary = ColorStateList.valueOf(t.onPrimary)
        b.statusStrip.setBackgroundColor(t.primaryDark)
        b.appBar.setBackgroundColor(t.primary)
        tabColor = t.onPrimary
        b.btnMenu.imageTintList = onPrimary
        b.btnSearch.imageTintList = onPrimary
        b.content.setBackgroundColor(t.background)
        b.list.setBackgroundColor(t.background)
        b.pageQueue.setBackgroundColor(t.background)
        b.toolRow.setBackgroundColor(t.divider)

        controls.applyTheme(t)

        for (a in listOf(adapter, qAdapter)) {
            a.showQueueArt = Prefs.bool(this, Prefs.QUEUE_SHOW_ART)
            a.toolTexts = Prefs.bool(this, Prefs.TOOL_BUTTON_TEXTS)
            a.listSize = Prefs.int(this, Prefs.LIST_SIZE, 1)
            a.theme = t
        }
        buildDrawer()
        buildToolRow()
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
            libraryStack.lastOrNull()?.scrollState = layoutManager.onSaveInstanceState()
        }
        if (s != Section.SEARCH && b.searchField.visibility == View.VISIBLE) closeSearchField()
        section = s
        when (s) {
            Section.LIBRARY -> showLibraryTop()
            Section.QUEUE -> Unit
            Section.SETTINGS -> showSettings()
            Section.EQUALIZER -> showEqualizer()
            Section.SEARCH -> showSearch(b.searchField.text.toString())
        }
    }

    // ---------------- pages (Library | Queue | Visualizer, swiped like 1.2) ----------------

    private fun setupPager() {
        visPage = VisualizerPage(this, openMenu = { b.drawerLayout.openDrawer(Gravity.START) }, leave = { goPage(1) })
        visPage.create()
        b.pageStore.removeView(b.list)
        b.pageStore.removeView(b.pageQueue)
        b.pager.adapter = SwipePager.Pages(listOf(b.list, b.pageQueue, visPage.b.root))
        b.pager.offscreenPageLimit = 2
        restoredPage?.let { b.pager.setCurrentItem(it, false); page = it }
        b.pager.canSwipe = { !visPage.blocksSwipe }
        b.pager.addOnPageChangeListener(object : androidx.viewpager.widget.ViewPager.OnPageChangeListener {
            override fun onPageScrolled(position: Int, offset: Float, px: Int) = onPagerMoved(position + offset)
            override fun onPageSelected(position: Int) {
                page = position
                controlsForPage()
                if (position != 0 && b.searchField.visibility == View.VISIBLE) closeSearchField()

                if (position == 1) showQueue(keepScroll = true)
            }
            override fun onPageScrollStateChanged(state: Int) {}
        })
        // lists start below the top bar and end above the player bar
        b.appBar.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> padLists() }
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
        for (v in listOf(b.appBar)) {
            v.translationX = dx
            v.alpha = 1f
            v.visibility = if (out >= 0.999f) View.INVISIBLE else View.VISIBLE
        }
        visPage.setPageVisible(pos > 1.001f)
        // the Queue page has no tab strip in 1.2; the Library page shows its tab
        val onQueue = pos >= 0.5f
        val strip = if (onQueue) View.GONE else View.VISIBLE
        if (b.tabStrip.visibility != strip) b.tabStrip.visibility = strip

    }

    private fun makeControls(root: View) = MediaControls(
        root, player = { controller }, openEq = { EqualizerDialog.show(this) },
        onPopup = { visPage.onControlsPopup(it) },
    )

    /** 1.2 (yw0.a): Library gets the narrow bar, the other pages the full one. */
    fun controlsForPage() {
        if (!::controls.isInitialized || !::visPage.isInitialized) return
        controls.setMode(if (visPage.fullscreen && page == 2) 0 else if (page == 0) 1 else 2)
        padLists()
    }

    private fun padLists() {
        if (!::controls.isInitialized) return
        val top = b.appBar.height
        val bottom = navBottom
        if (b.list.paddingTop != top || b.list.paddingBottom != bottom) b.list.updatePadding(top = top, bottom = bottom)
        if (b.pageQueue.paddingTop != top) b.pageQueue.updatePadding(top = top)
        if (b.queueList.paddingBottom != bottom) b.queueList.updatePadding(bottom = bottom)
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
            val tv = layoutInflater.inflate(R.layout.psts_tab, tab, false) as TextView
            tv.text = title
            tv.setTextColor(tabColor)
            tv.alpha = if (last) 1f else 0.6f
            tv.setPadding(dp(18), 0, dp(18), 0)
            tv.layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, 0, 1f)
            tab.addView(tv)
            tab.addView(View(this).apply {
                setBackgroundColor(tabColor)
                visibility = if (last) View.VISIBLE else View.INVISIBLE
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(3))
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
            withContext(Dispatchers.IO) { MusicLibrary.load(this@MainActivity) }
            buildLibraryRoot()
            if (section == Section.LIBRARY) showLibraryTop()
        }
    }

    /** 1.2 (Lr): "More…" swaps itself for the Icecast and SHOUTcast directories. */
    private var libraryMoreOpen = false

    private fun buildLibraryRoot() {
        val rows = mutableListOf<Row>()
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
            rows += Row.Category(R.drawable.ic_expand2, getString(R.string.libContainer_More), "more")
        }
        rows += Row.Footer(getString(R.string.items_count, rows.count { it is Row.Category }))
        libraryStack.clear()
        libraryStack.addLast(Screen(getString(R.string.tab_library), rows))
    }

    private fun pushLibrary(title: String, rows: List<Row>, isPlaylists: Boolean = false) {
        libraryStack.lastOrNull()?.scrollState = layoutManager.onSaveInstanceState()
        libraryStack.addLast(Screen(title, rows, isPlaylists))
        showLibraryTop()
        b.list.scrollToPosition(0)
    }

    private fun showLibraryTop() {
        val screen = libraryStack.last()
        libTab = screen.title
        setTabs(libraryStack.map { it.title })
        adapter.rows = screen.rows
        screen.scrollState?.let { layoutManager.onRestoreInstanceState(it) }
    }

    private fun songRows(songs: List<Song>): List<Row> =
        listOf(Row.SongsHeader(songs)) + songs.mapIndexed { i, s -> Row.SongItem(s, i, songs) } +
            Row.Footer(getString(R.string.items_count, songs.size))

    private fun groupRows(groups: Map<String, List<Song>>, blankLabel: String = "?"): List<Row> =
        groups.entries
            .sortedBy { it.key.lowercase() }
            .map { Row.Group(it.key.ifBlank { blankLabel }, it.value) } +
            Row.Footer(getString(R.string.items_count, groups.size))

    private fun playlistRows(): List<Row> {
        val byId = MusicLibrary.songs.associateBy { it.id }
        val lists = Playlists.all(this)
        if (lists.isEmpty()) return listOf(Row.Message(getString(R.string.playlists_empty)))
        return lists.map { p -> Row.Group(p.name, p.songIds.mapNotNull { byId[it] }) } +
            Row.Footer(getString(R.string.items_count, lists.size))
    }

    // ---------------- search ----------------

    private fun toggleSearch() {
        if (b.searchField.visibility == View.VISIBLE) {
            closeSearchField()
            showSection(Section.LIBRARY)
            return
        }
        b.toolbarTitleBox.visibility = View.GONE
        b.searchField.visibility = View.VISIBLE
        b.searchField.setText("")
        b.searchField.requestFocus()
        (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager)
            .showSoftInput(b.searchField, InputMethodManager.SHOW_IMPLICIT)
        showSection(Section.SEARCH)
    }

    private fun closeSearchField() {
        (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager)
            .hideSoftInputFromWindow(b.searchField.windowToken, 0)
        b.searchField.visibility = View.GONE
        b.toolbarTitleBox.visibility = View.VISIBLE
    }

    private fun showSearch(query: String) {
        section = Section.SEARCH
        setLibTab(getString(R.string.search_results))
        val q = query.trim().lowercase()
        val hits = if (q.isEmpty()) emptyList() else MusicLibrary.songs.filter {
            it.title.lowercase().contains(q) || it.artist.lowercase().contains(q) || it.album.lowercase().contains(q)
        }
        adapter.rows = songRows(hits)
    }

    // ---------------- queue ----------------

    private fun buildToolRow() {
        val box = b.toolButtons
        box.removeAllViews()
        val showTexts = Prefs.bool(this, Prefs.TOOL_BUTTON_TEXTS)
        fun tool(icon: Int, label: Int, action: () -> Unit) {
            val t = ItemToolBinding.inflate(layoutInflater, box, false)
            t.toolIcon.setImageResource(icon)
            t.toolIcon.imageTintList = ColorStateList.valueOf(aveeTheme.text)
            t.toolLabel.setText(label)
            t.toolLabel.setTextColor(aveeTheme.text)
            t.toolLabel.visibility = if (showTexts) View.VISIBLE else View.GONE
            t.root.contentDescription = getString(label)
            t.root.setOnClickListener { action() }
            box.addView(t.root)
        }
        tool(R.drawable.ic_link2_plus, R.string.toolbar_addLink) { addByUrl() }
        tool(R.drawable.ic_save5, R.string.toolbar_SaveAsPL) { saveQueueAsPlaylist() }
        tool(R.drawable.ic_ctrl_shuffle, R.string.toolbar_Shuffle) {
            val c = controller ?: return@tool
            c.shuffleModeEnabled = !c.shuffleModeEnabled
            toast(if (c.shuffleModeEnabled) R.string.shuffle_on else R.string.shuffle_off)
        }
        tool(R.drawable.ic_playlist4_current, R.string.toolbar_FollowCurrent) {
            controller?.let { b.queueList.scrollToPosition(it.currentMediaItemIndex) }
        }
        tool(R.drawable.ic_layout, R.string.toolbar_ViewLayout) {
            val labels = arrayOf(getString(R.string.toolbar_view_small_list), getString(R.string.toolbar_view_medium_list), getString(R.string.toolbar_view_large_list))
            AlertDialog.Builder(this)
                .setSingleChoiceItems(labels, Prefs.int(this, Prefs.LIST_SIZE, 1)) { d, which ->
                    Prefs.setInt(this, Prefs.LIST_SIZE, which)
                    adapter.listSize = which
                    qAdapter.listSize = which
                    d.dismiss()
                }.show()
        }
        tool(R.drawable.ic_visual3, R.string.toolbar_showAlbumArtInstead) {
            val on = !Prefs.bool(this, Prefs.QUEUE_SHOW_ART)
            Prefs.setBool(this, Prefs.QUEUE_SHOW_ART, on)
            adapter.showQueueArt = on
            qAdapter.showQueueArt = on
        }
        tool(R.drawable.ic_close, R.string.toolbar_clearQueue) { controller?.clearMediaItems() }
    }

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

    private fun saveQueueAsPlaylist() {
        val c = controller ?: return
        if (c.mediaItemCount == 0) return toast(R.string.queue_empty)
        val ids = (0 until c.mediaItemCount).mapNotNull { c.getMediaItemAt(it).mediaId.toLongOrNull() }
        val input = EditText(this).apply { hint = getString(R.string.playlist_name) }
        val box = FrameLayout(this).apply {
            setPadding(dp(22), dp(8), dp(22), 0)
            addView(input)
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.tool_save_queue)
            .setView(box)
            .setPositiveButton(R.string.save) { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    Playlists.save(this, name, ids)
                    Toast.makeText(this, getString(R.string.playlist_saved, name), Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun showQueue(keepScroll: Boolean) {
        val c = controller
        val state = if (keepScroll) qLayout.onSaveInstanceState() else null
        if (c == null || c.mediaItemCount == 0) {
            qAdapter.rows = listOf(Row.QueueHeader, Row.Footer(getString(R.string.items_count, 0)))
            return
        }
        val byId = MusicLibrary.songs.associateBy { it.id }
        val songs = (0 until c.mediaItemCount).map { i ->
            val item = c.getMediaItemAt(i)
            val id = item.mediaId.toLongOrNull() ?: -1L
            byId[id] ?: Song(
                id = id,
                title = item.mediaMetadata.title?.toString() ?: item.mediaId,
                artist = item.mediaMetadata.artist?.toString() ?: "",
                album = "", albumId = 0, durationMs = 0, dateAdded = 0, folder = "", genre = "",
            )
        }
        qAdapter.rows = listOf(Row.QueueHeader) + songs.mapIndexed { i, s -> Row.SongItem(s, i, songs, queueIndex = i) } +
            Row.Footer(getString(R.string.items_count, songs.size))
        if (state != null) qLayout.onRestoreInstanceState(state)
        else b.queueList.scrollToPosition(c.currentMediaItemIndex.coerceAtLeast(0) + 1)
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
        val songs = MusicLibrary.songs
        when (row) {
            is Row.Message -> if (section == Section.LIBRARY && !hasAudioPermission()) requestPermissions()
            is Row.Category -> when (row.key) {
                "everything" -> pushLibrary(row.label, songRows(songs))
                "recent" -> pushLibrary(row.label, songRows(songs.sortedByDescending { it.dateAdded }.take(200)))
                "albums" -> pushLibrary(row.label, groupRows(songs.groupBy { it.album }))
                "artists" -> pushLibrary(row.label, groupRows(songs.groupBy { it.artist }, getString(R.string.unknown_artist)))
                "folders" -> pushLibrary(row.label, groupRows(songs.groupBy { it.folder.substringAfterLast('/') }))
                "playlists" -> pushLibrary(row.label, playlistRows(), isPlaylists = true)
                "more" -> {
                    libraryMoreOpen = true
                    buildLibraryRoot()
                    showLibraryTop()
                }
                "icecast", "shoutcast" -> toast(R.string.radio_not_yet)
                "genres" -> if (Build.VERSION.SDK_INT < 30) {
                    toast(R.string.genres_need_android11)
                } else {
                    pushLibrary(row.label, groupRows(songs.filter { it.genre.isNotBlank() }.groupBy { it.genre }))
                }
                else -> toast(R.string.coming_soon)
            }
            is Row.Group -> pushLibrary(row.label, songRows(row.songs))
            is Row.SongItem -> if (row.queueIndex >= 0) {
                controller?.run { seekTo(row.queueIndex, 0L); play() }
            } else {
                play(row.queue, row.index)
            }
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
                        buildToolRow()
                        adapter.toolTexts = !row.on
                        qAdapter.toolTexts = !row.on
                    }
                    showSettings(keepScroll = true)
                }
            }
            is Row.Action -> if (row.key == "eq_preset") pickPreset() else onSettingAction(row.key)
            is Row.Slider, is Row.Section, is Row.Footer, is Row.SongsHeader, Row.QueueHeader -> Unit
        }
    }

    private fun onRowLongClick(row: Row) {
        if (row is Row.SongItem) return showSongMenu(row)
        val screen = libraryStack.lastOrNull() ?: return
        if (section != Section.LIBRARY || !screen.isPlaylists || row !is Row.Group) return
        AlertDialog.Builder(this)
            .setMessage(getString(R.string.playlist_delete, row.label))
            .setPositiveButton(R.string.delete) { _, _ ->
                Playlists.delete(this, row.label)
                libraryStack.removeAt(libraryStack.lastIndex)
                pushLibrary(getString(R.string.cat_playlists), playlistRows(), isPlaylists = true)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    /** Tool buttons in 1.2's list headers. */
    private fun onHeaderAction(row: Row, action: String) {
        val c = controller
        when (action) {
            "playAll" -> (row as? Row.SongsHeader)?.songs?.takeIf { it.isNotEmpty() }?.let { play(it, 0) }
            "enqueueAll" -> (row as? Row.SongsHeader)?.songs?.let { songs ->
                if (c == null) return
                if (c.mediaItemCount == 0) play(songs, 0) else c.addMediaItems(songs.map(::toMediaItem))
                toast(R.string.added_to_queue)
            }
            "sort" -> toast(R.string.sort_not_yet)
            "view" -> {
                val labels = arrayOf(getString(R.string.toolbar_view_small_list), getString(R.string.toolbar_view_medium_list), getString(R.string.toolbar_view_large_list))
                AlertDialog.Builder(this)
                    .setSingleChoiceItems(labels, Prefs.int(this, Prefs.LIST_SIZE, 1)) { d, which ->
                        Prefs.setInt(this, Prefs.LIST_SIZE, which)
                        adapter.listSize = which
                        qAdapter.listSize = which
                        d.dismiss()
                    }.show()
            }
            "showArt" -> {
                val on = !Prefs.bool(this, Prefs.QUEUE_SHOW_ART)
                Prefs.setBool(this, Prefs.QUEUE_SHOW_ART, on)
                adapter.showQueueArt = on
                qAdapter.showQueueArt = on
            }
            "addLink" -> addByUrl()
            "save" -> saveQueueAsPlaylist()
            "shuffle" -> c?.let {
                it.shuffleModeEnabled = !it.shuffleModeEnabled
                toast(if (it.shuffleModeEnabled) R.string.shuffle_on else R.string.shuffle_off)
            }
            "follow" -> c?.let { b.queueList.scrollToPosition(it.currentMediaItemIndex + 1) }
            "clear" -> c?.clearMediaItems()
        }
    }

    /** ⋮ on a row: 1.2 shows the item's actions as a pop-up menu by the button. */
    private fun onRowMore(row: Row, anchor: View) {
        if (row !is Row.SongItem) return onRowLongClick(row)
        val c = controller ?: return
        val inQueue = row.queueIndex >= 0
        android.widget.PopupMenu(this, anchor).apply {
            if (inQueue) {
                menu.add(0, 1, 0, R.string.libItemAction_playQueue)
                menu.add(0, 4, 1, R.string.libItemAction_removeQueueItem)
            } else {
                menu.add(0, 1, 0, R.string.libItemAction_play)
                menu.add(0, 2, 1, R.string.libItemAction_enqueueNext)
                menu.add(0, 3, 2, R.string.libItemAction_enqueue)
            }
            setOnMenuItemClickListener {
                when (it.itemId) {
                    1 -> onRowClick(row)
                    2 -> if (c.mediaItemCount == 0) play(listOf(row.song), 0) else {
                        c.addMediaItem((c.currentMediaItemIndex + 1).coerceAtMost(c.mediaItemCount), toMediaItem(row.song))
                        toast(R.string.added_play_next)
                    }
                    3 -> if (c.mediaItemCount == 0) play(listOf(row.song), 0) else {
                        c.addMediaItem(toMediaItem(row.song)); toast(R.string.added_to_queue)
                    }
                    4 -> if (row.queueIndex < c.mediaItemCount) c.removeMediaItem(row.queueIndex)
                }
                true
            }
        }.show()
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
        c.setMediaItems(queue.map(::toMediaItem), index, 0L)
        c.prepare()
        c.play()
    }

    /** Long-press menu on a song, like Avee's item menu. */
    private fun showSongMenu(row: Row.SongItem) {
        val c = controller ?: return
        val inQueue = row.queueIndex >= 0
        val labels = if (inQueue) arrayOf(getString(R.string.menu_play), getString(R.string.menu_remove_from_queue))
        else arrayOf(getString(R.string.menu_play), getString(R.string.menu_play_next), getString(R.string.menu_add_to_queue))
        AlertDialog.Builder(this)
            .setTitle(row.song.title)
            .setItems(labels) { _, which ->
                when {
                    which == 0 -> onRowClick(row)
                    inQueue -> if (row.queueIndex < c.mediaItemCount) c.removeMediaItem(row.queueIndex)
                    c.mediaItemCount == 0 -> play(listOf(row.song), 0)
                    which == 1 -> {
                        c.addMediaItem((c.currentMediaItemIndex + 1).coerceAtMost(c.mediaItemCount), toMediaItem(row.song))
                        toast(R.string.added_play_next)
                    }
                    else -> {
                        c.addMediaItem(toMediaItem(row.song))
                        toast(R.string.added_to_queue)
                    }
                }
            }
            .show()
    }

    private fun updateNowPlaying() {
        val c = controller ?: return
        // 1.2 MainActivity.H1: title = the song, subtitle = its artist (when it has one)
        val title = c.mediaMetadata.title?.toString()
        val artist = c.mediaMetadata.artist?.toString()
        b.toolbarTitle.text = title ?: getString(R.string.app_name)
        b.toolbarSubtitle.text = artist ?: ""
        b.toolbarSubtitle.visibility = if (title != null && !artist.isNullOrEmpty()) View.VISIBLE else View.GONE
        controls.refresh()
        adapter.currentSongId = c.currentMediaItem?.mediaId?.toLongOrNull() ?: -1L
        qAdapter.currentSongId = adapter.currentSongId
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
