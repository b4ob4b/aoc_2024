import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "2.1.0"
    application
}

group = "me.baobab"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.kotest:kotest-assertions-core-jvm:5.0.1")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("MainKt")
}

// Run a single day: ./gradlew day -Pn=5   (starts Day05.kt)
tasks.register<JavaExec>("day") {
    group = "application"
    description = "Runs the main() of a single day, e.g. -Pn=5"
    val n = (project.findProperty("n") as String?)?.padStart(2, '0') ?: "01"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("Day${n}Kt")
    standardInput = System.`in`
}