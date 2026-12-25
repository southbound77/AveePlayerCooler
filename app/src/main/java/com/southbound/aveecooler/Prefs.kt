package com.southbound.aveecooler

import android.content.Context
import android.content.SharedPreferences

/** Settings, using the same keys and defaults as Avee Player 1.2. */
object Prefs {
    const val FILE = "settings"

    const val TOOL_BUTTON_TEXTS = "pref_toolButtonsShowTexts"
    const val HEADSET_RESUME = "pref_resumeWhenHeadsetPluggedIn"
    const val VIS_AUTO_MAXIMIZE = "pref_visControlsTimeout"
    const val FADE_AUDIO = "pref_fadePlayPause"
    const val BACK_CLOSES_APP = "pref_hold_exit"
    const val RESUME_AFTER_CALL = "pref_resumePlayingAfterAudioFocusGained"
    const val HIDE_APP_LOGO = "pref_alwaysHideAppLogo"
    const val HQ_BLUR = "pref_highQualityBlur"
    const val QUALITY_EDGES = "pref_alwaysQualityEdges"
    const val VIS_AUDIO_OFFSET = "pref_audioVisOffset"
    const val NEWEST_FEATURES = "pref_enableNewestFeatures"
    const val APP_LANGUAGE = "pref_appLang"
    const val LOCK_ORIENTATION = "lockOrientation"
    const val SPLASH = "pref_showSplash"
    /** Vizee setting: 1.2's first-time tip bubbles, which it has no switch for */
    const val TIPS = "pref_showTips"
    const val KEEP_PLAYING_WHEN_CLOSED = "pref_keepPlayingWhenClosed"
    /** Visualizer template: -1 = Classic, 0..17 = built-in Avee templates, 100 = custom file. */
    const val VIS_TEMPLATE = "cooler_visTemplate"
    /** AppSettings.u0: your own visualizers, "18;19" */
    const val VIS_LIST = "cooler_visList"
    /** Queue toolbar "Show Art" (numbers otherwise) and "View" size: 0 small, 1 medium, 2 large. */
    const val QUEUE_SHOW_ART = "pref_queueShowArt"
    const val LIST_SIZE = "pref_listSize"
    // volume / overflow pop-ups (1.2's AppSettings O, P, z and video fit)
    const val BALANCE = "cooler_balancePercent"
    /** 1.2 AppSettings bool 4: the player's own mute (speaker button in the volume pop-up). */
    const val MUTED = "cooler_muted"
    /** Vizee setting: things that are not in Avee 1.2.252 (AveeCraft's extra visualizer parts). Off by default. */
    const val EXTRAS = "cooler_extraFeatures"
    /** playback engine: 1 = Exo, 0 = Native */
    const val ENGINE = "cooler_playbackEngine"
    const val CROSSFADE_MS = "cooler_crossfadeMs"
    const val VOL_EXPANDED = "cooler_volumeExpanded"
    /** "Sort": 1.2's AppSettings.M (8 = Default) and N (1 = Descending) */
    const val SORT_MODE = "pref_sortMode"
    const val SORT_FLAGS = "pref_sortFlags"
    /** the two parts of Playlists, open or folded (AppSettings.v, w) */
    const val PLAYLISTS_OPEN = "pref_playlistsOpen"
    const val PLAYLIST_FILES_OPEN = "pref_playlistFilesOpen"
    /** 1.2 stores both as "id:path;id:path" */
    const val LIB_FOLDERS = "libFolders"
    const val LIB_PLAYLIST_FILES = "libStandalonePlaylists"
    /** "How to Reorder?" in the queue menu, until its tip is hidden (AppSettings.t) */
    const val TIP_REORDER = "pref_tipReorder"
    /** "Follow Current" in the queue (AppSettings.q) */
    const val FOLLOW_CURRENT = "pref_followCurrent"
    const val VIDEO_FIT = "cooler_videoFit"

    val DEFAULTS: Map<String, Boolean> = mapOf(
        TOOL_BUTTON_TEXTS to true,
        QUEUE_SHOW_ART to true, // 1.2 shows pictures in lists by default
        HEADSET_RESUME to true,
        VIS_AUTO_MAXIMIZE to false,
        FADE_AUDIO to true,
        BACK_CLOSES_APP to true,
        RESUME_AFTER_CALL to true,
        HIDE_APP_LOGO to false,
        HQ_BLUR to false,
        QUALITY_EDGES to false,
        NEWEST_FEATURES to true,
        LOCK_ORIENTATION to false,
        SPLASH to true,
        TIPS to true,
        KEEP_PLAYING_WHEN_CLOSED to false,
        PLAYLISTS_OPEN to true,
        PLAYLIST_FILES_OPEN to true,
        TIP_REORDER to true,
        FOLLOW_CURRENT to true,
    )

    fun of(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun bool(context: Context, key: String): Boolean = of(context).getBoolean(key, DEFAULTS[key] ?: false)

    fun setBool(context: Context, key: String, value: Boolean) = of(context).edit().putBoolean(key, value).apply()

    @JvmName("number")
    fun int(context: Context, key: String, default: Int): Int = of(context).getInt(key, default)

    fun setInt(context: Context, key: String, value: Int) = of(context).edit().putInt(key, value).apply()
}
