# 구현 문서: chat-bot-go-kakao

## 목적

이 서비스는 Iris를 통해 카카오톡 메시지를 수신하고, CLIProxy로 답변을 생성하며, Valkey와 PostgreSQL(pgvector)로 대화 문맥과 장기 메모리를 유지하는 독립형 Go 서비스입니다.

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
- 정확한 `!질문` / `!reset` / `!custom` 게이팅
- CLIProxy Chat Completions 연동
- Valkey 기반 세션 기억
- Gemini API 기반 메모리 추출
- Gemini Embedding 2 기반 query/document embedding
- PostgreSQL + pgvector + GORM 기반 장기 메모리 저장/조회
- YAML rulepack 기반 보안 가드
- YAML 기반 메시지/프롬프트 템플릿
- Prometheus text format 메트릭
- 선택형 OpenTelemetry OTLP gRPC trace exporter
- 선택형 관리자 API (`/admin/status`, `/admin/audit`, `/admin/sessions`, `/admin/sessions/reset`, `/admin/custom-prompt`, `/admin/memories`, `/admin/memories/migrate-scope`)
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
Go bot
  ├─ X-Iris-Token 검증
  ├─ Content-Type / body size / payload validation
  ├─ X-Iris-Message-Id dedup
  ├─ room/thread 기준 striped queue
  ├─ exact bot command 파싱
  ├─ reset/custom 명령은 즉시 처리
  ├─ ask 명령만 YAML rulepack 가드 검사
  ├─ Valkey 세션/커스텀 설정 로드 (병렬)
  ├─ Gemini query embedding
  ├─ pgvector DB-native 최근접 검색 → memory IDs
  ├─ memory detail fetch
  ├─ prompt composition
  ├─ final non-system prompt bundle 재검증
  ├─ CLIProxy Chat Completions 답변 생성
  ├─ generated answer 재검증
  ├─ Iris /reply
  ├─ Valkey 세션 저장
  └─ memory capture coordination을 통한 비동기 메모리 추출/검증/임베딩/upsert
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
- regex / phrase 기반 프롬프트 가드
- normalization + cache + singleflight

### `internal/messageprovider`

- YAML 메시지 템플릿 로더
- `{key}` 파라미터 치환

### `internal/prompt`

- 프롬프트 템플릿 렌더러
- 정적 시스템 프롬프트 검증

### `internal/iris`

- Iris wire contract
- `/reply` 클라이언트
- webhook 인증 / dedup / queue / worker 처리

### `internal/bot`

- `!질문` / `!reset` / `!custom` 파싱
- ask / reset / custom 분기 처리
- ask 명령의 guard → session → memory → CLIProxy → reply 흐름 조합
- prompt composition / memory capture coordination 경계를 중심으로 오케스트레이션과 검증 분리

### `internal/session`

- Valkey 세션 기억 저장/로드
- 세션 리셋
- userID 기준 사용자 커스텀 지시사항 저장/조회

### `internal/memory`

- 장기 메모리 저장/조회
- pgvector + GORM persistence
- DB-native 벡터 최근접 검색
- 인덱서 LLM candidate 저장 전 검증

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
- `!reset`
- `!custom show`
- `!custom set <개인 지시사항>`
- `!custom clear`

동작:

- `!질문 질문` → 질문 처리
- `!질문` → 전체 사용법 메시지 반환
- `!reset` → 현재 `room + thread + user` 세션 초기화
- `!custom show` → 현재 user 기준 개인 설정 확인
- `!custom set ...` → 현재 user 기준 개인 지시사항 저장
- `!custom clear` → 현재 user 기준 개인 지시사항 삭제

무시:

- `!질문질문`
- `!resetnow`
- `!ASK 질문`
- ` !질문 질문`
- 일반 대화

관련 파일: `internal/bot/parser.go`, `internal/bot/parser_test.go`

---

## 운영 및 검증 포인트

- 인바운드 인증 헤더: `X-Iris-Token`
- 아웃바운드 Iris 응답 헤더: `X-Bot-Token`
- 중복 webhook은 `X-Iris-Message-Id` 기준으로 dedup
- webhook body는 `WEBHOOK_MAX_BODY_BYTES` 상한과 validator 기반 필수 필드 검증을 거침
- prompt는 가드를 먼저 통과해야 함
- 장기 메모리는 relevance / importance / freshness를 함께 고려
- 메모리 후보는 저장 전 가드 검증을 거치며, 최종 prompt bundle과 생성 answer도 재검증됨
- 메모리 인덱싱은 `MEMORY_INDEX_WORKERS` / `MEMORY_INDEX_QUEUE_SIZE`로 제한된 background queue에서 처리됨
- `/metrics`는 webhook/`!질문` 주요 분기 카운터를 Prometheus text format으로 노출
- `GET /admin/metrics`는 `X-Admin-Token` + admin user 검증 뒤 내부 메트릭을 노출
- opt-in live integration E2E는 `CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration` 형태로 실행 가능

---

## 관련 파일

- `README.md`
- `internal/bot/service.go`
- `internal/bot/prompt_composer.go`
- `internal/bot/memory_capture_coordinator.go`
- `internal/bot/prompt_composer_test.go`
- `internal/bot/service_test.go`
- `internal/iris/webhook_test.go`
