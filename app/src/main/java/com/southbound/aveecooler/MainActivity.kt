package com.southbound.aveecooler

import android.Manifest
import android.content.ComponentName
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Parcelable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.PopupMenu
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
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityMainBinding
import com.southbound.aveecooler.databinding.ItemDrawerBinding
import com.southbound.aveecooler.databinding.ItemToolBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private enum class Section { LIBRARY, QUEUE, SETTINGS }

    private class Screen(val title: String, val rows: List<Row>) {
        var scrollState: Parcelable? = null
    }

    private lateinit var b: ActivityMainBinding
    private lateinit var adapter: LibraryAdapter
    private lateinit var layoutManager: LinearLayoutManager
    private lateinit var aveeTheme: AveeTheme
    private val libraryStack = ArrayDeque<Screen>()
    private var section = Section.LIBRARY

    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private val handler = Handler(Looper.getMainLooper())
    private val progressTicker = object : Runnable {
        override fun run() {
            updateProgress()
            handler.postDelayed(this, 500)
        }
    }
    private val playerListener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) {
            updateNowPlaying()
            if (section == Section.QUEUE &&
                events.containsAny(Player.EVENT_TIMELINE_CHANGED, Player.EVENT_SHUFFLE_MODE_ENABLED_CHANGED)
            ) showQueue(keepScroll = true)
        }
    }

    private val prefs by lazy { getSharedPreferences("settings", MODE_PRIVATE) }

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { loadLibrary() }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // draw behind the system bars, but keep content out from under them
        ViewCompat.setOnApplyWindowInsetsListener(b.drawerLayout) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            b.statusStrip.layoutParams = b.statusStrip.layoutParams.apply { height = bars.top }
            b.nowPlaying.updatePadding(bottom = bars.bottom)
            b.content.updatePadding(left = bars.left, right = bars.right)
            b.drawerHeader.updatePadding(top = bars.top + dp(20))
            insets
        }

        adapter = LibraryAdapter(lifecycleScope, ::onRowClick)
        layoutManager = LinearLayoutManager(this)
        b.list.layoutManager = layoutManager
        b.list.adapter = adapter

        b.btnPlay.setOnClickListener {
            val c = controller ?: return@setOnClickListener
            if (c.isPlaying) c.pause() else {
                if (c.playbackState == Player.STATE_ENDED) c.seekTo(0)
                c.play()
            }
        }
        b.btnMore.setOnClickListener { showPlayerMenu() }
        b.btnMenu.setOnClickListener { b.drawerLayout.openDrawer(Gravity.START) }
        b.btnSearch.setOnClickListener { comingSoon() }
        b.btnVolume.setOnClickListener { comingSoon() }
        b.nowTitle.setOnClickListener { showSection(Section.QUEUE) }
        b.nowTitle.isSelected = true // enables marquee scrolling
        b.drawerVersion.text = versionName()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                when {
                    b.drawerLayout.isDrawerOpen(Gravity.START) -> b.drawerLayout.closeDrawer(Gravity.START)
                    section == Section.LIBRARY && libraryStack.size > 1 -> {
                        libraryStack.removeAt(libraryStack.lastIndex)
                        showLibraryTop()
                    }
                    section != Section.LIBRARY -> showSection(Section.LIBRARY)
                    else -> moveTaskToBack(true) // keep playing, like Avee
                }
            }
        })

        applyOrientationLock()
        applyTheme(AveeTheme.current(this))
        buildLibraryRoot()
        showSection(Section.LIBRARY)
        if (hasAudioPermission()) loadLibrary() else requestPermissions()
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
            if (section == Section.QUEUE) showQueue(keepScroll = true)
            handler.post(progressTicker)
        }, ContextCompat.getMainExecutor(this))
    }

    override fun onStop() {
        handler.removeCallbacks(progressTicker)
        controller?.removeListener(playerListener)
        controller = null
        controllerFuture?.let { MediaController.releaseFuture(it) }
        controllerFuture = null
        super.onStop()
    }

    // ---------------- theme ----------------

    private fun applyTheme(t: AveeTheme) {
        aveeTheme = t
        val onPrimary = ColorStateList.valueOf(t.onPrimary)
        b.statusStrip.setBackgroundColor(t.primaryDark)
        b.appBar.setBackgroundColor(t.primary)
        b.toolbarTitle.setTextColor(t.onPrimary)
        b.tabTitle.setTextColor(t.onPrimary)
        b.btnMenu.imageTintList = onPrimary
        b.btnSearch.imageTintList = onPrimary
        b.content.setBackgroundColor(t.background)
        b.list.setBackgroundColor(t.background)
        b.toolRow.setBackgroundColor(t.divider)

        val controls = ColorStateList.valueOf(t.controlsText)
        b.nowPlaying.setBackgroundColor(t.controlsBackground)
        b.nowTitle.setTextColor(t.controlsText)
        b.btnVolume.imageTintList = controls
        b.btnPlay.imageTintList = controls
        b.btnMore.imageTintList = controls
        b.progress.setIndicatorColor(t.controlsHighlight)
        b.progress.trackColor = (t.controlsTextSecondary and 0x00FFFFFF) or 0x40000000

        b.drawer.setBackgroundColor(t.background)
        b.drawerHeader.setBackgroundColor(t.primary)
        adapter.theme = t
        buildDrawer()
        if (section == Section.QUEUE) buildToolRow()
    }

    // ---------------- drawer ----------------

    private fun buildDrawer() {
        val box = b.drawerItems
        box.removeAllViews()
        fun item(icon: Int, label: Int, switchOn: Boolean? = null, action: () -> Unit) {
            val row = ItemDrawerBinding.inflate(layoutInflater, box, false)
            row.drawerIcon.setImageResource(icon)
            row.drawerIcon.imageTintList = ColorStateList.valueOf(aveeTheme.text)
            row.drawerLabel.setText(label)
            row.drawerLabel.setTextColor(aveeTheme.text)
            if (switchOn != null) {
                row.drawerSwitch.visibility = View.VISIBLE
                row.drawerSwitch.isChecked = switchOn
            }
            row.root.setOnClickListener { action() }
            box.addView(row.root)
        }
        fun divider() {
            box.addView(View(this).apply {
                setBackgroundColor(aveeTheme.divider)
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(1)).apply {
                    topMargin = dp(6); bottomMargin = dp(6)
                }
            })
        }
        item(R.drawable.ic_library_2, R.string.menu_library) { closeDrawerThen { showSection(Section.LIBRARY) } }
        item(R.drawable.ic_list4, R.string.menu_queue) { closeDrawerThen { showSection(Section.QUEUE) } }
        item(R.drawable.ic_visual1, R.string.menu_visualizer) { comingSoon() }
        divider()
        item(R.drawable.ic_timer3, R.string.menu_sleep_timer, switchOn = false) { comingSoon() }
        item(R.drawable.ic_lock_rot3, R.string.menu_lock_orientation, switchOn = isOrientationLocked()) {
            prefs.edit().putBoolean("lockOrientation", !isOrientationLocked()).apply()
            applyOrientationLock()
            buildDrawer()
        }
        item(R.drawable.ic_eq, R.string.menu_equalizer) { comingSoon() }
        item(R.drawable.ic_settings, R.string.menu_settings) { closeDrawerThen { showSection(Section.SETTINGS) } }
        item(R.drawable.ic_info2, R.string.menu_about) {
            Toast.makeText(this, getString(R.string.about_text, versionName()), Toast.LENGTH_LONG).show()
        }
    }

    private fun closeDrawerThen(action: () -> Unit) {
        b.drawerLayout.closeDrawer(Gravity.START)
        action()
    }

    private fun isOrientationLocked() = prefs.getBoolean("lockOrientation", false)

    private fun applyOrientationLock() {
        requestedOrientation = if (isOrientationLocked()) ActivityInfo.SCREEN_ORIENTATION_LOCKED
        else ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

    // ---------------- sections ----------------

    private fun showSection(s: Section) {
        if (section == Section.LIBRARY && s != Section.LIBRARY) {
            libraryStack.lastOrNull()?.scrollState = layoutManager.onSaveInstanceState()
        }
        section = s
        b.toolRow.visibility = if (s == Section.QUEUE) View.VISIBLE else View.GONE
        when (s) {
            Section.LIBRARY -> showLibraryTop()
            Section.QUEUE -> {
                buildToolRow()
                showQueue(keepScroll = false)
            }
            Section.SETTINGS -> showSettings()
        }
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

    private fun buildLibraryRoot() {
        val rows = mutableListOf<Row>()
        if (!hasAudioPermission()) rows += Row.Message(getString(R.string.permission_needed))
        rows += Row.Category(R.drawable.ic_list4, getString(R.string.cat_everything), "everything")
        rows += Row.Category(R.drawable.ic_playlist4_time, getString(R.string.cat_recent), "recent")
        rows += Row.Category(R.drawable.ic_album4, getString(R.string.cat_albums), "albums")
        rows += Row.Category(R.drawable.ic_artist4, getString(R.string.cat_artists), "artists")
        rows += Row.Category(R.drawable.ic_music_book2, getString(R.string.cat_genres), "genres")
        rows += Row.Category(R.drawable.ic_playlist4, getString(R.string.cat_playlists), "playlists")
        rows += Row.Category(R.drawable.ic_folder4, getString(R.string.cat_folders), "folders")
        rows += Row.Category(R.drawable.ic_expand2, getString(R.string.cat_more), "more")
        rows += Row.Footer(getString(R.string.items_count, 8))
        libraryStack.clear()
        libraryStack.addLast(Screen(getString(R.string.tab_library), rows))
    }

    private fun pushLibrary(title: String, rows: List<Row>) {
        libraryStack.lastOrNull()?.scrollState = layoutManager.onSaveInstanceState()
        libraryStack.addLast(Screen(title, rows))
        showLibraryTop()
        b.list.scrollToPosition(0)
    }

    private fun showLibraryTop() {
        val screen = libraryStack.last()
        b.tabTitle.text = screen.title
        adapter.rows = screen.rows
        screen.scrollState?.let { layoutManager.onRestoreInstanceState(it) }
    }

    private fun songRows(songs: List<Song>): List<Row> =
        songs.mapIndexed { i, s -> Row.SongItem(s, i, songs) } +
            Row.Footer(getString(R.string.items_count, songs.size))

    private fun groupRows(groups: Map<String, List<Song>>, blankLabel: String = "?"): List<Row> =
        groups.entries
            .sortedBy { it.key.lowercase() }
            .map { Row.Group(it.key.ifBlank { blankLabel }, it.value) } +
            Row.Footer(getString(R.string.items_count, groups.size))

    // ---------------- queue ----------------

    private fun buildToolRow() {
        val box = b.toolButtons
        box.removeAllViews()
        fun tool(icon: Int, label: Int, action: () -> Unit) {
            val t = ItemToolBinding.inflate(layoutInflater, box, false)
            t.toolIcon.setImageResource(icon)
            t.toolIcon.imageTintList = ColorStateList.valueOf(aveeTheme.text)
            t.toolLabel.setText(label)
            t.toolLabel.setTextColor(aveeTheme.text)
            t.root.setOnClickListener { action() }
            box.addView(t.root)
        }
        tool(R.drawable.ic_ctrl_shuffle, R.string.tool_shuffle) {
            val c = controller ?: return@tool
            c.shuffleModeEnabled = !c.shuffleModeEnabled
            Toast.makeText(this, if (c.shuffleModeEnabled) R.string.shuffle_on else R.string.shuffle_off, Toast.LENGTH_SHORT).show()
        }
        tool(R.drawable.ic_list4, R.string.tool_follow) {
            controller?.let { b.list.scrollToPosition(it.currentMediaItemIndex) }
        }
        tool(R.drawable.ic_playlist4, R.string.tool_clear) { controller?.clearMediaItems() }
    }

    private fun showQueue(keepScroll: Boolean) {
        b.tabTitle.setText(R.string.menu_queue)
        val c = controller
        val state = if (keepScroll) layoutManager.onSaveInstanceState() else null
        if (c == null || c.mediaItemCount == 0) {
            adapter.rows = listOf(Row.Message(getString(R.string.queue_empty)))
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
        adapter.rows = songs.mapIndexed { i, s -> Row.SongItem(s, i, songs, queueIndex = i) } +
            Row.Footer(getString(R.string.items_count, songs.size))
        if (state != null) layoutManager.onRestoreInstanceState(state)
        else b.list.scrollToPosition(c.currentMediaItemIndex.coerceAtLeast(0))
    }

    // ---------------- settings ----------------

    private fun showSettings() {
        b.tabTitle.setText(R.string.menu_settings)
        adapter.rows = listOf(
            Row.Section(getString(R.string.section_interface)),
            Row.Setting("theme", getString(R.string.pref_appTheme), aveeTheme.name),
        )
    }

    private fun pickTheme() {
        val themes = AveeTheme.ALL
        val names = themes.map { it.name }.toTypedArray()
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.pref_appTheme)
            .setSingleChoiceItems(names, themes.indexOf(aveeTheme)) { dialog, which ->
                AveeTheme.save(this, themes[which])
                applyTheme(themes[which])
                showSettings()
                dialog.dismiss()
            }
            .show()
    }

    // ---------------- clicks ----------------

    private fun onRowClick(row: Row) {
        val songs = MusicLibrary.songs
        when (row) {
            is Row.Message -> if (section == Section.LIBRARY) requestPermissions()
            is Row.Category -> when (row.key) {
                "everything" -> pushLibrary(row.label, songRows(songs))
                "recent" -> pushLibrary(row.label, songRows(songs.sortedByDescending { it.dateAdded }.take(200)))
                "albums" -> pushLibrary(row.label, groupRows(songs.groupBy { it.album }))
                "artists" -> pushLibrary(row.label, groupRows(songs.groupBy { it.artist }, getString(R.string.unknown_artist)))
                "folders" -> pushLibrary(row.label, groupRows(songs.groupBy { it.folder.substringAfterLast('/') }))
                "genres" -> if (Build.VERSION.SDK_INT < 30) {
                    Toast.makeText(this, R.string.genres_need_android11, Toast.LENGTH_SHORT).show()
                } else {
                    pushLibrary(row.label, groupRows(songs.filter { it.genre.isNotBlank() }.groupBy { it.genre }))
                }
                else -> comingSoon()
            }
            is Row.Group -> pushLibrary(row.label, songRows(row.songs))
            is Row.SongItem -> if (row.queueIndex >= 0) {
                controller?.run { seekTo(row.queueIndex, 0L); play() }
            } else {
                play(row.queue, row.index)
            }
            is Row.Setting -> if (row.key == "theme") pickTheme()
            is Row.Section, is Row.Footer -> Unit
        }
    }

    // ---------------- playback ----------------

    private fun play(queue: List<Song>, index: Int) {
        val c = controller ?: return
        val items = queue.map { s ->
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
        }
        c.setMediaItems(items, index, 0L)
        c.prepare()
        c.play()
    }

    private fun updateNowPlaying() {
        val c = controller ?: return
        val title = c.mediaMetadata.title?.toString()
        b.nowTitle.text = title ?: getString(R.string.nothing_playing)
        b.toolbarTitle.text = title ?: getString(R.string.app_name)
        b.btnPlay.setImageResource(if (c.isPlaying) R.drawable.ic_ctrl_pause_s else R.drawable.ic_ctrl_play_s)
        adapter.currentSongId = c.currentMediaItem?.mediaId?.toLongOrNull() ?: -1L
        updateProgress()
    }

    private fun updateProgress() {
        val c = controller ?: return
        val duration = c.duration
        b.progress.progress = if (duration > 0) ((c.currentPosition * 1000) / duration).toInt() else 0
    }

    private fun showPlayerMenu() {
        val c = controller ?: return
        PopupMenu(this, b.btnMore).apply {
            menu.add(0, 1, 0, R.string.previous)
            menu.add(0, 2, 1, R.string.next)
            menu.add(0, 4, 2, R.string.menu_queue)
            menu.add(0, 3, 3, R.string.stop)
            setOnMenuItemClickListener {
                when (it.itemId) {
                    1 -> c.seekToPrevious()
                    2 -> c.seekToNext()
                    3 -> c.stop()
                    4 -> showSection(Section.QUEUE)
                }
                true
            }
        }.show()
    }

    // ---------------- helpers ----------------

    private fun versionName(): String = try {
        packageManager.getPackageInfo(packageName, 0).versionName ?: ""
    } catch (e: Exception) {
        ""
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun comingSoon() = Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
}
