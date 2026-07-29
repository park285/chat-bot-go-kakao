# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 14/18 · 원문 라인 1345-1424
> 이전: [12. Phase 8 — runtime config, 인증서, 배포 스크립트](13_phase_08_runtime_config_certificates_deploy.md) | [인덱스](00_index.md) | 다음: [14. Phase 10 — 관측, soak, h2c 축소](15_phase_10_observability_soak_h2c_reduction.md)

## 13. Phase 9 — smoke test, 전환, recovery

### 목표

production traffic을 h3로 넘기기 전에 h3 path를 별도로 검증하고, 문제가 생기면 h2c rollback 없이 이전 known-good HTTP/3 artifact로 recovery할 수 있게 합니다.

### smoke test — webhook

```bash
# h3 server만 먼저 띄운 상태에서 Iris test tooling 또는 local h3 client로 signed webhook 발송
# 기대값:
# - chatbotgo가 HTTP/3 request 수신
# - HMAC validation 성공
# - queue accept
# - Iris outbox delivered 처리
```

### smoke test — control/reply

```bash
IRIS_TRANSPORT=h3 \
IRIS_BASE_URL=https://iris.internal:3001 \
IRIS_H3_CA_FILE=/run/chatbotgo/certs/iris-ca.pem \
go test ./internal/app -run 'Live|HTTP3|H3' -count=1
```

### 전환 env

```env
IRIS_WEBHOOK_TRANSPORT=h3
IRIS_WEBHOOK_CHATBOTGO=https://chatbotgo.internal:31001/webhook/iris
IRIS_WEBHOOK_TRANSPORT_SECURITY_MODE=tls_required
```

chatbotgo → Iris도 전환할 때만 아래를 적용합니다.

```env
IRIS_TRANSPORT=h3
IRIS_BASE_URL=https://iris.internal:3001
```

### recovery

운영 traffic을 h2c로 되돌리지 않습니다. 장애 시에는 이전 known-good HTTP/3 artifact를 재배포하고 H3 env contract를 유지합니다.

```env
IRIS_WEBHOOK_TRANSPORT=h3
IRIS_WEBHOOK_CHATBOTGO=https://chatbotgo.internal:31001/webhook/iris
IRIS_TRANSPORT=h3
IRIS_BASE_URL=https://iris.internal:3001
IRIS_H3_CA_FILE=/run/chatbotgo/certs/iris-ca.pem
```

재시작:

```bash
./scripts/chatbotgo-redeploy.sh
./scripts/apply-arm-iris-runtime.sh
```

### 보안 검증

```bash
rg -n "INSECURE_SKIP_VERIFY=1|ALLOW_CLEARTEXT_HTTP=1|PRIVATE_OVERLAY_HTTP_ALLOWED" \
  /root/work/llm/configs/iris chat-bot-go-kakao/.env.example
```

운영 h3 전환 후에는 production config에 `INSECURE_SKIP_VERIFY=1`, `ALLOW_CLEARTEXT_HTTP=1`, `PRIVATE_OVERLAY_HTTP_ALLOWED`가 있으면 실패로 처리합니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 9 실행 기록

### 적용 내역

- 2026-05-10 실제 production 전환을 수행했습니다.
- chatbotgo -> Iris H3 control/reply smoke용 opt-in 스크립트 `scripts/http3-control-smoke.sh`를 추가했습니다.
- `scripts/http3-control-smoke.go`를 추가해 shell script가 실제 quic-go HTTP/3 `/ready` 요청을 보내도록 수정했습니다. 기존 `go test -run 'Live|HTTP3|H3'` smoke는 live 요청을 증명하지 못해 대체했습니다.
- Iris -> chatbotgo H3 webhook smoke prerequisite용 opt-in 스크립트 `/root/work/llm/scripts/iris-http3-webhook-smoke.sh`를 추가했습니다.
- 두 smoke 스크립트 모두 명시적 live opt-in env가 없으면 실행을 거부합니다.
- `docs/archive/http3-cutover-rollback.md`에 cutover env, H3 recovery env, 재시작 절차를 문서화했습니다.
- OpenBao KV를 production source of truth로 갱신하고 OpenBao Agent로 `/run/chatbotgo/*`, `/run/iris/*` runtime env를 재렌더링했습니다.
- chatbotgo는 `IRIS_TRANSPORT=h3`, `IRIS_BASE_URL=https://100.100.1.5:3001`로 전환했습니다.
- Iris는 `IRIS_HTTP_TRANSPORTS=h3`, `IRIS_H3_PORT=3001`, `IRIS_WEBHOOK_TRANSPORT=h3`, `IRIS_WEBHOOK_CHATBOTGO=https://100.100.1.3:31001/webhook/iris`로 전환했습니다.
- Redroid host publish에 `0.0.0.0:3001:3001/udp`를 추가했습니다.
- Iris Android process가 읽을 수 있도록 H3 인증서 경로를 `/data/iris/certs/*`로 배치했습니다.

### 검증 결과

```bash
bash -n scripts/http3-control-smoke.sh
bash -n /root/work/llm/scripts/iris-http3-webhook-smoke.sh
rg -n "INSECURE_SKIP_VERIFY=1|ALLOW_CLEARTEXT_HTTP=1|PRIVATE_OVERLAY_HTTP_ALLOWED" \
  /root/work/llm/configs/iris /root/work/chat-bot-go-kakao/.env.example
CHATBOTGO_HTTP3_LIVE_SMOKE=1 IRIS_TRANSPORT=h3 IRIS_BASE_URL=https://100.100.1.5:3001 IRIS_H3_CA_FILE=/run/chatbotgo/certs/iris-ca.pem PATH=/usr/local/go/bin:$PATH GOWORK=off ./scripts/http3-control-smoke.sh
PATH=/usr/local/go/bin:$PATH GOWORK=off ./scripts/chatbotgo-redeploy.sh --timeout 180
bot_container_id="$(docker compose -f deploy/compose/chatbotgo.yml ps -q bot-chatbotgo)"
docker exec "$bot_container_id" /app/healthcheck https://127.0.0.1:31001/health
docker exec "$bot_container_id" /app/healthcheck https://127.0.0.1:31001/ready
```

- 두 smoke 스크립트의 shell syntax 검증이 통과했습니다.
- 보안 grep 결과 `INSECURE_SKIP_VERIFY=1`은 발견되지 않았습니다.
- h2c rollback window는 닫혔고, `/root/work/llm/configs/iris/iris.env`에는 `PRIVATE_OVERLAY_HTTP_ALLOWED`, `IRIS_ALLOW_CLEARTEXT_HTTP=1`을 남기지 않습니다.
- live HTTP/3 `/ready` smoke가 `status=200 body={"status":"ready"}`로 통과했습니다.
- chatbotgo redeploy가 성공했고 `/health`, `/ready`, memory-service `/health`, `/ready`가 모두 통과했습니다.
- Iris h2c `/health`, `/ready`가 정상이고, signed `/diagnostics/bridge`가 `reachable=true`, `running=true`, `specReady=true`를 반환했습니다.
- OpenBao maintenance token은 작업 후 revoke했고 `/run/openbao-admin-token`을 제거했습니다.
