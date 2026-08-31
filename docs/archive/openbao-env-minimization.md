# ChatBotGo OpenBao Env Minimization

> Historical document. OpenBao was retired on 2026-08-08. Do not use this file as an
> operational procedure. Current runtime ownership is defined by `AGENTS.md` and
> `docs/current/runbooks/designated-user-names.md`.

## Goal

ChatBotGo Kakao 운영에서 repo-local `.env`와 `.env.chatbotgo` 의존을 제거하고, OpenBao Agent가 렌더한 `/run/chatbotgo/*` 파일만 운영 runtime input으로 사용한다.

상위 historical 기록은 `/home/kapu/work/iris-stack/hololive-bot/docs/history/openbao/openbao-env-minimization.md`에 있다.

## Non-Goals

- Iris runtime env 변경.
- 앱이 OpenBao API를 직접 조회하는 file-less 구조.
- live OpenBao KV write.
- `openbao-agent-chatbotgo.service` restart.
- `bot-chatbotgo` recreate/redeploy.
- raw secret 값 출력.

## Baseline Issues (Phase 1 실행 전)

- `deploy/compose/chatbotgo.yml`이 repo-local `../../.env`와 `../../.env.chatbotgo`를 읽는다.
- `internal/config/load.go`가 `.env`를 process working directory에서 자동 로드한다.
- `scripts/chatbotgo-redeploy.sh`가 `$ROOT_DIR/.env.chatbotgo`를 전제로 endpoint 검증을 수행한다.
- `deploy/compose/chatbotgo.yml`이 `../../secrets:/run/secrets:ro`를 broad mount한다.

## Target Contract

Compose runtime env:

```yaml
env_file:
  - ${CHATBOTGO_COMMON_ENV_FILE:-/run/chatbotgo/common.env}
  - ${CHATBOTGO_BOT_ENV_FILE:-/run/chatbotgo/bot.env}
```

Certificate runtime files:

```yaml
volumes:
  - /run/chatbotgo/certs:/run/chatbotgo/certs:ro
```

Local development:

- `.env` loading is disabled by default.
- Local dotenv loading requires explicit opt-in, for example `CHATBOTGO_LOAD_DOTENV=true`.
- If needed, local dotenv path is explicit, for example `CHATBOTGO_DOTENV_PATH`.

Redeploy helper:

- Defaults to `/run/chatbotgo/common.env` and `/run/chatbotgo/bot.env`.
- Validates rendered env file readability and required key names without printing values:
  - `common.env`: `DATABASE_URL`, `IRIS_BASE_URL`, `IRIS_BOT_TOKEN`, `IRIS_WEBHOOK_TOKEN`, `VALKEY_URL`
  - `bot.env`: `DATABASE_URL`, `IRIS_BASE_URL`, `IRIS_BOT_TOKEN`, `IRIS_WEBHOOK_TOKEN`, `SERVER_PORT`, `VALKEY_URL`
- Iris webhooks always require HMAC. `IRIS_WEBHOOK_REQUIRE_HMAC=false` is a retired rollout override and fails startup validation.
- Does not require `$ROOT_DIR/.env.chatbotgo`.

## Repo-Side Phase 1 Status (2026-06-06)

- Contract tests prove production compose does not reference `../../.env` or `../../.env.chatbotgo`.
- Config tests prove `.env` is not loaded by default and still loads with explicit local opt-in.
- `deploy/compose/chatbotgo.yml` loads only `${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}` into the bot container. `common.env` is passed to `docker compose --env-file` for interpolation only (it carries the postgres superuser and role passwords consumed by `infra.yml`), so every bot runtime key must live in `bot.env`.
- The broad `../../secrets:/run/secrets:ro` mount is removed; certs stay at `/run/chatbotgo/certs:ro`.
- `internal/config/load.go` uses explicit `CHATBOTGO_LOAD_DOTENV=true` opt-in and optional `CHATBOTGO_DOTENV_PATH`.
- `scripts/chatbotgo-redeploy.sh` validates rendered env files and no longer requires `$ROOT_DIR/.env.chatbotgo`.

## Verification

Local contract checks:

```bash
go test ./internal/config ./scripts/...
./scripts/chatbotgo-compose.sh config --quiet
```

Read-only runtime metadata:

```bash
sudo find /run/chatbotgo -maxdepth 3 -printf "%M %u %g %s %TY-%Tm-%TdT%TH:%TM:%TS %p\n" | sort
sudo sh -c 'for f in /run/chatbotgo/*.env; do test -r "$f" && printf "%s\n" "$f" && cut -d= -f1 "$f" | sort; done'
```

Live checks after explicit approval:

```bash
./scripts/chatbotgo-compose.sh ps
bot_container_id="$(./scripts/chatbotgo-compose.sh ps -q bot-chatbotgo)"
docker exec "$bot_container_id" /app/healthcheck https://127.0.0.1:31001/health
docker exec "$bot_container_id" /app/healthcheck https://127.0.0.1:31001/ready
./scripts/chatbotgo-compose.sh logs --since=20m bot-chatbotgo 2>&1 |
  rg 'ready|health|iris_ping|ERR|WRN|panic|permission denied|x509|no such file|deadline|timeout' || true
```

## Stop Rules

- OpenBao rendered env/cert file is missing.
- Agent journal shows `permission denied`, `x509`, or render failure.
- Compose config fails.
- Required runtime keys would be dropped without replacement.
- Any command would print raw secret values.

## Acceptance Criteria

- Production ChatBotGo no longer requires repo-local `.env` or `.env.chatbotgo`.
- Runtime env comes from OpenBao-rendered `/run/chatbotgo/*`.
- `.env` loading is explicit local opt-in.
- Broad host secret directory mount is removed or justified by a named file contract.
- Repo-side implementation has passing local contract checks before live rollout.
