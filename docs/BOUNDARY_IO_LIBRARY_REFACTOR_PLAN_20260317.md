# 경계·I/O·라이브러리 리팩토링 계획 (2026-03-17)

## 목적

이 문서는 현재 `chat-bot-go-kakao` 코드베이스에서 확인된 경계 약화 지점, I/O 병목 후보, 라이브러리 유지/교체 판단, 그리고 검증 계획을 한 곳에 정리한 작업 문서입니다.

대상 독자는 다음 리팩토링 작업을 실제로 착수할 메인테이너입니다.
목표는 “무엇을 먼저 바꿔야 하는지”, “무엇은 아직 바꾸면 안 되는지”, “각 변경을 어떻게 검증해야 하는지”를 코드 근거와 벤치마크 수치까지 포함해 남기는 것입니다.

## 진행 상태 (2026-03-17 업데이트)

- 완료:
  - P1 `memoryhttp` transport 튜닝
- 완료 검증:
  - `go test ./...`
  - `go test ./internal/memoryhttp -run '^$' -bench LoadContextTransport -benchmem -count=3`
- 다음 1순위:
  - P1 memory capture 소비 경로 병렬화
- 아직 미착수:
  - P1 `internal/memory/store.go` 핫패스 query shape 최적화
  - P2 경계 약화 지점 정리
  - P2 unconditional web search tool 부착 제거

## 현재 결론

- 이미 반영된 감사 후속 작업은 별도 문서 `docs/SECURITY_BOUNDARY_PERFORMANCE_AUDIT_20260317.md`에 정리되어 있습니다.
- `internal/memoryhttp/client.go`의 내부 HTTP transport 구성은 이번 세션에서 구현과 재검증까지 끝났습니다.
- 다음으로 바로 착수할 1순위 항목은 `internal/memoryapp/app.go` / `internal/memoryqueue/stream.go` 기반 memory capture 소비 경로 병렬화입니다.
- `internal/memory/store.go`는 현재 코드베이스에서 가장 유력한 “부분 교체 실험” 대상입니다. 다만 GORM 전체 제거가 아니라 `SearchCandidates`, `LoadRecords`, `Upsert` 같은 핫패스만 분리 측정하는 방식이 맞습니다.
- `internal/memoryqueue/stream.go`와 `internal/memoryapp/app.go` 조합은 현재 memory capture 소비를 사실상 단일 직렬 파이프라인으로 운영하고 있습니다. 처리량 문제는 이 경로에서 먼저 날 가능성이 큽니다.
- `internal/bot/service.go`, `internal/memory/service.go`, `internal/memory/store.go`에는 `any`, `*iris.Message`, `iris.SendOption` 같은 느슨한 경계가 남아 있습니다. 이 상태에서는 자체 구현과 라이브러리 교체 둘 다 blast radius가 커집니다.
- JSON 엔진으로 쓰는 `github.com/bytedance/sonic`은 현재 저장소의 대표 payload 기준으로 `encoding/json`보다 빠릅니다. 성능 목적 교체는 비추천입니다.

## 확인한 벤치마크 결과

실행 명령:

```bash
go test ./internal/json ./internal/memoryhttp -run '^$' -bench . -benchmem
go test ./internal/json -run '^$' -bench Representative -benchmem -count=3
go test ./internal/memoryhttp -run '^$' -bench LoadContextTransport -benchmem -count=5
```

관찰 결과:

- `memoryhttp` 기본 transport:
  - 약 `25.8 us/op`
  - 반복 측정 시 대략 `27.2-36.1 us/op`
  - 대략 `17.3-17.6 KB/op`
  - 대략 `142-143 allocs/op`
- `memoryhttp` 튜닝 transport:
  - 약 `11.1 us/op`
  - 반복 측정 시 대략 `12.1-13.0 us/op`
  - 대략 `11.0-11.2 KB/op`
  - 대략 `115-116 allocs/op`
- 대표 JSON payload 기준 `sonic`:
  - webhook unmarshal: 대략 `573-578 ns/op`
  - stdlib webhook unmarshal: 대략 `2867-2915 ns/op`
  - memory context unmarshal: 대략 `4732-4761 ns/op`
  - stdlib memory context unmarshal: 대략 `51249-51820 ns/op`
  - session history marshal: 대략 `4245-4454 ns/op`
  - stdlib session history marshal: 대략 `14095-14283 ns/op`
- memory context marshal은 `sonic`과 stdlib가 큰 차이 없이 비슷했습니다. 대략 `12.9-13.6 us/op` 범위였습니다.

이 수치만 놓고 보면:

- `memoryhttp` transport 튜닝은 실제 이득이 확인된 항목입니다.
- `sonic` 제거는 dependency reduction 목적이 아니면 정당화되기 어렵습니다.

구현 후 재검증:

실행 명령:

```bash
go test ./...
go test ./internal/memoryhttp -run '^$' -bench LoadContextTransport -benchmem -count=3
```

관찰 결과:

- `legacy_transport`:
  - 대략 `29.4-33.2 us/op`
  - 대략 `17.3-17.5 KB/op`
  - 대략 `142 allocs/op`
- 현재 기본 `default_transport`:
  - 대략 `10.6-11.2 us/op`
  - 대략 `11.0-11.1 KB/op`
  - 대략 `115 allocs/op`
- `explicit_tuned_transport`:
  - 대략 `11.0-11.4 us/op`
  - 대략 `11.0 KB/op`
  - 대략 `115 allocs/op`

정리하면:

- 현재 `memoryhttp.NewClient(...)`의 기본 transport는 기존 legacy baseline보다 분명히 빠릅니다.
- 현재 기본 transport는 benchmark 상 수동 tuned transport와 거의 같은 수준입니다.
- 전체 테스트 스위트 `go test ./...`도 통과했습니다.

## 우선순위별 리팩토링안

### 1. P1: `memoryhttp` transport 튜닝 (완료)

대상:

- `internal/memoryhttp/client.go`
- 호출부: `internal/app/app.go`

구현 전 상태:

- `memoryhttp.NewClient(...)`는 `http.Client{Timeout: timeout}`만 구성합니다.
- 반면 `internal/iris/client.go`와 `internal/cliproxy/client.go`는 `DialTimeout`, `ResponseHeaderTimeout`, `IdleConnTimeout`, connection pool 옵션까지 설정합니다.

이유:

- bot ↔ memory-service 호출은 ask 처리의 핵심 경로입니다.
- 새 벤치마크에서 transport 튜닝만으로 지연과 할당이 크게 줄었습니다.

완료된 변경:

- `memoryhttp.ClientOptions`에 아래 옵션을 추가합니다.
  - `DialTimeout`
  - `ResponseHeaderTimeout`
  - `IdleConnTimeout`
  - `MaxIdleConns`
  - `MaxIdleConnsPerHost`
- `http.Transport`를 명시적으로 구성합니다.
- `internal/config`와 `.env.example`에 `MEMORY_SERVICE_*` transport 설정을 추가합니다.
- `internal/app/app.go`에서 config 값을 넘겨주도록 연결합니다.
- benchmark는 `legacy_transport` baseline을 분리해, 현재 기본 transport와 수동 tuned transport를 같이 비교할 수 있게 유지합니다.

검증:

- `go test ./...` 통과
- `go test ./internal/memoryhttp -run '^$' -bench LoadContextTransport -benchmem -count=3` 통과
- 현재 기본 `default_transport`는 대략 `10.6-11.2 us/op`, `115 allocs/op` 수준입니다.
- 목표였던 `12-13 us/op`, `115-116 allocs/op` 근처 유지 조건은 충족했습니다.

### 2. P1: memory capture 소비 경로 병렬화

대상:

- `internal/memoryapp/app.go`
- `internal/memoryqueue/stream.go`
- `internal/memory/service.go`

현재 상태:

- `internal/memoryapp/app.go`는 consumer를 하나만 생성합니다.
- `internal/memoryqueue/stream.go`는 `processEntries(...)`에서 entry를 순차 처리합니다.
- 각 entry는 `memory.Service.Capture(...)`로 들어가 Gemini 추출, document embedding, Postgres upsert를 한 번에 수행합니다.

이유:

- 이 경로는 네트워크 I/O, DB I/O, retry/DLQ 비용이 동시에 걸리는 구간입니다.
- 처리량 병목이 생기면 backlog, retry, DLQ가 같이 증가할 가능성이 큽니다.

권장 변경:

- 1차로는 consumer 수를 config로 늘릴 수 있게 만듭니다.
- 2차로는 `ack-after-success` 의미를 유지하는 bounded worker 구조를 검토합니다.
- “읽기만 병렬”보다 “처리 완료 후 ack” 구조를 분리하는 편이 안전합니다.

검증:

- synthetic capture task 1,000건 이상을 기준으로 완료 시간과 backlog 감소 속도를 비교합니다.
- fake Gemini, fake store를 붙인 benchmark 또는 integration test를 추가합니다.

### 3. P1: `internal/memory/store.go` 핫패스 query shape 최적화

대상:

- `internal/memory/store.go`
- 특히 `Search`, `SearchCandidates`, `runSearchPlan`, `scanSearchRows`, `buildSearchResults`, `LoadRecords`

현재 상태:

- 매 요청마다 transaction을 열고 `SET LOCAL`로 HNSW 세션 값을 설정합니다.
- ANN 후보를 읽은 뒤 점수를 Go에서 다시 계산하고 정렬합니다.
- `Search`는 최종 hydration을 위해 추가 DB 조회를 한 번 더 수행합니다.

이유:

- 이 경로는 ask 처리의 핵심 retrieval 경로입니다.
- 현재 구조는 DB I/O와 DB 밖 CPU/할당이 같이 들어갑니다.

권장 변경:

- 1차로는 SQL projection에서 `final_score` 계산과 `ORDER BY ... LIMIT k`까지 가능한지 검토합니다.
- 2차로는 `SearchCandidates`, `LoadRecords`, `Upsert` 세 경로만 raw SQL 또는 `database/sql`/`pgx` 프로토타입으로 분리 비교합니다.
- bootstrap, admin, migration까지 한 번에 GORM 밖으로 빼지 않습니다.

검증:

- 실제 dataset으로 `EXPLAIN ANALYZE`를 확인합니다.
- 최소 비교 항목:
  - DB round-trip 수
  - rows scanned
  - p50 / p95 latency
  - alloc/op

### 4. P2: 경계 약화 지점 정리

대상:

- `internal/bot/service.go`
- `internal/memory/service.go`
- `internal/memory/store.go`

현재 상태:

- `bot.Service`는 `*iris.Message`를 입력으로 받고 `iris.SendOption`을 직접 조합합니다.
- `memory.Service`와 `memory.Store`는 `any` 기반 입력을 런타임 type switch로 해석합니다.
- 선택적 metrics 주입도 `any` + type assertion 조합입니다.

이유:

- 컴파일 타임 경계가 약해지고, 교체 범위가 넓어집니다.
- transport-neutral 포트와 typed option이 없는 상태에서는 자체 구현이나 라이브러리 교체가 모두 비싸집니다.

권장 변경:

- `bot`은 transport-neutral DTO와 reply command를 받는 포트로 좁힙니다.
- `memory.Store`와 `memory.Service`는 `SearchOptions`, `UpsertInput`, `Options`를 시그니처에 직접 노출합니다.
- metrics는 no-op 구현을 포함한 명시 인터페이스로 바꿉니다.

검증:

- public 생성자와 호출부가 컴파일 타임에 타입 검사를 받는지 확인합니다.
- 기존 테스트를 유지한 채, transport adapter와 service 테스트 경계를 더 작게 분리할 수 있는지 확인합니다.

### 5. P2: unconditional web search tool 부착 제거

대상:

- `internal/cliproxy/client.go`
- 호출부: `internal/bot/service.go`

현재 상태:

- 모든 completion 요청에 `responses.WebSearchToolParam`이 붙습니다.

이유:

- 실제 외부 검색 호출이 항상 일어나는지는 별도 관측이 필요합니다.
- 하지만 최소한 모든 요청 payload가 더 무거워지고, latency/cost/privacy 리스크가 기본 경로에 붙습니다.

권장 변경:

- `CompletionRequest`에 `AllowWebSearch` 같은 명시 플래그를 추가합니다.
- 기본값은 off로 두고, 필요한 요청만 opt-in 하도록 바꿉니다.

검증:

- tool attached 비율과 실제 tool invocation 비율을 로그나 provider telemetry로 먼저 확인합니다.
- 같은 prompt 집합에서 tool on/off latency를 비교합니다.

## 라이브러리 유지/교체 판단

### 유지가 맞는 항목

`github.com/bytedance/sonic`

- 현재 저장소 payload 기준으로 충분히 빠릅니다.
- 당장 바꿀 이유가 없습니다.
- 대신 `internal/json` 하나에 global policy를 묶어 둔 설계는 분리하는 편이 좋습니다.

`gorm.io/gorm` + `gorm.io/driver/postgres`

- 전면 교체는 범위가 너무 큽니다.
- 현재는 “핫패스 일부 분리 측정”만 정당화됩니다.

`github.com/pgvector/pgvector-go`

- 사용 범위가 얇습니다.
- 교체 이득보다 유지 비용이 낮습니다.

`github.com/openai/openai-go/v3`, `google.golang.org/genai`

- 외부 API 호출 시간이 지배적입니다.
- 직접 HTTP 재구현으로 얻을 수 있는 로컬 근거는 현재 없습니다.

### 제거 또는 자체 구현 후보

`github.com/go-playground/validator/v10`

- 현재 쓰는 규칙이 `required`, `max` 수준이라 stdlib 수동 검사로 충분한 구간이 있습니다.
- 주 대상은 `internal/iris/webhook.go`, `internal/admin/handler.go`, `internal/memoryhttp/handler.go`입니다.

`github.com/alitto/pond/v2`

- 현재 쓰는 기능은 bounded queue + non-blocking submit 정도입니다.
- buffered channel + worker goroutine으로 자체 구현 가능한 패턴입니다.
- 단, 제거 이유는 dependency 감소와 의미 명확화이지 성능 향상 근거는 아직 없습니다.

`github.com/cenkalti/backoff/v5`

- 현재 `internal/iris/client.go`의 짧은 readiness ping 재시도 한 곳이 핵심 사용처입니다.
- 3회 고정 재시도 정도는 local helper로 충분합니다.

`github.com/sony/gobreaker/v2`

- `internal/cliproxy/client.go` 한 곳의 선택적 기능입니다.
- 유지해도 큰 문제는 없고, 줄이려면 마지막에 줄이는 편이 맞습니다.

## 지금 바꾸면 안 되는 것

- `sonic`을 stdlib로 되돌리는 작업
- GORM 전체 제거
- Gemini/OpenAI SDK를 직접 HTTP 호출로 재작성하는 작업
- 실제 성능 검증 없이 “라이브러리 교체로 빨라질 것”이라고 가정하는 작업

## 검증 계획

### 공통 원칙

- 정적 추정만으로 완료를 주장하지 않습니다.
- 변경 전/후 같은 명령과 같은 입력으로 비교합니다.
- 가능하면 작은 focused benchmark를 먼저 만들고, 그 다음 integration 수준으로 올립니다.

### 항목별 검증

`memoryhttp` transport

- 구현 완료. 회귀 확인용 명령으로 유지합니다.
- `go test ./internal/memoryhttp -run '^$' -bench LoadContextTransport -benchmem -count=5`

memory store hot path

- representative dataset 준비
- `SearchCandidates` / `Search` 기준 microbenchmark
- Postgres `EXPLAIN ANALYZE`

capture consumer 병렬화

- fake Gemini + fake store 기반 throughput benchmark
- synthetic task queue integration test

validator / pond / backoff 제거

- 기존 테스트 유지
- behavior parity 확인
- dependency 감소 외 실성능 이득은 별도 수치가 없으면 주장하지 않음

## 즉시 착수 순서

1. `internal/memoryapp/app.go` / `internal/memoryqueue/stream.go` capture consumer 병렬화 프로토타입 작성
2. fake Gemini + fake store 기반 throughput benchmark 또는 integration test 추가
3. `internal/memory/store.go` 핫패스에 대해 `EXPLAIN ANALYZE`와 microbenchmark 추가
4. `any` / transport coupling 제거로 경계 정리
5. `internal/cliproxy/client.go` web search tool opt-in화
6. 그 다음에만 validator / pond / backoff 자체 구현 여부를 결정

## 참고 근거

- 기존 감사 문서: `docs/SECURITY_BOUNDARY_PERFORMANCE_AUDIT_20260317.md`
- 구현 개요: `docs/IMPLEMENTATION.md`
- 새 벤치마크:
  - `internal/json/json_benchmark_test.go`
  - `internal/memoryhttp/client_benchmark_test.go`
