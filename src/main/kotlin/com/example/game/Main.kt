package com.example.game

import com.soywiz.korge.Korge
import com.soywiz.korge.scene.Module
import com.soywiz.korge.scene.Scene
import com.soywiz.korim.color.Colors
import com.soywiz.korge.view.solidRect
import com.soywiz.korinject.AsyncInjector
import com.soywiz.korma.geom.SizeInt

suspend fun main() = Korge(Korge.Config(module = MainModule))

object MainModule : Module() {
    override val mainScene = MainScene::class
    override val title: String = "Pixelated Spaceship"
    override val size = SizeInt(640, 480)
    override val windowSize = SizeInt(1280, 960)

    override suspend fun AsyncInjector.configure() {
        mapPrototype { MainScene() }
    }
}

import com.soywiz.klock.seconds
import com.soywiz.korge.time.delay
import com.soywiz.korge.view.xy
import kotlin.random.Random
import com.soywiz.korge.view.collidesWith
import com.soywiz.korge.view.addUpdater
import com.soywiz.korge.view.text
import com.soywiz.korim.color.Colors
import com.soywiz.korge.view.centerOn

class MainScene : Scene() {
    override suspend fun SContainer.sceneMain() {
        var score = 0
        var gameOver = false
        solidRect(width, height, Colors.BLACK)
        val scoreText = text("Score: $score", 32.0).xy(16, 16)
        val player = Player(this).xy(width / 2, height - 64)
        addChild(player)

        val gameOverText = text("Game Over", 64.0) {
            centerOn(this@sceneMain)
            visible = false
        }

        addUpdater {
            if (!gameOver) {
                val bullets = children.filterIsInstance<Bullet>()
                val enemies = children.filterIsInstance<Enemy>()

                for (bullet in bullets) {
                    for (enemy in enemies) {
                        if (bullet.collidesWith(enemy)) {
                            bullet.removeFromParent()
                            enemy.removeFromParent()
                            score += 10
                            scoreText.text = "Score: $score"
                        }
                    }
                }

                for (enemy in enemies) {
                    if (player.collidesWith(enemy)) {
                        player.removeFromParent()
                        enemy.removeFromParent()
                        gameOver = true
                        gameOverText.visible = true
                    }
                }
            }
        }

        while (!gameOver) {
            delay((Random.nextDouble(0.5, 2.0)).seconds)
            if (!gameOver) {
                val enemy = Enemy(this).xy(Random.nextDouble(32.0, width - 32.0), -32.0)
                addChild(enemy)
            }
        }
    }
}
