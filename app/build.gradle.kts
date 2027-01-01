plugins { id("com.android.application") }

android {
    namespace = "app.stayawaketile"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig {
        applicationId = "app.stayawaketile"
        minSdk = 34
        targetSdk = 36
        versionCode = 2
        versionName = "0.1.1"
    }
    // Sideloaded only, so the building PC's debug key is enough.
    buildTypes { release { signingConfig = signingConfigs.getByName("debug") } }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies { testImplementation("junit:junit:4.13.2") }
