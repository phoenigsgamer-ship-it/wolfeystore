
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.wolf.storystore"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.wolf.storystore"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1-test"
    }
}
