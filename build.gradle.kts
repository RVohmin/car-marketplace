import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

plugins {
    kotlin("jvm")
}

allprojects {
    group = "ru.vohmin"
    version = "1.0-SNAPSHOT"

    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

subprojects {
    // Toolchain Java 25 (в PATH BellSoft 25.0.x); Kotlin сам берёт jvmTarget из toolchain
    plugins.withId("org.jetbrains.kotlin.jvm") {
        extensions.configure<KotlinJvmProjectExtension>("kotlin") {
            jvmToolchain(25)
        }
    }
    plugins.withId("org.jetbrains.kotlin.multiplatform") {
        extensions.configure<KotlinMultiplatformExtension>("kotlin") {
            jvmToolchain(25)
        }
    }

    // JUnit 5 (Jupiter) платформой для всех модулей; JUnit 4 в проекте не используется
    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }
}
