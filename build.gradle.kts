plugins {
<<<<<<< HEAD
=======
    id("io.github.gradle-nexus.publish-plugin") version "1.1.0"
>>>>>>> 69ce6e15d401ab6c94a6f25b4ac64e56c368b196
    id("org.jetbrains.dokka") version "2.0.0"
}

repositories {
    mavenCentral()
}

allprojects {
<<<<<<< HEAD
    group = "dev.cjav.believe"
<<<<<<< HEAD
    version = "0.0.1" // x-release-please-version
=======
    version = "0.8.1" // x-release-please-version
<<<<<<< HEAD
=======
=======
    group = "com.believe.api"
    version = "0.8.0" // x-release-please-version
>>>>>>> 69ce6e15d401ab6c94a6f25b4ac64e56c368b196
>>>>>>> f4cffe6 (Apply custom code)
>>>>>>> ddcc5d3 (Apply custom code)
}

subprojects {
    // These are populated with dependencies by `buildSrc` scripts.
    tasks.register("format") {
        group = "Verification"
        description = "Formats all source files."
    }
    tasks.register("lint") {
        group = "Verification"
        description = "Verifies all source files are formatted."
    }
<<<<<<< HEAD
=======
    apply(plugin = "org.jetbrains.dokka")
>>>>>>> 69ce6e15d401ab6c94a6f25b4ac64e56c368b196
}

subprojects {
    apply(plugin = "org.jetbrains.dokka")
}

// Avoid race conditions between `dokkaHtmlCollector` and `dokkaJavadocJar` tasks
tasks.named("dokkaHtmlCollector").configure {
    subprojects.flatMap { it.tasks }
        .filter { it.project.name != "believe-kotlin" && it.name == "dokkaJavadocJar" }
        .forEach { mustRunAfter(it) }
}
<<<<<<< HEAD
=======

nexusPublishing {
    repositories {
        sonatype {
            nexusUrl.set(uri("https://s01.oss.sonatype.org/service/local/"))
            snapshotRepositoryUrl.set(uri("https://s01.oss.sonatype.org/content/repositories/snapshots/"))

            username.set(System.getenv("SONATYPE_USERNAME"))
            password.set(System.getenv("SONATYPE_PASSWORD"))
        }
    }
}
>>>>>>> 69ce6e15d401ab6c94a6f25b4ac64e56c368b196
