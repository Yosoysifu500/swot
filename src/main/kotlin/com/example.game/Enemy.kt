package com.example.game

import com.soywiz.klock.TimeSpan
import com.soywiz.korge.view.Container
import com.soywiz.korge.view.solidRect
import com.soywiz.korim.color.Colors

class Enemy(scene: Container) : Container() {
    private val speed = 2.0
    private val enemy: SolidRect

    init {
        enemy = solidRect(32, 32, Colors.RED) {
            centerOn(this@Enemy)
        }

        addUpdater { dt ->
            update(dt)
        }
    }

    private fun update(dt: TimeSpan) {
        val scale = dt.seconds
        y += speed * scale
    }
}
