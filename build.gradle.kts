plugins {
    id("java")
    id("application")
}

group = "com.ejemplo"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    // Playwright
    implementation("com.microsoft.playwright:playwright:1.40.0")

    // Testing
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("com.microsoft.playwright:playwright:1.40.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")

    // Faker
    implementation("com.github.javafaker:javafaker:1.0.2")

    // MySQL Database Connection
    implementation("com.mysql:mysql-connector-j:8.2.0")

    // HikariCP - Pool de conexiones (opcional pero recomendado)
    implementation("com.zaxxer:HikariCP:5.1.0")
}

tasks.test {
    useJUnitPlatform()

    // Configuración para Playwright
    systemProperty("junit.jupiter.execution.parallel.enabled", "true")
    systemProperty("junit.jupiter.execution.parallel.mode.default", "concurrent")

    // Para debugging - ver navegador
    systemProperty("playwright.junit.headless", "false")
    systemProperty("playwright.junit.slowMo", "500")

    // Para CI/CD - modo headless (comentar las líneas de arriba)
    // systemProperty("playwright.junit.headless", "true")

    testLogging {
        events("passed", "skipped", "failed")
    }

    reports {
        html.required = true
        junitXml.required = true
    }
}

// Task para instalar navegadores de Playwright
tasks.register("installPlaywrightBrowsers", JavaExec::class) {
    group = "playwright"
    description = "Instala los navegadores de Playwright"
    classpath = sourceSets.test.get().runtimeClasspath
    mainClass.set("com.microsoft.playwright.CLI")
    args = listOf("install")
}

// Task para ejecutar solo los tests de Playwright
tasks.register<Test>("playwrightTest") {
    useJUnitPlatform {
        includeTags("playwright")
    }
}

// Tasks personalizadas para ejecutar con diferentes navegadores
tasks.register<Test>("testChromium") {
    useJUnitPlatform()
    systemProperty("playwright.junit.browsers", "chromium")
    systemProperty("playwright.junit.headless", "false")
}

tasks.register<Test>("testFirefox") {
    useJUnitPlatform()
    systemProperty("playwright.junit.browsers", "firefox")
    systemProperty("playwright.junit.headless", "false")
}

tasks.register<Test>("testWebkit") {
    useJUnitPlatform()
    systemProperty("playwright.junit.browsers", "webkit")
    systemProperty("playwright.junit.headless", "false")
}