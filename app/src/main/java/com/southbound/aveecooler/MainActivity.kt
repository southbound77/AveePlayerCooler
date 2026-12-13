package com.southbound.aveecooler

import android.Manifest
import android.content.ComponentName
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Parcelable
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
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private class Screen(val title: String, val rows: List<Row>) {
        var scrollState: Parcelable? = null
    }

    private lateinit var b: ActivityMainBinding
    private lateinit var adapter: LibraryAdapter
    private lateinit var layoutManager: LinearLayoutManager
    private val stack = ArrayDeque<Screen>()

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
        override fun onEvents(player: Player, events: Player.Events) = updateNowPlaying()
    }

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
        ViewCompat.setOnApplyWindowInsetsListener(b.root) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            b.statusStrip.layoutParams = b.statusStrip.layoutParams.apply { height = bars.top }
            b.nowPlaying.updatePadding(bottom = bars.bottom)
            v.updatePadding(left = bars.left, right = bars.right)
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
        b.btnMenu.setOnClickListener { comingSoon() }
        b.btnSearch.setOnClickListener { comingSoon() }
        b.btnVolume.setOnClickListener { comingSoon() }
        b.nowTitle.isSelected = true // enables marquee scrolling

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (stack.size > 1) {
                    stack.removeAt(stack.lastIndex)
                    showTop()
                } else {
                    moveTaskToBack(true) // keep playing, like Avee
                }
            }
        })

        showRoot()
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

    // ---------------- permissions + library ----------------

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
            showRoot()
            return
        }
        lifecycleScope.launch {
            withContext(Dispatchers.IO) { MusicLibrary.load(this@MainActivity) }
            showRoot()
        }
    }

    // ---------------- screens ----------------

    private fun showRoot() {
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
        stack.clear()
        stack.addLast(Screen(getString(R.string.tab_library), rows))
        showTop()
    }

    private fun push(title: String, rows: List<Row>) {
        stack.lastOrNull()?.scrollState = layoutManager.onSaveInstanceState()
        stack.addLast(Screen(title, rows))
        showTop()
        b.list.scrollToPosition(0)
    }

    private fun showTop() {
        val screen = stack.last()
        b.tabTitle.text = screen.title
        adapter.rows = screen.rows
        screen.scrollState?.let { layoutManager.onRestoreInstanceState(it) }
    }

    private fun songRows(songs: List<Song>): List<Row> =
        songs.mapIndexed { i, s -> Row.SongItem(s, i, songs) } +
            Row.Footer(getString(R.string.items_count, songs.size))

    private fun groupRows(groups: Map<String, List<Song>>): List<Row> =
        groups.entries
            .sortedBy { it.key.lowercase() }
            .map { Row.Group(it.key.ifBlank { "?" }, it.value) } +
            Row.Footer(getString(R.string.items_count, groups.size))

    private fun onRowClick(row: Row) {
        val songs = MusicLibrary.songs
        when (row) {
            is Row.Message -> requestPermissions()
            is Row.Category -> when (row.key) {
                "everything" -> push(row.label, songRows(songs))
                "recent" -> push(row.label, songRows(songs.sortedByDescending { it.dateAdded }.take(200)))
                "albums" -> push(row.label, groupRows(songs.groupBy { it.album }))
                "artists" -> push(row.label, groupRows(songs.groupBy { it.artist }))
                "folders" -> push(row.label, groupRows(songs.groupBy { it.folder.substringAfterLast('/') }))
                "genres" -> if (Build.VERSION.SDK_INT < 30) {
                    Toast.makeText(this, R.string.genres_need_android11, Toast.LENGTH_SHORT).show()
                } else {
                    push(row.label, groupRows(songs.filter { it.genre.isNotBlank() }.groupBy { it.genre }))
                }
                else -> comingSoon()
            }
            is Row.Group -> push(row.label, songRows(row.songs))
            is Row.SongItem -> play(row.queue, row.index)
            is Row.Footer -> Unit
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
                        .setArtist(s.artist)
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
            menu.add(0, 3, 2, R.string.stop)
            setOnMenuItemClickListener {
                when (it.itemId) {
                    1 -> c.seekToPrevious()
                    2 -> c.seekToNext()
                    3 -> c.stop()
                }
                true
            }
        }.show()
    }

    private fun comingSoon() = Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
}
