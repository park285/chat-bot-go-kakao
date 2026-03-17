# 경계 강화·분리·보안·성능·I/O 감사 보고서 (2026-03-17)

## 목적

이 문서는 현재 `chat-bot-go-kakao` 코드베이스를 기준으로 아래 관점의 점검 결과를 한 곳에 정리한 내부용 감사 보고서입니다.

- 서비스 경계 강화
- 레이어 분리와 책임 혼합 여부
- 라이브러리 교체 리스크
- 보안 이슈
- 성능 이슈
- I/O 이슈

이번 문서의 1차 목적은 **즉시 손봐야 할 문제와 구조적으로 쌓일 문제를 구분해서 우선순위를 고정**하는 것입니다.
코드 수정은 이 문서와 별도 작업으로 진행합니다.

---

## 후속 반영 상태 (2026-03-17)

이 문서는 최초 감사 시점의 정적 점검 결과를 담고 있습니다.
이후 같은 날짜에 아래 후속 작업이 반영되었습니다.

### 반영 완료

1. `memory-service` 런타임에서 `MEMORY_SERVICE_TOKEN`이 필수값이 되도록 검증을 추가했습니다.
2. `memoryhttp`의 bearer 토큰 비교를 상수 시간 비교로 정리했습니다.
3. webhook 외 JSON POST 경계에 공통 request decode helper를 적용했습니다.
   - `Content-Type` 검사
   - 기본 body size limit
   - 단일 JSON 값만 허용
4. 감사 로그 조회를 전체 `LRANGE 0 -1` 적재 방식에서 범위 조회 기반 스캔으로 변경했습니다.
5. 감사 로그 append 시 retention prune이 전체 리스트 재로드 대신 tail prune으로 동작하도록 정리했습니다.
6. 메모리 검색 핫패스를 2단계 조회로 바꿨습니다.
   - 1차 후보 조회는 점수 계산용 최소 컬럼만 읽음
   - 최종 선택된 결과에 대해서만 full record hydration 수행
7. `.env.example`, `README.md`, `docs/IMPLEMENTATION.md`에 로컬 예시와 운영 transport/TLS 경계 설명을 추가했습니다.
8. `memoryhttp` loader 경계를 `*http.Request`에서 `context.Context + DTO` 형태로 정리했습니다.
9. JSON 입력 경계를 webhook/admin/memory boundary별 decode wrapper로 분리했습니다.
10. bot/memory-service 서버에 `HTTP_READ_TIMEOUT`, `HTTP_WRITE_TIMEOUT`를 추가해 read/write 단계 timeout을 분리 적용했습니다.

### 정책 예외

아래 항목은 감사 문서의 권고와 달리, 현재 운영 정책 결정에 따라 **기본 활성화 유지**로 정리했습니다.

1. CLI proxy의 웹 검색 기본 활성화

즉, 이 문서의 관련 finding은 “기술적으로 가능한 리스크 메모”로는 유지하지만, 현재 액션 아이템에서는 제외합니다.

### 현재 남은 주요 작업

현재 문서 기준 1차 대응과 후속 문서 정리는 반영 완료입니다.

---

## 이번 감사의 범위

이번 감사에서는 다음 경로를 우선 점검했습니다.

- `cmd/bot`, `cmd/memory-service`
- `internal/app`, `internal/memoryapp`
- `internal/bot`, `internal/cliproxy`, `internal/iris`
- `internal/memory`, `internal/memoryhttp`, `internal/session`
- `internal/admin`, `internal/security`, `internal/json`
- `internal/config`
- `.env.example`, `go.mod`

점검 방식:

1. 정적 코드 점검
2. 설정 검증 경로 확인
3. 서비스 간 HTTP 경계 확인
4. 저장소 I/O 패턴 확인
5. `go test ./...` 실행으로 현재 테스트 상태 확인

이번 감사는 **로컬 코드와 설정만 기준으로 판단**했습니다.
외부 네트워크 조회는 하지 않았으므로 최신 CVE나 업스트림 취약점 데이터베이스 기준의 판단은 포함하지 않습니다.

---

## 핵심 요약

이번 점검에서 우선순위가 높게 나온 문제는 아래 5개입니다.

1. `memory-service`가 `MEMORY_SERVICE_TOKEN` 없이도 무인증 기동될 수 있음
2. 메모리 검색 핫패스가 상위 몇 개만 쓰기 위해 후보 전체 본문을 먼저 읽음
3. webhook 외 JSON POST 경계에 body size 보호가 약함
4. 감사 로그가 페이지네이션과 무관하게 전체 리스트를 매번 읽음
5. CLI proxy가 모든 응답 생성 경로에 웹 검색 도구를 기본 활성화함

정리하면:

- **보안 관점**에서는 내부 API의 설정 누락 시 무인증 노출 가능성과 과도하게 열린 외부 검색 경계가 핵심입니다.
- **성능/I/O 관점**에서는 메모리 검색과 감사 로그가 가장 먼저 비용을 키웁니다.
- **구조 관점**에서는 transport와 서비스 경계가 일부 섞여 있고, JSON/HTTP 입력 보호 수준이 경로마다 다릅니다.

---

## 우선순위별 Findings

### [P1] `memory-service`가 빈 토큰으로 무인증 기동될 수 있음

- 문제
  - `LoadMemory()`는 `ValidateMemory()`만 호출합니다.
  - 그런데 `ValidateMemory()`에는 `MEMORY_SERVICE_TOKEN` 필수 검증이 없습니다.
  - 실제 서버는 `cfg.MemoryServiceToken`을 `memoryhttp.NewHandler(...)`에 그대로 넘기고, 핸들러는 토큰이 비어 있으면 인증을 생략합니다.
- 영향
  - 설정 누락만으로 `/internal/memory/context`가 무인증 내부 API가 됩니다.
  - 네트워크 경계가 잘못 잡힌 환경에서는 메모리 조회 API가 그대로 열릴 수 있습니다.
- 근거
  - [internal/config/load.go](/home/kapu/gemini/chat-bot-go-kakao/internal/config/load.go)
  - [internal/config/validate.go](/home/kapu/gemini/chat-bot-go-kakao/internal/config/validate.go)
  - [internal/memoryapp/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryapp/app.go)
  - [internal/memoryhttp/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryhttp/handler.go)
- 권장 대응
  - `ValidateMemory()`에 `MEMORY_SERVICE_TOKEN` 필수 검증을 추가합니다.
  - `memory-service`는 빈 토큰이면 부팅 실패가 기본이어야 합니다.

### [P1] 메모리 검색 핫패스가 과다 I/O 구조임

- 문제
  - 검색은 `TopK * CandidateMultiplier`까지 후보를 넓힌 뒤, `title`, `summary`, `body`, `tags`를 모두 읽습니다.
  - 하지만 실제로 프롬프트에 쓰는 레코드는 `ContextLimit`만큼입니다.
- 영향
  - DB I/O, 메모리 적재량, 후속 JSON/프롬프트 가공 비용이 불필요하게 커집니다.
  - 기본값 기준으로 상위 3개 컨텍스트만 쓰기 위해 최대 40개 후보의 본문을 먼저 읽게 됩니다.
- 근거
  - [internal/config/load_sections.go](/home/kapu/gemini/chat-bot-go-kakao/internal/config/load_sections.go)
  - [internal/memory/service.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memory/service.go)
  - [internal/memory/store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memory/store.go)
- 권장 대응
  - 1차 조회는 점수 계산용 최소 컬럼만 읽습니다.
  - 최종 상위 결과에 대해서만 본문과 태그를 2차 조회하는 구조로 나누는 편이 좋습니다.

### [P2] webhook 외 JSON POST 경계의 body 보호가 약함

- 문제
  - webhook은 `MaxBytesReader`를 쓰고 있습니다.
  - 반면 `memoryhttp`, `admin`, `memoryapp/admin`의 여러 POST 핸들러는 `r.Body`를 바로 디코드합니다.
  - 서버 레벨에서도 `ReadHeaderTimeout`, `IdleTimeout`만 있고 body/read/write 단계 보호가 상대적으로 약합니다.
- 영향
  - 큰 JSON 본문이나 느린 본문 전송이 들어오면 내부/관리 경로에서 메모리와 연결을 오래 점유할 수 있습니다.
  - 경계 보호 수준이 엔드포인트마다 달라 운영 정책이 흔들리기 쉽습니다.
- 근거
  - [internal/iris/webhook.go](/home/kapu/gemini/chat-bot-go-kakao/internal/iris/webhook.go)
  - [internal/memoryhttp/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryhttp/handler.go)
  - [internal/admin/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/admin/handler.go)
  - [internal/memoryapp/admin.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryapp/admin.go)
  - [internal/app/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/app.go)
  - [internal/memoryapp/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryapp/app.go)
- 권장 대응
  - 모든 JSON POST 경로에 공통 body limit helper를 둡니다.
  - `Content-Type` 검사와 단일 JSON 보장 정책도 같이 맞추는 편이 좋습니다.
  - 서버 레벨에서는 body/read/write 단계 타임아웃도 검토해야 합니다.

### [P2] 감사 로그가 페이지네이션과 무관하게 전체 리스트를 매번 읽음

- 문제
  - 감사 로그 조회는 `LRANGE 0 -1`로 전체 값을 읽고, 전부 디코드한 뒤 `offset/limit`를 적용합니다.
  - append 후 prune도 전체 재조회 기반입니다.
- 영향
  - 로그 개수가 늘어날수록 관리자 API 지연과 Valkey I/O가 선형으로 증가합니다.
  - 페이지네이션이 있어도 실제 조회 비용은 줄지 않습니다.
- 근거
  - [internal/admin/audit.go](/home/kapu/gemini/chat-bot-go-kakao/internal/admin/audit.go)
- 권장 대응
  - 범위 조회 기반 페이지네이션으로 바꾸는 편이 좋습니다.
  - prune는 append 경로에서 전체 재로드 없이 처리하도록 바꾸는 것이 낫습니다.

### [P2] CLI proxy가 모든 응답 생성 경로에 웹 검색 도구를 기본 활성화함

- 문제
  - `cliproxy.Client.Complete()`는 매 호출마다 `WebSearch` 툴을 붙입니다.
  - 실제 프롬프트에는 세션 이력, 메모리, 지식 블록, 사용자 질문이 함께 들어갑니다.
- 영향
  - 외부 검색 경계가 기본 경로로 열립니다.
  - 지연 시간과 비용 예측이 어려워지고, 프라이버시 경계도 넓어집니다.
- 근거
  - [internal/cliproxy/client.go](/home/kapu/gemini/chat-bot-go-kakao/internal/cliproxy/client.go)
  - [internal/bot/service.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go)
  - [internal/bot/prompt_composer.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/prompt_composer.go)
- 권장 대응
  - 기본값은 웹 검색 비활성화로 두는 편이 안전합니다.
  - 필요한 요청만 명시적으로 opt-in 하도록 경계를 분리하는 편이 좋습니다.

### [P2] 운영 예시 설정이 평문 HTTP와 DB TLS 비활성화를 쉽게 복붙하게 만듦

- 문제
  - `.env.example`은 `IRIS_BASE_URL=http://...`, `IRIS_TRANSPORT=h2c`, `CLIPROXY_BASE_URL=http://...`, `DATABASE_URL=...sslmode=disable`을 기본 예시로 둡니다.
  - 현재 서버도 `ListenAndServe()` + h2c 전제로 구성됩니다.
- 영향
  - 로컬 개발 기준으로는 이해할 수 있지만, 운영 환경 복붙 시 전송 구간 보호가 빠질 수 있습니다.
- 근거
  - [.env.example](/home/kapu/gemini/chat-bot-go-kakao/.env.example)
  - [internal/app/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/app.go)
  - [internal/memoryapp/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryapp/app.go)
  - [internal/iris/client.go](/home/kapu/gemini/chat-bot-go-kakao/internal/iris/client.go)
- 권장 대응
  - 로컬용 예시와 운영용 예시를 분리합니다.
  - 운영 문서에는 TLS 종료 또는 사설망 전제를 명시하는 편이 좋습니다.

### [P3] `memoryhttp` 서비스 경계가 transport에 묶여 있음

- 문제
  - `memoryhttp.ContextLoader`는 `*http.Request`를 서비스 레이어까지 전달합니다.
  - 실제 로직도 `r.Context()`에 의존해 도메인 로직을 수행합니다.
- 영향
  - HTTP transport와 서비스 로직 경계가 섞입니다.
  - 라이브러리 교체나 테스트 경계 분리가 덜 깔끔합니다.
- 근거
  - [internal/memoryhttp/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryhttp/handler.go)
  - [internal/memoryapp/app.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryapp/app.go)
- 권장 대응
  - `ContextLoader`는 `context.Context`와 DTO만 받도록 바꾸는 편이 좋습니다.

### [P3] JSON 라이브러리 교체 경계가 넓어 `sonic`의 blast radius가 큼

- 문제
  - `internal/json`이 `sonic.ConfigDefault`를 전역 래퍼처럼 쓰고 있습니다.
  - webhook, admin, memory HTTP, session 저장 경로가 모두 이 래퍼에 묶여 있습니다.
- 영향
  - 특정 JSON 동작 차이나 회귀가 생기면 영향 범위가 넓습니다.
  - 라이브러리 교체가 필요할 때 바꾸는 비용과 검증 범위가 커집니다.
- 근거
  - [internal/json/json.go](/home/kapu/gemini/chat-bot-go-kakao/internal/json/json.go)
  - [internal/iris/webhook.go](/home/kapu/gemini/chat-bot-go-kakao/internal/iris/webhook.go)
  - [internal/admin/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/admin/handler.go)
  - [internal/memoryhttp/handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/memoryhttp/handler.go)
  - [internal/session/store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store.go)
- 권장 대응
  - 입력 경계별 strict decoder 정책을 분리합니다.
  - 전역 래퍼 대신 경계별 어댑터를 두면 교체와 롤백이 쉬워집니다.

---

## 라이브러리 교체 관점 메모

이번 점검에서는 외부 취약점 데이터베이스를 조회하지 않았으므로, 특정 버전이 “현재 취약하다”는 판단은 하지 않았습니다.
대신 **교체 비용과 경계 관리 관점**만 정리하면 아래와 같습니다.

### `github.com/bytedance/sonic`

- 장점
  - 현재 저장소 전반에 이미 일관되게 쓰이고 있음
- 리스크
  - 전역 래퍼로 묶여 있어 동작 차이의 영향 범위가 큼
  - strict decode 정책을 경계별로 분리하기 어려움
- 권장
  - 당장 교체보다 먼저 경계별 decoder 정책 분리

### `gorm.io/gorm` + `pgvector`

- 장점
  - 구현 속도와 유지보수성은 좋음
- 리스크
  - 검색 핫패스에서 필요한 컬럼만 좁혀 읽지 않으면 ORM 추상화가 I/O 비용을 가리기 쉬움
- 권장
  - 교체보다 먼저 query shape 최적화

### `google.golang.org/genai`, `github.com/openai/openai-go/v3`

- 장점
  - 공식 SDK 사용이라 유지보수성 측면은 안정적
- 리스크
  - 호출 경계가 넓게 열리면 비용/프라이버시/latency가 코드보다 운영 설정에 많이 좌우됨
- 권장
  - SDK 교체보다 기능 플래그와 툴 활성화 정책을 먼저 분리

---

## 권장 대응 순서

### 1차 즉시 대응

1. `MEMORY_SERVICE_TOKEN`을 memory runtime 필수값으로 강제
2. `memoryhttp` 토큰 비교를 상수 시간 비교로 통일
3. webhook 외 JSON POST 경계에 body limit helper 도입
4. CLI proxy의 웹 검색 기본 활성화를 끄고 opt-in 구조로 분리

### 2차 성능 대응

1. 메모리 검색 2단계 조회 구조로 변경
2. 감사 로그 조회를 범위 조회 기반으로 변경
3. 메모리 스코프 마이그레이션을 배치/SQL 중심 구조로 재설계

### 3차 구조 정리

1. `memoryhttp` loader 인터페이스에서 `*http.Request` 제거
2. JSON 입력 경계별 strict decode 정책 분리
3. 운영/로컬 예시 설정 문서 분리

---

## 검증 및 한계

직접 확인한 것:

- 설정 로드와 검증 경로
- bot ↔ memory-service HTTP 인증 경계
- webhook과 다른 JSON 엔드포인트의 body 처리 차이
- 메모리 검색과 감사 로그의 I/O 패턴
- `.env.example`의 전송 보안 기본값
- `go test ./...` 통과 여부

직접 확인하지 않은 것:

- 실제 운영 배포 토폴로지
- reverse proxy / ingress / TLS 종료 구성
- 실운영 트래픽과 데이터 크기 기준의 병목 수치
- 최신 라이브러리 CVE와 업스트림 권고사항

이번 문서의 성격:

- **확정된 코드 구조 문제와 운영 리스크 후보를 정리한 감사 문서**
- **벤치마크 보고서나 외부 취약점 스캔 결과는 아님**

---

## 현재 결론

현재 코드베이스는 큰 방향에서 `bot`과 `memory-service`를 분리하고 있고, 테스트도 통과하고 있습니다.
다만 아래 3가지는 빠르게 손보는 것이 좋습니다.

1. 설정 누락 시 내부 API가 무인증으로 열리지 않도록 막는 것
2. 검색/감사 로그 핫패스의 불필요한 I/O를 줄이는 것
3. JSON/HTTP 입력 보호를 webhook 수준으로 다른 경계에도 맞추는 것

즉, 지금 상태는 “당장 전체 구조를 갈아엎어야 하는 상태”는 아니지만,
**운영 리스크와 비용 증가를 부르는 느슨한 경계가 몇 군데 남아 있는 상태**로 보는 것이 맞습니다.
