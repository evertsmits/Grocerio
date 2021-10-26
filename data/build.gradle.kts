plugins {
    id("kotlin")
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:${Versions.kotlinVersion}")
    testImplementation("junit:junit:4.13.2")
}
repositories {
    mavenCentral()
}