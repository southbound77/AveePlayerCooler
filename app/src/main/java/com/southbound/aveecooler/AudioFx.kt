package com.southbound.aveecooler

import android.content.Context
import android.media.audiofx.Equalizer
import android.media.audiofx.Virtualizer
import androidx.media3.common.Player
import java.lang.ref.WeakReference

/**
 * Equalizer and virtualizer attached to the player's audio session. Everything runs in the app process, so the UI talks to it directly.
 */
object AudioFx {
    private var equalizer: Equalizer? = null
    private var virtualizer: Virtualizer? = null
    private var appContext: Context? = null

    val available get() = equalizer != null

    fun attach(context: Context, audioSessionId: Int) {
        release()
        appContext = context.applicationContext
        if (audioSessionId == 0) return
        try {
            equalizer = Equalizer(0, audioSessionId)
            virtualizer = try { Virtualizer(0, audioSessionId) } catch (e: Exception) { null }
            restore()
        } catch (e: Exception) {
            release()
        }
    }

    fun release() {
        listOfNotNull(equalizer, virtualizer).forEach { try { it.release() } catch (_: Exception) {} }
        equalizer = null; virtualizer = null
    }

    private fun prefs() = appContext?.let { Prefs.of(it) }

    private fun restore() {
        val p = prefs() ?: return
        val eq = equalizer ?: return
        for (band in 0 until eq.numberOfBands) {
            eq.setBandLevel(band.toShort(), p.getInt("eq_band_$band", 0).toShort())
        }
        virtualizer?.let { if (it.strengthSupported) it.setStrength(p.getInt("eq_virt", 0).toShort()) }
        applyEnabled(p.getBoolean("eq_enabled", false))
    }

    var enabled: Boolean
        get() = prefs()?.getBoolean("eq_enabled", false) ?: false
        set(value) = applyEnabled(value)

    private fun applyEnabled(on: Boolean) {
        prefs()?.edit()?.putBoolean("eq_enabled", on)?.apply()
        try {
            equalizer?.enabled = on
            virtualizer?.enabled = on
        } catch (_: Exception) {}
    }

    val bandCount: Int get() = equalizer?.numberOfBands?.toInt() ?: 0
    val levelRange: Pair<Int, Int>
        get() = equalizer?.bandLevelRange?.let { it[0].toInt() to it[1].toInt() } ?: (-1500 to 1500)

    /** Band centre frequency in Hz. */
    fun bandCenterHz(band: Int): Float = (equalizer?.getCenterFreq(band.toShort()) ?: 1000_000) / 1000f

    fun bandLevel(band: Int): Int = equalizer?.getBandLevel(band.toShort())?.toInt() ?: 0

    fun setBandLevel(band: Int, level: Int) {
        try { equalizer?.setBandLevel(band.toShort(), level.toShort()) } catch (_: Exception) {}
        prefs()?.edit()?.putInt("eq_band_$band", level)?.apply()
    }

    var virtualizerStrength: Int
        get() = prefs()?.getInt("eq_virt", 0) ?: 0
        set(v) {
            try { virtualizer?.setStrength(v.toShort()) } catch (_: Exception) {}
            prefs()?.edit()?.putInt("eq_virt", v)?.apply()
        }

    // ---------------- the player, for the sleep timer ----------------

    private var player: WeakReference<Player>? = null

    fun bindPlayer(p: Player?) {
        player = p?.let { WeakReference(it) }
    }

    fun pausePlayer() {
        player?.get()?.pause()
    }
}
