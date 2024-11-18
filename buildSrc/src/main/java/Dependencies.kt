/**
 * @author e.smits
 * @version 1
 * @since 26-10-2021
 */
object Versions {
    const val appCompat = "1.7.0"
    const val activityCompose = "1.8.0-alpha06"
    const val accompanist = "0.15.0"
    const val annotation = "1.7.0-alpha02"
    const val coreKtx = "1.12.0"
    const val composeVersion = "1.5.2"
    const val composeBom = "2023.09.00"
    const val coroutinesVersion = "1.6.4"
    const val constraintLayout = "2.2.0-alpha10"
    const val daggerHilt = "2.48"
    const val gradleVersion = "8.6.1"
    const val hiltNavigationCompose = "1.1.0-alpha01"
    const val junit = "4.13.2"
    const val kotlinVersion = "1.9.0"
    const val lifecycleViewModelCompose = "2.5.1"
    const val lifecycleRuntimeCompose = "2.6.1"
    const val moshiVersion = "1.13.0"
    const val navigationCompose = "2.7.2"
    const val navigation = "2.7.0-beta02"
    const val okHttpVersion = "4.10.0"
    const val retrofitVersion = "2.9.0"
    const val roomVersion = "2.6.0-beta01"
    const val dataStoreVersion = "1.1.1"
    const val spotless = "com.diffplug.spotless:spotless-plugin-gradle:6.22.0"
    const val timberVersion = "5.0.1"
}

object Projects {
    const val daggerHilt = "com.google.dagger:hilt-android-gradle-plugin:${Versions.daggerHilt}"
    const val gradle = "com.android.tools.build:gradle:${Versions.gradleVersion}"
    const val kotlinGradle = "org.jetbrains.kotlin:kotlin-gradle-plugin:${Versions.kotlinVersion}"
    const val navigationSafeArgs = "androidx.navigation:navigation-safe-args-gradle-plugin:${Versions.navigation}"
    const val spotless = "com.diffplug.spotless:spotless-plugin-gradle:6.22.0"
}

object Dependencies {
    //dagger
    const val daggerHilt = "com.google.dagger:hilt-android:${Versions.daggerHilt}"
    const val daggerHiltCore = "com.google.dagger:hilt-core:${Versions.daggerHilt}"
    const val dagger = "com.google.dagger:dagger:${Versions.daggerHilt}"
    const val daggerHiltCompiler = "com.google.dagger:hilt-android-compiler:${Versions.daggerHilt}"

    //compose
    const val composeBOM = "androidx.compose:compose-bom:${Versions.composeBom}"
    const val activityCompose = "androidx.activity:activity-compose:${Versions.activityCompose}"
    const val composeMaterial3 = "androidx.compose.material3:material3"
    const val composeFoundation = "androidx.compose.foundation:foundation"
    const val composeUiToolingPreview = "androidx.compose.ui:ui-tooling-preview"
    const val composeUiTooling = "androidx.compose.ui:ui-tooling"
    const val composeLifecycleViewModel = "androidx.lifecycle:lifecycle-viewmodel-compose:${Versions.lifecycleViewModelCompose}"
    const val composeRuntimeLivedata = "androidx.compose.runtime:runtime-livedata"
    const val accompanistGlide = "com.google.accompanist:accompanist-glide:${Versions.accompanist}"
    const val accompanistCoil = "com.google.accompanist:accompanist-coil:${Versions.accompanist}"
    const val hiltNavigationCompose = "androidx.hilt:hilt-navigation-compose:${Versions.hiltNavigationCompose}"
    const val navigationCompose = "androidx.navigation:navigation-compose:${Versions.navigationCompose}"
    const val lifecycleRuntimeCompose = "androidx.lifecycle:lifecycle-runtime-compose:${Versions.lifecycleRuntimeCompose}"


    //timber (logging)
    const val timber = "com.jakewharton.timber:timber:${Versions.timberVersion}"

    //kotlin
    const val kotlinStdlib = "org.jetbrains.kotlin:kotlin-stdlib:${Versions.kotlinVersion}"

    //android framework
    const val coreKtx = "androidx.core:core-ktx:${Versions.coreKtx}"
    const val constraintLayout = "androidx.constraintlayout:constraintlayout:${Versions.constraintLayout}"
    const val appCompat = "androidx.appcompat:appcompat:${Versions.appCompat}"
    const val navigationUi = "androidx.navigation:navigation-ui-ktx:${Versions.navigation}"
    const val navigationFragment = "androidx.navigation:navigation-fragment-ktx:${Versions.navigation}"
    const val annotation = "androidx.annotation:annotation:${Versions.annotation}"

    //coroutines
    const val coroutinesAndroid = "org.jetbrains.kotlinx:kotlinx-coroutines-android:${Versions.coroutinesVersion}"
    const val coroutinesCore = "org.jetbrains.kotlinx:kotlinx-coroutines-core:${Versions.coroutinesVersion}"

    //retrofit
    const val retrofit = "com.squareup.retrofit2:retrofit:${Versions.retrofitVersion}"

    //moshi
    const val moshiRetrofitConverter = "com.squareup.retrofit2:converter-moshi:${Versions.retrofitVersion}"
    const val moshiAdapters = "com.squareup.moshi:moshi-adapters:${Versions.moshiVersion}"
    const val moshiKotlin = "com.squareup.moshi:moshi-kotlin:${Versions.moshiVersion}"

    //okhttp
    const val okhttp = "com.squareup.okhttp3:okhttp:${Versions.okHttpVersion}"

    //room
    const val roomKtx = "androidx.room:room-ktx:${Versions.roomVersion}"
    const val roomRuntime = "androidx.room:room-runtime:${Versions.roomVersion}"
    const val roomCompiler = "androidx.room:room-compiler:${Versions.roomVersion}"

    //DataStore
    const val dataStorePreferences = "androidx.datastore:datastore-preferences:${Versions.dataStoreVersion}"

    //testing
    const val junit = "junit:junit:${Versions.junit}"
}