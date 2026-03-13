# chat-bot-go-kakao

Iris webhook을 통해 카카오 메시지를 받고, CLIProxy로 답변을 생성하며, Valkey와 PostgreSQL(pgvector)로 문맥과 장기 메모리를 유지하는 Go 챗봇입니다.

## 서비스 개요

- 인바운드 webhook: `POST /webhook/iris`
- 상태 확인: `GET /health`, `GET /ready`
- 운영 메트릭: `GET /metrics`
- 선택형 분산 추적: OTLP gRPC exporter
- 관리자 API: optional `/admin/*`
- 명령 규칙: **정확히 `!질문`, `!reset`, `!custom` 명령만 처리**
- 답변 생성: **CLIProxy + OpenAI Go SDK**
- 세션 기억 / 사용자 커스텀 설정: **Valkey**
- 장기 메모리: **Gemini API + PostgreSQL(pgvector + GORM, userID 기반 개인화 / room fallback)**
- webhook payload 검증: **validator/v10**
- 비동기 메모리 인덱싱: **pond worker pool**
- 메모리 검색: **semantic similarity + importance + freshness rerank**
- 보안 레이어: **`configs/rulepacks/*.yml` 기반 YAML 가드**
- 메시지/프롬프트 템플릿: **`configs/messages.ko.yml`, `configs/prompts.ko.yml`**
- 내부 경계 검증: **prompt composition / memory capture coordination 전용 테스트 유지**
- JSON 처리: **sonic**

구현 상세는 [`docs/IMPLEMENTATION.md`](docs/IMPLEMENTATION.md)에 정리되어 있습니다.

## 실행

### 로컬 실행

1. 환경 파일 생성

```bash
cp .env.example .env
```

2. `.env` 값 입력
   - Iris
   - CLIProxy
   - Gemini API
   - 민감값은 필요하면 `*_FILE`로도 주입 가능 (`ADMIN_TOKEN_FILE`, `IRIS_*_TOKEN_FILE`, `CLIPROXY_API_KEY_FILE`, `GEMINI_API_KEY_FILE`, `VALKEY_URL_FILE`, `DATABASE_URL_FILE`)
   - 로그는 `LOG_FORMAT=json|text`로 제어 가능하며 기본값은 `json`
   - 애플리케이션 로그는 기본적으로 현재 폴더의 `logs/bot.log`에도 기록되며, `LOG_DIR`, `LOG_FILE`로 변경 가능
   - 나머지 timeout / memory / webhook 튜닝 값은 `.env.example` 참고
   - 메모리 랭킹/recall 튜닝은 `MEMORY_SCORE_*`, `MEMORY_FRESHNESS_HALF_LIFE`, `MEMORY_SEARCH_CANDIDATE_MULTIPLIER`, `MEMORY_HNSW_*` 사용
   - DB pool / bootstrap 튜닝은 `DATABASE_*` 사용
   - 비동기 메모리 적재 튜닝은 `MEMORY_INDEX_WORKERS`, `MEMORY_INDEX_QUEUE_SIZE` 사용
   - outbound HTTP pool 튜닝은 `IRIS_*_IDLE_*`, `CLIPROXY_*_IDLE_*`, `CLIPROXY_*_TIMEOUT` 사용
   - `CLIPROXY_BASE_URL` 예시는 `http://172.17.0.1:8787/v1`
   - `CLIPROXY_API_KEY`는 실행 중인 CLIProxy의 `api-keys` 중 하나와 일치해야 함

3. 의존 서비스 실행

```bash
docker compose up -d valkey postgres
```

4. 애플리케이션 실행

```bash
go run ./cmd/bot
```

현재 작업 디렉터리의 `.env`는 실행 시 자동 로드됩니다.

보안 주의:
- `docker compose config`는 현재 `.env`의 실제 값을 펼쳐 보여줄 수 있습니다.
- 실제 운영 secret가 들어간 상태에서는 출력 공유/로그 저장에 주의하세요.
- 가능하면 token / API key / DB URL은 `*_FILE` 방식으로 주입하세요.
- 로그 파일은 기본적으로 `./logs/bot.log`에 append 됩니다.

### Docker 실행

```bash
docker compose up --build
```

같은 compose에서 secret file을 쓰려면:

```bash
mkdir -p secrets
# secrets/*.txt 채우기
docker compose up --build
```

## 검증

```bash
go build ./cmd/bot
go test ./...
```

## 운영 포인트

- 인바운드 인증 헤더: `X-Iris-Token`
- 아웃바운드 Iris 응답 헤더: `X-Bot-Token`
- 중복 webhook은 `X-Iris-Message-Id` 기준으로 dedup
- webhook body는 `WEBHOOK_MAX_BODY_BYTES` 상한과 validator 기반 필수 필드 검증을 거침
- prompt는 가드를 먼저 통과해야 함
- 가드 rulepack은 `GUARD_RULEPACKS_DIR` 아래 `.yml`/`.yaml` 파일 전체를 로드
- 장기 메모리는 한 턴에서 최대 3건까지 추출하고, relevance/importance/date 메타데이터와 함께 비신뢰 reference data로 주입됨
- 메모리 후보는 인덱서 LLM 출력 직후 저장 전 가드 검증을 거치며, 최종 prompt bundle과 생성 answer도 재검증됨
- 메모리 인덱싱은 `MEMORY_INDEX_WORKERS` / `MEMORY_INDEX_QUEUE_SIZE`로 제한된 background queue에서 처리됨
- 필요하면 `MEMORY_INDEX_RATE_LIMIT` / `MEMORY_INDEX_RATE_BURST`로 background indexing 시작 속도를 제한할 수 있음
- Postgres pool / bootstrap 정책은 `DATABASE_BOOTSTRAP_ENABLED`, `DATABASE_MAX_*`, `DATABASE_CONN_MAX_*`로 제어됨
- 준비 상태는 Valkey / Postgres / Iris 연결 가능 여부를 함께 확인
- `/metrics`는 webhook/`!질문` 주요 분기 카운터를 Prometheus text format으로 노출
- `METRICS_ENABLED=false`면 내부 카운터 수집 자체를 끄고 로그 중심으로 운영 가능
- public `/ready`는 `ready/degraded`만 반환하고, 상세 dependency 상태는 admin API에서 확인
- `METRICS_PUBLIC_ENABLED=false`면 public `/metrics`를 비활성화
- `GET /admin/metrics`는 `X-Admin-Token` + admin user 검증 뒤 내부 메트릭을 노출
- `OTEL_EXPORTER_OTLP_ENDPOINT`를 설정하면 `/webhook/iris` 요청을 OTLP gRPC trace로 내보냄
- `ADMIN_ENABLED=true`이면 `X-Admin-Token` + `X-Admin-User-Id` 기반 admin API가 활성화됨
- `ADMIN_USER_IDS`에 등록된 userId만 admin 권한을 가짐
- `ADMIN_USER_ROLES`로 userId별 권한 레벨(`viewer`, `operator`, `admin`)을 덮어쓸 수 있고, 미지정 userId는 기본적으로 `admin` 권한을 가짐
- `viewer`는 조회 전용, `operator`는 reset/삭제/개인화 변경 가능, `admin`은 scope migration까지 가능
- admin API는 다른 방(room)의 세션 조회/reset, 사용자 custom prompt 조회/설정/삭제, 장기 메모리 조회/삭제, legacy scope 마이그레이션을 지원
- `GET /admin/audit`로 admin 변경 작업(session reset, custom prompt 변경, memory 삭제/마이그레이션) 이력을 조회 가능
- `GET /admin/status`는 현재 요청한 admin의 `adminUserId`, `adminRole`도 함께 반환
- admin audit log는 `ADMIN_AUDIT_MAX_ENTRIES`, `ADMIN_AUDIT_RETENTION`으로 최대 건수/보존 기간을 제어
- `GET /admin/sessions`는 세션 원문 전체 대신 preview/길이/건수 중심으로 최소 응답만 반환
- `GET /admin/sessions`는 `limit`, `offset`, `since(RFC3339)`를 지원
- `GET /admin/audit`는 `limit`, `offset`, `since(RFC3339)`, `hasMore`를 지원하고 현재 요청한 admin의 `adminUserId`/`adminRole`도 함께 반환
- `GET /admin/audit`의 `since`는 `createdAt >= since` 기준이며 `limit`는 최대 200으로 clamp됨
- 손상된 admin audit row(잘못된 JSON/`createdAt`)는 조회 시 skip하여 나머지 정상 이력은 계속 반환
- `GET /admin/memories`는 raw body 대신 `bodyPreview`와 길이 중심으로 반환
- opt-in live integration E2E는 `CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration` 형태로 실행 가능
- 기본 trace 샘플링 비율은 `0.1`이며 `OTEL_TRACE_SAMPLE_RATIO`로 조정 가능
- CLIProxy breaker는 `CLIPROXY_BREAKER_*`로 조정 가능
- `/ready` dependency fan-out 결과는 `READY_CACHE_TTL` 동안 재사용됨

## 명령 예시

- `!질문 오늘 일정 정리해줘`
- `!reset`
- `!custom show`
- `!custom set 존댓말로 짧게 답해줘`
- `!custom clear`

명령 스코프:

- 세션 리셋: 현재 `room + thread + user`
- 사용자 커스텀 지시사항: 기본 `userID` 기준 개인화, `userID` 없을 때만 `room` fallback

장기 메모리 스코프:

- 기본: `userID` 기반 개인화 메모리
- fallback: `userID`가 없을 때만 `room` 단위

운영 주의:

- 기존 `room::user` scope 데이터는 새 `user::<userID>` scope로 자동 마이그레이션되지 않습니다.
