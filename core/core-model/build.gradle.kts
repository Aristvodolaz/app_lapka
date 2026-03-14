plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinAndroid)
}

android {
    namespace = "com.lapka.core.model"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
    }
}
