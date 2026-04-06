plugins {
    kotlin("jvm") version "2.0.0"
    application
}
application {
    mainClass.set("org.example.MainKt")
}
repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation(kotlin("stdlib"))
    // ✅ JUnit 5 dependencies
    testImplementation("junit:junit:4.13.2")
}

tasks.test {
    useJUnitPlatform() // ⚠️ THIS LINE IS CRITICAL
}