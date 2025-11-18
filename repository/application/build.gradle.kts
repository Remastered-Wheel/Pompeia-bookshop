plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    jvm()
    sourceSets {
        commonMain.dependencies {
            api(project(":repository:domain"))
            implementation(libs.kotlinx.coroutines)
            implementation(libs.bundles.koin)
            implementation(libs.bundles.kermit)
        }
        commonTest.dependencies {
            implementation(libs.bundles.kermit)
        }
    }
}
