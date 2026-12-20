plugins {
    kotlin("multiplatform") version "2.5.0"
}

kotlin {
    jvm()

    wasmJs {
        nodejs()
        binaries.executable()
    }

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
