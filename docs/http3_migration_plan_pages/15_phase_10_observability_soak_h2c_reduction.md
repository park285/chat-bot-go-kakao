# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 15/18 · 원문 라인 1425-1472
> 이전: [13. Phase 9 — smoke test, 전환, recovery](14_phase_09_smoke_cutover_rollback.md) | [인덱스](00_index.md) | 다음: [15. 전체 실행 순서 요약](16_execution_order_summary.md)

## 14. Phase 10 — 관측, soak, h2c 축소

### 목표

h3가 충분히 안정화되기 전까지 h2c를 제거하지 않습니다.

### 관측 항목

```text
webhook_delivery_total{transport="h2c|h3", outcome="..."}
webhook_delivery_duration_seconds{transport="h2c|h3"}
webhook_queue_wait_seconds{transport="h2c|h3"}
h3_connection_open_total
h3_connection_reconnect_total
h3_active_streams
h3_queue_full_total
h3_tls_verify_failure_total
h3_udp_error_total
```

기존 metric 시스템이 label을 지원하지 않으면 `h2c_*`, `h3_*` 별도 metric으로 둡니다. 기존 h2c metric 이름은 바꾸지 않습니다.

### qlog 결정

qlog는 기본 비활성입니다. 장애 분석 시에만 제한된 디렉터리에 켭니다.

```env
CHATBOTGO_H3_QLOG_DIR=/var/log/chatbotgo/qlog
IRIS_H3_QLOG_DIR=/var/log/iris/qlog
```

qlog에는 timing과 connection 정보가 포함될 수 있으므로 장기 보관하지 않습니다.

### h2c 축소 조건

아래 조건이 모두 만족될 때만 h2c 제거 또는 제한을 별도 PR로 진행합니다.

```text
7일 이상 h3 webhook error rate가 h2c 대비 같거나 낮음
h3 control/reply path smoke와 live traffic 모두 안정
UDP firewall/NAT issue 없음
HTTP/3 recovery 훈련 완료
인증서 자동 갱신/렌더링 검증 완료
운영자가 h2c 제거 승인
```

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 10 실행 기록

### 적용 내역

- h2c 제거 또는 제한은 수행하지 않았습니다.
- `docs/archive/http3-observability-soak.md`에 HTTP/3 관측 metric 목록, qlog 운용 원칙, h2c 축소 gate를 문서화했습니다.
- Iris env template에 `IRIS_H3_QLOG_DIR=` 기본 비활성 값을 추가했습니다.
- chatbotgo는 기존 `CHATBOTGO_H3_QLOG_DIR` 예시 값을 유지합니다.

### 검증 결과

```bash
rg -n "h2c 제거|H2C removal|IRIS_H3_QLOG_DIR|CHATBOTGO_H3_QLOG_DIR" \
  docs/archive/http3-observability-soak.md \
  docs/http3_migration_plan_pages/15_phase_10_observability_soak_h2c_reduction.md \
  /root/work/llm/configs/iris/iris.env \
  /root/work/chat-bot-go-kakao/.env.example
```

- h2c 제거가 별도 승인 조건임을 문서화했습니다.
- qlog env는 기본 비활성 상태로 남겼습니다.
