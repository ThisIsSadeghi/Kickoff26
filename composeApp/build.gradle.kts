import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.INT
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.buildkonfig)
}

kotlin {
    android {
        namespace = "thisissadeghi.kickoff"
    }
    jvm("desktop")

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui)
            implementation(libs.compose.ui.util)
            implementation(libs.compose.material.icons.extended)
            implementation(libs.compose.material3)
            implementation(libs.compose.components.resources)
            implementation(libs.kotlinxSerialization)
            implementation(libs.jetbrains.compose.navigation)
            api(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)

            implementation(project(":core:data"))
            implementation(project(":core:common"))
            implementation(project(":core:designsystem"))
            implementation(project(":feature:today"))
            implementation(project(":feature:matches"))
            implementation(project(":feature:groups"))
            implementation(project(":feature:teams"))
            implementation(project(":feature:settings"))
        }
    }
}

base.archivesName.set("KickOff26-V${libs.versions.android.versionName.get()}")

buildkonfig {
    packageName = "thisissadeghi.kickoff"

    defaultConfigs {
        buildConfigField(
            INT,
            "VERSION_CODE",
            libs.versions.android.versionCode
                .get(),
        )
        buildConfigField(
            STRING,
            "VERSION_NAME",
            libs.versions.android.versionName
                .get(),
        )
    }

    // Develop flavor
    defaultConfigs("develop") {
        buildConfigField(STRING, "BASE_URL", "https://worldcup26.ir/")
        buildConfigField(STRING, "FLAVOR_NAME", "develop")
    }

    // Production flavor
    defaultConfigs("production") {
        buildConfigField(STRING, "BASE_URL", "https://worldcup26.ir/")
        buildConfigField(STRING, "FLAVOR_NAME", "production")
    }
}
