plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.mypinpoin"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.mypinpoin"
        minSdk = 30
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

    buildFeatures {

        viewBinding = true
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation("io.getstream:avatarview-coil:1.0.4")
    implementation("com.github.dhaval2404:imagepicker:2.1")
    implementation ("androidx.activity:activity:1.10.1")
    implementation("com.github.mancj:MaterialSearchBar:0.8.5")
    implementation("com.google.android.gms:play-services-maps:19.2.0")
    implementation("com.mapbox.maps:android:11.14.0")
    implementation("com.mapbox.extension:maps-compose:11.14.0")
}