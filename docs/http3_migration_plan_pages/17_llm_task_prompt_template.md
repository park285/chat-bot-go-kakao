# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 17/18 · 원문 라인 1502-1533
> 이전: [15. 전체 실행 순서 요약](16_execution_order_summary.md) | [인덱스](00_index.md) | 다음: [17. 핵심 주의사항](18_key_cautions.md)

## 16. LLM 작업 지시 템플릿

각 phase를 LLM에게 맡길 때는 아래 형식으로 요청합니다.

```text
목표: Phase N만 구현한다. 다음 phase를 건드리지 않는다.

반드시 수정할 파일:
- ...

금지:
- h2c 제거 금지
- production env에 INSECURE_SKIP_VERIFY=1 추가 금지
- HTTP/3에서 http:// URL 허용 금지
- unknown transport silent fallback 금지

구현 결정:
- diff decision 섹션의 방향을 따른다.
- 기존 h2c test를 깨지 않는다.
- 새 test를 먼저 추가하거나 함께 추가한다.

검증 명령:
- ...

완료 기준:
- 모든 검증 명령 통과
- 새 config가 .env.example에 문서화됨
- h2c rollback 없이 HTTP/3 recovery 경로가 유지됨
```

---
