plugins {
    alias(libs.plugins.android.library.plugin)
    alias(libs.plugins.kotlin.android.plugin)
    alias(libs.plugins.kotlin.kapt.plugin)
    alias(libs.plugins.navigation.safe.args.plugin)
    alias(libs.plugins.dagger.hilt.plugin)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.google.devtools.ksp)
}

kotlin {
    jvmToolchain(18)
}

android {
    namespace = "com.egsdevelopment.template.presentation"
    defaultConfig {
        compileSdk = AppConfig.compileSdkVersion
        minSdk = AppConfig.minSdkVersion
    }
    buildFeatures {
        compose = true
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
    implementation(libs.kotlin.std.lib)

    // android framework
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.app.compat)
    implementation(libs.androidx.navigation.ui.ktx)

    // timber
    implementation(libs.timber)

    // testing
    testImplementation(libs.junit)

    // compose
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    androidTestImplementation(composeBom)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation(libs.androidx.compose.lifecycle.view.model)
    implementation(libs.androidx.compose.runtime.livedata)
    implementation(libs.accompanist.glide)
    implementation(libs.accompanist.coil)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.navigation.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // hilt
    implementation(libs.dagger.hilt.android)
    ksp(libs.dagger.hilt.android.compiler)
}
