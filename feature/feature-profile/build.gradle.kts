plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.lapka.feature.profile"
    compileSdk = 34
    
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":base"))
    implementation(project(":core:core-ui"))
    implementation(project(":core:core-navigation"))
    implementation(libs.androidx.material3)
}
