plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.android.library") version "9.5.3" apply false
    id("org.jetbrains.kotlin.multiplatform") version "2.4.21" apply false
    id("org.jetbrains.kotlin.android") version "2.4.21" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.4.21" apply false
    id("io.gitlab.arturbosch.detekt") version "1.23.8" apply false
}

// Version management (must run before subprojects)
apply(from = "versioning.gradle.kts")

allprojects {
    group = "org.coiltester"
    version = rootProject.extra["versionName"] as String? ?: "1.0.0-SNAPSHOT"
    configurations.all {
        resolutionStrategy {
            force(
                "org.bouncycastle:bcprov-jdk18on:1.87",
                "org.bouncycastle:bcpkix-jdk18on:1.87",
                "ch.qos.logback:logback-core:1.6.10",
                "org.codehaus.plexus:plexus-utils:4.3.0",
                "org.jdom:jdom2:2.0.6.1",
                "org.apache.httpcomponents:httpclient:4.5.14",
                "org.bitbucket.b_c:jose4j:0.9.7",
                "org.apache.commons:commons-lang3:3.22.0",
                "com.google.guava:guava:33.8.0-jre"
            )
        }
    }
}

tasks.register("printVersion") {
    doLast {
        println("Version: ${rootProject.version}")
    }
}