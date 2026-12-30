plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val allureVersion = "2.29.0"
val aspectJVersion = "1.9.27"

val agent by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = true
}


dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.52.0")
    implementation("org.jcommander:jcommander:3.0")
    implementation("tools.jackson.core:jackson-databind:3.0.0")
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.14.2")
    implementation("tools.jackson.dataformat:jackson-dataformat-xml:3.1.1")
    implementation("com.mysql:mysql-connector-j:26.10.0")
    implementation("org.hibernate.orm:hibernate-core:7.4.17.Final")

    agent("org.aspectj:aspectjweaver:$aspectJVersion")

    testImplementation(platform("io.qameta.allure:allure-bom:$allureVersion"))
    testImplementation("io.qameta.allure:allure-junit5")
}

tasks.test {
    useJUnitPlatform()

    providers.gradleProperty("browser").orNull?.let {
        systemProperty("browser", it)
    }
    providers.gradleProperty("target").orNull?.let {
        systemProperty("target", it)
    }

    jvmArgs("-javaagent:${agent.singleFile}")
}
