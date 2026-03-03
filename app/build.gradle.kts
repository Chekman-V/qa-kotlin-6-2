plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.otusdz28_2"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.otusdz28_2"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    testImplementation("org.jetbrains.kotlin:kotlin-test:2.0.21")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:2.0.21")
    testImplementation(libs.wiremock.standalone)
    testImplementation(libs.okhttp.mockwebserver)
    testImplementation("io.qameta.allure:allure-junit4:2.25.0")
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation("com.squareup.okhttp3:mockwebserver:5.0.0-alpha.14")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

tasks.withType<Test>().configureEach {
    systemProperties(mapOf(
        "allure.results.directory" to layout.buildDirectory.dir("allure-results").get().asFile.absolutePath,
        "allure.link.tms.pattern" to "https://example.org/tms/%s",
        "allure.link.issue.pattern" to "https://example.org/issue/%s"
    ))
}

tasks.register("allureReport", Exec::class) {
    group = "allure"
    description = "Generate Allure report"
    commandLine = listOf(
        "allure",
        "serve",
        layout.buildDirectory.dir("allure-results").get().asFile.absolutePath
    )
    dependsOn("test")
}
