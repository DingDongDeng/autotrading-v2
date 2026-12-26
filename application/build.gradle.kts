plugins {
    id("spring-conventions")
}

dependencies {
    implementation(project(":domain"))
    implementation(libs.spring.context)
    implementation(libs.spring.tx)
}
