plugins {
    application
    kotlin("jvm")
}

application {
    mainClass.set("ru.vohmin.marketplace.app.kafka.MainKt")
}

dependencies {
    val springframeworkBootVersion: String by project
    val coroutinesVersion: String by project
    val atomicfuVersion: String by project
    val logbackVersion: String by project
    val kotlinLoggingJvmVersion: String by project

    implementation(project(":car-marketplace-app-common"))

    // версия kafka-clients — из BOM Spring Boot 4 (пин убран)
    implementation(platform("org.springframework.boot:spring-boot-dependencies:$springframeworkBootVersion"))
    implementation("org.apache.kafka:kafka-clients")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:$coroutinesVersion")
    implementation("org.jetbrains.kotlinx:atomicfu:$atomicfuVersion")

    // log
    implementation("ch.qos.logback:logback-classic:$logbackVersion")
    implementation("io.github.microutils:kotlin-logging-jvm:$kotlinLoggingJvmVersion")

    // transport models
    implementation(project(":car-marketplace-common"))
    implementation(project(":car-marketplace-api-v1-jackson"))
    implementation(project(":car-marketplace-mappers-v1"))
    // logic
    implementation(project(":car-marketplace-biz"))

    implementation(project(":car-marketplace-lib-logging-logback"))

    testImplementation(kotlin("test-junit5"))
}
