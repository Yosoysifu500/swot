package com.example.game

import com.soywiz.klock.TimeSpan
import com.soywiz.korge.view.Container
import com.soywiz.korge.view.solidRect
import com.soywiz.korim.color.Colors

class Bullet(scene: Container) : Container() {
    private val speed = 10.0
    private val bullet: SolidRect

    init {
        bullet = solidRect(8, 8, Colors.BLUE) {
            centerOn(this@Bullet)
        }

        addUpdater { dt ->
            update(dt)
        }
    }

    private fun update(dt: TimeSpan) {
        val scale = dt.seconds
        y -= speed * scale
    }
}
