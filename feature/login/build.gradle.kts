plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.jetbrainsKotlinAndroid)
    alias(libs.plugins.hiltAndroid)
    kotlin("kapt")
}

android {
    namespace = "com.example.feature.login"
    compileSdk = 34

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.8"
    }
}

dependencies {
    implementation(project(":core:network"))
    implementation(project(":core:ui"))
    
    implementation(libs.androidx.material3)
    implementation(libs.androidx.lifecycle.runtime.ktx) // Using runtime-ktx which includes viewmodel
    implementation(libs.google.hilt.navigation.compose)

    implementation(libs.google.hilt.android)
    kapt(libs.google.hilt.compiler)
}
