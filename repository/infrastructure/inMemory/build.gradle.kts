plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
            implementation(project(":repository:domain"))
            implementation(libs.kotlinx.coroutines)
        }
    }
}
