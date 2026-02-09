import com.android.build.gradle.AppExtension

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.firebase.performance) apply false
}

subprojects {
    afterEvaluate {
        if (project.hasProperty("android")) {
            (project.extensions.findByName("android") as? AppExtension)?.run {
                buildTypes {
                    getByName("release") {
                        isMinifyEnabled = true
                        isShrinkResources = true
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro",
                            file("obfuscation-rules.pro")
                        )
                    }
                }
            }
        }
    }
}