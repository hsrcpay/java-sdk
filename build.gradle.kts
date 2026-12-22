import com.vanniktech.maven.publish.JavaLibrary
import com.vanniktech.maven.publish.JavadocJar

plugins {
    `java-library`
    checkstyle
    id("com.diffplug.spotless") version "8.12.0"
    id("com.vanniktech.maven.publish") version "0.37.0"
}

repositories {
    mavenCentral()
}

dependencies {
    api("com.fasterxml.jackson.core:jackson-databind:2.23.0")

    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 17
    options.encoding = "UTF-8"
    options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-serial", "-Werror"))
}

tasks.compileJava {
    options.compilerArgs.add("-Xdoclint:all,-missing")
}

tasks.javadoc {
    (options as StandardJavadocDocletOptions).apply {
        encoding = "UTF-8"
        addStringOption("Xdoclint:all,-missing", "-quiet")
        addBooleanOption("Werror", true)
        // -PjavadocLinks=false builds without network access.
        if (providers.gradleProperty("javadocLinks").getOrElse("true").toBoolean()) {
            links("https://docs.oracle.com/en/java/javase/17/docs/api/")
        }
    }
}

tasks.jar {
    manifest {
        attributes(
            "Automatic-Module-Name" to "com.hsrcpay",
            "Implementation-Title" to "hsrcpay-java",
            "Implementation-Version" to project.version,
        )
    }
}

// CI runs the tests on every supported JDK with -PtestJava=<version>.
val testJava = providers.gradleProperty("testJava").map(String::toInt)

tasks.test {
    useJUnitPlatform()
    if (testJava.isPresent) {
        javaLauncher = javaToolchains.launcherFor { languageVersion = JavaLanguageVersion.of(testJava.get()) }
    }
    testLogging {
        events("failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

checkstyle {
    toolVersion = "14.5.0"
    configFile = file("config/checkstyle/checkstyle.xml")
    maxWarnings = 0
}

// src/main is written by sdkgen: the compiler, doclint and the tests check it, not the style tools.
tasks.checkstyleMain {
    enabled = false
}

spotless {
    java {
        target("src/test/**/*.java")
        googleJavaFormat("1.36.0")
        removeUnusedImports()
        trimTrailingWhitespace()
        endWithNewline()
    }
    kotlinGradle {
        target("*.gradle.kts")
        ktlint()
    }
}

mavenPublishing {
    configure(JavaLibrary(javadocJar = JavadocJar.Javadoc(), sourcesJar = true))
    coordinates("com.hsrcpay", "hsrcpay-java", project.version.toString())
    // Maven Central needs signatures; local builds (publishToMavenLocal) have no key.
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
}
