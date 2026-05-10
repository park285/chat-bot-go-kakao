# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 03/18 · 원문 라인 49-110
> 이전: [1. 기존 계획서에 대한 비판적 분석](02_page_01_critical_review.md) | [인덱스](00_index.md) | 다음: [3. Transport contract](04_page_03_transport_contract.md)

## 2. 재정의된 아키텍처

### 2.1 통신 방향

HTTP/3 전환은 두 방향으로 나눕니다.

1. Iris → chatbotgo webhook delivery
   - Iris native runtime이 HTTP/3 client가 됩니다.
   - chatbotgo가 HTTP/3 server가 됩니다.
   - 가장 먼저 production 후보로 올릴 경로입니다.

2. chatbotgo → Iris control/reply/query calls
   - chatbotgo의 `iris-client-go`가 HTTP/3 client가 됩니다.
   - Iris native runtime이 HTTP/3 server가 됩니다.
   - Rust server 구현 범위가 크므로 두 번째 큰 단계로 둡니다.

### 2.2 최종 구조

```text
[ Iris native runtime ]
  ├─ h2c webhook client        ── TCP/http://  ──> [ chatbotgo h2c server ]
  ├─ h3 webhook client         ── UDP/https:// ──> [ chatbotgo h3 server  ]
  ├─ h2c control API server    <─ TCP/http://  ─── [ iris-client-go h2c   ]
  └─ h3 control API server     <─ UDP/https:// ─── [ iris-client-go h3    ]
```

h2c와 h3는 같은 숫자 포트를 쓸 수 있습니다. 예를 들어 TCP `31001`은 h2c, UDP `31001`은 h3로 열 수 있습니다. 다만 방화벽, health check, 배포 스크립트에서는 TCP와 UDP를 명확히 구분해야 합니다.

### 2.3 라이브러리 결정

Go:

```text
github.com/quic-go/quic-go/http3
github.com/quic-go/quic-go
```

Go에서는 `http3.Server`와 `http3.Transport`를 최대한 그대로 사용합니다. 직접 QUIC stream을 다루지 않습니다.

Rust:

```text
h3
h3-quinn
quinn
rustls
rustls-pemfile
rcgen              # tests only
```

Rust에서는 `h3`와 `h3-quinn`의 실제 호환 버전을 우선합니다. `quinn` 단독 최신 버전이 더 높더라도 `h3-quinn`이 지원하지 않으면 올리지 않습니다.

금지 항목:

```text
golang.org/x/net/internal/http3       # internal package
reqwest HTTP/3 as Iris runtime core    # Iris actor/queue/retry semantics를 숨김
reverse proxy as primary implementation
```

---

