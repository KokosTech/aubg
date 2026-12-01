// Plain Kotlin, no Android. That's why the tests run quickly.
plugins {
    alias(libs.plugins.kotlinJvm)
}

dependencies {
    testImplementation(libs.junit)
}

tasks.test {
    useJUnit()
    testLogging {
        // List every test by name, not only the failing ones.
        events("passed", "failed", "skipped")
        showStandardStreams = false
    }
}
