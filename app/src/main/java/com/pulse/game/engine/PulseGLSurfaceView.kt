package com.pulse.game.engine

import android.content.Context
import android.opengl.GLSurfaceView
import android.util.AttributeSet
import android.util.Log
import javax.microedition.khronos.egl.EGL10
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.egl.EGLDisplay

class PulseGLSurfaceView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : GLSurfaceView(context, attrs) {

    private val renderer: PulseRenderer

    init {
        // Устанавливаем OpenGL ES 3.0
        setEGLContextClientVersion(3)

        // Адаптивный выбор конфигурации: пробуем 24-bit Depth, если чип не тянет — мягко откатываемся на 16-bit
        setEGLConfigChooser(PulseConfigChooser())

        // Сохраняем EGL контекст при сворачивании игры
        preserveEGLContextOnPause = true

        renderer = PulseRenderer(context)
        setRenderer(renderer)

        renderMode = RENDERMODE_CONTINUOUSLY
    }

    /**
     * Отказоустойчивый конфигуратор EGL для любых GPU (Adreno, Mali, PowerVR)
     */
    private class PulseConfigChooser : EGLConfigChooser {
        override fun chooseConfig(egl: EGL10, display: EGLDisplay): EGLConfig {
            val attribList24 = intArrayOf(
                EGL10.EGL_RED_SIZE, 8,
                EGL10.EGL_GREEN_SIZE, 8,
                EGL10.EGL_BLUE_SIZE, 8,
                EGL10.EGL_ALPHA_SIZE, 8,
                EGL10.EGL_DEPTH_SIZE, 24,
                EGL10.EGL_NONE
            )

            val attribList16 = intArrayOf(
                EGL10.EGL_RED_SIZE, 8,
                EGL10.EGL_GREEN_SIZE, 8,
                EGL10.EGL_BLUE_SIZE, 8,
                EGL10.EGL_ALPHA_SIZE, 8,
                EGL10.EGL_DEPTH_SIZE, 16,
                EGL10.EGL_NONE
            )

            val configs = arrayOfNulls<EGLConfig>(1)
            val numConfig = IntArray(1)

            // Пробуем 24-bit Depth
            var success = egl.eglChooseConfig(display, attribList24, configs, 1, numConfig)
            if (success && numConfig[0] > 0 && configs[0] != null) {
                Log.i("PULSE_ENGINE", "EGL Config selected: 32-bit RGBA + 24-bit Depth")
                return configs[0]!!
            }

            // Fallback на 16-bit Depth
            success = egl.eglChooseConfig(display, attribList16, configs, 1, numConfig)
            if (success && numConfig[0] > 0 && configs[0] != null) {
                Log.i("PULSE_ENGINE", "EGL Fallback selected: 32-bit RGBA + 16-bit Depth")
                return configs[0]!!
            }

            throw IllegalStateException("GPU не поддерживает базовые режимы OpenGL ES")
        }
    }
}