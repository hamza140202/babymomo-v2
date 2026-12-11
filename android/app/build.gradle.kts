import java.util.Properties

plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.momoai.babymomo"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = "27.1.12297006"

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        applicationId = "com.momoai.babymomo"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    signingConfigs {
        create("release") {
            // Signing material lives outside the repo: set the env vars (CI secrets)
            // or put the values in android/keystore.properties, which is gitignored.
            val propsFile = rootProject.file("keystore.properties")
            val props = Properties().apply {
                if (propsFile.exists()) propsFile.inputStream().use { load(it) }
            }
            fun setting(key: String, env: String): String = System.getenv(env)
                ?: props.getProperty(key)
                ?: error("Release signing needs $env or $key in android/keystore.properties")
            storeFile = file(setting("storeFile", "BABYMOMO_KEYSTORE_PATH"))
            storePassword = setting("storePassword", "BABYMOMO_STORE_PASSWORD")
            keyAlias = setting("keyAlias", "BABYMOMO_KEY_ALIAS")
            keyPassword = setting("keyPassword", "BABYMOMO_KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
        }
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
}

flutter {
    source = "../.."
}
