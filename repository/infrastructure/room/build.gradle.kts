import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)

    alias(libs.plugins.androidx.room)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.cucarell.bookshop.repository.infrastructure.room"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    jvm()
    sourceSets {
        commonMain.dependencies {
            implementation(project(":repository:domain"))
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.sqlite.bundled)
            implementation(libs.kotlinx.coroutines)
        }

        // Optional when using Room SQLite Wrapper
        androidMain.dependencies {
            implementation(libs.androidx.room.sqlite.wrapper)
        }

        room {
            schemaDirectory("$projectDir/schemas")
        }
    }
}

dependencies {
    ksp(libs.androidx.room.compiler)
}
