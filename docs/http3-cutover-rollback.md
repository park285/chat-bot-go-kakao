# HTTP/3 Cutover And Rollback

## Pre-Cutover Smoke

Run the control/reply smoke only with explicit live opt-in:

```bash
CHATBOTGO_HTTP3_LIVE_SMOKE=1 \
IRIS_TRANSPORT=h3 \
IRIS_BASE_URL=https://iris.internal:3001 \
IRIS_H3_CA_CERT_FILE=/run/chatbotgo/iris-ca.pem \
./scripts/http3-control-smoke.sh
```

Run the Iris webhook prerequisite check on the Iris runtime host:

```bash
IRIS_HTTP3_WEBHOOK_SMOKE=1 \
IRIS_WEBHOOK_TRANSPORT=h3 \
IRIS_WEBHOOK_CHATBOTGO=https://chatbotgo.internal:31001/webhook/iris \
IRIS_WEBHOOK_H3_CA_CERT_FILE=/run/iris/chatbotgo-ca.pem \
/root/work/llm/scripts/iris-http3-webhook-smoke.sh
```

## Cutover Env

Iris -> chatbotgo:

```env
IRIS_WEBHOOK_TRANSPORT=h3
IRIS_WEBHOOK_CHATBOTGO=https://chatbotgo.internal:31001/webhook/iris
IRIS_WEBHOOK_TRANSPORT_SECURITY_MODE=tls_required
```

chatbotgo -> Iris:

```env
IRIS_TRANSPORT=h3
IRIS_BASE_URL=https://iris.internal:3001
IRIS_H3_CA_CERT_FILE=/run/chatbotgo/iris-ca.pem
```

## Rollback Env

```env
IRIS_WEBHOOK_TRANSPORT=h2c
IRIS_WEBHOOK_CHATBOTGO=http://100.100.1.3:31001/webhook/iris
IRIS_WEBHOOK_TRANSPORT_SECURITY_MODE=PRIVATE_OVERLAY_HTTP_ALLOWED
IRIS_TRANSPORT=h2c
IRIS_BASE_URL=http://iris.internal:3000
```

Restart only after env rollback has been rendered:

```bash
./scripts/chatbotgo-redeploy.sh
/root/work/llm/scripts/apply-arm-iris-runtime.sh
```
