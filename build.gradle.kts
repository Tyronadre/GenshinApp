plugins {
    id("java")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

group = "de.henrik"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation("com.formdev:flatlaf:3.4")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.0-rc1")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.imgscalr:imgscalr-lib:4.2")
    implementation("com.twelvemonkeys.imageio:imageio-webp:3.12.0")
}
