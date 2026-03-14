plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinAndroid)
}

android {
    namespace = "com.lapka.core"
    compileSdk = 34
}

dependencies {
    implementation(project(":base"))
}