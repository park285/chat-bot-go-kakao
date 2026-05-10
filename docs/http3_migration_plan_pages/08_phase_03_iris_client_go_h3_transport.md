# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 08/18 · 원문 라인 581-737
> 이전: [6. Phase 2 — chatbotgo HTTP/3 server의 Go-only E2E 검증](07_phase_02_go_only_e2e.md) | [인덱스](00_index.md) | 다음: [8. Phase 4 — chatbotgo에서 iris-client-go HTTP/3 설정 연결](09_phase_04_chatbotgo_sdk_wiring.md)

## 7. Phase 3 — iris-client-go HTTP/3 transport 추가

### 목표

chatbotgo가 Iris control/reply/query API를 HTTP/3로 호출할 수 있도록 `iris-client-go`에 `http3.Transport`를 추가합니다. 이 단계에서는 Iris HTTP/3 server가 없어도 local HTTP/3 test server로 SDK 동작을 검증합니다.

### 작업 파일

```text
/root/work/iris-client-go/client/http3_transport.go
/root/work/iris-client-go/client/http3_transport_test.go
/root/work/iris-client-go/client/transport.go
/root/work/iris-client-go/client/options.go
/root/work/iris-client-go/client/client.go
/root/work/iris-client-go/README.md
```

### 코드 레벨 결정 diff — transport 생성

```diff
--- /dev/null
+++ b/client/http3_transport.go
@@
+package client
+
+import (
+    "crypto/tls"
+    "crypto/x509"
+    "fmt"
+    "os"
+
+    "github.com/quic-go/quic-go"
+    "github.com/quic-go/quic-go/http3"
+)
+
+func newHTTP3Transport(opts clientOptions) (*http3.Transport, error) {
+    tlsCfg := &tls.Config{MinVersion: tls.VersionTLS13}
+
+    if opts.h3ServerName != "" {
+        tlsCfg.ServerName = opts.h3ServerName
+    }
+
+    if opts.h3CACertFile != "" {
+        pemBytes, err := os.ReadFile(opts.h3CACertFile)
+        if err != nil {
+            return nil, fmt.Errorf("read IRIS_H3_CA_CERT_FILE: %w", err)
+        }
+        pool := x509.NewCertPool()
+        if !pool.AppendCertsFromPEM(pemBytes) {
+            return nil, fmt.Errorf("parse IRIS_H3_CA_CERT_FILE")
+        }
+        tlsCfg.RootCAs = pool
+    }
+
+    if opts.h3InsecureSkipVerify {
+        if !opts.allowInsecureForTests {
+            return nil, fmt.Errorf("IRIS_H3_INSECURE_SKIP_VERIFY is allowed only in tests/local mode")
+        }
+        tlsCfg.InsecureSkipVerify = true
+    }
+
+    return &http3.Transport{
+        TLSClientConfig: tlsCfg,
+        QUICConfig: &quic.Config{
+            KeepAlivePeriod: 10 * time.Second,
+            MaxIdleTimeout:  60 * time.Second,
+        },
+    }, nil
+}
```

### 코드 레벨 결정 diff — transport resolver

```diff
--- a/client/transport.go
+++ b/client/transport.go
@@
-func selectTransport(baseURL string, transport string, opts clientOptions) (http.RoundTripper, error) {
+func selectTransport(baseURL string, transport string, opts clientOptions) (http.RoundTripper, io.Closer, error) {
     u, err := url.Parse(baseURL)
     if err != nil {
-        return nil, err
+        return nil, nil, err
     }
 
     switch normalizeTransport(transport) {
+    case "h3":
+        if u.Scheme != "https" {
+            return nil, nil, fmt.Errorf("IRIS_TRANSPORT=h3 requires https IRIS_BASE_URL, got %s", u.Scheme)
+        }
+        rt, err := newHTTP3Transport(opts)
+        if err != nil {
+            return nil, nil, err
+        }
+        return rt, rt, nil
     case "h2c":
+        if u.Scheme != "http" {
+            return nil, nil, fmt.Errorf("IRIS_TRANSPORT=h2c requires http IRIS_BASE_URL, got %s", u.Scheme)
+        }
         return newH2CTransport(opts), nil
     case "http1":
         return http.DefaultTransport, nil
     case "":
+        // 기존 자동 동작 보존. https라고 해서 자동으로 h3로 바꾸지 않는다.
         return selectDefaultTransportFromURL(u, opts)
     default:
-        return nil, fmt.Errorf("unsupported transport: %s", transport)
+        return nil, nil, fmt.Errorf("unsupported transport: %s", transport)
     }
 }
```

### 코드 레벨 결정 diff — client close lifecycle

```diff
--- a/client/client.go
+++ b/client/client.go
@@
 type Client struct {
     httpClient *http.Client
+    transportCloser io.Closer
 }
+
+func (c *Client) Close() error {
+    if c.transportCloser != nil {
+        return c.transportCloser.Close()
+    }
+    return nil
+}
```

### 테스트

```bash
go test ./client ./iris -run 'Transport|HTTP3|H3|Close' -count=1
go test ./...
```

필수 테스트:

```text
TestSelectTransportExplicitH3RequiresHTTPS
TestSelectTransportExplicitH3RejectsHTTP
TestSelectTransportExplicitH3ReturnsHTTP3Transport
TestClientCloseClosesHTTP3Transport
TestExplicitH2CRequiresHTTP
TestAutoTransportDoesNotSilentlyUpgradeToH3
```

### 수용 기준

- `IRIS_TRANSPORT=h3`는 `https://`에서만 동작합니다.
- unknown transport는 조용히 fallback하지 않고 에러로 처리합니다. 기존 호환성 때문에 fallback이 꼭 필요하면 명시적으로 테스트와 로그를 남깁니다.
- `http3.Transport.Close()`가 호출됩니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 3 실행 기록

### 적용 내역

- `/root/work/iris-client-go/client/http3_transport.go`를 추가해 quic-go `http3.Transport` 생성 경로를 구현했습니다.
- `/root/work/iris-client-go/client/transport.go`의 transport resolver를 `(http.RoundTripper, io.Closer, error)` 계약으로 변경했습니다.
- `IRIS_TRANSPORT=h3`는 `https://`에서만 허용하고, `IRIS_TRANSPORT=h2c`는 `http://`에서만 허용하도록 검증했습니다.
- unknown transport와 invalid base URL은 fallback하지 않고 error로 처리합니다.
- `H2CClient.Close()`와 `transportCloser` lifecycle을 추가해 `http3.Transport.Close()`가 호출되도록 했습니다.
- 파일 이름 정리로 `client/h2c_client.go`를 `client/client.go`, `client/h2c_client_test.go`를 `client/client_test.go`로 변경했습니다. public type 이름 `H2CClient`는 하위 호환성을 위해 유지했습니다.
- README에 HTTP/3 client 설정 예시를 추가했습니다.
- `go.mod`, `go.sum`에 `github.com/quic-go/quic-go v0.59.0` 의존성을 추가했습니다.
- live Tailscale 경로에서 quic-go 기본 UDPConn이 DF 설정 상태로 1280-byte QUIC Initial을 보내다 `EMSGSIZE`로 실패하는 문제가 확인되어, H3 client dialer를 `udp4` + OOB 비노출 `net.PacketConn`으로 고정했습니다.
- `go mod tidy`로 `github.com/quic-go/qpack v0.6.0` checksum을 lockfile에 반영했습니다.

### 검증 결과

```bash
PATH=/usr/local/go/bin:$PATH go test ./client ./iris -run 'Transport|HTTP3|H3|Close' -count=1
PATH=/usr/local/go/bin:$PATH go test ./...
PATH=/usr/local/go/bin:$PATH GOWORK=off /usr/local/go/bin/go test ./... # in /root/work/iris-client-go
```

- 두 명령 모두 통과했습니다.
- 필수 테스트 6개와 local HTTP/3 server 기반 `TestHTTP3ClientPingsLocalServer`가 통과했습니다.
- 2026-05-10 live smoke에서 `CHATBOTGO_HTTP3_LIVE_SMOKE=1 IRIS_TRANSPORT=h3 IRIS_BASE_URL=https://100.100.1.5:3001 IRIS_H3_CA_CERT_FILE=/root/work/chat-bot-go-kakao/secrets/iris-ca.pem ./scripts/http3-control-smoke.sh`가 `HTTP/3 /ready ok`로 통과했습니다.
