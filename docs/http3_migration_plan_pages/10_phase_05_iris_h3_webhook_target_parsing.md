# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 10/18 · 원문 라인 816-928
> 이전: [8. Phase 4 — chatbotgo에서 iris-client-go HTTP/3 설정 연결](09_phase_04_chatbotgo_sdk_wiring.md) | [인덱스](00_index.md) | 다음: [10. Phase 6 — Iris runtime HTTP/3 webhook client actor 구현](11_phase_06_iris_h3_webhook_client_actor.md)

## 9. Phase 5 — Iris runtime HTTP/3 webhook config와 target parsing 추가

### 목표

아직 네트워크 송신을 구현하지 않고, Iris runtime이 HTTP/3 webhook transport 설정을 읽고 검증할 수 있게 만듭니다. 작은 단계로 parser와 enum부터 안전하게 추가합니다.

### 작업 파일

```text
/root/work/Iris/native/iris-runtime/src/webhook/transport/kind.rs
/root/work/Iris/native/iris-runtime/src/webhook/transport/target.rs
/root/work/Iris/native/iris-runtime/src/runtime/env.rs
/root/work/Iris/native/iris-runtime/tests/webhook_worker_test.rs
```

### 코드 레벨 결정 diff — transport enum

```diff
--- a/src/webhook/transport/kind.rs
+++ b/src/webhook/transport/kind.rs
@@
 #[derive(Clone, Copy, Debug, Default, Eq, PartialEq)]
 pub enum WebhookTransport {
     #[default]
     H2c,
+    H3,
 }
@@
 match normalized.as_str() {
     "" | "h2c" | "http2" | "http/2" => Ok(Self::H2c),
+    "h3" | "http3" | "http/3" => Ok(Self::H3),
     other => Err(TransportError::UnsupportedTransport(other.to_string())),
 }
```

### 코드 레벨 결정 diff — H3 target

`path`가 아니라 `path_and_query`를 저장합니다.

```diff
--- a/src/webhook/transport/target.rs
+++ b/src/webhook/transport/target.rs
@@
+#[derive(Clone, Debug, Eq, PartialEq)]
+pub struct ResolvedH3TransportTarget {
+    pub host: String,
+    pub server_name: String,
+    pub port: u16,
+    pub authority: String,
+    pub path_and_query: String,
+}
+
+pub fn resolve_h3_transport_target(url: &str) -> Result<ResolvedH3TransportTarget, TransportError> {
+    let parsed = url::Url::parse(url).map_err(|_| TransportError::InvalidUrl(url.to_string()))?;
+    if parsed.scheme() != "https" {
+        return Err(TransportError::UnsupportedScheme(url.to_string()));
+    }
+    if parsed.username() != "" || parsed.password().is_some() {
+        return Err(TransportError::InvalidUrl(url.to_string()));
+    }
+    let host = parsed.host_str().ok_or_else(|| TransportError::InvalidUrl(url.to_string()))?.to_string();
+    let port = parsed.port_or_known_default().ok_or_else(|| TransportError::InvalidUrl(url.to_string()))?;
+    let authority = match parsed.port() {
+        Some(_) => parsed.host_str().zip(parsed.port()).map(|(h, p)| format!("{h}:{p}")).unwrap(),
+        None => host.clone(),
+    };
+    let mut path_and_query = parsed.path().to_string();
+    if path_and_query.is_empty() {
+        path_and_query.push('/');
+    }
+    if let Some(q) = parsed.query() {
+        path_and_query.push('?');
+        path_and_query.push_str(q);
+    }
+    Ok(ResolvedH3TransportTarget {
+        server_name: host.clone(),
+        host,
+        port,
+        authority,
+        path_and_query,
+    })
+}
```

IPv6 host authority는 위 단순 `format!`으로 충분하지 않을 수 있습니다. 실제 구현 LLM은 `Url::host()`가 IPv6일 때 bracket을 보존하는 helper를 만들어야 합니다. 이 테스트를 반드시 추가합니다.

### 테스트

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_transport_target
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime webhook_transport_env
```

필수 테스트:

```text
webhook_transport_env_parses_h2c_and_h3
h3_transport_accepts_https_scheme
h3_transport_rejects_http_scheme
h3_transport_rejects_userinfo
h3_transport_preserves_query_string
h3_transport_accepts_default_443
h3_transport_accepts_ipv6_authority
```

### 수용 기준

- HTTP/3 target은 `https://`만 허용합니다.
- query string이 보존됩니다.
- `h3`는 transport enum에서 지원되지만 아직 dispatch는 `NotImplemented`여도 됩니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 5 실행 기록

### 적용 내역

- `WebhookTransport::H3` enum variant와 `h3`/`http3`/`http/3` env parsing을 추가했습니다.
- `ResolvedH3TransportTarget`와 `resolve_h3_transport_target`을 추가했습니다.
- H3 target은 `https://`만 허용하고 userinfo를 거부하며, `path_and_query`에 query string을 보존합니다.
- 기본 443 port와 IPv6 bracket authority를 처리합니다.
- 실제 H3 dispatch는 아직 Phase 6 범위이므로 `WebhookTransport::H3` 선택 시 unsupported transport error로 fail-closed 처리합니다.

### 검증 결과

```bash
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime h3_transport_target
cargo test --manifest-path /root/work/Iris/native/Cargo.toml -p iris-runtime webhook_transport_env
```

- 두 명령 모두 통과했습니다.
- `h3_transport_target` 필터는 6개 H3 target 테스트를 실행했습니다.
- `webhook_transport_env` 필터는 `webhook_transport_env_parses_h2c_and_h3`를 실행했습니다.
