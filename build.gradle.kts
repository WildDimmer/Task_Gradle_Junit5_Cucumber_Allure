plugins {
    id("java")
    id ("io.freefair.lombok") version "8.4"
    id("io.qameta.allure") version "2.12.0"
}

allure {
    version.set("2.27.0")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.platform:junit-platform-suite")
    testImplementation("io.cucumber:cucumber-java:7.14.0")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:7.14.0")
    testImplementation("io.qameta.allure:allure-junit-platform:2.27.0")
    testImplementation("io.qameta.allure:allure-cucumber7-jvm:2.27.0")
    testRuntimeOnly("org.slf4j:slf4j-simple:2.0.9")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<Test>("cucumberTest") {
    useJUnitPlatform ()
    systemProperty("allure.results.directory", "build/allure-results")
}


tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    systemProperty("file.encoding", "UTF-8")
}