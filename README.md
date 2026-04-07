# chat-bot-go-kakao

Iris webhook 기반 카카오 챗봇. `bot-webhook`(답변 생성)과 `memory-service`(장기 메모리 인덱싱/검색)로 구성된 Go 서비스입니다.

## 아키텍처

```
KakaoTalk -> Iris webhook (POST /webhook/iris) -> bot-webhook
  +- X-Iris-Token 검증 + 메시지 중복 제거 (Valkey)
  +- 명령 파싱: !질문, !리셋, !관리자
  +- 세션(Valkey) + 장기 메모리(memory-service) 로드
  +- 보안 가드(YAML rulepack) -> 프롬프트 조립 -> CLIProxy 답변 생성
  +- Iris /reply 응답 -> 세션 저장 -> Valkey Stream 캡처
  +- memory-service: Stream XREAD -> Gemini embed/extract -> pgvector upsert
```

### 핵심 구성요소

| 구성요소 | 기술 |
|---------|------|
| 답변 생성 | CLIProxy (OpenAI 호환) |
| 세션 / 캡처 큐 | Valkey (Stream + DLQ) |
| 장기 메모리 | Gemini API + PostgreSQL (pgvector, native SQL via pgx) |
| 보안 가드 | YAML rulepack (`configs/rulepacks/`) |
| JSON 처리 | sonic |

## 빠른 시작

### 로컬

```bash
cp .env.example .env   # 값 입력
docker compose up -d valkey postgres
go run ./cmd/memory-migrate
go run ./cmd/bot
go run ./cmd/memory-service
```

### Docker

```bash
docker compose up --build
```

### chatbotgo lane

```bash
CHATBOTGO_UID="$(id -u)" CHATBOTGO_GID="$(id -g)" docker compose -f docker-compose.chatbotgo.yml up -d --build
./scripts/chatbotgo-redeploy.sh              # 빌드 + 재시작 + 헬스체크
./scripts/chatbotgo-redeploy.sh --no-build   # 재시작만
./scripts/chatbotgo-redeploy.sh --follow-logs
```

## 설정

모든 설정은 환경 변수 기반. `.env.example` 참조.

- 민감값은 `*_FILE` 방식 주입 지원 (예: `CLIPROXY_API_KEY_FILE`)
- lane 분리: `.env`(공통) + `.env.chatbotgo`(bot override) + `.env.chatbotgo.memory`(memory-service override)
- 운영 정본은 위 3개 env 파일이며, `.runlogs/*`는 진단/복사용 출력일 뿐 런타임 SSOT로 취급하지 않습니다.
- 운영 기준으로 `IRIS_BASE_URL`, `IRIS_WEBHOOK_TOKEN`, `IRIS_BOT_TOKEN`을 명시적으로 설정합니다.
- `IRIS_WEBHOOK_TOKEN`은 Iris -> chatbotgo inbound webhook 인증용입니다.
- `IRIS_BOT_TOKEN`은 chatbotgo -> Iris `/reply` HMAC 서명용입니다.
- `IRIS_WEBHOOK_TOKEN`과 `IRIS_BOT_TOKEN`은 역할상 다르며, 같은 값을 쓰더라도 둘 다 명시적으로 설정하는 것을 기준으로 합니다.
- 이미지 생성 한도 정책은 `IMAGE_QUOTA_DAILY`, `IMAGE_QUOTA_FAIL_OPEN`, `IMAGE_QUOTA_EXEMPT_ROOM_IDS`로 제어하며, quota를 켤 때는 `DATABASE_URL`을 함께 설정해야 합니다.

## 명령어

| 명령 | 설명 |
|------|------|
| `go run ./cmd/memory-migrate` | memory store schema/pgvector 명시적 migration |
| `!질문 <내용>` | 답변 생성 |
| `!세션` / `!세션 <번호>` / `!세션 새로` / `!세션 삭제 <번호>` | 세션 목록 조회, 전환, 새 세션 시작, 삭제 |
| `!모델` / `!모델 <모델명>` / `!모델 리셋` | 사용자 전역 모델 설정 조회, 변경, 초기화 |
| `!온도 <값>` / `!온도 리셋` | 사용자 전역 응답 성향 조회, 초기화 |
| `!리셋` | 현재 세션 초기화 |
| `!관리자 상태` | 봇 상태 조회 (admin room 전용) |
| `!관리자 세션` / `세션리셋` | 세션 조회/초기화 |
| `!관리자 메모리` / `메모리삭제` | 장기 메모리 관리 |
| `!관리자 dlq` / `dlq재시도` | DLQ 관리 |

## 개발

```bash
# 빌드 (vet + lint + build)
./scripts/build-go-binaries.sh

# 테스트
go test ./...

# pre-commit hook 설치
./scripts/install-githooks.sh

# Live E2E (외부 서비스 필요)
CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration
```

## 엔드포인트

| 경로 | 설명 |
|------|------|
| `POST /webhook/iris` | 인바운드 webhook |
| `GET /health` | 헬스체크 |
| `GET /ready` | 의존성 포함 준비 상태 |
| `GET /metrics` | Prometheus 메트릭 |
| `/admin/*` | 관리자 API (`ADMIN_ENABLED=true`) |
