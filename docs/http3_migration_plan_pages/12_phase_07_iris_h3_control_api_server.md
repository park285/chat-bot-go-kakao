# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 12/18 · 원문 라인 1121-1252
> 이전: [10. Phase 6 — Iris runtime HTTP/3 webhook client actor 구현](11_phase_06_iris_h3_webhook_client_actor.md) | [인덱스](00_index.md) | 다음: [12. Phase 8 — runtime config, 인증서, 배포 스크립트](13_phase_08_runtime_config_certificates_deploy.md)

## 11. Phase 7 — Iris HTTP/3 control API server 구현

### 목표

chatbotgo → Iris 호출을 HTTP/3로 받을 수 있게 Iris native runtime에 HTTP/3 server를 추가합니다.

이 단계는 routing adapter가 필요하므로 webhook client보다 뒤에 둡니다.

### 작업 파일

```text
/root/work/Iris/native/iris-runtime/src/http/h3.rs
/root/work/Iris/native/iris-runtime/src/http/h3_server.rs
/root/work/Iris/native/iris-runtime/src/http/tests/h3.rs
/root/work/Iris/native/iris-runtime/src/http/mod.rs
/root/work/Iris/native/iris-runtime/src/http/server.rs
/root/work/Iris/native/iris-runtime/src/runtime/env.rs
```

### 코드 레벨 결정 diff — server handles

```diff
--- a/src/http/server.rs
+++ b/src/http/server.rs
@@
 pub struct HttpServerHandles {
     h2c: Option<JoinHandle<()>>,
+    h3: Option<JoinHandle<()>>,
 }
```

### 코드 레벨 결정 diff — h3 server module

```diff
--- /dev/null
+++ b/src/http/h3_server.rs
@@
+pub async fn run_h3_server(cfg: H3ServerConfig, router: SharedHttpRouter, shutdown: ShutdownToken) -> Result<(), HttpError> {
+    let tls_config = load_h3_server_tls_config(&cfg)?;
+    let server_config = quinn::ServerConfig::with_crypto(Arc::new(
+        quinn::crypto::rustls::QuicServerConfig::try_from(tls_config)?,
+    ));
+    let endpoint = quinn::Endpoint::server(server_config, cfg.bind_addr)?;
+
+    loop {
+        tokio::select! {
+            _ = shutdown.cancelled() => break,
+            Some(connecting) = endpoint.accept() => {
+                let router = router.clone();
+                tokio::spawn(async move {
+                    if let Ok(conn) = connecting.await {
+                        let _ = serve_h3_connection(conn, router).await;
+                    }
+                });
+            }
+        }
+    }
+
+    endpoint.close(0u32.into(), b"shutdown");
+    endpoint.wait_idle().await;
+    Ok(())
+}
```

### 라우팅 결정

기존 h2c server가 직접 HTTP/2 preface를 읽고 있다면, h3에서는 해당 코드를 재사용하면 안 됩니다. 대신 request semantic layer를 분리합니다.

```text
현재: UDP/TCP protocol handling + routing/auth/body handling이 섞여 있음
변경: protocol adapter(h2c/h3) → RuntimeHttpRequest → shared router/auth/body handling
```

권장 diff:

```diff
--- a/src/http/router.rs
+++ b/src/http/router.rs
@@
+pub struct RuntimeHttpRequest {
+    pub method: http::Method,
+    pub uri: http::Uri,
+    pub headers: http::HeaderMap,
+    pub body: bytes::Bytes,
+    pub protocol: RuntimeHttpProtocol,
+}
+
+pub enum RuntimeHttpProtocol {
+    H2c,
+    H3,
+}
```

h3 adapter는 `h3::server::Connection::accept()`로 request를 받고, body를 제한 크기까지만 읽은 뒤 shared router에 넘깁니다.

### SSE 결정

첫 구현에서는 `/events/stream`을 HTTP/3에서 지원하지 않습니다.

```text
GET /events/stream over h3 → 501 Not Implemented
```

나중에 SSE를 HTTP/3 response stream으로 명확히 구현할 때 별도 phase를 만듭니다.

### 테스트

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_server -- --nocapture
```

필수 테스트:

```text
server_accepts_h3_health
server_accepts_h3_signed_diagnostics
h3_rejects_unauthorized_reply_headers_before_large_body_read
h3_respects_body_limit
h3_rejects_events_stream_with_501_initially
h3_server_shutdown_drains_connections
h3_server_rejects_untrusted_client_cert_when_mtls_enabled
```

### 수용 기준

- `/health` 또는 `/ready`가 HTTP/3로 성공합니다.
- signed diagnostics/reply-status가 HTTP/3로 성공합니다.
- body limit과 auth 실패 처리가 h2c와 동일합니다.
- SSE는 명시적으로 501입니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 7 실행 기록

### 적용 내역

- Iris native runtime에 HTTP/3 control API server adapter를 추가했습니다.
- `quinn` + `h3` server가 TLS ALPN `h3`로 요청을 받고, 기존 `ParsedHttpRequest`와 router/auth/body-limit 레이어로 전달합니다.
- `RuntimeHttpServer::bind_h3`와 H3 TLS 설정 로더를 추가했습니다.
- `IRIS_H3_ENABLED`, `IRIS_H3_CERT_FILE`, `IRIS_H3_KEY_FILE`, `IRIS_H3_CLIENT_CA_FILE` runtime env parsing을 추가했습니다.
- H3 route는 기존 signed diagnostics와 body limit/auth 처리 의미를 재사용합니다.
- `/events/stream` over H3는 첫 구현 범위대로 `501 Not Implemented`를 반환합니다.
- mTLS가 설정된 경우 client certificate verifier를 구성해 client cert 없는 연결을 거부합니다.

### 검증 결과

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_server -- --nocapture
cargo check --manifest-path /root/work/Iris/native/Cargo.toml --workspace
```

- `h3_server` 필수 테스트 7개가 모두 통과했습니다.
- workspace `cargo check`가 통과했습니다.
