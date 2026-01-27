import com.android.build.api.dsl.Packaging

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "my.edu.aiu.mythirdlab"
    // Update compileSdk to 36 as required by your dependencies
    compileSdk = 36

    defaultConfig {
        applicationId = "my.edu.aiu.mythirdlab"
        minSdk = 29
        // It's best practice to match targetSdk with compileSdk
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // Required for Rhino
    fun Packaging.() {
        resources {
            excludes += setOf("META-INF/DEPENDENCIES")
        }
    }
}

dependencies {
    // Math expression evaluators
    implementation("net.objecthunter:exp4j:0.4.8")

    // Rhino - JavaScript engine for Java
    implementation("org.mozilla:rhino:1.7.15")

    // Android libraries
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Testing libraries
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}