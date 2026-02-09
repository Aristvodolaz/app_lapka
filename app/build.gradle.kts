plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.google.dagger.hilt.android")
    kotlin("kapt")
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.app.lapka"
    compileSdk = 35

    lint {
        abortOnError = false
        disable += "NullSafeMutableLiveData"
    }

    defaultConfig {
        applicationId = "com.app.lapka"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    applicationVariants.all {
        this.outputs
            .map { it as com.android.build.gradle.internal.api.ApkVariantOutputImpl }
            .forEach { output ->
                val apkName =
                    "${this.buildType.name}_${this.versionName}_${getGitBranchName()}.apk"
                output.outputFileName = apkName
            }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                file("obfuscation-rules.pro")
            )
        }
    }
    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
        compose = true
    }
}

fun getGitBranchName(): String {

    val result = try {
        val process = ProcessBuilder("git", "branch", "--show-current")
            .directory(project.rootDir)
            .start()

        val branchName = process.inputStream.bufferedReader().use { it.readLine() }.replace("/", "-")
        process.waitFor()

        if (process.exitValue() == 0) branchName else ""
    } catch (e: Exception) {
        ""
    }
    return result
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.junit.ktx)
    implementation(libs.core.ktx)
    testImplementation(libs.junit)
    androidTestImplementation (libs.androidx.runner)
    coreLibraryDesugaring(libs.desugar.jdk.libs)
    implementation(project(":base"))
    implementation(project(":core"))
    implementation (libs.hilt.android)
    kapt(libs.hilt.android.compiler)
    kapt(libs.androidx.room.compiler)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.analytics)
}