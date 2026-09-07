# chat-bot-go-kakao 결정 카탈로그 색인

iris-stack의 `bash tools/checks/check-decision-catalog.sh render`가 생성하는 파일입니다. 직접 편집하지 말고 레코드를 고친 뒤 다시 생성하십시오. 규칙은 iris-stack의 `docs/agent-workflows/decisions/README.md`에 있고, 둘 이상의 저장소에 걸치는 결정은 그쪽 색인에 있습니다.

레코드 10건: proposed 0, accepted 10, rejected 0, withdrawn 0, superseded 0

| ID | 제목 | 결정 상태 | 이행 상태 | scope | 결정일 | 재검토 | 대체 관계 | 원본 |
|---|---|---|---|---|---|---|---|---|
| [DEC-20260906-chatbotgo-evidence-turn-retention](records/DEC-20260906-chatbotgo-evidence-turn-retention.json) | ChatBotGo 세션 증거 turn ID의 보존 범위를 확정한다 | accepted | verified | chat-bot-go-kakao | 2026-09-06 | - | - | - |
| [DEC-20260906-chatbotgo-explicit-load-root-continuation](records/DEC-20260906-chatbotgo-explicit-load-root-continuation.json) | ChatBotGo 명시적 세션 load는 연결된 스레드에만 적용하고 새 일반 질문은 독립 세션으로 시작한다 | accepted | verified | chat-bot-go-kakao | 2026-09-06 | - | - | - |
| [DEC-20260906-chatbotgo-thread-session-isolation](records/DEC-20260906-chatbotgo-thread-session-isolation.json) | ChatBotGo 질문 세션은 스레드별로 분리하고 연결된 스레드 또는 명시적 불러오기에서 재사용한다 | accepted | verified | chat-bot-go-kakao | 2026-09-06 | - | - | - |
| [DEC-20260902-chatbotgo-bot-tree-canonicalization](records/DEC-20260902-chatbotgo-bot-tree-canonicalization.json) | chat-bot-go-kakao bot 트리의 공유 타입·helper는 bot/types와 shared-go가 단일 소유하며 그 정리는 PLN-20260902 W5 트랙에 흡수한다 | accepted | in_progress | chat-bot-go-kakao | 2026-09-02 | trigger | - | - |
| [DEC-20260829-chatbotgo-toss-stock-rendering](records/DEC-20260829-chatbotgo-toss-stock-rendering.json) | ChatBotGo 주식 카드는 Toss 조회 데이터와 순수 Go 정적 PNG 렌더링을 사용한다 | accepted | verified | chat-bot-go-kakao | 2026-08-29 | trigger | - | - |
| [DEC-20260824-chatbotgo-native-vertex-grounding](records/DEC-20260824-chatbotgo-native-vertex-grounding.json) | ChatBotGo Vertex provider는 ADC 기반 네이티브 API와 2단계 Google Search grounding을 사용한다 | accepted | verified | chat-bot-go-kakao | 2026-08-24 | trigger | - | - |
| [DEC-20260803-chatbotgo-artifact-html-sanitize-permissive](records/DEC-20260803-chatbotgo-artifact-html-sanitize-permissive.json) | ChatBotGo artifact HTML sanitize는 script/style/link/img/svg/math를 허용하고 CSP는 https 강제만 남긴다 | accepted | implemented | chat-bot-go-kakao | 2026-08-03 | - | - | [iris-stack: 2026-08-03-chatbotgo-artifact-ask-image-and-html-sanitize.md](../../../docs/agent-workflows/plans/2026-08-03-chatbotgo-artifact-ask-image-and-html-sanitize.md) |
| [DEC-20260719-chatbotgo-non-ask-duplicate-send-window](records/DEC-20260719-chatbotgo-non-ask-duplicate-send-window.json) | ChatBotGo 비-ask 명령의 MarkSucceeded 전 crash 중복 발송 창을 at-least-once로 수용할지 staged-reply outbox를 확장할지 | accepted | verified | chat-bot-go-kakao | 2026-07-19 | trigger | - | [iris-stack: 2026-07-19-stack-code-audit-refactoring-proposal.md](../../../docs/agent-workflows/plans/2026-07-19-stack-code-audit-refactoring-proposal.md) |
| [DEC-20260612-chatbotgo-upsert-batch](records/DEC-20260612-chatbotgo-upsert-batch.json) | ChatBotGo agent memory에 UpsertBatch를 도입한다 | accepted | implemented | chat-bot-go-kakao | 2026-06-12 | - | - | [iris-stack: 28_open_decisions.md](../../../docs/performance_reliability_program_v2/28_open_decisions.md) |
| [DEC-20260610-chatbotgo-messagemeta-canonical](records/DEC-20260610-chatbotgo-messagemeta-canonical.json) | ChatBotGo MessageMeta의 정본은 bottypes.MessageContext이며 통합은 별칭 전환으로 한다 | accepted | implemented | chat-bot-go-kakao | 2026-06-10 | - | - | [iris-stack: 2026-06-10-chatbot-httputil-messagemeta.md](../../../docs/agent-workflows/plans/2026-06-10-chatbot-httputil-messagemeta.md) |
