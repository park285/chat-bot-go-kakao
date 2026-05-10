# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 01/18 · 원문 라인 3-18
> 이전: 없음 | [인덱스](00_index.md) | 다음: [1. 기존 계획서에 대한 비판적 분석](02_page_01_critical_review.md)

## 0. 문서 목적

이 문서는 기존 `Iris ↔ chat-bot-go-kakao` 통신 레이어를 기존 h2c, 즉 cleartext HTTP/2 중심 구조에서 HTTP/3, 즉 QUIC + TLS 1.3 기반 구조로 전환하기 위한 실행 계획서입니다.

핵심 원칙은 다음과 같습니다.

1. HTTP/3는 기존 h2c를 대체하되, 초기에는 반드시 추가 방식으로 붙입니다. h2c 제거는 별도 승인과 운영 관측 이후에만 진행합니다.
2. Go 영역은 `github.com/quic-go/quic-go/http3`를 적극 활용합니다. Go 서버와 Go SDK는 직접 QUIC 스트림을 만지지 않고 라이브러리의 `http.Handler`, `http.RoundTripper`, `io.Closer` 구조를 그대로 씁니다.
3. Rust Iris native runtime은 `h3`, `h3-quinn`, `quinn`, `rustls` 조합을 사용합니다. 다만 Rust HTTP/3 생태계는 Go의 `http.Client`/`http.Server`처럼 완성된 고수준 추상화가 아니므로, 먼저 webhook client부터 작게 구현하고 control API server는 뒤 단계로 분리합니다.
4. “최신 라이브러리”는 무조건 최신 단일 버전을 의미하지 않습니다. HTTP/3 계층은 crate 간 호환성이 중요합니다. 따라서 실행 전 `go list`, `cargo metadata`, `cargo tree -d`로 최신 호환 세트를 확정하고, 확정 버전을 lockfile에 남깁니다.
5. 모든 HTTP/3 URL은 `https://`만 허용합니다. HMAC 인증은 그대로 유지하고, TLS는 전송 계층 보호를 담당합니다.

일반 웹 검색은 비활성화된 환경이므로, 실제 최신 릴리스 태그는 실행 시점에 `go list -m -versions`, `cargo search`, `cargo update`로 확정해야 합니다. 이 계획서는 GitHub master 기준으로 확인 가능한 API 형태와 원문 계획서를 기반으로 재작성되었습니다.

---

