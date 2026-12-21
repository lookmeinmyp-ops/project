package com.pulse.game.engine

import android.content.Context
import android.opengl.GLES30
import android.opengl.GLSurfaceView
import android.os.SystemClock
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.sin

class PulseRenderer(private val context: Context) : GLSurfaceView.Renderer {

    private var startTime = SystemClock.uptimeMillis()

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        // Тест окружения OpenGL 3.0
        GLES30.glClearColor(0.05f, 0.05f, 0.08f, 1.0f)
        GLES30.glEnable(GLES30.GL_DEPTH_TEST)
        GLES30.glDepthFunc(GLES30.GL_LEQUAL)
        GLES30.glEnable(GLES30.GL_CULL_FACE)
        GLES30.glCullFace(GLES30.GL_BACK)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        val elapsed = (SystemClock.uptimeMillis() - startTime) / 1000.0f
        
        // Плавная неоновая пульсация тёмного фона
        val pulse = (sin(elapsed * 2.0f) * 0.5f + 0.5f) * 0.15f
        
        GLES30.glClearColor(0.04f + pulse * 0.2f, 0.04f, 0.08f + pulse * 0.6f, 1.0f)
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT or GLES30.GL_DEPTH_BUFFER_BIT)
    }
}