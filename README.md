# chat-bot-go-kakao

Iris webhook을 통해 카카오 메시지를 받고, CLIProxy로 답변을 생성하는 `bot-webhook`과 PostgreSQL(pgvector) 기반 장기 메모리를 담당하는 `memory-service`로 분리된 Go 챗봇입니다.

## 서비스 개요

- 인바운드 webhook: `POST /webhook/iris`
- 상태 확인: `GET /health`, `GET /ready`
- 운영 메트릭: `GET /metrics`
- 선택형 분산 추적: OTLP gRPC exporter
- 관리자 API: optional `/admin/*`
- 명령 규칙: 기본 `!질문`, `!리셋`, 선택형 admin room 전용 `!관리자 ...`만 허용
- 서비스 구성: **`bot-webhook` + `memory-service`**
- 답변 생성: **CLIProxy + OpenAI Go SDK**
- 세션 기억 / capture queue: **Valkey**
- 장기 메모리 저장/검색: **Gemini API + PostgreSQL(pgvector + GORM, userID 기반 개인화 / room fallback)**
- 선택형 홀로라이브 지식 RAG: **`major_events` import + 별도 knowledge block 주입**
- webhook payload 검증: **validator/v10**
- durable capture queue: **Valkey Stream + retry + DLQ**
- 비동기 메모리 인덱싱: **memory-service background consumer**
- 메모리 검색: **semantic similarity + importance + freshness rerank**
- 보안 레이어: **`configs/rulepacks/*.yml` 기반 YAML 가드** (`block/review/allow`, hard/soft/dampener)
- 메시지/프롬프트 템플릿: **`configs/messages.ko.yml`, `configs/prompts.ko.yml`**
- 내부 경계 검증: **prompt composition / memory capture coordination 전용 테스트 유지**
- JSON 처리: **sonic**

구현 상세는 [`docs/IMPLEMENTATION.md`](docs/IMPLEMENTATION.md)에 정리되어 있습니다.

## 실행

### 로컬 실행

1. 환경 파일 생성

```bash
cp .env.example .env
# 필요하면 .env.chatbotgo 파일을 직접 만들어 lane override 값을 넣으세요
```

2. `.env` 값 입력
   - `.env.example`의 `IRIS_BASE_URL`, `CLIPROXY_BASE_URL`, `DATABASE_URL` 기본값은 **로컬 개발 예시**입니다.
   - 운영에서는 `https://...` 또는 TLS 종료가 보장된 사설망 주소를 사용하고, Postgres도 `sslmode=require` 또는 `verify-full`을 우선 검토하세요.
   - Iris
   - CLIProxy
   - Gemini API
   - 민감값은 필요하면 `*_FILE`로도 주입 가능 (`ADMIN_TOKEN_FILE`, `IRIS_*_TOKEN_FILE`, `CLIPROXY_API_KEY_FILE`, `GEMINI_API_KEY_FILE`, `VALKEY_URL_FILE`, `DATABASE_URL_FILE`)
- 로그는 `LOG_FORMAT=json|text`로 제어 가능하며 기본값은 `json`
- 애플리케이션 로그는 기본적으로 현재 폴더의 `logs/bot.log`에도 기록되며, `LOG_DIR`, `LOG_FILE`로 변경 가능
- 나머지 timeout / memory / webhook 튜닝 값은 `.env.example` 참고
- 서버 레벨 timeout은 `HTTP_READ_HEADER_TIMEOUT`, `HTTP_READ_TIMEOUT`, `HTTP_WRITE_TIMEOUT`, `HTTP_IDLE_TIMEOUT`, `HTTP_SHUTDOWN_TIMEOUT`로 제어
- 메모리 랭킹/recall 튜닝은 `MEMORY_SCORE_*`, `MEMORY_FRESHNESS_HALF_LIFE`, `MEMORY_SEARCH_CANDIDATE_MULTIPLIER`, `MEMORY_HNSW_*` 사용
   - DB pool / bootstrap 튜닝은 `DATABASE_*` 사용
   - 비동기 메모리 적재 튜닝은 `MEMORY_INDEX_WORKERS`, `MEMORY_INDEX_QUEUE_SIZE` 사용
   - outbound HTTP pool 튜닝은 `IRIS_*_IDLE_*`, `CLIPROXY_*_IDLE_*`, `CLIPROXY_*_TIMEOUT` 사용
   - `CLIPROXY_BASE_URL` 예시는 `http://172.17.0.1:8787/v1`
   - `CLIPROXY_API_KEY`는 실행 중인 CLIProxy의 `api-keys` 중 하나와 일치해야 함
   - 홀로라이브 corpus를 같이 쓰려면 `HOLOLIVE_CORPUS_ENABLED=true` 설정 후 `HOLOLIVE_CORPUS_SCOPE`에 import scope를 맞춰주세요

3. `chatbotgo` 전용 lane이 필요하면 `.env.chatbotgo` 파일을 직접 생성하고 값 입력
   - `SERVER_PORT=31001`
   - `IRIS_BASE_URL=http://100.100.1.4:3000`
   - `IRIS_TRANSPORT=http1`
   - `IRIS_WEBHOOK_TOKEN`, `IRIS_BOT_TOKEN`
   - `LOG_FILE=bot-chatbotgo.log`
   - `VALKEY_URL=redis://host.docker.internal:6380/0`
   - `DATABASE_URL=postgres://postgres:postgres@host.docker.internal:5432/chatbot?sslmode=disable`
   - `MEMORY_SERVICE_BASE_URL=http://memory-service:30002`
   - `MEMORY_SERVICE_TOKEN`
   - `MEMORY_CAPTURE_STREAM_KEY=chatbot:memory:capture`
   - `.env`는 공통 설정, `.env.chatbotgo`는 `chatbotgo` lane override 용도

4. `memory-service`용 lane override가 필요하면 `.env.chatbotgo.memory` 파일을 직접 생성하고 값 입력
   - `LOG_FILE=memory-service-chatbotgo.log`
   - `VALKEY_URL=redis://host.docker.internal:6380/0`
   - `DATABASE_URL=postgres://postgres:postgres@host.docker.internal:5432/chatbot?sslmode=disable`
   - `MEMORY_SERVICE_TOKEN`
   - `MEMORY_CAPTURE_STREAM_KEY=chatbot:memory:capture`
   - `memory-service`는 bot과 별도 env 파일을 사용해 bot 전용 secret(`IRIS_*`, `CLIPROXY_*`)을 받지 않도록 구성

5. 로컬 실행에 필요한 의존 서비스만 기동

```bash
docker compose up -d valkey postgres
```

6. bot 실행

```bash
go run ./cmd/bot
```

7. memory-service 실행

```bash
go run ./cmd/memory-service
```

현재 작업 디렉터리의 `.env`는 실행 시 자동 로드됩니다.

주의:
- 위 절차는 bot과 `memory-service`를 둘 다 로컬 프로세스로 실행하는 흐름입니다.
- `docker compose up -d memory-service`를 같이 쓰면 로컬에서 띄운 `memory-service`와 역할이 겹치므로 둘 중 하나만 선택하세요.

보안 주의:
- `docker compose config`는 현재 `.env`의 실제 값을 펼쳐 보여줄 수 있습니다.
- 실제 운영 secret가 들어간 상태에서는 출력 공유/로그 저장에 주의하세요.
- 가능하면 token / API key / DB URL은 `*_FILE` 방식으로 주입하세요.
- 로그 파일은 기본적으로 `./logs/bot.log`에 append 됩니다.

### Docker 실행

```bash
docker compose up --build
```

기본 compose는 `bot`, `memory-service`, `valkey`, `postgres`를 한 번에 띄우며 모두 같은 `.env`를 사용합니다.
`docker-compose.chatbotgo.yml` lane은 두 서비스 모두 `LOG_DIR=/app/logs`를 compose에서 직접 고정하고, 파일명도 `bot-chatbotgo.log`, `memory-service-chatbotgo.log`로 강제합니다.

`Dockerfile` 빌드 단계는 항상 `scripts/build-go-binaries.sh`를 통해 `go vet ./...`와 `golangci-lint run`을 먼저 통과한 뒤 바이너리를 생성합니다.

### `chatbotgo` 전용 Docker 실행

`hololive`와 분리된 `chatbotgo` lane은 이 저장소의 전용 compose로 별도 운영합니다.
이 compose는 `bot-chatbotgo`와 `memory-service`를 함께 띄우고, 이미 호스트에 떠 있는 `valkey`(`6380`) / `postgres`(`5432`)를 재사용합니다.
또한 두 서비스의 lane override env를 분리해 `memory-service`에 bot 전용 secret이 주입되지 않도록 구성합니다.
또한 top-level compose project name을 분리해 기본 stack의 `valkey` / `postgres`를 orphan container로 오인하지 않도록 설정했습니다.

```bash
docker compose -f docker-compose.chatbotgo.yml up -d --build
```

주요 특징:
- `bot-chatbotgo`는 `31001:31001`으로 노출되고, `memory-service`는 compose 내부 네트워크에서 `memory-service:30002`로 연결
- 이미 떠 있는 이 repo의 `valkey`(`6380`) / `postgres`(`5432`)를 host-published port로 재사용
- `restart: unless-stopped`로 현재 작업 세션과 무관하게 유지
- `bot-chatbotgo`는 `.env` + `.env.chatbotgo`, `memory-service`는 `.env` + `.env.chatbotgo.memory`를 읽어 최소 권한으로 분리
- `bot-chatbotgo`는 `depends_on: memory-service`로 기동 순서를 보장
- healthcheck는 아직 없으므로 cold start 직후에는 `docker compose ... ps`, 각 서비스 로그, `curl /health`, 마지막으로 `curl /ready`까지 확인하는 것을 권장

운영 명령 예시:

```bash
docker compose -f docker-compose.chatbotgo.yml ps
docker compose -f docker-compose.chatbotgo.yml logs -f bot-chatbotgo
docker compose -f docker-compose.chatbotgo.yml logs -f memory-service
docker compose -f docker-compose.chatbotgo.yml down
```

저장소에 포함된 운영 스크립트:

```bash
./scripts/build-go-binaries.sh
./scripts/chatbotgo-redeploy.sh
./scripts/chatbotgo-redeploy.sh --no-build
./scripts/chatbotgo-redeploy.sh --follow-logs
```

- `./scripts/build-go-binaries.sh`는 표준 로컬 빌드 경로이며 항상 `go vet ./...` + `golangci-lint run` 뒤에 `bot`, `memory-service`, `import-hololive`, `import-hololive-corpus` 바이너리를 `bin/`에 생성
- 기본 동작은 `docker compose -f docker-compose.chatbotgo.yml up -d --build`
- 이후 `bot`의 `31001 /health`, `31001 /ready`, `memory-service`의 `30002 /health`, `30002 /ready`까지 확인
- 실패 시 `docker compose ps`와 최근 로그를 함께 출력
- 재배포 시 Docker 빌드도 동일하게 `scripts/build-go-binaries.sh`를 실행하므로, build 단계에서 vet/lint 실패가 나면 배포가 중단됨

## Git pre-commit 훅

커밋 전에 Go 품질 검사를 강제하려면 한 번만 아래를 실행하세요.

```bash
./scripts/install-githooks.sh
```

설치 후 `pre-commit` 훅은 기본적으로 다음을 실행합니다.

```bash
go vet ./...
go test ./...
golangci-lint run
```

- `go vet`와 `go test`는 전체 저장소 기준으로 항상 실행됩니다.
- pre-commit 훅은 이제 기본적으로 **full `golangci-lint`** 를 강제합니다.
- 필요하면 예외적으로 `CHATBOTGO_HOOK_LINT_MODE=patch git commit ...` 형태로 staged patch gate만 사용할 수 있습니다.
- GitHub Actions CI도 `.github/workflows/ci.yml`에서 `golangci-lint`(v2.11.3), canonical build gate(`./scripts/build-go-binaries.sh`), `go test ./...`를 강제합니다.

같은 compose에서 secret file을 쓰려면:

```bash
mkdir -p secrets
# secrets/*.txt 채우기
docker compose up --build
```

## 검증

```bash
./scripts/build-go-binaries.sh
go test ./...
```

- 표준 빌드는 `./scripts/build-go-binaries.sh`를 사용하세요.
- 이 스크립트는 항상 `go vet ./...` → `golangci-lint run` → `go build` 순서로 실행합니다.

## 홀로라이브 corpus import

현재 importer는 인접 `hololive-bot` 운영 데이터의 `major_events` 테이블을 읽어 `corpus::hololive` 같은 별도 scope로 적재합니다.

예시:

```bash
export HOLOLIVE_DATABASE_URL='postgres://...'
go run ./cmd/import-hololive-corpus \
  --source-dsn "$HOLOLIVE_DATABASE_URL" \
  --target-dsn "$DATABASE_URL" \
  --scope "corpus::hololive"
```

미리보기만 하려면:

```bash
go run ./cmd/import-hololive-corpus --source-dsn "$HOLOLIVE_DATABASE_URL" --dry-run
```

적재 후 `HOLOLIVE_CORPUS_ENABLED=true` 로 실행하면 `!질문` 처리 시 개인 장기 메모리와 별도로 홀로라이브 knowledge block도 함께 검색합니다.

## 운영 포인트

- 인바운드 인증 헤더: `X-Iris-Token`
- 아웃바운드 Iris 응답 헤더: `X-Bot-Token`
- `chatbotgo` 전용 lane은 `docker-compose.chatbotgo.yml` 로 별도 관리하는 것을 권장
- 중복 webhook은 `X-Iris-Message-Id` 기준으로 dedup
- webhook body는 `WEBHOOK_MAX_BODY_BYTES` 상한과 validator 기반 필수 필드 검증을 거침
- prompt는 가드를 먼저 통과해야 함
- 가드 rulepack은 `GUARD_RULEPACKS_DIR` 아래 `.yml`/`.yaml` 파일 전체를 로드하며, startup 시 YAML/regex lint를 함께 검증
- 장기 메모리 조회는 bot이 `memory-service`에 HTTP로 요청해 personal/knowledge block을 함께 받음
- 답변 후 capture는 bot이 Valkey Stream에 적재하고, `memory-service`가 재시도/DLQ 정책으로 비동기 처리함
- `HOLOLIVE_CORPUS_ENABLED=true` 이고 corpus가 적재되어 있으면 `HOLOLIVE_CORPUS_SCOPE` 도 함께 검색하여 별도 knowledge block으로 주입됨
- 메모리 후보는 인덱서 LLM 출력 직후 저장 전 가드 검증을 거치며, 최종 prompt bundle과 생성 answer도 재검증됨
- capture durable queue는 `MEMORY_CAPTURE_STREAM_KEY`, `MEMORY_CAPTURE_DLQ_STREAM_KEY`, `MEMORY_CAPTURE_CONSUMER_GROUP`, `MEMORY_CAPTURE_CONSUMER_COUNT`로 제어됨
- capture 재시도/DLQ 정책은 `MEMORY_CAPTURE_MAX_RETRIES`, `MEMORY_CAPTURE_CLAIM_IDLE`로 제어됨
- `MEMORY_CAPTURE_CONSUMER_COUNT`를 늘리면 memory-service가 같은 consumer group 안에서 여러 capture consumer를 병렬로 실행함
- 필요하면 `MEMORY_INDEX_RATE_LIMIT` / `MEMORY_INDEX_RATE_BURST`로 background indexing 시작 속도를 제한할 수 있음
- Postgres pool / bootstrap 정책은 `DATABASE_BOOTSTRAP_ENABLED`, `DATABASE_MAX_*`, `DATABASE_CONN_MAX_*`로 제어됨
- bot `/ready`는 Valkey / memory-service / Iris를 확인하지만 응답에는 `status`만 노출함
- bot의 Iris readiness probe는 `GET /ready`를 우선 사용하고, 필요하면 `GET /health`, `OPTIONS /reply`로 fallback 함
- memory-service `/ready`는 Valkey / Postgres를 확인하고 `dependencies` 필드를 함께 반환함
- `/metrics`는 webhook/`!질문` 주요 분기 카운터를 Prometheus text format으로 노출
- `METRICS_ENABLED=false`면 내부 카운터 수집 자체를 끄고 로그 중심으로 운영 가능
- bot의 public `/ready`는 `ready/degraded`만 반환하고, 상세 dependency 상태는 admin API에서 확인
- public `/metrics`는 `METRICS_ENABLED=true`일 때만 생성되며, `METRICS_PUBLIC_ENABLED=false`면 외부 노출을 끔
- `GET /admin/metrics`는 bot app에서만 열리며 `X-Admin-Token` + admin user 검증 뒤 내부 메트릭을 노출
- `OTEL_EXPORTER_OTLP_ENDPOINT`를 설정하면 `/webhook/iris` 요청을 OTLP gRPC trace로 내보냄
- `ADMIN_ENABLED=true`이면 `X-Admin-Token` + `X-Admin-User-Id` 기반 admin API가 활성화됨
- `ADMIN_USER_IDS`에 등록된 userId만 admin 권한을 가짐
- `ADMIN_USER_ROLES`로 userId별 권한 레벨(`viewer`, `operator`, `admin`)을 덮어쓸 수 있고, 미지정 userId는 기본적으로 `admin` 권한을 가짐
- `ADMIN_ROOM_IDS`에 등록된 roomId에서만 chat admin command(`!관리자 ...`)를 사용할 수 있음
- `BANNED_USER_IDS`에 등록된 userId는 일반 질문 경로(`!질문`)에서 회신하지 않음
- `viewer`는 조회 전용, `operator`는 reset/삭제 가능, `admin`은 scope migration까지 가능
- bot admin API는 다른 방(room)의 세션 조회/reset, 감사 로그, 상태/메트릭 조회를 지원
- memory-service admin API는 장기 메모리 조회/삭제, legacy scope 마이그레이션, capture DLQ 조회/재시도를 지원
- chat admin command는 `!관리자 상태`, `!관리자 감사`, `!관리자 세션`, `!관리자 세션리셋`, `!관리자 메모리`, `!관리자 메모리삭제`, `!관리자 메모리이관`, `!관리자 dlq`, `!관리자 dlq재시도`를 지원
- `GET /admin/audit`로 admin 변경 작업(session reset, memory 삭제/마이그레이션) 이력을 조회 가능
- `GET /admin/status`는 현재 요청한 admin의 `adminUserId`, `adminRole`도 함께 반환
- admin audit log는 `ADMIN_AUDIT_MAX_ENTRIES`, `ADMIN_AUDIT_RETENTION`으로 최대 건수/보존 기간을 제어
- `GET /admin/sessions`는 세션 원문 전체 대신 preview/길이/건수 중심으로 최소 응답만 반환
- `GET /admin/sessions`는 `limit`, `offset`, `since(RFC3339)`를 지원
- `GET /admin/sessions`는 기존 `turnCount` 호환을 유지하면서 `totalCount`도 함께 반환
- `GET /admin/audit`는 `limit`, `offset`, `since(RFC3339)`, `hasMore`를 지원하고 현재 요청한 admin의 `adminUserId`/`adminRole`도 함께 반환
- `GET /admin/audit`는 필터 적용 후 전체 건수인 `totalCount`도 함께 반환
- `GET /admin/audit`는 `cursor` 입력과 `nextCursor` 응답도 지원
- `GET /admin/audit`의 `since`는 `createdAt >= since` 기준이며 `limit`는 최대 200으로 clamp됨
- `GET /admin/audit`의 `items`는 raw row 대신 `{action, adminUserId, createdAt, target, details}` 형태로 정규화해 반환
- 손상된 admin audit row(잘못된 JSON/`createdAt`)는 조회 시 skip하여 나머지 정상 이력은 계속 반환
- `GET /admin/memories`는 raw body 대신 `bodyPreview`와 길이 중심으로 반환
- opt-in live integration E2E는 `CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration` 형태로 실행 가능
- 기본 trace 샘플링 비율은 `0.1`이며 `OTEL_TRACE_SAMPLE_RATIO`로 조정 가능
- CLIProxy breaker는 `CLIPROXY_BREAKER_*`로 조정 가능
- `/ready` dependency fan-out 결과는 `READY_CACHE_TTL` 동안 재사용됨

## 명령 예시

- `!질문 오늘 일정 정리해줘`
- `!리셋`
- `!관리자 상태`
- `!관리자 세션 roomId=room-1 userId=user-1 limit=5`
- `!관리자 메모리 userId=user-1 limit=10`

명령 스코프:

- 세션 리셋: 현재 `room + thread + user`

장기 메모리 스코프:

- 기본: `userID` 기반 개인화 메모리
- fallback: `userID`가 없을 때만 `room` 단위

운영 주의:

- 기존 `room::user` scope 데이터는 새 `user::<userID>` scope로 자동 마이그레이션되지 않습니다.
- `.env.example`에 들어 있는 `http://...`, `IRIS_TRANSPORT=h2c`, `sslmode=disable` 값은 로컬/개발 편의 예시입니다.
- 운영에서는 TLS 종료 지점과 실제 신뢰 경계를 명시하고, 평문 HTTP는 같은 호스트 또는 검증된 내부망에서만 사용하세요.
