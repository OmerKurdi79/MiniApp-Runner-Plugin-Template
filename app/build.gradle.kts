plugins {
    id("com.android.application")
}

val pluginAppId = providers.gradleProperty("pluginAppId")
    .orNull
    ?.takeIf { it.isNotBlank() }
    ?: "com.omerkurdi.miniapprunner.plugin.torrserver"

val pluginVersionName = providers.gradleProperty("pluginVersionName")
    .orNull
    ?.takeIf { it.isNotBlank() }
    ?: "1.0.0"

val pluginAbi = providers.gradleProperty("pluginAbi")
    .orNull
    ?.trim()
    ?.lowercase()
    ?.takeIf { it in setOf("arm64-v8a", "armeabi-v7a", "both") }
    ?: "arm64-v8a"

android {
    namespace = "com.omerkurdi.miniapprunner.plugin"
    compileSdk = 35

    defaultConfig {
        applicationId = pluginAppId
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = pluginVersionName

        if (pluginAbi != "both") {
            ndk {
                abiFilters += pluginAbi
            }
        }
    }

    if (pluginAbi == "both") {
        splits {
            abi {
                isEnable = true
                reset()
                include("arm64-v8a", "armeabi-v7a")
                isUniversalApk = false
            }
        }
    }

    signingConfigs {
        create("pluginRelease") {
            val keystorePath = System.getenv("KEYSTORE_PATH")
            if (!keystorePath.isNullOrBlank() && file(keystorePath).exists()) {
                storeFile = file(keystorePath)
                storePassword = System.getenv("STORE_PASSWORD") ?: "android"
                keyAlias = System.getenv("KEY_ALIAS") ?: "plugin"
                keyPassword = System.getenv("KEY_PASSWORD") ?: "android"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isShrinkResources = false
            val customKey = signingConfigs.findByName("pluginRelease")
            signingConfig = if (customKey?.storeFile != null) customKey else signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
            keepDebugSymbols += "**/libtorrserver.so"
        }
    }
}
