buildscript {
    dependencies {
        // The Kotlin support of the Android Gradle plugin uses this version of the compiler.
        classpath(libs.kotlin.gradle.plugin)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.google.services) apply false
}
