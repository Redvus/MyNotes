// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    // Стабильный плагин сборки Android
//    id("com.android.application") version "8.4.2" apply false
    // Стабильная версия Kotlin (идеально для AGP 8.4)
//    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
}