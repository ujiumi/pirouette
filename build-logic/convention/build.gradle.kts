plugins {
    `kotlin-dsl`
}

kotlin {
    explicitApi()
}

dependencies {
    implementation(gradleApi())
    implementation(libs.bundles.build.logic)
}