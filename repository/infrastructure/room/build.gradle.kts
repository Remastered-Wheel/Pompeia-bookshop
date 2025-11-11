plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)

    alias(libs.plugins.androidx.room)
    alias(libs.plugins.ksp)
}

kotlin {
    androidLibrary {
        namespace = "com.cucarell.bookshop.repository.infrastructure.room"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
    }
    jvm()
    sourceSets {
        commonMain.dependencies {
            implementation(project(":domain"))
            implementation(project(":repository:domain"))
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.sqlite.bundled)
            implementation(libs.kotlinx.coroutines)
            implementation(libs.koin.core)
        }

        androidMain.dependencies {
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.room.sqlite.wrapper)
            implementation(libs.androidx.sqlite.bundled)
        }

        room {
            schemaDirectory("$projectDir/schemas")
        }
    }
}

dependencies {
    add("kspAndroid", libs.androidx.room.compiler)
    add("kspJvm", libs.androidx.room.compiler)
}
