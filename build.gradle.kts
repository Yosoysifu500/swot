import korlibs.korge.gradle.*

group = "swot"
version = "0.1"

plugins {
    alias(libs.plugins.korge)
}

korge {
    id = "com.example.game"
    targetJvm()
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    testImplementation("junit", "junit", "4.13.2")
    add("commonMainApi", "com.soywiz.korlibs.korge:korge:6.0.0-SNAPSHOT")
}

application {
    mainClass.set("com.example.game.MainKt")
}

tasks.withType<Test> {
    useJUnit()

    testLogging {
        events("passed", "skipped", "failed")
    }
}
