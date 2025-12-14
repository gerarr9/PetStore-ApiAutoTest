plugins {
    id("java")
    id("io.qameta.allure") version "2.11.2"
}

group = "io.pet_store"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

// версии библиотек
val junitVersion = "5.11.3"
val assertjVersion = "3.26.3"
val restAssuredVersion = "5.5.6"
val jacksonVersion = "2.18.1"
val lombokVersion = "1.18.32"
val allureVersion = "2.28.1"
val javafakerVersion ="1.0.2"

dependencies {
    // -------------------------
    // JUnit 5
    // -------------------------
    testImplementation(platform("org.junit:junit-bom:$junitVersion"))
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")

    // -------------------------
    // AssertJ
    // -------------------------
    testImplementation("org.assertj:assertj-core:$assertjVersion")

    // -------------------------
    // Rest Assured для main кода (PetService)
    // -------------------------
    implementation("io.rest-assured:rest-assured:$restAssuredVersion")
    implementation("io.rest-assured:json-path:$restAssuredVersion")
    implementation("io.rest-assured:xml-path:$restAssuredVersion")

    // -------------------------
    // Allure
    // -------------------------
    implementation("io.qameta.allure:allure-junit5:$allureVersion")
    implementation("io.qameta.allure:allure-rest-assured:$allureVersion")

    // -------------------------
    // Lombok
    // -------------------------
    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")

    // -------------------------
    // Jackson
    // -------------------------
    implementation("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:$jacksonVersion")

    // -------------------------
    // Faker
    // -------------------------
    implementation("com.github.javafaker:javafaker:$javafakerVersion")
}

tasks.test {
    useJUnitPlatform()
}
