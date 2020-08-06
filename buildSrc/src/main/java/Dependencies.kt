object Versions {
    const val kotlinVersion = "1.3.72"
    const val gradleVersion = "4.0.1"
    const val hiltVersion = "2.28-alpha"
    const val timberVersion = "4.7.1"
    const val materialVersion = "1.1.0"
    const val recyclerviewVersion = "1.1.0"
    const val constraintLayoutVersion = "1.1.3"
    const val mockkVersion = "1.10.0"
    const val mockkAndroidVersion = "1.9.3"
    const val epoxyVersion = "3.11.0"
}

object Projects {
    const val gradle = "com.android.tools.build:gradle:${Versions.gradleVersion}"
    const val kotlinGradlePlugin = "org.jetbrains.kotlin:kotlin-gradle-plugin:${Versions.kotlinVersion}"
    const val hilt = "com.google.dagger:hilt-android-gradle-plugin:${Versions.hiltVersion}"
}

object Deps {
    const val hilt = "com.google.dagger:hilt-android:${Versions.hiltVersion}"
    const val hiltAndroidCompiler = "com.google.dagger:hilt-android-compiler:${Versions.hiltVersion}"
    const val timber = "com.jakewharton.timber:timber:${Versions.timberVersion}"
    const val materialDesign = "com.google.android.material:material:${Versions.materialVersion}"
    const val recyclerView = "androidx.recyclerview:recyclerview:${Versions.recyclerviewVersion}"
    const val constraintLayout = "androidx.constraintlayout:constraintlayout:${Versions.constraintLayoutVersion}"
    const val mockk = "io.mockk:mockk:${Versions.mockkVersion}"
    const val mockkAndroid = "io.mockk:mockk-android:${Versions.mockkAndroidVersion}"
    const val epoxy = "com.airbnb.android:epoxy:${Versions.epoxyVersion}"
    const val epoxyAnnotationProcessor = "com.airbnb.android:epoxy-processor:${Versions.epoxyVersion}"
}