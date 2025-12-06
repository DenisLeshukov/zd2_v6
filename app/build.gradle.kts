plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.zd2_v6"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.zd2_v6"
        minSdk = 28
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    configurations.all {
        resolutionStrategy {
            exclude(group = "com.google.guava", module = "listenablefuture")
            force("com.google.guava:guava:31.1-android")
        }
    }

    dependencies {
        implementation("androidx.concurrent:concurrent-futures:1.2.0")
        implementation("com.google.guava:guava:33.3.0-android")
        implementation("com.google.code.gson:gson:2.11.0")
        implementation("androidx.core:core-ktx:1.12.0")
        implementation("androidx.appcompat:appcompat:1.7.1")
        implementation("com.google.android.material:material:1.13.0")
        implementation("androidx.constraintlayout:constraintlayout:2.2.1")
        implementation("androidx.activity:activity-ktx:1.8.2")
        val room_version = "2.6.1"
        implementation("androidx.room:room-runtime:$room_version")
        implementation("androidx.room:room-ktx:$room_version")
        kapt("androidx.room:room-compiler:$room_version")
    }
}