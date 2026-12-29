import org.hidetake.gradle.swagger.generator.GenerateSwaggerCode

plugins {
    id("java")
    id("org.hidetake.swagger.generator") version "2.19.2"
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
    "swaggerCodegen"("io.swagger:swagger-codegen-cli:2.4.34")

    testImplementation ("io.swagger:swagger-annotations:1.5.17")
    testImplementation ("com.squareup.okhttp:okhttp:2.7.5")
    testImplementation ("com.squareup.okhttp:logging-interceptor:2.7.5")
    testImplementation ("com.google.code.gson:gson:2.8.1")
    testImplementation ("io.gsonfire:gson-fire:1.8.0")
    testImplementation ("org.threeten:threetenbp:1.3.5")
    testImplementation ("javax.annotation:javax.annotation-api:1.3.2")

    testImplementation("biz.futureware.mantis:mantis-axis-soap-client:1.2.19")
}

tasks.test {
    useJUnitPlatform()
}

swaggerSources {
    register("mantis") {
        setInputFile(file("swagger.json"))
        code(closureOf<GenerateSwaggerCode> {
            language = "java"
        })
    }
}
