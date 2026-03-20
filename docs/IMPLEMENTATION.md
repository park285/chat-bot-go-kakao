# 구현 문서: chat-bot-go-kakao

## 목적

이 저장소는 Iris webhook을 처리하는 `bot-webhook`과, PostgreSQL(pgvector) 기반 장기 메모리를 담당하는 `memory-service`로 분리된 Go 서비스입니다.

핵심 설계 포인트:

1. 보안 정책을 `configs/rulepacks` 기반 YAML rulepack으로 외부화
2. 사용자 메시지와 프롬프트를 파일 기반 템플릿으로 외부화
3. 메모리 검색을 PostgreSQL + pgvector 기반 DB-native 최근접 검색으로 구성
4. bot orchestration을 prompt composition / memory capture coordination 경계로 분리해 검증 가능성을 유지

---

## 구현 범위

구현된 범위:

- Iris webhook 서버
- Iris `/reply` 호출 클라이언트
- 정확한 `!질문` / `!리셋` 게이팅
- CLIProxy Chat Completions 연동
- Valkey 기반 세션 기억
- Gemini API 기반 메모리 추출
- Gemini Embedding 2 기반 query/document embedding
- PostgreSQL + pgvector + GORM 기반 장기 메모리 저장/조회
- bot ↔ memory-service HTTP context 조회
- Valkey Stream 기반 durable capture queue + retry/DLQ
- 홀로라이브 공식 프로필 corpus import 및 별도 knowledge retrieval
- YAML rulepack 기반 보안 가드
- YAML 기반 메시지/프롬프트 템플릿
- Prometheus text format 메트릭
- 선택형 OpenTelemetry OTLP gRPC trace exporter
- 선택형 bot admin API (`/admin/status`, `/admin/audit`, `/admin/sessions`, `/admin/sessions/reset`, `/admin/metrics`)
- 선택형 memory-service admin API (`/admin/status`, `/admin/audit`, `/admin/memories`, `/admin/memories/migrate-scope`, `/admin/capture-dlq`, `/admin/capture-dlq/requeue`)
- `/admin/audit` 응답은 raw row 대신 `action/adminUserId/createdAt/target/details` 중심으로 정규화
- `/admin/audit` 응답은 paging 정보로 `returnedCount`, `totalCount`, `hasMore`를 함께 제공
- `/admin/audit` 응답은 `cursor` 입력 시 `nextCursor`를 함께 제공하는 cursor pagination도 지원
- `/admin/sessions` 응답은 기존 `turnCount`를 유지하면서 `totalCount`를 함께 제공
- validator/v10 기반 payload 검증
- pond worker pool 기반 bounded memory indexing
- background indexing rate limiter
- CLIProxy circuit breaker / Iris ping retry
- sonic 기반 JSON wrapper
- Dockerfile / compose / env example / README

구현하지 않은 범위:

- 일반 대화형(always-on) 반응

---

## 런타임 아키텍처

```text
KakaoTalk
  ↓
Iris
  ↓  POST /webhook/iris
bot-webhook
  ├─ X-Iris-Token 검증
  ├─ exact bot command 파싱
  ├─ Valkey 세션 로드
  ├─ memory-service /internal/memory/context 조회
  ├─ prompt composition
  ├─ CLIProxy Chat Completions 답변 생성
  ├─ Iris /reply
  ├─ Valkey 세션 저장
  └─ Valkey Stream XADD → capture task

memory-service
  ├─ /internal/memory/context → personal/knowledge retrieval
  ├─ Valkey Stream consumer group (`MEMORY_CAPTURE_CONSUMER_COUNT`로 병렬 consumer 수 제어)
  ├─ 실패 시 retry / DLQ
  └─ Gemini 추출/임베딩 + pgvector upsert
```

---

## 주요 패키지 역할

### `cmd/bot/main.go`

- 엔트리포인트
- 설정 로드
- graceful shutdown

### `internal/app`

- 전체 의존성 조립
- Valkey / GORM / Gemini / CLIProxy / Iris wiring
- health/ready/metrics 라우트

### `internal/config`

- 환경 변수 로드 / 기본값 적용
- `.env` 및 `*_FILE` secret file 지원
- 런타임 설정 검증
- timeout / memory / webhook 파라미터 정규화

### `internal/security`

- YAML rulepack 로더
- hard block / score / dampener 기반 프롬프트 가드
- raw / norm / joined view 정규화 + plain / quote / code / config 세그먼트 평가
- cache + singleflight + rulepack lint

### `internal/messageprovider`

- YAML 메시지 템플릿 로더
- `{key}` 파라미터 치환

### `internal/prompt`

- 프롬프트 템플릿 렌더러
- 정적 시스템 프롬프트 검증

### `github.com/park285/iris-client-go/{client,webhook,dedup}`

- `client`: Iris wire contract, `/reply` 클라이언트, send option 제공
- `webhook`: webhook 인증 / dedup / queue / worker 처리
- `dedup`: Valkey 기반 webhook deduplicator
- Iris readiness probe(`GET /ready` → `GET /health` → `OPTIONS /reply`) fallback

### `internal/bot`

- `!질문` / `!리셋` 파싱
- ask / reset 분기 처리
- ask 명령의 guard → session → personal memory + hololive knowledge → CLIProxy → reply 흐름 조합
- prompt composition / memory capture coordination 경계를 중심으로 오케스트레이션과 검증 분리

### `internal/memoryhttp`

- bot ↔ memory-service 내부 HTTP contract
- `Authorization: Bearer <token>` 기반 context 조회

### `internal/memoryapp`

- memory-service 의존성 조립
- `/internal/memory/context`, `/admin/*`, `/health`, `/ready`, `/metrics` 라우트
- Valkey Stream consumer와 Postgres/Gemini wiring

### `internal/session`

- Valkey 세션 기억 저장/로드
- 세션 리셋

### `internal/memory`

- 장기 메모리 저장/조회
- pgvector + GORM persistence
- DB-native 벡터 최근접 검색
- 인덱서 LLM candidate 저장 전 검증
- 선택형 `ScopeOverride` 기반 corpus retrieval 재사용

### `internal/hololive`

- `official_profiles_ko.json` 로더
- import용 문서 정규화

### `internal/gemini`

- Gemini API 직접 호출
- 메모리 추출
- document/query embedding
- 외부 템플릿 기반 프롬프트 사용

### `internal/cliproxy`

- OpenAI Go SDK 기반 CLIProxy client
- OpenAI-compatible Chat Completions 사용

### `internal/observability`

- Prometheus text format 메트릭 수집/노출
- webhook / `!질문` 주요 분기 카운터 관리
- 선택형 OTLP gRPC trace exporter 초기화

---

## 명령 규칙

허용:

- `!질문 질문`
- `!질문`
- `!리셋`
- `!관리자 ...` (`ADMIN_ROOM_IDS` 방 + admin user role에서만)

동작:

- `!질문 질문` → 질문 처리
- `!질문` → 전체 사용법 메시지 반환
- `BANNED_USER_IDS`에 포함된 userId는 `!질문` 경로에서 회신 없이 무시
- `!리셋` → 현재 `room + thread + user` 세션 초기화
- `!관리자 ...`는 `!관리자` prefix만 허용하며, 비관리자 방/권한 부족 요청은 회신 없이 무시
- `!관리자 상태` → dependency/runtime 상태 요약
- `!관리자 감사` / `세션` / `세션리셋` → bot app admin 기능 재사용
- `!관리자 메모리` / `메모리삭제` / `메모리이관` / `dlq` / `dlq재시도` → memory-service admin endpoint 호출

무시:

- `!질문질문`
- `!리셋now`
- `!관리자상태`
- `!ASK 질문`
- ` !질문 질문`
- 일반 대화

관련 파일: `internal/bot/parser.go`, `internal/bot/parser_test.go`

---

## 운영 및 검증 포인트

- 표준 빌드 경로는 `scripts/build-go-binaries.sh`이며, 항상 `go vet ./...`와 `golangci-lint run`을 먼저 통과한 뒤 `cmd/*` 바이너리를 생성함
- `Dockerfile`과 `scripts/chatbotgo-redeploy.sh`의 build 경로도 동일한 스크립트를 사용하므로, vet/lint 실패 시 이미지 빌드와 재배포가 중단됨
- `docker-compose.chatbotgo.yml`는 두 서비스 모두 `LOG_DIR=/app/logs`를 직접 주입해 bind mount 경로와 logger 출력 경로를 일치시킴
- 인바운드 인증 헤더: `X-Iris-Token`
- 아웃바운드 Iris 응답 헤더: `X-Bot-Token`
- `.env.example`의 `http://...`, `IRIS_TRANSPORT=h2c`, `DATABASE_URL ... sslmode=disable` 값은 로컬 개발 기준 예시임
- 운영에서는 TLS 종료 또는 신뢰 가능한 사설망 경계를 먼저 정하고, 외부 구간에는 `https://...` 와 DB TLS를 우선 적용
- 중복 webhook은 `X-Iris-Message-Id` 기준으로 dedup
- webhook body는 `WEBHOOK_MAX_BODY_BYTES` 상한과 validator 기반 필수 필드 검증을 거침
- 서버 socket timeout은 `HTTP_READ_HEADER_TIMEOUT`, `HTTP_READ_TIMEOUT`, `HTTP_WRITE_TIMEOUT`, `HTTP_IDLE_TIMEOUT`, `HTTP_SHUTDOWN_TIMEOUT`로 분리 제어
- prompt는 가드를 먼저 통과해야 함
- 장기 메모리는 relevance / importance / freshness를 함께 고려
- 홀로라이브 corpus는 personal memory와 별도 knowledge block으로 주입되어 출처 성격을 구분함
- 메모리 후보는 저장 전 가드 검증을 거치며, 최종 prompt bundle과 생성 answer도 재검증됨
- 메모리 인덱싱은 `MEMORY_INDEX_WORKERS` / `MEMORY_INDEX_QUEUE_SIZE`로 제한된 background queue에서 처리됨
- bot `/ready`는 Valkey / memory-service / Iris를 확인하지만 응답에는 `status`만 노출함
- memory-service `/ready`는 Valkey / Postgres를 확인하고 `dependencies`를 함께 반환함
- `/metrics`는 metrics runtime이 켜져 있을 때만 생성되며, public 노출은 `METRICS_PUBLIC_ENABLED`로 제어됨
- `GET /admin/metrics`는 bot app에서만 `X-Admin-Token` + admin user 검증 뒤 내부 메트릭을 노출
- memory-service admin endpoint는 메모리 조회/삭제/이관 외에 capture DLQ 조회/재시도도 제공함
- opt-in live integration E2E는 `CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration` 형태로 실행 가능

---

## 관련 파일

- `README.md`
- `internal/bot/service.go`
- `internal/bot/prompt_composer.go`
- `internal/bot/memory_capture_coordinator.go`
- `internal/bot/prompt_composer_test.go`
- `internal/bot/service_test.go`
- `internal/memoryhttp/handler.go`
- `internal/memoryapp/app.go`
- `internal/memoryapp/admin.go`
- `internal/hololive/profiles.go`
- `cmd/import-hololive/main.go`
- `cmd/import-hololive-corpus/main.go`
- `internal/app/app.go`
- `internal/bot/iris_adapter.go`
