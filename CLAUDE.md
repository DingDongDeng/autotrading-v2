# autotrading-v2

자동매매 서비스. Kotlin + Spring Boot 기반의 멀티 모듈 Gradle 프로젝트.

## 기술 스택

- Kotlin 2.4.21, Java 25 (Gradle toolchain)
- Spring Boot 4.2.1 (Spring MVC), Jackson 3 (`tools.jackson`)
- Gradle 9.9.4 (Kotlin DSL), WAR 패키징
- 테스트: Kotest 6.3.0

## 명령어

```bash
./gradlew build                    # 전체 모듈 컴파일 + 테스트 + 패키징
./gradlew test                     # 전체 테스트
./gradlew :domain:test             # 특정 모듈 테스트
./gradlew :bootstrap:test --tests "*.AutotradingV2ApplicationTests"   # 단일 테스트 클래스
./gradlew :bootstrap:bootRun       # 로컬 실행
```

## 모듈 구조

| 모듈 | 역할 | 의존 |
|---|---|---|
| `bootstrap` | 실행 모듈. main, 설정 조립, controller | `application`, `domain`, `infrastructure`(런타임 전용) |
| `application` | UseCase. 도메인을 조합해 업무 흐름을 수행 | `domain` |
| `domain` | 모델, 도메인 로직, 외부 연동 인터페이스 | 없음 |
| `infrastructure` | `domain` 인터페이스의 구현체 (거래소 API, DB 등) | `domain` |

- `domain`은 순수 Kotlin이다. Spring 등 프레임워크 의존을 추가하지 않는다.
- 외부 연동 인터페이스는 `domain`에 두고, 구현체는 `infrastructure`에 둔다.
- `application`은 Spring 의존(`@Service`, `@Transactional`)을 허용한다.
- `bootstrap`과 `application`의 코드는 `infrastructure`의 클래스를 직접 참조하지 않는다.
- `domain`은 모듈을 쪼개지 않고 패키지로 도메인을 나눈다 (예: `domain/order`, `domain/market`).
- 기본 패키지는 `com.dingdongdeng.autotrading`이며, 모듈별로 `.application`, `.domain`, `.infrastructure` 하위 패키지를 쓴다.
- 설정 파일: `bootstrap/src/main/resources/application.yaml`

## 빌드 구성

- 라이브러리 버전과 좌표는 `gradle/libs.versions.toml`(버전 카탈로그)에서만 관리한다. 모듈 빌드 파일에는 `libs.xxx`로 참조하고 좌표 문자열을 직접 적지 않는다.
- 공통 빌드 설정은 `buildSrc/src/main/kotlin`의 컨벤션 플러그인에 둔다. 루트 `build.gradle.kts`는 없다.
  - `kotlin-conventions`: Kotlin, Java 툴체인, Kotest. Spring을 쓰지 않는 모듈(`domain`)용
  - `spring-conventions`: `kotlin-conventions` + Spring Boot BOM 버전 관리
- Gradle 플러그인을 추가할 때는 카탈로그에 플러그인 아티팩트를 등록하고 `buildSrc/build.gradle.kts`의 의존성에 넣는다.
- `group`과 `version`은 `gradle.properties`에 있다.

## 테스트

- 테스트는 Kotest로 작성한다. JUnit(`@Test`)과 `kotlin-test`는 쓰지 않는다.
- 스프링 컨텍스트가 필요한 테스트는 `@ApplyExtension(SpringExtension::class)`를 붙인다.

## 규칙

- 코드는 Kotlin으로만 작성한다. Java 소스는 추가하지 않는다.
- 커밋 메시지는 `<type>. <내용>` 형식 (예: `feat. init`)
- API 키·시크릿 등 인증정보는 코드나 `application.yaml`에 넣지 않는다. 환경변수나 git에 올리지 않는 별도 설정 파일로 주입한다.
