# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 02/18 · 원문 라인 19-48
> 이전: [0. 문서 목적](01_page_00_document_purpose.md) | [인덱스](00_index.md) | 다음: [2. 재정의된 아키텍처](03_page_02_architecture.md)

## 1. 기존 계획서에 대한 비판적 분석

### 1.1 잘 잡힌 방향

기존 계획서의 좋은 점은 다음입니다.

- h2c를 한 번에 제거하지 않고 HTTP/3를 추가 방식으로 도입합니다.
- Iris HMAC 인증 헤더를 변경하지 않고 전송 계층만 바꿉니다.
- Go 쪽에서 `quic-go/http3`를 쓰는 방향은 맞습니다.
- Rust 쪽에서 `quinn` + `h3` + `h3-quinn`을 쓰는 방향도 native runtime 요구사항에는 맞습니다.
- Iris → chatbotgo webhook 경로와 chatbotgo → Iris control/reply 경로를 분리한 것은 맞습니다.

### 1.2 반드시 수정해야 하는 지점

첫째, 원문 계획은 Rust native HTTP/3 client와 server 구현 범위를 너무 크게 잡았습니다. 특히 Iris HTTP/3 control API server까지 한 번에 구현하면 라우팅, body limit, auth, shutdown, stream lifecycle, SSE 처리까지 동시에 건드리게 됩니다. LLM 작업 단위로는 실패 확률이 큽니다. 따라서 Go HTTP/3 webhook server, Go SDK HTTP/3 transport처럼 라이브러리 활용도가 높은 부분을 먼저 완성하고, Rust는 webhook client만 먼저 구현한 뒤 server를 뒤로 미뤄야 합니다.

둘째, 버전 고정 방식이 위험합니다. `h3-quinn`은 특정 `quinn` 버전에 의존합니다. 실행 시점에 `quinn`만 최신으로 올리면 같은 빌드 안에 `quinn 0.11.x`와 `quinn 0.12.x`가 동시에 들어오거나 타입이 맞지 않을 수 있습니다. 결론은 “최신”보다 “최신 호환 세트”입니다.

셋째, Go HTTP/3 server 구현에서 `TLSConfig`를 설정해놓고 `ListenAndServeTLS(certFile, keyFile)`을 호출하는 방식은 좋지 않습니다. quic-go의 `ListenAndServeTLS`는 내부에서 인증서를 파일로 로드해 새 `tls.Config`를 만들기 때문에, 미리 넣어둔 `MinVersion`, `ClientAuth`, `ClientCAs`, `ServerName` 관련 설정이 의도대로 반영되지 않을 수 있습니다. 따라서 인증서를 직접 로드해 `TLSConfig`에 넣고 `ListenAndServe()` 또는 `Serve(packetConn)`를 호출하는 방식으로 작성해야 합니다.

넷째, URL 파싱에서 `path`만 저장하면 query string이 사라집니다. webhook URL이 `/webhook/iris?tenant=a` 같은 형태로 확장될 가능성이 있으므로 HTTP/3 request URI에는 반드시 path + query를 보존해야 합니다.

다섯째, `IRIS_BASE_URL=https://chatbotgo.example:31001`처럼 방향이 섞인 설정 예시는 수정해야 합니다. `IRIS_BASE_URL`은 chatbotgo가 Iris를 호출할 때 쓰는 값이므로 `https://iris.internal:3001`처럼 Iris endpoint여야 합니다. 반대로 Iris가 chatbotgo webhook을 호출할 때는 `IRIS_WEBHOOK_CHATBOTGO_H3=https://chatbotgo.internal:31001/webhook/iris` 같은 별도 값이어야 합니다.

여섯째, `INSECURE_SKIP_VERIFY`류 설정은 production config에 열어두면 안 됩니다. 테스트 전용 또는 local smoke 전용으로만 허용하고, production env 렌더링 시에는 거부하도록 검증해야 합니다.

일곱째, SSE나 장기 streaming endpoint는 HTTP/3 첫 전환 범위에서 제외하거나 명시적으로 `501 Not Implemented`로 응답해야 합니다. 조용히 h2c로 fallback하면 장애 분석이 어려워집니다.

---

