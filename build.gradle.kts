
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.kalvim ate.ai".replace(" ", "")
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kalvim ate.ai".replace(" ", "")
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
