plugins { id("com.android.application") }
    android {
      namespace = "mx.edu.tesoem.g7s12.p_spinner"
      compileSdk = 36
      defaultConfig { applicationId = "mx.edu.tesoem.g7s12.pokedex_ruth"; minSdk = 31; targetSdk = 36; versionCode = 1; versionName = "1.0"; testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner" }
      buildTypes { release { isMinifyEnabled = false } }
      compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    }
    dependencies {
      implementation("androidx.appcompat:appcompat:1.7.1")
      implementation("com.google.android.material:material:1.14.0")
      implementation("androidx.core:core:1.16.0")
      testImplementation("junit:junit:4.13.2")
    }
