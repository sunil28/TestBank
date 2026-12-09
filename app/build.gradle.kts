plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.coforge.task"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.coforge.task"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures { compose = true }
}

dependencies {
    implementation(project(":core:ui"))
    implementation(project(":core:network"))
    // Domain modules are listed so the Hilt generated component can see every type it wires.
    implementation(project(":core:common"))
    implementation(project(":feature:login:domain"))
    implementation(project(":feature:customer:domain"))
    implementation(project(":feature:home:domain"))
    implementation(project(":feature:profile:domain"))
    implementation(project(":feature:login:data"))
    implementation(project(":feature:login:ui"))
    implementation(project(":feature:customer:data"))
    implementation(project(":feature:home:data"))
    implementation(project(":feature:home:ui"))
    implementation(project(":feature:profile:ui"))
    implementation(project(":feature:payments:ui"))
    implementation(project(":feature:cards:ui"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
}
