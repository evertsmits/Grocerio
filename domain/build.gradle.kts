plugins {
    id("kotlin")
    kotlin("kapt")
}

dependencies {

    //hilt
    kapt(Dependencies.daggerHiltCompiler)
    implementation("com.google.dagger:dagger:${Versions.daggerHilt}")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:${Versions.kotlinVersion}")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4")
    testImplementation("junit:junit:4.13.2")
}
repositories {
    mavenCentral()
}

kapt {
    correctErrorTypes = true
}