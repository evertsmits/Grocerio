plugins {
    id("com.android.library")
    kotlin("android")
    kotlin("kapt")
    id("androidx.navigation.safeargs.kotlin")
    id("com.google.dagger.hilt.android")
    id("com.diffplug.spotless")
}

apply(from = "../spotless.gradle")

kotlin {
    jvmToolchain(18)
}

android {
    namespace = "com.egsdevelopment.grocerio.presentation"
    defaultConfig {
        compileSdk = AppConfig.compileSdkVersion
        minSdk = AppConfig.minSdkVersion
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = Versions.composeVersion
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

    // android framework
    implementation(Dependencies.coreKtx)
    implementation(Dependencies.constraintLayout)
    implementation(Dependencies.appCompat)
    implementation(Dependencies.navigationUi)
    implementation(Dependencies.navigationFragment)

    // timber
    implementation(Dependencies.timber)

    // testing
    testImplementation(Dependencies.junit)

    // compose
    val composeBom = platform(Dependencies.composeBOM)
    implementation(composeBom)
    androidTestImplementation(composeBom)
    implementation(Dependencies.composeMaterial3)
    implementation(Dependencies.composeFoundation)
    implementation(Dependencies.activityCompose)
    implementation(Dependencies.composeUiToolingPreview)
    debugImplementation(Dependencies.composeUiTooling)
    implementation(Dependencies.composeLifecycleViewModel)
    implementation(Dependencies.composeRuntimeLivedata)
    implementation(Dependencies.accompanistGlide)
    implementation(Dependencies.accompanistCoil)
    implementation(Dependencies.hiltNavigationCompose)
    implementation(Dependencies.navigationCompose)
    implementation(Dependencies.lifecycleRuntimeCompose)

    // hilt
    implementation(Dependencies.daggerHilt)
    kapt(Dependencies.daggerHiltCompiler)
}

kapt {
    correctErrorTypes = true
}
