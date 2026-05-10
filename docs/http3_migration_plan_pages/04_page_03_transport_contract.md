# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 04/18 · 원문 라인 111-168
> 이전: [2. 재정의된 아키텍처](03_page_02_architecture.md) | [인덱스](00_index.md) | 다음: [4. Phase 0 — 버전 호환성 확정과 lockfile 정리](05_phase_00_version_compatibility_and_lockfile.md)

## 3. Transport contract

### 3.1 chatbotgo inbound server 설정

```env
CHATBOTGO_HTTP_TRANSPORTS=h2c,h3
CHATBOTGO_H2C_ADDR=:31001
CHATBOTGO_H3_ADDR=:31001
CHATBOTGO_H3_CERT_FILE=/run/chatbotgo/h3.crt
CHATBOTGO_H3_KEY_FILE=/run/chatbotgo/h3.key
CHATBOTGO_H3_CLIENT_CA_FILE=
CHATBOTGO_H3_REQUIRE_WEBHOOK=0
CHATBOTGO_H3_QLOG_DIR=
```

`CHATBOTGO_H3_ADDR`는 UDP listen address입니다. 기존 TCP h2c와 같은 숫자 포트를 써도 되지만 운영 문서에는 반드시 “UDP”라고 표시합니다.

### 3.2 Iris → chatbotgo webhook 설정

```env
IRIS_WEBHOOK_TRANSPORT=h2c|h3
IRIS_WEBHOOK_CHATBOTGO=http://100.100.1.3:31001/webhook/iris
IRIS_WEBHOOK_CHATBOTGO_H3=https://chatbotgo.internal:31001/webhook/iris
IRIS_WEBHOOK_H3_CA_CERT_FILE=/run/iris/chatbotgo-ca.pem
IRIS_WEBHOOK_H3_SERVER_NAME=
IRIS_WEBHOOK_H3_INSECURE_SKIP_VERIFY=0
IRIS_WEBHOOK_TRANSPORT_SECURITY_MODE=private_overlay_http_allowed|tls_required
IRIS_H3_MULTIPLEXING_ENABLED=on
```

`IRIS_WEBHOOK_H3_SERVER_NAME`은 기본적으로 URL host를 사용합니다. IP 주소로 접속할 경우 인증서 SAN에 IP가 들어있어야 합니다. 운영에서는 server name override보다 안정적인 DNS 이름을 권장합니다.

### 3.3 chatbotgo → Iris client 설정

```env
IRIS_TRANSPORT=h2c|h3|http1
IRIS_BASE_URL=http://iris.internal:3000      # h2c일 때
IRIS_BASE_URL=https://iris.internal:3001     # h3일 때
IRIS_H3_CA_CERT_FILE=/run/chatbotgo/iris-ca.pem
IRIS_H3_SERVER_NAME=
IRIS_H3_INSECURE_SKIP_VERIFY=0
```

### 3.4 Iris control API server 설정

```env
IRIS_HTTP_TRANSPORTS=h2c,h3
IRIS_H2C_BIND_HOST=0.0.0.0
IRIS_H2C_PORT=3000
IRIS_H3_BIND_HOST=0.0.0.0
IRIS_H3_PORT=3001
IRIS_H3_CERT_FILE=/run/iris/h3.crt
IRIS_H3_KEY_FILE=/run/iris/h3.key
IRIS_H3_CLIENT_CA_FILE=
```

---

