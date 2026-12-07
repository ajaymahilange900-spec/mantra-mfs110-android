plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "in.example.mantramfs110manager"
    compileSdk = 35
    defaultConfig {
        applicationId = "in.example.mantramfs110manager"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
