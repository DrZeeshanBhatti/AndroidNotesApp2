plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.drzeeshan.androidnotesapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.drzeeshan.androidnotesapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 4
        versionName = "1.4"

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

    packaging {
        jniLibs {
            useLegacyPackaging = false
        }
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.cardview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("com.google.android.material:material:1.11.0")

    // PDF Viewer with 16 KB page-size support (Drop-in replacement for barteksc / mhiew)
    implementation("io.github.oothp:android-pdf-viewer:3.2.0-beta06")
    implementation("com.google.android.gms:play-services-ads:25.2.0")

}