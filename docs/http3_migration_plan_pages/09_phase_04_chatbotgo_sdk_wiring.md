# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 09/18 · 원문 라인 738-815
> 이전: [7. Phase 3 — iris-client-go HTTP/3 transport 추가](08_phase_03_iris_client_go_h3_transport.md) | [인덱스](00_index.md) | 다음: [9. Phase 5 — Iris runtime HTTP/3 webhook config와 target parsing 추가](10_phase_05_iris_h3_webhook_target_parsing.md)

## 8. Phase 4 — chatbotgo에서 iris-client-go HTTP/3 설정 연결

### 목표

chatbotgo config에서 `IRIS_TRANSPORT=h3`와 `IRIS_BASE_URL=https://iris.internal:3001`을 읽어 `iris-client-go`로 전달합니다.

### 작업 파일

```text
chat-bot-go-kakao/go.mod
chat-bot-go-kakao/go.sum
chat-bot-go-kakao/internal/config/load_bot.go
chat-bot-go-kakao/internal/config/validate_bot.go
chat-bot-go-kakao/internal/app/bot_builder_clients.go
chat-bot-go-kakao/internal/app/app_lifecycle.go
chat-bot-go-kakao/.env.example
```

### 코드 레벨 결정 diff

```diff
--- a/internal/config/validate_bot.go
+++ b/internal/config/validate_bot.go
@@
+switch normalizeTransport(cfg.IrisTransport) {
+case "h3":
+    if !strings.HasPrefix(cfg.IrisBaseURL, "https://") {
+        return errors.New("IRIS_TRANSPORT=h3 requires IRIS_BASE_URL=https://...")
+    }
+case "h2c":
+    if !strings.HasPrefix(cfg.IrisBaseURL, "http://") {
+        return errors.New("IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://...")
+    }
+case "http1", "":
+    // 기존 규칙 유지
+default:
+    return fmt.Errorf("unsupported IRIS_TRANSPORT: %s", cfg.IrisTransport)
+}
```

```diff
--- a/internal/app/bot_builder_clients.go
+++ b/internal/app/bot_builder_clients.go
@@
 client, err := iris.NewClient(
     in.Cfg.IrisBaseURL,
     iris.WithTransport(in.Cfg.IrisTransport),
+    iris.WithH3CACertFile(in.Cfg.IrisH3CACertFile),
+    iris.WithH3ServerName(in.Cfg.IrisH3ServerName),
 )
```

```diff
--- a/internal/app/app_lifecycle.go
+++ b/internal/app/app_lifecycle.go
@@
+if a.irisClient != nil {
+    _ = a.irisClient.Close()
+}
```

### 테스트

```bash
go test ./internal/config ./internal/app -run 'IrisTransport|HTTP3|H3' -count=1
```

필수 테스트:

```text
TestIrisTransportH3RequiresHTTPSBaseURL
TestIrisTransportH2CRequiresHTTPBaseURL
TestIrisTransportH3PassesTransportToSDK
TestAppShutdownClosesIrisClient
```

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 4 실행 기록

### 적용 내역

- `Config`에 `IrisH3CACertFile`, `IrisH3ServerName`을 추가하고 `IRIS_H3_CA_CERT_FILE`, `IRIS_H3_SERVER_NAME` env 로딩을 연결했습니다.
- `IRIS_TRANSPORT=h3`는 `https://` base URL만 허용하고, `h2c`는 `http://` base URL만 허용하도록 bot config 검증을 추가했습니다.
- `buildBoundaryClients`와 reply runtime의 Iris client 생성 경로에 `iris.WithH3CACertFile`, `iris.WithH3ServerName`을 전달했습니다.
- `App.Close()`가 Iris client `Close()`를 호출하도록 lifecycle에 추가했습니다.
- `GOWORK=off` 검증에서도 sibling SDK 변경을 사용하도록 `go.mod`에 `replace github.com/park285/iris-client-go => ../iris-client-go`를 추가했습니다.
- `.env.example`에 Iris HTTP/3 CA/server name 설정 키를 추가했습니다.

### 검증 결과

```bash
PATH=/usr/local/go/bin:$PATH GOWORK=off go test ./internal/config ./internal/app -run 'IrisTransport|HTTP3|H3|Close' -count=1
```

- 테스트가 통과했습니다.
- 필수 테스트 `TestIrisTransportH3RequiresHTTPSBaseURL`, `TestIrisTransportH2CRequiresHTTPBaseURL`, `TestIrisTransportH3PassesTransportToSDK`, `TestAppShutdownClosesIrisClient`를 포함합니다.
