plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    // ROOM
    id("kotlin-kapt") // Apply the kapt plugin

    ///// HILT /////
    alias(libs.plugins.hilt)
    kotlin("kapt") // Required for Hilt annotation processing
}

android {
    namespace = "com.example.jetpackcompose101roomdatabasemvvmcleanexample"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.jetpackcompose101roomdatabasemvvmcleanexample"
        minSdk = 31
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }

    ///// HILT /////
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/LICENSE.md"
            excludes += "META-INF/LICENSE-notice.md"
            excludes += "META-INF/gradle/incremental.annotation.processors"
        }
    }

}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Compose
    implementation(libs.ui)
    implementation(libs.material3)
    implementation(libs.ui.tooling.preview)
    debugImplementation(libs.ui.tooling)

    // Room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    //noinspection KaptUsageInsteadOfKsp
    kapt(libs.androidx.room.compiler)

    // ViewModel + Flow
    implementation(libs.androidx.lifecycle.viewmodel.compose)


    // retrofit
    implementation(libs.retrofit)

    // GSON
    implementation(libs.converter.gson)

    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.ui)
    implementation(libs.material3)
    implementation(libs.androidx.runtime.livedata)

    // JUnit
    testImplementation(libs.junit)
    // Mockito for mocking dependencies
    androidTestImplementation(libs.mockito.core)
    // Mockito for Kotlin support
    androidTestImplementation(libs.mockito.kotlin)
    // Coroutine test library
    androidTestImplementation(libs.kotlinx.coroutines.test)

    androidTestImplementation(libs.mockk)

    // For JVM unit tests
    testImplementation(libs.mockk)

    // For instrumented Android tests
    androidTestImplementation(libs.mockk.android)
    // For testing coroutines
    testImplementation(libs.kotlinx.coroutines.test)

    ////////////////////////////////////////////////////////////

    ///// HILT /////
    // 🟩 Hilt core
    implementation(libs.hilt.android)
    // implementation(libs.hilt.android.compiler)
    kapt(libs.hilt.android.compiler)

    // 🧩 Hilt Navigation for Compose (optional, if using Compose)
    implementation(libs.androidx.hilt.navigation.compose)

    implementation(libs.mediation.test.suite)

}