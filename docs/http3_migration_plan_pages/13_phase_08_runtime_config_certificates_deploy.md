# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 13/18 · 원문 라인 1253-1344
> 이전: [11. Phase 7 — Iris HTTP/3 control API server 구현](12_phase_07_iris_h3_control_api_server.md) | [인덱스](00_index.md) | 다음: [13. Phase 9 — smoke test, 전환, recovery](14_phase_09_smoke_cutover_rollback.md)

## 12. Phase 8 — runtime config, 인증서, 배포 스크립트

### 목표

코드는 h2c+h3 side-by-side로 배포하되, 트래픽 전환은 하지 않습니다. 먼저 인증서와 UDP network path를 준비합니다.

### 작업 파일

```text
/root/work/llm/configs/iris/iris.env
/root/work/llm/configs/iris/config.json
/root/work/llm/scripts/apply-arm-iris-runtime.sh
chat-bot-go-kakao/.env.example
OpenBao policy/template files if used
```

### 코드 레벨 결정 diff — Iris env initial

```diff
--- a/configs/iris/iris.env
+++ b/configs/iris/iris.env
@@
 IRIS_WEBHOOK_TRANSPORT=h3
 IRIS_WEBHOOK_CHATBOTGO=https://chatbotgo.internal:31001/webhook/iris
+IRIS_WEBHOOK_H3_CA_CERT_FILE=/run/iris/certs/iris-ca.pem
+IRIS_WEBHOOK_H3_INSECURE_SKIP_VERIFY=0
+IRIS_H3_MULTIPLEXING_ENABLED=on
+
+IRIS_HTTP_TRANSPORTS=h3
+IRIS_H3_BIND_HOST=0.0.0.0
+IRIS_H3_PORT=3001
+IRIS_H3_CERT_FILE=/run/iris/certs/h3-server.pem
+IRIS_H3_KEY_FILE=/run/iris/certs/h3-server.key
```

### 코드 레벨 결정 diff — chatbotgo env

```diff
--- a/.env.example
+++ b/.env.example
@@
+CHATBOTGO_HTTP_TRANSPORTS=h3
+CHATBOTGO_H3_ADDR=:31001
+CHATBOTGO_H3_CERT_FILE=/run/chatbotgo/certs/chatbotgo-h3.crt
+CHATBOTGO_H3_KEY_FILE=/run/chatbotgo/certs/chatbotgo-h3.key
+CHATBOTGO_H3_CLIENT_CA_FILE=
+CHATBOTGO_H3_REQUIRE_WEBHOOK=0
+
+IRIS_TRANSPORT=h3
+IRIS_BASE_URL=https://iris.internal:3001
+IRIS_H3_CA_CERT_FILE=/run/chatbotgo/certs/iris-ca.pem
+IRIS_H3_INSECURE_SKIP_VERIFY=0
```

### 인증서 결정

운영 권장:

```text
/run/iris/certs/h3-server.pem
/run/iris/certs/h3-server.key
/run/iris/certs/iris-ca.pem
/run/chatbotgo/certs/chatbotgo-h3.crt
/run/chatbotgo/certs/chatbotgo-h3.key
/run/chatbotgo/certs/iris-ca.pem
```

- private key는 git에 커밋하지 않습니다.
- OpenBao Agent가 runtime file로 렌더링합니다.
- cert SAN에는 `iris.internal`, `chatbotgo.internal` 같은 안정적인 DNS 이름을 넣습니다.
- IP로 접속해야 하면 IP SAN을 넣습니다.

### 방화벽/네트워크 결정

```text
chatbotgo webhook h3: UDP 31001 inbound
Iris control h3: UDP 3001 inbound
기존 h2c: TCP 31001, TCP 3000 유지
```

QUIC smoke에서 확인할 항목:

```text
UDP inbound 허용
MTU 문제 없음
idle timeout 동안 connection 유지
NAT 경유 시 keepalive 동작
```

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 8 실행 기록

### 적용 내역

- Iris runtime env template에 H3 side-by-side 배포 변수를 추가했습니다.
- Iris runtime은 `IRIS_HTTP_TRANSPORTS=h3` 기본값에서 H3 UDP server만 띄우도록 보강했습니다.
- H3 bind host/port는 `IRIS_H3_BIND_HOST`, `IRIS_H3_PORT`를 사용하고, cert/key/client CA는 `/run/iris/...` 경로 변수를 사용합니다.
- chatbotgo `.env.example`에 `IRIS_TRANSPORT=h3` 전환 시 `https://` base URL과 CA 파일이 필요하다는 주석을 추가했습니다.
- `apply-arm-iris-runtime.sh`가 H3 활성화 시 필수 H3 runtime env 변수가 빠진 배포를 거부하도록 검증을 추가했습니다.
- 실제 private key나 인증서 파일은 생성하거나 커밋하지 않았습니다.

### 검증 결과

```bash
bash -n /root/work/llm/scripts/apply-arm-iris-runtime.sh
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_server -- --nocapture
cargo check --manifest-path /root/work/Iris/native/Cargo.toml --workspace
```

- shell syntax 검증이 통과했습니다.
- `h3_server` 테스트 7개가 통과했습니다.
- workspace `cargo check`가 통과했습니다.
