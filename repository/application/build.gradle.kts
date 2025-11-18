plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
            api(project(":repository:domain"))
            implementation(libs.kotlinx.coroutines)
            implementation(libs.kermit)
        }
    }
}
