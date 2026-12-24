package com.southbound.aveecooler

import android.app.Activity
import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.os.Bundle
import android.os.Process
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import kotlin.system.exitProcess

/**
 * Test-build helper: when the app crashes, show the error on screen with a Copy button
 * instead of Android's "keeps stopping" dialog.
 */
class CrashReporter : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base) // runs before anything else in the app
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                val report = buildString {
                    append("Vizee Player crashed\n")
                    append("Android ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT}), ")
                    append("${Build.MANUFACTURER} ${Build.MODEL}\n")
                    append("Thread: ${thread.name}\n\n")
                    append(error.stackTraceToString())
                }
                android.util.Log.e("VizeeCrash", report)
                startActivity(
                    Intent(this, CrashActivity::class.java)
                        .putExtra("report", report)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                )
                Process.killProcess(Process.myPid())
                exitProcess(10)
            } catch (t: Throwable) {
                previous?.uncaughtException(thread, error)
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        // test builds: if the main thread stops answering, log where it and the GL threads are
        if ((applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0) startHangWatch()
        LagWatch.start() // in the fast build too, until the lag is sorted out
    }

    private fun startHangWatch() {
        val main = android.os.Handler(android.os.Looper.getMainLooper())
        Thread({
            var reported = false
            while (true) {
                val answered = java.util.concurrent.atomic.AtomicBoolean(false)
                main.post { answered.set(true) }
                Thread.sleep(5000)
                if (!answered.get() && !reported) {
                    reported = true
                    for ((t, st) in Thread.getAllStackTraces()) {
                        if (t.name == "main" || t.name.startsWith("GLThread") || t.name.contains("Default")) {
                            android.util.Log.e("VizeeHang", "thread ${t.name} (${t.state}):\n" + st.take(30).joinToString("\n") { "    at $it" })
                        }
                    }
                } else if (answered.get()) reported = false
            }
        }, "hang-watch").apply { isDaemon = true }.start()
    }

    /** Runs in its own process (see manifest) so it survives the crash. */
    class CrashActivity : Activity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            val report = intent.getStringExtra("report") ?: "No crash report."
            val pad = (16 * resources.displayMetrics.density).toInt()
            val root = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(Color.rgb(20, 10, 12))
                setPadding(pad, pad * 3, pad, pad * 2)
            }
            root.addView(Button(this).apply {
                text = "Copy error"
                setOnClickListener {
                    val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("crash", report))
                    Toast.makeText(this@CrashActivity, "Copied - paste it to Claude", Toast.LENGTH_SHORT).show()
                }
            })
            root.addView(ScrollView(this).apply {
                addView(TextView(this@CrashActivity).apply {
                    text = report
                    setTextColor(Color.rgb(255, 170, 120))
                    typeface = Typeface.MONOSPACE
                    textSize = 11f
                    setTextIsSelectable(true)
                })
            }, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
            setContentView(root)
        }
    }
}
