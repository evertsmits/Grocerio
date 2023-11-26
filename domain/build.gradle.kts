plugins {
    id("kotlin")
    kotlin("kapt")
    id("com.diffplug.spotless")
}

apply(from = "../spotless.gradle")

kotlin {
    jvmToolchain(18)
}

dependencies {

    // hilt
    kapt(Dependencies.daggerHiltCompiler)
    implementation(Dependencies.dagger)

    // kotlin
    implementation(Dependencies.kotlinStdlib)

    // coroutines
    implementation(Dependencies.coroutinesCore)

    // testing
    testImplementation(Dependencies.junit)
}
repositories {
    mavenCentral()
}

kapt {
    correctErrorTypes = true
}
