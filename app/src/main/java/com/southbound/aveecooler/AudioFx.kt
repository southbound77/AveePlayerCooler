package com.southbound.aveecooler

import android.content.Context
import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.media.audiofx.Virtualizer
import android.os.Handler
import android.os.Looper
import androidx.media3.common.Player
import java.lang.ref.WeakReference

/**
 * Equalizer, bass boost and virtualizer attached to the player's audio session,
 * plus the sleep timer. Everything runs in the app process, so the UI talks to it directly.
 */
object AudioFx {
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private var virtualizer: Virtualizer? = null
    private var appContext: Context? = null

    val available get() = equalizer != null

    fun attach(context: Context, audioSessionId: Int) {
        release()
        appContext = context.applicationContext
        if (audioSessionId == 0) return
        try {
            equalizer = Equalizer(0, audioSessionId)
            bassBoost = try { BassBoost(0, audioSessionId) } catch (e: Exception) { null }
            virtualizer = try { Virtualizer(0, audioSessionId) } catch (e: Exception) { null }
            restore()
        } catch (e: Exception) {
            release()
        }
    }

    fun release() {
        listOfNotNull(equalizer, bassBoost, virtualizer).forEach { try { it.release() } catch (_: Exception) {} }
        equalizer = null; bassBoost = null; virtualizer = null
    }

    private fun prefs() = appContext?.let { Prefs.of(it) }

    private fun restore() {
        val p = prefs() ?: return
        val eq = equalizer ?: return
        for (band in 0 until eq.numberOfBands) {
            eq.setBandLevel(band.toShort(), p.getInt("eq_band_$band", 0).toShort())
        }
        bassBoost?.let { if (it.strengthSupported) it.setStrength(p.getInt("eq_bass", 0).toShort()) }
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
            bassBoost?.enabled = on
            virtualizer?.enabled = on
        } catch (_: Exception) {}
    }

    val bandCount: Int get() = equalizer?.numberOfBands?.toInt() ?: 0
    val levelRange: Pair<Int, Int>
        get() = equalizer?.bandLevelRange?.let { it[0].toInt() to it[1].toInt() } ?: (-1500 to 1500)

    fun bandLabel(band: Int): String {
        val hz = (equalizer?.getCenterFreq(band.toShort()) ?: 0) / 1000
        return if (hz >= 1000) "%.1f kHz".format(hz / 1000f) else "$hz Hz"
    }

    /** Band centre frequency in Hz. */
    fun bandCenterHz(band: Int): Float = (equalizer?.getCenterFreq(band.toShort()) ?: 1000_000) / 1000f

    fun bandLevel(band: Int): Int = equalizer?.getBandLevel(band.toShort())?.toInt() ?: 0

    fun setBandLevel(band: Int, level: Int) {
        try { equalizer?.setBandLevel(band.toShort(), level.toShort()) } catch (_: Exception) {}
        prefs()?.edit()?.putInt("eq_band_$band", level)?.apply()
    }

    val presetNames: List<String>
        get() = equalizer?.let { eq -> (0 until eq.numberOfPresets).map { eq.getPresetName(it.toShort()) } } ?: emptyList()

    fun usePreset(index: Int) {
        val eq = equalizer ?: return
        try { eq.usePreset(index.toShort()) } catch (_: Exception) { return }
        for (band in 0 until eq.numberOfBands) setBandLevel(band, eq.getBandLevel(band.toShort()).toInt())
    }

    var bassStrength: Int
        get() = prefs()?.getInt("eq_bass", 0) ?: 0
        set(v) {
            try { bassBoost?.setStrength(v.toShort()) } catch (_: Exception) {}
            prefs()?.edit()?.putInt("eq_bass", v)?.apply()
        }

    var virtualizerStrength: Int
        get() = prefs()?.getInt("eq_virt", 0) ?: 0
        set(v) {
            try { virtualizer?.setStrength(v.toShort()) } catch (_: Exception) {}
            prefs()?.edit()?.putInt("eq_virt", v)?.apply()
        }

    // ---------------- sleep timer ----------------

    private val handler = Handler(Looper.getMainLooper())
    private var player: WeakReference<Player>? = null
    var sleepAtMs: Long = 0L
        private set
    private val sleepRunnable = Runnable {
        sleepAtMs = 0L
        player?.get()?.pause()
    }

    fun bindPlayer(p: Player) {
        player = WeakReference(p)
    }

    val sleepTimerOn get() = sleepAtMs > System.currentTimeMillis()

    fun startSleepTimer(minutes: Int) {
        handler.removeCallbacks(sleepRunnable)
        sleepAtMs = System.currentTimeMillis() + minutes * 60_000L
        handler.postDelayed(sleepRunnable, minutes * 60_000L)
    }

    fun cancelSleepTimer() {
        handler.removeCallbacks(sleepRunnable)
        sleepAtMs = 0L
    }
}
