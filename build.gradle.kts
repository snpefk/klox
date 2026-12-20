plugins {
    kotlin("multiplatform") version "2.5.0"
}

kotlin {
    macosArm64 {
        binaries.executable()
    }

    sourceSets {
        macosArm64Main.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.8.0")
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
