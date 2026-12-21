package com.pulse.game.engine

import android.content.Context
import android.opengl.GLES30
import android.opengl.GLSurfaceView
import android.os.SystemClock
import android.util.Log
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.sin

class PulseRenderer(private val context: Context) : GLSurfaceView.Renderer {

    private var startTime = SystemClock.uptimeMillis()
    private var isInitialized = false

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        val version = GLES30.glGetString(GLES30.GL_VERSION)
        val renderer = GLES30.glGetString(GLES30.GL_RENDERER)
        Log.i("PULSE_RENDERER", "GPU: $renderer | GL Version: $version")

        GLES30.glClearColor(0.05f, 0.05f, 0.08f, 1.0f)
        GLES30.glEnable(GLES30.GL_DEPTH_TEST)
        GLES30.glDepthFunc(GLES30.GL_LEQUAL)

        isInitialized = true
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        if (!isInitialized) return

        val elapsed = (SystemClock.uptimeMillis() - startTime) / 1000.0f
        val pulse = (sin(elapsed * 2.5f) * 0.5f + 0.5f) * 0.25f

        // Анимированный неоново-киберпанк фон
        GLES30.glClearColor(0.04f + pulse * 0.3f, 0.02f, 0.10f + pulse * 0.7f, 1.0f)
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT or GLES30.GL_DEPTH_BUFFER_BIT)
    }
}