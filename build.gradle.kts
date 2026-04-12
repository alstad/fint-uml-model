plugins {
    kotlin("jvm")
    `java-library`
    `maven-publish`
    id("org.jlleitschuh.gradle.ktlint")
}

group = "no.fint"
version = "0.1.0-SNAPSHOT"
description = "FINT UML Model"

kotlin {
    jvmToolchain(25)
}

java {
    withSourcesJar()
    withJavadocJar()
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            pom {
                name.set("FINT UML Model")
                description.set("Library for parsing the FINT Enterprise Architect UML information model.")
            }
        }
    }
}
