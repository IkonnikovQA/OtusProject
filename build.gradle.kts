plugins {
    id("java")
}

group = "com.wishlist"
version = "1.0-SNAPSHOT"

val seleniumVersion = "4.15.0"
val junitVersion = "5.10.1"
val log4jVersion = "2.20.0"
val slf4jVersion = "2.0.9"
val webdriverManagerVersion = "5.6.0"
val junitPlatformLauncherVersion = "1.10.1"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:$seleniumVersion")
    
    testImplementation("org.junit.jupiter:junit-jupiter:$junitVersion")
    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitVersion")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:$junitVersion")
    testImplementation("org.junit.jupiter:junit-jupiter-params:$junitVersion")
    
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:$junitPlatformLauncherVersion")
    
    implementation("org.apache.logging.log4j:log4j-core:$log4jVersion")
    implementation("org.apache.logging.log4j:log4j-api:$log4jVersion")
    implementation("org.slf4j:slf4j-api:$slf4jVersion")
    implementation("org.apache.logging.log4j:log4j-slf4j2-impl:$log4jVersion")
    
    implementation("io.github.bonigarcia:webdrivermanager:$webdriverManagerVersion")
}

tasks.test {
    useJUnitPlatform()
    failOnNoDiscoveredTests = false
    
    systemProperty("file.encoding", "UTF-8")
    
    systemProperties.set("browser", System.getProperty("browser", "chrome"))
    systemProperties.set("base.url", System.getProperty("base.url", "https://wishlist.otus.kartushin.su"))
    systemProperties.set("test.username", System.getProperty("test.username", "testUser1"))
    systemProperties.set("test.password", System.getProperty("test.password", "Password123!"))
    systemProperties.set("test.email", System.getProperty("test.email", "testuser1@example.com"))
}

tasks.compileJava {
    options.encoding = "UTF-8"
}

tasks.compileTestJava {
    options.encoding = "UTF-8"
}