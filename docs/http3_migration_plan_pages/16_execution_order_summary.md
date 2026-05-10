# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 16/18 · 원문 라인 1473-1501
> 이전: [14. Phase 10 — 관측, soak, h2c 축소](15_phase_10_observability_soak_h2c_reduction.md) | [인덱스](00_index.md) | 다음: [16. LLM 작업 지시 템플릿](17_llm_task_prompt_template.md)

## 15. 전체 실행 순서 요약

```text
Phase 0  버전 호환성 확정
Phase 1  chatbotgo HTTP/3 webhook server 추가
Phase 2  chatbotgo HTTP/3 Go-only E2E 테스트
Phase 3  iris-client-go HTTP/3 transport 추가
Phase 4  chatbotgo → iris-client-go 설정 연결
Phase 5  Iris HTTP/3 webhook config/target parsing 추가
Phase 6  Iris HTTP/3 webhook client actor 구현
Phase 7  Iris HTTP/3 control API server 구현
Phase 8  runtime config/cert/UDP 배포 준비
Phase 9  smoke test, traffic flip, HTTP/3 recovery
Phase 10 관측, soak, h2c 축소
```

가장 안전한 production 후보 순서는 다음입니다.

```text
1. chatbotgo h3 server를 먼저 띄운다. traffic은 아직 h2c.
2. Iris h3 webhook client를 붙이고 shadow/local smoke를 한다.
3. Iris → chatbotgo webhook만 h3로 전환한다.
4. iris-client-go h3 transport와 Iris h3 control server를 붙인다.
5. chatbotgo → Iris control/reply를 h3로 전환한다.
6. 충분히 관측한 뒤 h2c를 제한한다.
```

---
