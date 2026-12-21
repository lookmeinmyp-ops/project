package com.pulse.game.engine

import android.content.Context
import android.opengl.GLSurfaceView
import android.util.AttributeSet

class PulseGLSurfaceView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : GLSurfaceView(context, attrs) {

    val renderer: PulseRenderer

    init {
        // Устанавливаем OpenGL ES 3.0 контекст
        setEGLContextClientVersion(3)
        
        // Конфигурация буфера: RGBA8888, 24-bit Depth, 8-bit Stencil
        setEGLConfigChooser(8, 8, 8, 8, 24, 8)

        renderer = PulseRenderer(context)
        setRenderer(renderer)

        // Постоянный рендеринг для максимального FPS
        renderMode = RENDERMODE_CONTINUOUSLY
    }
}