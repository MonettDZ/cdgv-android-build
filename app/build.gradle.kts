plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.splendidlife"
    // Android 17 = API 37. Install "Android 17 (API 37)" in SDK Manager, or lower this to the newest installed API.
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.splendidlife"
        minSdk = 29          // Android 10
        targetSdk = 37       // Android 17
        versionCode = 1
        versionName = "27.0-23"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Sideload-only signing. For Play Store, create a real release keystore.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.activity:activity-ktx:1.10.1")
    implementation("androidx.webkit:webkit:1.14.0")
}
