plugins {
    id("com.android.application")
}

android {
    namespace = "com.revara.app"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.revara.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 27
        versionName = "2.3.0"
    }
    signingConfigs {
        // Fixed key kept in the repo so every GitHub build can update the previous one.
        getByName("debug") {
            storeFile = file("debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.19.1")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.webkit:webkit:1.18.0")
}
