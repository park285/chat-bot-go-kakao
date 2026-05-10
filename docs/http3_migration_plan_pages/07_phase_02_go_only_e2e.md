# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 07/18 · 원문 라인 487-580
> 이전: [5. Phase 1 — chatbotgo HTTP/3 webhook server 추가](06_phase_01_chatbotgo_h3_webhook_server.md) | [인덱스](00_index.md) | 다음: [7. Phase 3 — iris-client-go HTTP/3 transport 추가](08_phase_03_iris_client_go_h3_transport.md)

## 6. Phase 2 — chatbotgo HTTP/3 server의 Go-only E2E 검증

### 목표

Iris Rust 구현 전에 chatbotgo HTTP/3 server가 실제 HTTP/3 요청을 받을 수 있음을 Go-only 테스트로 증명합니다.

### 작업 파일

```text
chat-bot-go-kakao/internal/app/app_http3_e2e_test.go
chat-bot-go-kakao/internal/app/test_cert.go
```

### 코드 레벨 결정 diff

```diff
--- /dev/null
+++ b/internal/app/app_http3_e2e_test.go
@@
+func TestHTTP3WebhookReceivesSignedJSON(t *testing.T) {
+    t.Parallel()
+
+    certFile, keyFile, caPool := writeLocalhostTestCert(t)
+    cfg := &config.Config{
+        HTTPTransports: []string{"h3"},
+        H3Addr:         "127.0.0.1:0",
+        H3CertFile:     certFile,
+        H3KeyFile:      keyFile,
+    }
+
+    received := make(chan *http.Request, 1)
+    bodyBytes := make(chan []byte, 1)
+    handler := http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
+        b, _ := io.ReadAll(r.Body)
+        received <- r
+        bodyBytes <- b
+        w.WriteHeader(http.StatusNoContent)
+    })
+
+    udp, err := net.ListenPacket("udp", "127.0.0.1:0")
+    if err != nil {
+        t.Fatal(err)
+    }
+    defer udp.Close()
+
+    srv, err := newBotHTTP3Server(cfg, handler)
+    if err != nil {
+        t.Fatal(err)
+    }
+    go func() { _ = srv.Serve(udp) }()
+    defer srv.Close()
+
+    tr := &http3.Transport{TLSClientConfig: &tls.Config{
+        RootCAs:    caPool,
+        ServerName: "localhost",
+    }}
+    defer tr.Close()
+
+    client := &http.Client{Transport: tr}
+    url := "https://localhost:" + strconv.Itoa(udp.LocalAddr().(*net.UDPAddr).Port) + "/webhook/iris"
+    req, err := http.NewRequest(http.MethodPost, url, bytes.NewReader([]byte(`{"ok":true}`)))
+    if err != nil {
+        t.Fatal(err)
+    }
+    req.Header.Set("Content-Type", "application/json")
+    req.Header.Set("X-Iris-Signature", "test")
+
+    resp, err := client.Do(req)
+    if err != nil {
+        t.Fatal(err)
+    }
+    defer resp.Body.Close()
+
+    if resp.StatusCode != http.StatusNoContent {
+        t.Fatalf("status = %d, want 204", resp.StatusCode)
+    }
+    gotReq := <-received
+    if gotReq.ProtoMajor != 3 {
+        t.Fatalf("ProtoMajor = %d, want 3", gotReq.ProtoMajor)
+    }
+    if got := string(<-bodyBytes); got != `{"ok":true}` {
+        t.Fatalf("body = %q", got)
+    }
+}
```

### 수용 기준

- HTTP/3 request의 `r.ProtoMajor == 3`이 확인됩니다.
- webhook body와 Iris HMAC headers가 손실 없이 전달됩니다.
- 이 테스트는 Rust Iris 구현 없이 통과해야 합니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 2 실행 기록

### 적용 내역

- `internal/app/app_http3_e2e_test.go`를 추가해 Go-only HTTP/3 client가 `newBotHTTP3Server`에 실제 UDP HTTP/3 요청을 보내는 E2E 테스트를 작성했습니다.
- `internal/app/test_cert_test.go`를 추가해 localhost SAN을 포함한 테스트 인증서와 CA pool을 생성하도록 했습니다.
- 기존 Phase 1 unit test의 인증서 helper를 `test_cert_test.go`로 이동해 HTTP/3 E2E 테스트와 공유했습니다.
- 문서의 작업 파일명은 `test_cert.go`였지만, 테스트 전용 helper가 production build에 포함되지 않도록 실제 파일명은 `test_cert_test.go`로 유지했습니다.

### 검증 결과

```bash
PATH=/usr/local/go/bin:$PATH GOWORK=off go test ./internal/app -run 'HTTP3WebhookReceivesSignedJSON|HTTP3|H3' -count=1
```

- 테스트가 통과했습니다.
- `TestHTTP3WebhookReceivesSignedJSON`에서 `r.ProtoMajor == 3`, JSON body, `X-Iris-Signature` header 전달을 확인했습니다.
