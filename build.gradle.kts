buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // AGP 9.x menyediakan Kotlin bawaan. Ini mem-pin Kotlin Gradle Plugin
        // ke versi stabil yang dipilih, tanpa menerapkan plugin kotlin-android.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")
    }
}

plugins {
    id("com.android.application") version "9.3.1" apply false
}
