plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.52.0")
    testImplementation("io.github.bonigarcia:webdrivermanager:6.3.2")
    testImplementation("ch.qos.logback:logback-classic:1.5.18")
    testImplementation("com.squareup.okhttp3:okhttp:5.5.1")
    testImplementation("com.squareup.okhttp3:okhttp-urlconnection:5.5.1")
    implementation("org.eclipse.angus:angus-mail:2.1.0-M1")
}

tasks.test {
    useJUnitPlatform()
}