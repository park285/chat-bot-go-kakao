# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서 — 페이지 인덱스

이 폴더는 기존 통짜 계획서를 LLM 작업 단위로 넘기기 쉽게 페이지별 Markdown 파일로 분리한 버전입니다.

## 권장 사용 방식

1. 먼저 `01_page_00_document_purpose.md`부터 `04_page_03_transport_contract.md`까지 읽어 전체 제약을 공유합니다.
2. 실제 구현은 Phase 파일을 하나씩 넘깁니다. 예: `06_phase_01_chatbotgo_h3_webhook_server.md`만 Codex에게 전달합니다.
3. 각 Phase가 끝나면 해당 페이지의 수용 기준과 테스트 명령을 통과했는지 기록합니다.
4. h2c 제거는 `15_phase_10_observability_soak_h2c_reduction.md` 조건을 만족한 뒤 별도 승인으로 진행합니다.

## 페이지 목록

| Page | 파일 | 섹션 | 원문 라인 |
|---:|---|---|---|
| 01 | [01_page_00_document_purpose.md](01_page_00_document_purpose.md) | 0. 문서 목적 | 3-18 |
| 02 | [02_page_01_critical_review.md](02_page_01_critical_review.md) | 1. 기존 계획서에 대한 비판적 분석 | 19-48 |
| 03 | [03_page_02_architecture.md](03_page_02_architecture.md) | 2. 재정의된 아키텍처 | 49-110 |
| 04 | [04_page_03_transport_contract.md](04_page_03_transport_contract.md) | 3. Transport contract | 111-168 |
| 05 | [05_phase_00_version_compatibility_and_lockfile.md](05_phase_00_version_compatibility_and_lockfile.md) | 4. Phase 0 — 버전 호환성 확정과 lockfile 정리 | 169-264 |
| 06 | [06_phase_01_chatbotgo_h3_webhook_server.md](06_phase_01_chatbotgo_h3_webhook_server.md) | 5. Phase 1 — chatbotgo HTTP/3 webhook server 추가 | 265-486 |
| 07 | [07_phase_02_go_only_e2e.md](07_phase_02_go_only_e2e.md) | 6. Phase 2 — chatbotgo HTTP/3 server의 Go-only E2E 검증 | 487-580 |
| 08 | [08_phase_03_iris_client_go_h3_transport.md](08_phase_03_iris_client_go_h3_transport.md) | 7. Phase 3 — iris-client-go HTTP/3 transport 추가 | 581-737 |
| 09 | [09_phase_04_chatbotgo_sdk_wiring.md](09_phase_04_chatbotgo_sdk_wiring.md) | 8. Phase 4 — chatbotgo에서 iris-client-go HTTP/3 설정 연결 | 738-815 |
| 10 | [10_phase_05_iris_h3_webhook_target_parsing.md](10_phase_05_iris_h3_webhook_target_parsing.md) | 9. Phase 5 — Iris runtime HTTP/3 webhook config와 target parsing 추가 | 816-928 |
| 11 | [11_phase_06_iris_h3_webhook_client_actor.md](11_phase_06_iris_h3_webhook_client_actor.md) | 10. Phase 6 — Iris runtime HTTP/3 webhook client actor 구현 | 929-1120 |
| 12 | [12_phase_07_iris_h3_control_api_server.md](12_phase_07_iris_h3_control_api_server.md) | 11. Phase 7 — Iris HTTP/3 control API server 구현 | 1121-1252 |
| 13 | [13_phase_08_runtime_config_certificates_deploy.md](13_phase_08_runtime_config_certificates_deploy.md) | 12. Phase 8 — runtime config, 인증서, 배포 스크립트 | 1253-1344 |
| 14 | [14_phase_09_smoke_cutover_rollback.md](14_phase_09_smoke_cutover_rollback.md) | 13. Phase 9 — smoke test, 전환, rollback | 1345-1424 |
| 15 | [15_phase_10_observability_soak_h2c_reduction.md](15_phase_10_observability_soak_h2c_reduction.md) | 14. Phase 10 — 관측, soak, h2c 축소 | 1425-1472 |
| 16 | [16_execution_order_summary.md](16_execution_order_summary.md) | 15. 전체 실행 순서 요약 | 1473-1501 |
| 17 | [17_llm_task_prompt_template.md](17_llm_task_prompt_template.md) | 16. LLM 작업 지시 템플릿 | 1502-1533 |
| 18 | [18_key_cautions.md](18_key_cautions.md) | 17. 핵심 주의사항 | 1534-1541 |

## 구현 묶음

### 묶음 A — 사전 제약 및 계약

- [0. 문서 목적](01_page_00_document_purpose.md)
- [1. 기존 계획서에 대한 비판적 분석](02_page_01_critical_review.md)
- [2. 재정의된 아키텍처](03_page_02_architecture.md)
- [3. Transport contract](04_page_03_transport_contract.md)

### 묶음 B — Iris → chatbotgo webhook HTTP/3

- [4. Phase 0 — 버전 호환성 확정과 lockfile 정리](05_phase_00_version_compatibility_and_lockfile.md)
- [5. Phase 1 — chatbotgo HTTP/3 webhook server 추가](06_phase_01_chatbotgo_h3_webhook_server.md)
- [6. Phase 2 — chatbotgo HTTP/3 server의 Go-only E2E 검증](07_phase_02_go_only_e2e.md)
- [9. Phase 5 — Iris runtime HTTP/3 webhook config와 target parsing 추가](10_phase_05_iris_h3_webhook_target_parsing.md)
- [10. Phase 6 — Iris runtime HTTP/3 webhook client actor 구현](11_phase_06_iris_h3_webhook_client_actor.md)

### 묶음 C — chatbotgo → Iris control/reply HTTP/3

- [7. Phase 3 — iris-client-go HTTP/3 transport 추가](08_phase_03_iris_client_go_h3_transport.md)
- [8. Phase 4 — chatbotgo에서 iris-client-go HTTP/3 설정 연결](09_phase_04_chatbotgo_sdk_wiring.md)
- [11. Phase 7 — Iris HTTP/3 control API server 구현](12_phase_07_iris_h3_control_api_server.md)

### 묶음 D — 배포, 검증, 축소

- [12. Phase 8 — runtime config, 인증서, 배포 스크립트](13_phase_08_runtime_config_certificates_deploy.md)
- [13. Phase 9 — smoke test, 전환, rollback](14_phase_09_smoke_cutover_rollback.md)
- [14. Phase 10 — 관측, soak, h2c 축소](15_phase_10_observability_soak_h2c_reduction.md)
- [15. 전체 실행 순서 요약](16_execution_order_summary.md)
- [16. LLM 작업 지시 템플릿](17_llm_task_prompt_template.md)
- [17. 핵심 주의사항](18_key_cautions.md)
