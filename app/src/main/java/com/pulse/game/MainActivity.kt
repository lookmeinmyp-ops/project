package com.pulse.game

import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.pulse.game.engine.PulseGLSurfaceView

class MainActivity : AppCompatActivity() {

    private var glSurfaceView: PulseGLSurfaceView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Глобальный перехватчик ошибок для мгновенной диагностики
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            Log.e("PULSE_CRASH", "Фатальная ошибка в потоке ${thread.name}:", throwable)
            runOnUiThread {
                Toast.makeText(
                    applicationContext,
                    "Ошибка: ${throwable.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setupFullscreen()

        try {
            glSurfaceView = PulseGLSurfaceView(this)
            setContentView(glSurfaceView)
        } catch (e: Exception) {
            Log.e("PULSE_INIT", "Ошибка инициализации OpenGL Surface", e)
            Toast.makeText(this, "OpenGL Init Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onResume() {
        super.onResume()
        setupFullscreen()
        glSurfaceView?.onResume()
    }

    override fun onPause() {
        super.onPause()
        glSurfaceView?.onPause()
    }

    private fun setupFullscreen() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}