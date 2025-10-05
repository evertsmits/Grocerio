plugins {
    kotlin("android")
    kotlin("kapt")
    id("com.android.library")
    id("dagger.hilt.android.plugin")
    id("com.diffplug.spotless")
    kotlin("plugin.serialization") version Versions.kotlinVersion
}

apply(from = "../spotless.gradle")

kotlin {
    jvmToolchain(18)
}

android {
    namespace = "com.egsdevelopment.grocerio.data"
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
    // project
    implementation(project(":domain"))

    // kotlin
    implementation(Dependencies.kotlinStdlib)

    // testing
    testImplementation(Dependencies.junit)

    // coroutines
    implementation(Dependencies.coroutinesAndroid)
    implementation(Dependencies.coroutinesCore)

    // retrofit
    api(Dependencies.retrofit)
    implementation(Dependencies.jsonConverterExtension)

    // okhttp
    implementation(Dependencies.okhttp)

    // dagger hilt
    implementation(Dependencies.daggerHilt)
    kapt(Dependencies.daggerHiltCompiler)

    // Timber logging
    implementation(Dependencies.timber)

    // Androidx annotation
    implementation(Dependencies.annotation)

    // Room
    implementation(Dependencies.roomRuntime)
    annotationProcessor(Dependencies.roomCompiler)
    kapt(Dependencies.roomCompiler)
    implementation(Dependencies.roomKtx)

    // DataStore
    implementation(Dependencies.dataStorePreferences)

    // Serialization
    implementation(Dependencies.kotlinSerialization)
}
repositories {
    mavenCentral()
}

kapt {
    correctErrorTypes = true
}
