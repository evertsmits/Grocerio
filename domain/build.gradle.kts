plugins {
    id("kotlin")
    kotlin("kapt")
}

kotlin {
    jvmToolchain(17)
}

dependencies {

    //hilt
    kapt(Dependencies.daggerHiltCompiler)
    implementation(Dependencies.dagger)

    //kotlin
    implementation(Dependencies.kotlinStdlib)

    //coroutines
    implementation(Dependencies.coroutinesCore)

    //testing
    testImplementation(Dependencies.junit)
}
repositories {
    mavenCentral()
}

kapt {
    correctErrorTypes = true
}