plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt")
    id("kotlin-parcelize")
    alias(libs.plugins.google.services)
    alias(libs.plugins.firebase.crashlytics)
    id("com.google.dagger.hilt.android")
}


android {
    namespace = "com.app.base"
    compileSdk = 35

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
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
    }
}

dependencies {


    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    api(libs.androidx.swiperefreshlayout.v120alpha01)
    api(libs.shimmer)
    api(libs.google.play.services.location)
    api(libs.kotlinx.coroutines.play.services)
    api(libs.fragment.ktx)
    api(libs.androidx.navigation.fragment.ktx)
    api(libs.androidx.navigation.ui.ktx)
    api(libs.retrofit)
    api(libs.hilt.android)
    api(libs.jexcelapi.jxl)
    api(libs.okhttp3.integration)
    api(libs.gson)
    api(libs.calendarview)
    api(libs.timber)
    coreLibraryDesugaring(libs.desugar.jdk.libs)
    api(libs.androidx.room.runtime)
    kapt(libs.androidx.room.compiler)
    api(libs.dev.viewpump)
    api(libs.room.ktx)
    api(libs.androidx.datastore.preferences)
    api(libs.androidx.security.crypto)
    api(libs.androidx.datastore.preferences.core.jvm)
    api(libs.converter.gson)
    api(libs.firebase.crashlytics.buildtools)
    api(libs.play.services.ads.identifier)
    api(libs.moshi)
    api(libs.moshi.kotlin)
    api(libs.firebase.performance)
    api(libs.firebase.performance.ktx)
    api(libs.lottie)

    kapt("com.squareup.moshi:moshi-kotlin-codegen:1.14.0")
    api(libs.logging.interceptor)
    api(libs.firebase.messaging)
    kapt(libs.hilt.android.compiler)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.analytics)

    testImplementation(kotlin("test"))
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.mockk.agent)
    testImplementation(libs.test.coroutines)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
