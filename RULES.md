# Project Code Rules & Conventions

본 문서는 `demo` 프로젝트의 안정적이고 일관된 품질을 위해 지켜야 할 주요 코드 컨벤션과 아키텍처 규칙을 정의합니다. 

---

## 🏗️ 1. Architecture Rules (구조 규칙)

### 1-1. Package-by-Feature (도메인형 구조) 지향
- 새로운 기능이 추가될 때, `controller`, `service` 등 기술 계층(Layer) 기준 폴더를 늘리지 말고, `domain/{도메인명}` 폴더 하위에 계층 클래스를 구성하세요.
- 각 도메인이 자체적으로 동작 가능한 응집도를 갖도록 유지합니다.

### 1-2. 다른 도메인 참조 규칙
- `A` 도메인에서 `B` 도메인의 데이터가 필요할 때, **직접 `B Mapper`를 주입받아 조회하지 마세요**.
- 다른 도메인 참조 시에는 반드시 해당 도메인의 **Service** (예: `MemberService`)를 통해서만 접근해야 합니다.
  - ❌ `OrderService` -> `MemberMapper` (순환참조/결합도 우려)
  - ✅ `OrderService` -> `MemberService`

### 1-3. Concurrency (동시성 및 가상 스레드)
- 본 템플릿은 **Java 21의 가상 스레드(Virtual Threads)**가 전역적으로 활성화되어 있습니다. (`spring.threads.virtual.enabled=true`)
- I/O 바운드 작업(DB 통신, 외부 API 호출 등) 대기 중 OS 스레드 블로킹이 발생하지 않으므로, 복잡한 WebFlux(Reactive) 코드를 작성할 필요 없이 **일반적인 동기식 코드(Synchronous)**를 그대로 작성하는 것을 표준으로 합니다.

---

## 🧱 2. Exception & Response (예외 및 응답 규칙)

### 2-1. 공통 응답 (ApiResponse)
- 모든 API 응답은 `ApiResponse<T>` 객체로 래핑하여 내보냅니다.
- 성공 시: `return ApiResponse.success(data);` 반환. (Global `0000` 응답 코드가 자동 변환됨)

### 2-2. 커스텀 예외 (Business Exception)
- 코드 내 비즈니스적 예외 상황 발생 시, 무분별하게 `throw new RuntimeException()`을 사용하지 마세요.
- **반드시** `throw new CustomException(BaseResponseCode.XXX)` 형태로 던지세요.
- 새로운 규칙이나 도메인형 에러 코드가 필요하다면 `ResponseCode` 인터페이스를 구현한 새 Enum(예: `OrderResponseCode`)을 만들어 적용합니다.

### 2-3. HTTP Status Code 원칙
- HTTP 프로토콜 통신은 성공했으나 비즈니스 로직(검증 실패 등) 오류일 경우 `BaseResponseCode` Enum 내에서 HTTP Status를 `200(OK)`, `400(BAD_REQUEST)` 등으로 유연히 선택하여 매핑합니다.
- 프론트엔드는 HTTP 코드가 200/400 이든 무관하게 `ApiResponse.code`를 기준으로 최종 성공 여부(`0000`, `9101` 등)를 판단합니다.

---

## 💾 3. Persistence & MyBatis (데이터베이스 규칙)

### 3-1. MyBatis Namespace 및 위치
- `Mapper` XML 파일은 `src/main/resources/mapper/{도메인명}/` 위치에 저장합니다.
- XML `namespace`는 이동된 `Mapper Interface` 경로와 100% 일치해야 합니다. (예: `com.example.demo.domain.health.mapper.HealthMapper`)

### 3-2. SQL 로깅
- 복잡한 쿼리 확인 시 콘솔에 찍히는 `[SQL]` 말머리 로그(log4jdbc)를 적극 참조합니다.
- 단, 애플리케이션의 운영(Profile: `prod`) 환경에서는 쿼리 로그가 찍히지 않도록(INFO 변경) 필히 유지해야 합니다. 

---

## 🎨 4. Naming Conventions (명명 규칙)

- **Class**: `PascalCase` 사용 (예: `MemberController`, `OrderReqDto`)
- **Method/Variable**: `camelCase` 사용 (예: `getUserInfo()`, `totalPrice`)
- **DB Table / Column**: `snake_case` 사용 (예: `tb_member`, `created_at`)
- **DTO**: 
  - 클라이언트 요청을 받는 클래스는 `*ReqDto` 접미사 사용 (예: `LoginReqDto`)
  - 클라이언트에게 응답을 주는 클래스는 `*ResDto` 접미사 사용 (예: `LoginResDto`)

---

## 🔒 5. Logging Rules (로그 규칙)
- `System.out.println` 절대 금지.
- 예외를 잡으면(Catch) 빈 공간으로 두지 말고 반드시 `log.error("...", e)` 로 스택을 남기거나 상위로 `throw` 하세요.
- `slf4j` (Lombok `@Slf4j`) 애너테이션을 사용하여 모든 로그를 기록합니다.
