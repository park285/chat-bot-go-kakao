# Iris H3 readiness and OpenBao render recovery - 2026-05-31

> 성격: backend 운영/코드 closeout 기록. Iris live cutover smoke에서 드러난 중앙 Bot/OpenBao/ChatBotGo 문제의 원인, 수정, 검증을 기록한다.
>
> 후속 주의: 본 문서의 memory-service 항목(`memory-service.env`, `/health`, `/ready` 절차)은 당시 기록이다. memory-service는 2026-06-04 `fd8142230`에서 폐기되어 in-process PG agent memory로 대체됐다 — 현행 복구 절차에서 해당 단계는 건너뛴다.

## 결론

Iris live cutover smoke 실패는 Iris runtime 자체 결함이 아니라 중앙 backend 준비 상태 문제였다. 두 조건을 닫았다.

1. `hololive-bot-prod`, `chatbotgo-prod` OpenBao service AppRole auth가 403으로 실패해 Agent render가 누락됐다.
2. ChatBotGo `/ready`가 Iris H3 restart 직후 장기 Iris client의 stale QUIC connection에 묶여 일시적으로 503이 됐다.

두 조건 모두 live 재현 경로로 검증했다. 재배포 후 Iris full live cutover smoke 직후에도 ChatBotGo `/ready`는 즉시 200이다.

## 증상

Iris `IRIS_DEVICE_SMOKE_LIVE_CUTOVER=1` full reply/outbox/restart smoke가 Go bot readiness 단계에서 실패했다. 중앙 컨테이너들은 restart loop 또는 degraded 상태였다.

대표 redacted 로그:

```text
read IRIS_H3_CA_FILE: open /run/hololive-bot/certs/iris-ca.pem: no such file or directory
read IRIS_H3_CA_FILE: open /run/chatbotgo/certs/iris-ca.pem: no such file or directory
openbao-agent-*-service: error authenticating: permission denied
```

## 원인 1 - OpenBao Agent render 누락

OpenBao server는 정상 상태였지만, service AppRole login이 403으로 실패했다. `secret_id`만 새로 발급해도 login 실패가 지속됐으므로 단순 secret_id 만료가 아니라 service AppRole 객체 자체의 stale/corrupt 상태로 판정했다.

복구:

1. 기존 `/etc/openbao-agent/*.{role_id,secret_id}`를 timestamp backup.
2. `hololive-bot-prod`, `chatbotgo-prod` AppRole 삭제 후 repository script로 재생성.
3. 새 `role_id`, `secret_id`를 `/etc/openbao-agent/`에 설치.
4. AppRole login을 먼저 검증.
5. `openbao-agent-hololive-bot.service`, `openbao-agent-chatbotgo.service` 재시작.
6. rendered file metadata 확인 후 affected containers 재시작.
7. maintenance admin token revoke 및 runtime token file 제거.

확인된 render target:

```text
/run/hololive-bot/env
/run/hololive-bot/certs/iris-ca.pem
/run/hololive-bot/certs/hololive-h3.crt
/run/hololive-bot/certs/hololive-h3.key
/run/chatbotgo/bot.env
/run/chatbotgo/common.env
/run/chatbotgo/memory-service.env
/run/chatbotgo/kimi.env
/run/chatbotgo/certs/iris-ca.pem
/run/chatbotgo/certs/chatbotgo-h3.crt
/run/chatbotgo/certs/chatbotgo-h3.key
```

재발 방지:

- OpenBao가 unsealed인데 Agent login이 403이면 server outage로 보지 않는다.
- `secret_id`만 회전하고 끝내지 않는다.
- installed `role_id` 확인, fresh `secret_id` login, 필요 시 role delete/recreate, login 검증, Agent restart 순서로 닫는다.
- secret 값, token 값, cert/key 내용은 출력하지 않고 metadata와 login 결과만 기록한다.

## 원인 2 - ChatBotGo H3 readiness stale client

OpenBao render 복구 후에도 Iris H3 restart 직후 ChatBotGo `/ready`가 일시적으로 503이 되는 조건을 확인했다. 같은 시점의 host-level HTTP/3 `/ready` smoke는 통과했으므로 CA/네트워크 문제가 아니라 앱 readiness probe 경로 문제였다.

수정:

1. ChatBotGo readiness용 Iris dependency check를 장기 runtime Iris client 대신 현재 config 기반 fresh Iris client로 수행한다.
2. admin runtime dependency status도 같은 fresh probe 경로를 사용한다.
3. `READY_TIMEOUT` env를 추가해 `/ready`와 `/ready/runtime` timeout을 설정 가능하게 했다. 기본값은 `4s`다.

변경 파일:

```text
internal/app/iris_dependency.go
internal/app/iris_dependency_test.go
internal/app/app_routes.go
internal/app/bot_builder_admin.go
internal/config/config.go
internal/config/load_shared.go
internal/config/validate_shared.go
internal/config/ready_timeout_test.go
internal/config/config_validate_test.go
internal/config/config_part3_test.go
```

## 검증

Backend local:

```bash
PATH=/usr/local/go/bin:$PATH GOWORK=off \
  go test ./internal/app ./internal/config -run 'IrisDependency|ReadyTimeout|EvaluateBotDependency|Validate' -count=1
# ok

./scripts/pre-commit-go-checks.sh
# all pre-commit Go checks passed
```

Backend live deploy:

```bash
./scripts/chatbotgo-redeploy.sh --timeout 120
# bot /health: {"status":"ok"}
# bot /ready: {"status":"ready"}
# memory-service /health: {"status":"ok"}
# memory-service /ready: {"status":"ready", ...}
# redeploy completed successfully
```

Iris live cutover smoke after backend fix:

```bash
ssh iris-seoul \
  'cd /tmp/iris-smoke.weMCbM &&
   env IRIS_CONTROL_BIN=/root/work/Iris/iris_control \
       IRIS_ADB_DEVICE=127.0.0.1:5555 \
       IRIS_DEVICE_SMOKE_LIVE_CUTOVER=1 \
       IRIS_DEVICE_SMOKE_DAEMON_BIN=/usr/local/bin/iris-daemon \
       bash tests/device_smoke_reply_outbox_restart_test.sh'
# worker_profile_hash iris=5f4bb7659f48a6064e959f6985b0996d7f9cb9f9866d1c47bad98a416f6f6994 go_bot=5f4bb7659f48a6064e959f6985b0996d7f9cb9f9866d1c47bad98a416f6f6994
# daemon_restart_path=check_stop_start
# config endpoint restored route=hermes
# PASS
```

Immediate backend readiness after Iris restart:

```bash
bot_container_id="$(docker compose -f deploy/compose/chatbotgo.yml ps -q bot-chatbotgo)"
docker exec "$bot_container_id" /app/healthcheck https://127.0.0.1:31001/ready
# exit 0

# Current production readiness is H3/HTTPS. Plain HTTP/1.1 curl against the
# Tailscale `:31001/ready` endpoint is not authoritative; it can produce a
# false `connection refused` against an otherwise healthy bot.

docker logs --since 3m chat-bot-go-kakao-chatbotgo-bot-chatbotgo-1 |
  grep -E 'iris_ping_retry|iris_ping_permanent|ERR|WRN|timeout|deadline|x509|no such file|panic'
# no output
```

H3 control smoke:

```bash
CHATBOTGO_HTTP3_LIVE_SMOKE=1 \
IRIS_TRANSPORT=h3 \
IRIS_BASE_URL=https://100.100.1.5:3001 \
IRIS_H3_CA_FILE=/run/chatbotgo/certs/iris-ca.pem \
./scripts/http3-control-smoke.sh
# HTTP/3 /ready ok: status=200 body={"status":"ready"}
```

## 남은 운영 주의

- 이 문서는 backend 상태 복구 기록이다. Iris smoke 문서는 이 문서를 참조만 한다.
- 새 미지의 장애까지 보증하지는 않는다. 닫힌 범위는 위 두 재현 조건과 그 회귀 경로다.
- AppRole 재생성, Agent restart, container redeploy는 live write/restart 작업이므로 승인된 운영 범위에서만 수행한다.
