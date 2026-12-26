// Spring을 쓰는 모듈의 공통 설정: 공통 Kotlin 설정 + Spring Boot BOM 버전 관리
import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
    id("kotlin-conventions")
    id("org.jetbrains.kotlin.plugin.spring")
    id("io.spring.dependency-management")
}

dependencyManagement {
    imports {
        mavenBom(SpringBootPlugin.BOM_COORDINATES)
    }
}
