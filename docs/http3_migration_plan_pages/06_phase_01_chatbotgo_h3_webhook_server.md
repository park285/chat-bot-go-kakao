# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 06/18 · 원문 라인 265-486
> 이전: [4. Phase 0 — 버전 호환성 확정과 lockfile 정리](05_phase_00_version_compatibility_and_lockfile.md) | [인덱스](00_index.md) | 다음: [6. Phase 2 — chatbotgo HTTP/3 server의 Go-only E2E 검증](07_phase_02_go_only_e2e.md)

## 5. Phase 1 — chatbotgo HTTP/3 webhook server 추가

### 목표

chatbotgo에 HTTP/3 UDP listener를 추가합니다. 기존 h2c server와 같은 `http.Handler`를 사용하고, Iris HMAC middleware도 그대로 재사용합니다.

이 phase는 Rust Iris client 없이도 Go HTTP/3 client 테스트로 검증할 수 있어야 합니다.

### 작업 파일

```text
chat-bot-go-kakao/go.mod
chat-bot-go-kakao/go.sum
chat-bot-go-kakao/internal/config/config.go
chat-bot-go-kakao/internal/config/load_bot.go
chat-bot-go-kakao/internal/config/validate_bot.go
chat-bot-go-kakao/internal/app/app.go
chat-bot-go-kakao/internal/app/app_http_server.go
chat-bot-go-kakao/internal/app/app_http3_server.go
chat-bot-go-kakao/internal/app/app_lifecycle.go
chat-bot-go-kakao/internal/app/app_http3_server_test.go
chat-bot-go-kakao/.env.example
```

### 코드 레벨 결정 diff — config

```diff
--- a/internal/config/config.go
+++ b/internal/config/config.go
@@
 type Config struct {
+    HTTPTransports       []string
+    H2CAddr              string
+    H3Addr               string
+    H3CertFile           string
+    H3KeyFile            string
+    H3ClientCAFile       string
+    H3RequireWebhook     bool
+    H3QlogDir            string
 }
```

```diff
--- a/internal/config/load_bot.go
+++ b/internal/config/load_bot.go
@@
+cfg.HTTPTransports = parseCSVEnv("CHATBOTGO_HTTP_TRANSPORTS", "h3")
+cfg.H2CAddr = getEnv("CHATBOTGO_H2C_ADDR", fmt.Sprintf(":%d", cfg.Port))
+cfg.H3Addr = getEnv("CHATBOTGO_H3_ADDR", ":31001")
+cfg.H3CertFile = os.Getenv("CHATBOTGO_H3_CERT_FILE")
+cfg.H3KeyFile = os.Getenv("CHATBOTGO_H3_KEY_FILE")
+cfg.H3ClientCAFile = os.Getenv("CHATBOTGO_H3_CLIENT_CA_FILE")
+cfg.H3RequireWebhook = getBoolEnv("CHATBOTGO_H3_REQUIRE_WEBHOOK", false)
+cfg.H3QlogDir = os.Getenv("CHATBOTGO_H3_QLOG_DIR")
```

```diff
--- a/internal/config/validate_bot.go
+++ b/internal/config/validate_bot.go
@@
+if transportEnabled(cfg.HTTPTransports, "h3") {
+    if cfg.H3Addr == "" {
+        return errors.New("CHATBOTGO_H3_ADDR is required when h3 transport is enabled")
+    }
+    if cfg.H3CertFile == "" {
+        return errors.New("CHATBOTGO_H3_CERT_FILE is required when h3 transport is enabled")
+    }
+    if cfg.H3KeyFile == "" {
+        return errors.New("CHATBOTGO_H3_KEY_FILE is required when h3 transport is enabled")
+    }
+}
```

### 코드 레벨 결정 diff — HTTP/3 server

중요한 결정은 `ListenAndServeTLS`를 쓰지 않는 것입니다. 인증서를 직접 로드해서 `TLSConfig`에 넣고 `ListenAndServe()`를 호출합니다.

```diff
--- /dev/null
+++ b/internal/app/app_http3_server.go
@@
+package app
+
+import (
+    "crypto/tls"
+    "crypto/x509"
+    "fmt"
+    "net/http"
+    "os"
+    "time"
+
+    "github.com/quic-go/quic-go"
+    "github.com/quic-go/quic-go/http3"
+
+    "github.com/kapu/chat-bot-go-kakao/internal/config"
+)
+
+func newBotHTTP3Server(cfg *config.Config, handler http.Handler) (*http3.Server, error) {
+    cert, err := tls.LoadX509KeyPair(cfg.H3CertFile, cfg.H3KeyFile)
+    if err != nil {
+        return nil, fmt.Errorf("load h3 certificate: %w", err)
+    }
+
+    tlsCfg := &tls.Config{
+        MinVersion:   tls.VersionTLS13,
+        Certificates: []tls.Certificate{cert},
+    }
+
+    if cfg.H3ClientCAFile != "" {
+        pemBytes, err := os.ReadFile(cfg.H3ClientCAFile)
+        if err != nil {
+            return nil, fmt.Errorf("read h3 client CA file: %w", err)
+        }
+        pool := x509.NewCertPool()
+        if !pool.AppendCertsFromPEM(pemBytes) {
+            return nil, fmt.Errorf("parse h3 client CA file")
+        }
+        tlsCfg.ClientCAs = pool
+        tlsCfg.ClientAuth = tls.RequireAndVerifyClientCert
+    }
+
+    return &http3.Server{
+        Addr:      cfg.H3Addr,
+        Handler:   handler,
+        TLSConfig: tlsCfg,
+        QUICConfig: &quic.Config{
+            KeepAlivePeriod: 10 * time.Second,
+            MaxIdleTimeout:  60 * time.Second,
+        },
+        MaxHeaderBytes: http.DefaultMaxHeaderBytes,
+    }, nil
+}
```

### 코드 레벨 결정 diff — App lifecycle

```diff
--- a/internal/app/app.go
+++ b/internal/app/app.go
@@
 type App struct {
-    server *http.Server
+    server   *http.Server
+    h3Server *http3.Server
 }
```

```diff
--- a/internal/app/app_lifecycle.go
+++ b/internal/app/app_lifecycle.go
@@
+if transportEnabled(a.cfg.HTTPTransports, "h3") {
+    h3Server, err := newBotHTTP3Server(a.cfg, a.routes())
+    if err != nil {
+        return err
+    }
+    a.h3Server = h3Server
+    go func() {
+        if err := h3Server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
+            a.logger.Error("h3 server stopped", "error", err)
+        }
+    }()
+}
```

```diff
--- a/internal/app/app_lifecycle.go
+++ b/internal/app/app_lifecycle.go
@@
 if a.server != nil {
     _ = a.server.Shutdown(ctx)
 }
+if a.h3Server != nil {
+    _ = a.h3Server.Shutdown(ctx)
+}
```

### 코드 레벨 결정 diff — webhook only protocol guard

`CHATBOTGO_H3_REQUIRE_WEBHOOK=1`일 때 전체 서버가 아니라 webhook endpoint만 HTTP/3를 강제합니다. health endpoint는 side-by-side 검증을 위해 h2c/h3 모두 허용할 수 있습니다.

```diff
--- a/internal/app/routes.go
+++ b/internal/app/routes.go
@@
+func (a *App) requireH3Webhook(next http.Handler) http.Handler {
+    return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
+        if a.cfg.H3RequireWebhook && r.ProtoMajor != 3 {
+            http.Error(w, "HTTP/3 webhook is required", http.StatusUpgradeRequired)
+            return
+        }
+        next.ServeHTTP(w, r)
+    })
+}
```

### 테스트

```bash
go test ./internal/config ./internal/app -run 'HTTP3|H3' -count=1
```

필수 테스트:

```text
TestConfigH3EnabledRequiresCertAndKey
TestConfigH2COnlyDoesNotRequireH3Cert
TestNewBotHTTP3ServerLoadsTLS13Config
TestNewBotHTTP3ServerLoadsClientCAWhenConfigured
TestRequireH3WebhookRejectsHTTP2WhenEnabled
TestRequireH3WebhookAllowsHTTP3WhenEnabled
```

### 수용 기준

- h3-only 설정이 운영 기본값으로 동작합니다.
- h2c는 legacy local debugging에서 명시 설정한 경우에만 동작합니다.
- private key 내용은 로그에 찍히지 않습니다.
- `ListenAndServeTLS`를 사용하지 않습니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 1 실행 기록

### 적용 내역

- `internal/config`에 `CHATBOTGO_HTTP_TRANSPORTS`, `CHATBOTGO_H2C_ADDR`, `CHATBOTGO_H3_*` 설정 로드와 h3 cert/key 필수 검증을 추가했습니다.
- `internal/app`에 quic-go `http3.Server` 생성 경로를 추가하고, h3 활성화 시 인증서를 직접 로드한 `TLSConfig`로 `ListenAndServe()`를 호출하도록 연결했습니다.
- 운영 기본값은 `CHATBOTGO_HTTP_TRANSPORTS=h3`이며, h2c 서버는 legacy local debugging에서 명시 설정한 경우에만 구성합니다.
- `CHATBOTGO_H3_REQUIRE_WEBHOOK=true`일 때 webhook endpoint만 HTTP/3를 요구하도록 guard를 추가했습니다.
- `.env.example`에 HTTP/3 side-by-side 설정 예시를 추가했습니다.

### 검증 결과

```bash
PATH=/usr/local/go/bin:$PATH GOWORK=off go test ./internal/config ./internal/app -run 'HTTP3|H3' -count=1
PATH=/usr/local/go/bin:$PATH GOWORK=off go test ./internal/config ./internal/app -count=1
PATH=/usr/local/go/bin:$PATH GOWORK=off ./scripts/build-go-binaries.sh
PATH=/usr/local/go/bin:$PATH GOWORK=off ./scripts/pre-commit-go-checks.sh
rg -n "ListenAndServeTLS|H3KeyFile|CHATBOTGO_H3_KEY_FILE|tls.LoadX509KeyPair" internal cmd scripts .env.example
```

- 모든 Go 테스트, 빌드, `golangci-lint` gate가 통과했습니다.
- `ListenAndServeTLS`는 `internal`, `cmd`, `scripts`, `.env.example` 범위에서 발견되지 않았습니다.
- private key 값은 로드 경로와 검증 문자열로만 참조되며 로그 출력 경로는 추가하지 않았습니다.
