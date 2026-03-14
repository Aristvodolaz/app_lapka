plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.hilt)
    id("kotlin-kapt")
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.lapka.feature.login"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
    }
    
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":base"))
    implementation(project(":core:core-network"))
    implementation(project(":core:core-ui"))
    implementation(project(":core:core-navigation"))

    implementation(libs.androidx.core.ktx)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.material3)
    implementation("androidx.compose.animation:animation")
    implementation(libs.androidx.hilt.navigation.compose)
    debugImplementation(platform(libs.androidx.compose.bom))
    debugImplementation("androidx.compose.ui:ui-tooling-preview")
    
    implementation("com.google.dagger:hilt-android:${libs.versions.hilt.get()}")
    kapt(libs.hilt.compiler)
}
