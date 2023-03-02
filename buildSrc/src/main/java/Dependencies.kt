/**
 * @author e.smits
 * @version 1
 * @since 26-10-2021
 */
object Versions {
    const val kotlinVersion = "1.7.20"
    const val gradleVersion = "7.3.1"
    const val androidxNavigation = "2.3.5"
    const val composeVersion = "1.3.2"
    const val retrofitVersion = "2.9.0"
    const val moshiVersion = "1.13.0"
    const val okHttpVersion = "4.10.0"
    const val coroutinesVersion = "1.6.4"
    const val daggerHilt = "2.44"
    const val roomVersion = "2.5.0"
}

object Projects {
    const val daggerHilt = "com.google.dagger:hilt-android-gradle-plugin:${Versions.daggerHilt}"
    const val gradle = "com.android.tools.build:gradle:${Versions.gradleVersion}"
    const val kotlinGradle = "org.jetbrains.kotlin:kotlin-gradle-plugin:${Versions.kotlinVersion}"
    const val navigationSafeArgs = "androidx.navigation:navigation-safe-args-gradle-plugin:${Versions.androidxNavigation}"
}

object Dependencies {
    const val daggerHilt = "com.google.dagger:hilt-android:${Versions.daggerHilt}"
    const val daggerHiltCore = "com.google.dagger:hilt-core:${Versions.daggerHilt}"
    const val daggerHiltCompiler = "com.google.dagger:hilt-android-compiler:${Versions.daggerHilt}"
}