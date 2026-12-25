import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// The Firebase configuration stays out of the repository. Without it, the app builds but gets no messages.
if (file("google-services.json").exists()) {
    apply(plugin = "com.google.gms.google-services")
}

// Keys stay out of the repository too: put them in local.properties, or in environment variables.
val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use(::load)
}

fun key(name: String): String =
    localProperties.getProperty(name) ?: providers.environmentVariable(name).orNull ?: ""

android {
    namespace = "com.veripark.buildvariantapp"
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }

    defaultConfig {
        applicationId = "com.veripark.buildvariantapp"
        minSdk = 24
        targetSdk = 37
        versionCode = 2
        versionName = "2.0"
    }

    flavorDimensions += "provider"
    productFlavors {
        create("google") {
            dimension = "provider"
            versionNameSuffix = "-google"
            buildConfigField("String", "MAPS_KEY", "\"${key("GOOGLE_MAPS_KEY")}\"")
            manifestPlaceholders["mapsKey"] = key("GOOGLE_MAPS_KEY")
        }
        create("huawei") {
            dimension = "provider"
            versionNameSuffix = "-huawei"
            buildConfigField("String", "MAPS_KEY", "\"${key("HUAWEI_API_KEY")}\"")
            buildConfigField("String", "APP_ID", "\"${key("HUAWEI_APP_ID")}\"")
            manifestPlaceholders["appId"] = key("HUAWEI_APP_ID")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.material)

    "googleImplementation"(platform(libs.firebase.bom))
    "googleImplementation"(libs.firebase.messaging)
    "googleImplementation"(libs.play.services.maps)

    "huaweiImplementation"(libs.huawei.maps)
    "huaweiImplementation"(libs.huawei.push)
}
