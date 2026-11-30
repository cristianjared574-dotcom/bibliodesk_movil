import com.google.firebase.appdistribution.gradle.firebaseAppDistribution
plugins {
    id("com.google.gms.google-services")
    id("com.google.firebase.appdistribution")
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    //plugin de kotlin serialization
    kotlin("plugin.serialization") version "2.0.21"
}

android {
    namespace = "com.example.bibliodesk_movil"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.bibliodesk_movil"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            //se pasa a true lo que activa ofuscamiento y optamiza con R8
            isMinifyEnabled = true
            /*Elimina recursos que no se utilizan ejemplo si una imagen no se utiliza, se elimina
            del apk para reducir su tamaño*/
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            firebaseAppDistribution {
                artifactType = "APK"
                artifactPath = project.file("release/app-release.apk").absolutePath
                releaseNotes = "Versión de prueba de BiblioDesk"
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation(platform("com.google.firebase:firebase-bom:35.2.0"))

    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //Dependencias
    //libreria principal de  kotlinx serialization
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")
    //convertidor oficial de retrofit para kotlinx serialization
    implementation("com.squareup.retrofit2:converter-kotlinx-serialization:2.11.0")
    //retrofit & OkHttp
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    //para imagenes
    implementation("com.github.bumptech.glide:glide:4.16.0")
}