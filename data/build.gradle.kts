plugins {
    kotlin("android")
    kotlin("kapt")
    id("com.android.library")
    id("dagger.hilt.android.plugin")
}

android {
    defaultConfig {
        compileSdk = AppConfig.compileSdkVersion
        minSdk = AppConfig.minSdkVersion
    }
    buildTypes {
        debug {

        }
        release {
            consumerProguardFiles("proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(project(":domain"))
    implementation("org.jetbrains.kotlin:kotlin-stdlib:${Versions.kotlinVersion}")
    testImplementation("junit:junit:4.13.2")
    //coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:${Versions.coroutinesVersion}")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:${Versions.coroutinesVersion}")
    //retrofit
    api("com.squareup.retrofit2:retrofit:${Versions.retrofitVersion}")
    //moshi
    implementation("com.squareup.retrofit2:converter-moshi:${Versions.retrofitVersion}")
    implementation("com.squareup.moshi:moshi-adapters:${Versions.moshiVersion}")
    implementation("com.squareup.moshi:moshi-kotlin:${Versions.moshiVersion}")
    //okhttp
    implementation("com.squareup.okhttp3:okhttp:${Versions.okHttpVersion}")
    //dagger hilt
    implementation("com.google.dagger:hilt-android:${Versions.daggerHilt}")
    kapt("com.google.dagger:hilt-android-compiler:${Versions.daggerHilt}")
    //Timber
    implementation("com.jakewharton.timber:timber:5.0.1")
    //Androidx annotation
    implementation("androidx.annotation:annotation:1.5.0")
    //Room
    implementation("androidx.room:room-runtime:${Versions.roomVersion}")
    annotationProcessor("androidx.room:room-compiler:${Versions.roomVersion}")
    kapt("androidx.room:room-compiler:${Versions.roomVersion}")
    implementation("androidx.room:room-ktx:$${Versions.roomVersion}")
}
repositories {
    mavenCentral()
}

kapt {
    correctErrorTypes = true
}