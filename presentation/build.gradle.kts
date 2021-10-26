plugins {
    id("com.android.library")
    id("kotlin-android")
    id("kotlin-android-extensions")
    id("kotlin-kapt")
    id("androidx.navigation.safeargs.kotlin")
}

android {
    defaultConfig {
        compileSdk = AppConfig.compileSdkVersion
        targetSdk = AppConfig.targetSdkVersion
        minSdk = AppConfig.minSdkVersion
    }
    
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = Versions.kotlinCompilerExtensionVersion
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation("com.jakewharton.timber:timber:5.0.1")
    implementation("com.google.android.material:material:1.4.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.1")
    implementation("androidx.recyclerview:recyclerview:1.2.1")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:${Versions.kotlinVersion}")
    implementation("androidx.core:core-ktx:1.6.0")
    implementation("androidx.appcompat:appcompat:1.3.1")
    implementation("androidx.navigation:navigation-ui-ktx:${Versions.androidxNavigation}")
    implementation("androidx.navigation:navigation-fragment-ktx:${Versions.androidxNavigation}")
    testImplementation("junit:junit:4.13.2")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk7:${Versions.kotlinVersion}")
    //COMPOSE
    implementation("androidx.compose.ui:ui:${Versions.composeVersion}")
    implementation("androidx.compose.ui:ui-tooling:${Versions.composeVersion}")
    implementation("androidx.compose.foundation:foundation:${Versions.composeVersion}")
    implementation("androidx.compose.material:material:${Versions.composeVersion}")
    implementation("androidx.compose.material:material-icons-core:${Versions.composeVersion}")
    implementation("androidx.compose.material:material-icons-extended:${Versions.composeVersion}")
    implementation("androidx.compose.runtime:runtime-livedata:${Versions.composeVersion}")
    implementation("androidx.compose.runtime:runtime-rxjava2:${Versions.composeVersion}")
    implementation("androidx.compose.ui:ui-test-junit4:${Versions.composeVersion}")
    implementation("androidx.activity:activity-compose:1.4.0-rc01")
    implementation("com.google.accompanist:accompanist-glide:0.10.0")
    implementation("com.google.accompanist:accompanist-coil:0.10.0")
    implementation("androidx.constraintlayout:constraintlayout-compose:1.0.0-rc01")
}
repositories {
    mavenCentral()
}