plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlin.serialization)
    kotlin("kapt")
}

android {
    namespace = "com.example.data"
    compileSdk = 36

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
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":domain"))

    implementation(kotlin("reflect"))

    implementation (libs.hilt.android)
    implementation(libs.firebase.firestore.ktx)

    // Для поддержки ViewModel с Hilt
    implementation (libs.hilt.navigation.compose)
    kapt (libs.hilt.compiler)

    implementation (libs.androidx.lifecycle.viewmodel.ktx)

    implementation(libs.core.ktx)
    implementation(libs.kotlinx.serialization.json)

    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)

    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)

    debugImplementation(libs.chucker)
    releaseImplementation(libs.chucker.noop)

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    implementation(libs.androidx.dataStore)
    kapt(libs.room.compiler)

    implementation(libs.androidx.credentials)
    implementation(libs.androidx.credentials.play.services.auth)

    implementation(libs.facebook.android.sdk)
    implementation(libs.google.firebase.auth.ktx)
//    implementation(libs.androidx.credentials.googleid)
    implementation(platform(libs.firebase.bom))
    implementation(libs.googleid)
}