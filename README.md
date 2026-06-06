# chat-bot-go-kakao

Iris webhook 기반 카카오 챗봇. 답변 생성과 in-process 장기 메모리(`internal/agentmemory`)를 단일 `bot` 서비스가 담당하는 Go 서비스입니다.

## 아키텍처

```
KakaoTalk -> Iris webhook (POST /webhook/iris) -> bot
  +- X-Iris-Token 검증 + 메시지 중복 제거 (Valkey)
  +- 명령 파싱: !질문, !리셋, !관리자
  +- 세션(Valkey) + 장기 메모리(in-process agent memory, PostgreSQL) 로드
  +- 보안 가드(YAML rulepack) -> 프롬프트 조립 -> CLIProxy 답변 생성
  +- Iris /reply 응답 -> 세션 저장 -> capture enqueue
  +- in-process capture consumer: LLM extract -> memories 테이블 upsert (pg_trgm)
```

### 핵심 구성요소

| 구성요소 | 기술 |
|---------|------|
| 답변 생성 | CLIProxy (OpenAI 호환) |
| 세션 | Valkey |
| 캡처 | in-process async worker (외부 큐 없음) |
| 장기 메모리 | in-process agent memory (PostgreSQL `memories` 테이블 + pg_trgm, native SQL via pgx) |
| 보안 가드 | YAML rulepack (`configs/rulepacks/`) |
| JSON 처리 | sonic |

## 빠른 시작

### 로컬

```bash
cp .env.example .env   # 값 입력
docker compose -f deploy/compose/infra.yml up -d valkey postgres
CHATBOTGO_LOAD_DOTENV=true go run ./cmd/db-migrate
CHATBOTGO_LOAD_DOTENV=true go run ./cmd/bot
```

### Docker

```bash
docker compose -f deploy/compose/infra.yml up --build
```

### chatbotgo lane

```bash
CHATBOTGO_UID="$(id -u)" CHATBOTGO_GID="$(id -g)" docker compose -f deploy/compose/chatbotgo.yml up -d --build
./scripts/chatbotgo-redeploy.sh              # 빌드 + 재시작 + 헬스체크
./scripts/chatbotgo-redeploy.sh --no-build   # 재시작만
./scripts/chatbotgo-redeploy.sh --follow-logs
```

## 설정

모든 설정은 환경 변수 기반입니다. 로컬 개발 예시는 `.env.example`을 참조합니다.

- 민감값은 `*_FILE` 방식 주입 지원 (예: `CLIPROXY_API_KEY_FILE`)
- 기본 채팅 모델은 `gpt-5.5`이며, 채팅 모델은 CLIProxy가 노출하는 alias를 그대로 사용합니다.
  예를 들어 CLIProxy가 `kimi-k2.6`을 노출하면 `SESSION_ALLOWED_MODELS`에 `kimi-k2.6`을 추가한 뒤 `!모델 kimi-k2.6`으로 선택할 수 있습니다.
- 사용자 명령 alias로 `gpt5.5`, `5.5`, `gpt55`, `kimi2.6`, `kimi26`, `k26`, `kimi`를 지원합니다.
- 로컬 `.env` 로딩은 기본 비활성화이며, 필요할 때 `CHATBOTGO_LOAD_DOTENV=true`로 명시 opt-in합니다.
- 운영 runtime input은 OpenBao Agent가 렌더한 `/run/chatbotgo/common.env`와 `/run/chatbotgo/bot.env`입니다.
- `.runlogs/*`는 진단/복사용 출력일 뿐 런타임 SSOT로 취급하지 않습니다.
- 운영 기준으로 `IRIS_BASE_URL`, `IRIS_WEBHOOK_TOKEN`, `IRIS_BOT_TOKEN`을 명시적으로 설정합니다.
- `IRIS_WEBHOOK_TOKEN`은 Iris -> chatbotgo inbound webhook 인증용입니다.
- `IRIS_BOT_TOKEN`은 chatbotgo -> Iris `/reply` HMAC 서명용입니다.
- `IRIS_WEBHOOK_TOKEN`과 `IRIS_BOT_TOKEN`은 역할상 다르며, 같은 값을 쓰더라도 둘 다 명시적으로 설정하는 것을 기준으로 합니다.
- `!그림` 이미지 backend는 `IMAGE_BACKENDS` 순서로 선택합니다. 기본값은 기존 경로를 유지하는 `cliproxy,gemini_api,gemini_vertex`입니다.
- 로컬 `ima2-gen` OAuth 서버를 우선 사용하려면 Docker host에서 `ima2 serve`를 띄운 뒤 bot env에 `IMAGE_BACKENDS=ima2,cliproxy,gemini_api,gemini_vertex`, `IMA2_SERVER_URL=http://host.docker.internal:33331`을 설정합니다.
- 이미지 생성 한도 정책은 `IMAGE_QUOTA_DAILY`, `IMAGE_QUOTA_FAIL_OPEN`, `IMAGE_QUOTA_EXEMPT_ROOM_IDS`로 제어하며, quota를 켤 때는 `DATABASE_URL`을 함께 설정해야 합니다.

### CLIProxy 인증 갱신

CLIProxy upstream OAuth 세션이 만료되면, **이 저장소가 아니라 CLIProxyAPI가 실행 중인 호스트에서** 다시 로그인해야 합니다.

```bash
cd /path/to/cliproxyapi
./cli-proxy-api --config /path/to/config.yaml --codex-login --no-browser     # OpenAI / Codex
./cli-proxy-api --config /path/to/config.yaml --login            # Gemini
./cli-proxy-api --config /path/to/config.yaml --claude-login     # Claude
```

- 브라우저를 열 수 없는 환경이면 각 명령 뒤에 `--no-browser`를 붙여 로그인 URL만 출력할 수 있습니다.
- Gemini 기존 프로젝트를 재사용해야 하면 `--login --project_id <PROJECT_ID>`를 사용합니다.
- OAuth callback 기본 포트는 Codex `1455`, Gemini `8085`, Claude `54545`입니다.
- CLIProxyAPI는 `auth-dir` 변경을 hot reload 하므로 보통 **재로그인 후 서버 재시작이 필요 없습니다**.
- `kimi-k2.6`처럼 `openai-compatibility` / Moonshot API key로 붙인 모델은 OAuth 재로그인 대상이 아니며, 해당 경우는 CLIProxy 설정 파일의 upstream API key를 교체해야 합니다.
- 확인 예시:

```bash
curl -fsS -H 'Authorization: Bearer <CLIPROXY_API_KEY>' http://127.0.0.1:8787/v1/models
```

공식 참고 문서:

- Codex (OpenAI via OAuth): <https://help.router-for.me/configuration/provider/codex>
- Gemini CLI (Gemini via OAuth): <https://help.router-for.me/configuration/provider/gemini-cli>
- Claude Code: <https://help.router-for.me/configuration/provider/claude-code>
- Authentication Directory / Hot Reloading: <https://help.router-for.me/configuration/auth-dir>, <https://help.router-for.me/configuration/hot-reloading>

## 명령어

| 명령 | 설명 |
|------|------|
| `go run ./cmd/db-migrate` | 전체 schema(user_preferences/session_metadata/chat_summary_cursors/image_quota_usage/nickname_history/memories(pg_trgm)) 명시적 migration. bot 이미지에 동봉되어 redeploy마다 manifest를 재적용한다. `DATABASE_BOOTSTRAP_ENABLED`=false(prod 기본)일 때 서비스가 startup-DDL을 적용하지 않으므로 기동 전 실행한다 |
| `!도움` / `!도움 질문` | 질문/답변 도움말 |
| `!질문 <내용>` | 답변 생성 |
| `!세션` / `!세션 <번호>` / `!세션 새로` / `!세션 삭제 <번호>` | 세션 목록 조회, 전환, 새 세션 시작, 삭제 |
| `!모델` / `!모델 <모델명>` / `!모델 리셋` | 사용자 전역 모델 설정 조회, 변경, 초기화 |
| `!리셋` | 현재 세션 초기화 |
| `!관리자 상태` | 봇 상태 조회 (admin room 전용) |
| `!관리자 세션` / `세션리셋` | 세션 조회/초기화 |
| `!관리자 메모리` / `메모리삭제` | 장기 메모리 관리 |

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
| `GET /ready` | 상태 전용 준비 상태 |
| `GET /ready/runtime` | 운영 런타임 상태 |
| `GET /metrics` | 텍스트 카운터 |
| `/admin/*` | 관리자 API (`ADMIN_ENABLED=true`) |
