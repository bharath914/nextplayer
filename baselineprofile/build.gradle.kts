import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidTest)
    alias(libs.plugins.androidxBaselineProfile)
}

android {
    namespace = "dev.anilbeesetti.nextplayer.baselineprofile"

    compileSdk = libs.versions.android.compileSdk.get().toInt()
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // The tests need the app's id to launch and grant permissions to it.
        testInstrumentationRunnerArguments["targetAppId"] = "dev.anilbeesetti.nextplayer"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(libs.versions.android.jvm.get().toInt())
        targetCompatibility = JavaVersion.toVersion(libs.versions.android.jvm.get().toInt())
    }

    targetProjectPath = ":app"

    testOptions.managedDevices.localDevices {
        create("pixel6Api34") {
            device = "Pixel 6"
            apiLevel = 34
            systemImageSource = "aosp"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.fromTarget(libs.versions.android.jvm.get()))
    }
}

// Generates on the Gradle Managed Device by default. Pass -PbaselineProfile.useConnectedDevices=true
// to use attached devices instead; set ANDROID_SERIAL to pick one when several are attached.
val useConnectedDevices = providers.gradleProperty("baselineProfile.useConnectedDevices")
    .map(String::toBoolean)
    .getOrElse(false)

baselineProfile {
    if (!useConnectedDevices) managedDevices += "pixel6Api34"
    this.useConnectedDevices = useConnectedDevices
}

dependencies {
    implementation(libs.androidx.test.ext)
    implementation(libs.androidx.test.uiautomator)
    implementation(libs.androidx.benchmark.macro.junit4)
}
