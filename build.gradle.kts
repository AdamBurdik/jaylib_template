plugins {
    id("java")
    id("com.gradleup.shadow") version "9.2.2"
}

group = "me.adamix"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("uk.co.electronstudio.jaylib:jaylib:5.5.+")
    implementation("org.jetbrains:annotations:26.0.2-1")
    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
    implementation("com.google.code.gson:gson:2.13.2")
}


tasks.shadowJar {
    archiveClassifier.set("")
    archiveVersion.set("")

    manifest {
        attributes("Main-Class" to "me.adamix.Main")
    }
}

tasks.build {
    dependsOn("shadowJar")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}