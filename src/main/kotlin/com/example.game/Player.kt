package com.example.game

import com.soywiz.klock.TimeSpan
import com.soywiz.korge.input.keys
import com.soywiz.korge.view.*
import com.soywiz.korim.color.Colors
import com.soywiz.korev.Key

class Player(private val scene: Container) : Container() {
    private val speed = 5.0
    private val ship: SolidRect

    init {
        ship = solidRect(32, 32, Colors.WHITE) {
            centerOn(this@Player)
        }

        keys {
            addUpdater { dt ->
                update(dt)
            }
            down(Key.SPACE) {
                shoot()
            }
        }
    }

    private fun update(dt: TimeSpan) {
        val scale = dt.seconds
        if (views.input.keys[Key.LEFT]) {
            x -= speed * scale
        }
        if (views.input.keys[Key.RIGHT]) {
            x += speed * scale
        }
    }

    private fun shoot() {
        val bullet = Bullet(scene).xy(x, y - 16)
        scene.addChild(bullet)
    }
}
