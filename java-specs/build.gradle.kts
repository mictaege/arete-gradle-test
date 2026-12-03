import com.github.mictaege.arete_gradle.CatppuccinFrappeColors

plugins {
    java
    id("io.github.mictaege.arete")
}

group = "io.github.mictaege"
version = rootProject.version

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    implementation(project(":app"))
    testImplementation("io.github.mictaege:arete:${project.version}")
    testImplementation("org.hamcrest:hamcrest:3.0")
    testImplementation("com.google.guava:guava:33.7.2-jre")
    testImplementation("org.junit.jupiter:junit-jupiter-api:6.1.3")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:6.1.3")
}

arete {
    captureStdout = true
    captureStderr = true
    captureMaxBuffer = 1048576
    markdownDocs = true
    colorScheme = object : CatppuccinFrappeColors() {
        override var arete_plantuml_theme = "amiga"
    }
}

tasks.test {
    useJUnitPlatform()
}
