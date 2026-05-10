# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 18/18 · 원문 라인 1534-1541
> 이전: [16. LLM 작업 지시 템플릿](17_llm_task_prompt_template.md) | [인덱스](00_index.md) | 다음: 없음

## 17. 핵심 주의사항

- HTTP/3는 cleartext가 없습니다. `h3` transport에서 `http://`가 들어오면 construction 단계에서 실패해야 합니다.
- `https://`라고 해서 자동으로 HTTP/3가 되는 것은 아닙니다. Go 기본 `net/http`는 TCP/TLS HTTP/1.1 또는 HTTP/2일 수 있으므로 `IRIS_TRANSPORT=h3`처럼 명시해야 합니다.
- quic-go의 `http3.Transport`는 connection pool과 retry 일부를 자체적으로 처리합니다. POST body 재전송 가능성은 신중히 봐야 하며, request body에 `GetBody`가 없으면 body write 이후 retry하지 않도록 현재 동작을 테스트로 고정합니다.
- Rust `h3`는 driver future를 계속 poll해야 합니다. request task만 띄우고 driver를 방치하면 connection이 멈춥니다.
- 인증서 SAN과 URL host가 맞지 않으면 정상적으로 실패해야 합니다. 이 실패를 bypass하지 않습니다.
- 같은 숫자 포트라도 TCP와 UDP는 별개입니다. 배포 문서와 방화벽 설정에 반드시 UDP를 명시합니다.

