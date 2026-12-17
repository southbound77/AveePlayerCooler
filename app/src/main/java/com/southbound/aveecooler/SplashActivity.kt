package com.southbound.aveecooler

import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import androidx.appcompat.app.AppCompatActivity

/** 1.2's SplashActivity, ported: black screen, splash_cat looping for 1.333 s, then the main screen. */
class SplashActivity : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!Prefs.bool(this, Prefs.SPLASH)) return open() // Vizee's "Launch animation" switch
        setContentView(R.layout.activity_splash)
        val surfaceView: SurfaceView = findViewById(R.id.surface_view)
        val mp = MediaPlayer()
        mediaPlayer = mp
        try {
            val holder = surfaceView.holder
            holder.setFormat(-3)
            holder.addCallback(object : SurfaceHolder.Callback {
                override fun surfaceChanged(h: SurfaceHolder, f: Int, w: Int, hh: Int) {}
                override fun surfaceCreated(h: SurfaceHolder) { mediaPlayer?.setDisplay(h) }
                override fun surfaceDestroyed(h: SurfaceHolder) {}
            })
            mp.setDataSource(this, Uri.Builder().scheme("android.resource").authority(packageName)
                .appendPath(R.raw.splash_cat.toString()).build())
            mp.isLooping = true
            mp.prepare()
            mp.start()
        } catch (e: Exception) {
            surfaceView.visibility = View.GONE
            findViewById<View>(R.id.image_view).visibility = View.VISIBLE
        }
        handler.postDelayed(::open, 1333L)
    }

    private fun open() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        mediaPlayer?.run { try { stop() } catch (e: IllegalStateException) {}; release() }
        mediaPlayer = null
    }
}
