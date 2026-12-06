plugins {
    java
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

dependencies {
    implementation(libs.moshi)
    implementation(libs.guava)
    implementation(libs.resourcesPoet)
    implementation(libs.retrofitLoganSquare)
}