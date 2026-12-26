plugins {
    id("spring-conventions")
    id("org.springframework.boot")
    war
}

description = "autotrading-v2"

dependencies {
    implementation(project(":application"))
    implementation(project(":domain"))
    // 구현체는 실행 시점에만 필요하다. 컴파일 시점에는 참조할 수 없게 막는다.
    runtimeOnly(project(":infrastructure"))

    implementation(libs.spring.boot.starter.webmvc)
    implementation(libs.kotlin.reflect)
    implementation(libs.jackson.module.kotlin)
    providedRuntime(libs.spring.boot.starter.tomcat.runtime)
    testImplementation(libs.spring.boot.starter.webmvc.test)
    testImplementation(libs.kotest.extensions.spring)
}
