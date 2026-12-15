package com.southbound.aveecooler

import android.content.Context
import android.graphics.Color

/**
 * Avee Player 1.2's ten colour themes, with the exact colours from its resources.
 * `id` matches Avee's own "pref_appTheme" values (0 = Blue-White, the default).
 */
data class AveeTheme(
    val id: Int,
    val name: String,
    val dark: Boolean,
    val primary: Int,           // toolbar + tab strip
    val primaryDark: Int,       // status bar
    val background: Int,        // list background
    val divider: Int,           // list dividers
    val text: Int,              // list text + icons
    val textSecondary: Int,     // secondary text
    val highlight: Int,         // current song row
    val controlsBackground: Int,// now-playing bar
    val controlsText: Int,
    val controlsTextSecondary: Int,
    val controlsHighlight: Int, // progress line
    val onPrimary: Int = Color.WHITE,
) {
    companion object {
        private fun c(hex: String) = Color.parseColor(hex)

        /** In the same order Avee lists them in Settings → Color Theme. */
        val ALL: List<AveeTheme> = listOf(
            AveeTheme(8, "Monochrome", true, c("#ff212121"), c("#ff212121"), c("#ff000000"), c("#ff212121"),
                c("#ffffffff"), c("#ffffffff"), c("#ff757575"), c("#ff212121"), c("#ffffffff"), c("#ffffffff"), c("#ffffffff")),
            AveeTheme(9, "Void", true, c("#ff000000"), c("#ff424242"), c("#ff000000"), c("#ff1a1a1a"),
                c("#ffdedede"), c("#ffdedede"), c("#ff757575"), c("#ff000000"), c("#ffdedede"), c("#ffdedede"), c("#ffffffff")),
            AveeTheme(0, "Blue-White", false, c("#00acec"), c("#0096cd"), c("#ffffffff"), c("#fff2f2f2"),
                c("#de000000"), c("#55000000"), c("#00acec"), c("#de000000"), c("#deffffff"), c("#8affffff"), c("#00acec")),
            AveeTheme(1, "Purple-Pink", false, c("#ec00ac"), c("#cd0096"), c("#ffffffff"), c("#fff2f2f2"),
                c("#de000000"), c("#55000000"), c("#ec00ac"), c("#de000000"), c("#deffffff"), c("#8affffff"), c("#ec00ac")),
            AveeTheme(2, "Nightly", false, c("#224477"), c("#223355"), c("#ffffffff"), c("#21000000"),
                c("#223355"), c("#224477"), c("#8899bb"), c("#224477"), c("#deffffff"), c("#8899bb"), c("#8899bb")),
            AveeTheme(3, "Street", false, c("#c721ba"), c("#6d3ea3"), c("#93ea1c"), c("#21000000"),
                c("#de21172b"), c("#de21172b"), c("#9df3f4"), c("#c721ba"), c("#93ea1c"), c("#21172b"), c("#6d3ea3")),
            AveeTheme(4, "Libra", true, c("#2c273a"), c("#0a0605"), c("#fff2f2f2"), c("#55000000"),
                c("#542b28"), c("#894622"), c("#f9bb35"), c("#2c273a"), c("#c77d26"), c("#894622"), c("#f9bb35")),
            AveeTheme(5, "Angst", true, c("#786f68"), c("#49403e"), c("#a7a39f"), c("#21000000"),
                c("#49403e"), c("#786f68"), c("#a7a39f"), c("#786f68"), c("#382f2e"), c("#49403e"), c("#a7a39f")),
            AveeTheme(6, "Wilted", false, c("#313d45"), c("#181c24"), c("#a8bf99"), c("#7c927c"),
                c("#de000000"), c("#55000000"), c("#ffbee5de"), c("#f2313d45"), c("#a8bf99"), c("#8aa8bf99"), c("#ffbee5de")),
            AveeTheme(7, "Deception", true, c("#fe7801"), c("#fd5b03"), c("#1a0008"), c("#330110"),
                c("#f2fd5b03"), c("#8afd5b03"), c("#b70b01"), c("#330110"), c("#f2fd5b03"), c("#8ab70b01"), c("#b70b01")),
        )

        private const val PREFS = "settings"
        private const val KEY = "pref_appTheme"

        /** 1.2's AppThemeManager.a(): the theme style for the chosen colour theme. */
        fun styleRes(context: Context): Int = when (current(context).id) {
            1 -> R.style.AppTheme1
            2 -> R.style.AppTheme2
            3 -> R.style.AppTheme3
            4 -> R.style.AppTheme4
            5 -> R.style.AppTheme5
            6 -> R.style.AppTheme6
            7 -> R.style.AppTheme7
            8 -> R.style.AppTheme8Monochrome
            9 -> R.style.AppTheme9
            else -> R.style.AppTheme
        }

        fun current(context: Context): AveeTheme {
            val id = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY, 0)
            return ALL.firstOrNull { it.id == id } ?: ALL.first { it.id == 0 }
        }

        fun save(context: Context, theme: AveeTheme) {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(KEY, theme.id).apply()
        }
    }
}
