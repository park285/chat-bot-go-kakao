# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 11/18 · 원문 라인 929-1120
> 이전: [9. Phase 5 — Iris runtime HTTP/3 webhook config와 target parsing 추가](10_phase_05_iris_h3_webhook_target_parsing.md) | [인덱스](00_index.md) | 다음: [11. Phase 7 — Iris HTTP/3 control API server 구현](12_phase_07_iris_h3_control_api_server.md)

## 10. Phase 6 — Iris runtime HTTP/3 webhook client actor 구현

### 목표

Iris → chatbotgo webhook delivery를 HTTP/3로 보낼 수 있게 만듭니다. 기존 h2c actor의 의미를 유지합니다.

유지해야 하는 의미:

```text
bounded queue
queue wait 포함 timeout
per-endpoint connection reuse
concurrent streams over one QUIC connection
queue full explicit error
connection closed 시 reconnect
HTTP status classification 재사용
HMAC headers/body byte-for-byte 보존
```

### 작업 파일

```text
/root/work/Iris/native/iris-runtime/src/webhook/h3_multiplex.rs
/root/work/Iris/native/iris-runtime/src/webhook/transport/h3_client.rs
/root/work/Iris/native/iris-runtime/src/webhook/mod.rs
/root/work/Iris/native/iris-runtime/src/webhook/transport.rs
/root/work/Iris/native/iris-runtime/src/webhook/transport/transport_impl.rs
/root/work/Iris/native/iris-runtime/src/webhook/tests/h3_transport.rs
```

### 코드 레벨 결정 diff — module wiring

```diff
--- a/src/webhook/mod.rs
+++ b/src/webhook/mod.rs
@@
 pub mod h2c_multiplex;
+pub mod h3_multiplex;
```

```diff
--- a/src/webhook/transport.rs
+++ b/src/webhook/transport.rs
@@
 pub mod target;
+pub mod h3_client;
```

### 코드 레벨 결정 diff — SharedWebhookTransport

```diff
--- a/src/webhook/transport/transport_impl.rs
+++ b/src/webhook/transport/transport_impl.rs
@@
 pub struct SharedWebhookTransport {
     h2c_multiplex_actors: Arc<Mutex<HashMap<HttpConnectionKey, H2cEndpointActor>>>,
+    h3_multiplex_actors: Arc<Mutex<HashMap<HttpConnectionKey, H3EndpointActor>>>,
 }
@@
 match request.transport {
     WebhookTransport::H2c => self.send_h2c_post(request, timeout),
+    WebhookTransport::H3 => self.send_h3_post(request, timeout),
 }
```

### 코드 레벨 결정 diff — actor skeleton

```diff
--- /dev/null
+++ b/src/webhook/h3_multiplex.rs
@@
+pub const H3_MULTIPLEX_QUEUE_CAPACITY: usize = 128;
+
+pub(crate) struct H3EndpointActor {
+    sender: Option<H3EndpointActorSender>,
+    join: Option<std::thread::JoinHandle<()>>,
+}
+
+#[derive(Clone)]
+pub(crate) struct H3EndpointActorSender {
+    sender: std::sync::mpsc::SyncSender<H3Command>,
+}
+
+struct H3Command {
+    request: WebhookRequest,
+    target: ResolvedH3TransportTarget,
+    deadline: Instant,
+    reply: std::sync::mpsc::Sender<Result<DeliveryOutcome, TransportError>>,
+}
+
+struct H3Connection {
+    endpoint: quinn::Endpoint,
+    // 실제 타입은 h3/h3-quinn 버전에 맞춰 구현 시 확정한다.
+    // driver task는 connection lifecycle 동안 계속 poll되어야 한다.
+}
```

### 코드 레벨 결정 diff — request send

```diff
--- /dev/null
+++ b/src/webhook/transport/h3_client.rs
@@
+pub(crate) async fn send_h3_webhook_request(
+    conn: &mut H3Connection,
+    target: &ResolvedH3TransportTarget,
+    request: &WebhookRequest,
+    deadline: Instant,
+) -> Result<DeliveryOutcome, TransportError> {
+    let uri = format!("https://{}{}", target.authority, target.path_and_query);
+
+    let mut builder = http::Request::builder()
+        .method(http::Method::POST)
+        .uri(uri)
+        .header(http::header::CONTENT_TYPE, "application/json")
+        .header(http::header::AUTHORITY, target.authority.as_str());
+
+    for (name, value) in request.iris_headers.iter() {
+        builder = builder.header(name, value);
+    }
+
+    let req = builder.body(()).map_err(TransportError::from)?;
+    let mut stream = conn.send_request(req).await?;
+    stream.send_data(bytes::Bytes::copy_from_slice(&request.body)).await?;
+    stream.finish().await?;
+
+    let resp = stream.recv_response().await?;
+    let status = resp.status();
+
+    while let Some(_chunk) = stream.recv_data().await? {
+        // response body는 delivery 판단에는 필요 없지만 stream을 정상 drain한다.
+    }
+
+    Ok(classify_status(status.as_u16()))
+}
```

실제 구현에서는 `deadline`을 `tokio::time::timeout_at` 또는 현재 runtime의 timeout wrapper로 감싸야 합니다. deadline은 queue 대기 시간까지 포함해야 합니다.

### Rust TLS 결정

- `rustls::RootCertStore`에 `IRIS_WEBHOOK_H3_CA_CERT_FILE`을 로드합니다.
- production에서는 `INSECURE_SKIP_VERIFY=1`을 거부합니다.
- local test에서는 generated CA를 넣습니다.
- ALPN은 반드시 `h3`입니다.
- POST webhook에는 0-RTT를 사용하지 않습니다.

### 테스트 서버 결정

Rust 테스트는 `rcgen`으로 test CA와 server cert를 만들고, `quinn` + `h3` local server를 띄웁니다.

필수 조건:

```text
bind 127.0.0.1:0 또는 [::1]:0
certificate SAN에 localhost와 127.0.0.1 포함
server가 받은 headers/body를 channel로 전달
server status를 test별로 설정 가능
connection count를 test에서 확인 가능
```

### 테스트

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_transport -- --nocapture
```

필수 테스트:

```text
h3_transport_posts_json_with_iris_headers
h3_transport_preserves_body_bytes
h3_transport_classifies_204_as_delivered
h3_transport_classifies_500_as_retryable
h3_transport_reuses_connection_for_sequential_same_endpoint_requests
h3_multiplex_transport_uses_single_connection_for_concurrent_streams
h3_multiplex_slow_stream_does_not_block_fast_stream
h3_actor_sender_reports_queue_full_without_unbounded_buffering
h3_multiplex_reconnects_after_connection_drop
h3_transport_rejects_untrusted_cert
h3_transport_uses_server_name_for_tls_verification
```

### 수용 기준

- local Rust H3 server에 signed JSON webhook이 도착합니다.
- 한 endpoint로 연속 요청 시 QUIC connection을 재사용합니다.
- 동시 요청은 같은 QUIC connection의 여러 stream으로 처리됩니다.
- h2c tests는 그대로 통과합니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 6 실행 기록

### 적용 내역

- Iris runtime에 HTTP/3 webhook multiplex actor를 추가했습니다.
- H3 actor는 endpoint별 bounded queue를 사용하고, queue 대기 시간을 포함한 timeout deadline을 유지합니다.
- endpoint별 H3 connection을 재사용하며 `h3::client::SendRequest` clone으로 같은 QUIC connection 위에서 concurrent stream을 보냅니다.
- queue full은 `WouldBlock` 기반의 명시적 transport error로 보고합니다.
- 기존 connection이 닫힌 상태에서 다음 요청이 실패하면 connection state를 비우고 한 번 재연결을 시도합니다.
- H3 client는 `IRIS_WEBHOOK_H3_CA_CERT_FILE`의 PEM certificate를 `rustls::RootCertStore`에 로드하고 ALPN `h3`로 연결합니다.
- H3 request는 기존 webhook `headers`와 `body_json`을 그대로 사용하며 HTTP status classification은 기존 `classify_status`를 재사용합니다.
- 테스트용 local H3 server를 `rcgen` + `quinn` + `h3`로 추가했습니다.

### 검증 결과

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_transport -- --nocapture
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h2c -- --nocapture
cargo check --manifest-path /root/work/Iris/native/Cargo.toml --workspace
```

- 테스트가 통과했습니다.
- 필수 테스트 11개가 모두 실행되었습니다.
- 추가로 Phase 5의 `h3_transport_target` 필터 6개도 같은 명령의 integration test 필터에 포함되어 통과했습니다.
- 기존 h2c 필터 테스트 43개가 통과했습니다.
- workspace `cargo check`가 통과했습니다.
