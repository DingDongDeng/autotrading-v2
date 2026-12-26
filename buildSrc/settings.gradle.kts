// 루트 프로젝트의 버전 카탈로그를 buildSrc에서도 함께 쓴다.
dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}
