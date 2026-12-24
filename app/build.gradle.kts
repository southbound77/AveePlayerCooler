plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.southbound.aveecooler"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.southbound.vizee"
        minSdk = 26
        targetSdk = 36 // as 1.2.252, so Android 15/16 lay both out the same way
        versionCode = 23
        versionName = "0.13.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Android only fully compiles apps that are not debuggable, so this is the one to use on a phone
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        viewBinding = true
    }
    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
}

dependencies {
    implementation(project(":vizengine"))
    implementation("com.github.QuadFlask:colorpicker:0.0.15")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    val media3 = "1.5.1"
    implementation("androidx.media3:media3-exoplayer:$media3")
    implementation("androidx.media3:media3-session:$media3")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("com.google.android.material:material:1.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
}

tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.addAll(listOf("-Xmaxerrs", "3000"))
}
