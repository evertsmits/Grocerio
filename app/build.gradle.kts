plugins {
    id("com.android.application")
    kotlin("android")
    kotlin("kapt")
    id("com.google.dagger.hilt.android")
    id("com.diffplug.spotless")
}

apply(from = "../spotless.gradle")

kotlin {
    jvmToolchain(18)
}

// define android specific build options here

android {
    signingConfigs {
        create("release") {
            storePassword = "SnowBall888!"
            keyAlias = "grocerio-release"
            keyPassword = "SnowBall888!"
            storeFile =
                file("/Users/evertsmits/Documents/egsdevelopment/Android/keystores/grocerio-release")
        }
    }
    namespace = "com.egsdevelopment.grocerio.app"

    defaultConfig {
        applicationId = "com.egsdevelopment.grocerio"
        minSdk = AppConfig.minSdkVersion
        compileSdk = AppConfig.compileSdkVersion
        targetSdk = AppConfig.targetSdkVersion
        versionCode = AppConfig.appVersionCode
        versionName = AppConfig.appVersionName
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            isMinifyEnabled = false
            isDebuggable = true
        }
        release {
            isDebuggable = false
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }

    packagingOptions {
        exclude("META-INF/AL2.0")
        exclude("META-INF/LGPL2.1")
    }
}

dependencies {
    // project
    implementation(project(":presentation"))
    implementation(project(":domain"))
    implementation(project(":data"))

    // kotlin
    implementation(Dependencies.kotlinStdlib)

    // android framework
    implementation(Dependencies.coreKtx)
    implementation(Dependencies.appCompat)

    // testing
    testImplementation(Dependencies.junit)

    // timber logging
    implementation(Dependencies.timber)

    // dependency injection (hilt)
    implementation(Dependencies.daggerHilt)
    kapt(Dependencies.daggerHiltCompiler)
}

kapt {
    correctErrorTypes = true
}
