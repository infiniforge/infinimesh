plugins { id("com.android.application") version "8.9.2" }
android {
    namespace = "com.infinimesh"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.infinimesh"
        minSdk = 26
        targetSdk = 35
        versionCode = 4
        versionName = "0.1.3"
    }
    packaging { resources.merges += "META-INF/services/io.github.gretchycat.infinistream.CapabilityProvider" }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
dependencies {
    implementation("org.infiniforge.libinfinibug:bug-android:0.1.0")
    implementation("io.github.gretchycat.libinfinemesh:mesh-android:0.2.1")
    implementation("io.github.gretchycat.libinfiniselect:select-android:0.1.0")
}
