# 장기기억 제거 계약

ChatBotGo의 사용자 장기기억 저장·검색·추출 기능은 제거되었습니다. Valkey의 세션 단위 대화 맥락과 `user_preferences`의 쓰레드 답장 설정·persona 선택은 별도 계약으로 계속 유지합니다.

## 제거 범위

- `internal/agentmemory`, `internal/memcapture`와 Gemini memory extraction
- 장기기억 recall/capture/prune worker와 관련 metric, prompt, command, admin surface, benchmark
- `LONG_TERM_MEMORY_ENABLED`, `MEMORY_*`, memory index 설정과 worker profile의 `capture_pool`. `LONG_TERM_MEMORY_ENABLED`와 제거 직전 로더가 읽던 `MEMORY_*` 12개 키(합계 13개)는 읽지 않습니다. 존재 기준 거절 가드는 2026-10-06 chatbotgo 운영 원천(stack-secrets master, kt032 `bot.env`·`common.env`, 운영 컨테이너 env, worker profile)에서 키 0건을 확인한 뒤 삭제했습니다(DEC-20260926-chatbotgo-rollout-flags-retirement).
- `memories`, `memory_capture_runs`, `user_preferences.memory_enabled`
- `question_reply_outbox.capture_thread_id`, `question_reply_outbox.memory_enabled`
- 장기기억 전용 `pg_trgm` extension

ChatBotGo worker profile은 stack worker contract v1(`contract_version: 1`)과 `config.BotWorkerIdentity()`가 정한 worker 집합(command·compaction·draw·summary·webhook_inbox)으로 검증합니다. 집합 밖 lane인 제거된 `capture_pool`은 시작 검증에서 거부되어 조용히 복원되지 않습니다.

## 보존하는 invariant

- Iris HMAC v3 검증과 `X-Iris-Message-Id` canonical identity
- PostgreSQL `iris_webhook_inbox` durable commit 후 성공 응답, 실패 시 `503`
- pending/processing/retry 복구와 room/thread ordering
- exact-reply 및 session append idempotency
- bounded worker admission과 shutdown drain
- Valkey `chatbot:writer-guard` single-writer
- 현 세션의 memoryv2 bundle·pin marker 수명은 유지하며, 과거 bare transcript key 정리 호출은 퇴역했습니다.
- thread 이미지는 Iris graft 경로로 thread를 보존해 보냅니다. 운영에서 `true`로 운용하던 `IMAGE_THREAD_GRAFT_READY` rollout flag는 삭제했고 더 이상 읽지 않습니다(DEC-20260926-chatbotgo-rollout-flags-retirement).
- `/etc/stack-secrets/chatbotgo` production static-secret 경로

## 검증

```bash
./scripts/pre-commit-go-checks.sh
FULL_PRE_PUSH=true ./scripts/ci/pre-push-gate.sh
```

## 운영 적용과 rollback

`0029_drop_long_term_memory.sql`은 destructive forward-only migration입니다.

1. 기존 서비스를 중지합니다.
2. production DB 백업을 생성하고 복원 가능성을 확인합니다.
3. `chatbotgo-ops`가 지정한 static-secret master에서 worker profile을 `version: 2`로 교체하고 `capture_pool`, `fallback_reserve_ms` 및 장기기억 환경 변수를 제거합니다.
4. `cmd/db-migrate`로 migration을 적용합니다.
5. 새 바이너리를 기동합니다.
6. readiness, metrics, 로그를 확인합니다.

Migration 적용 후 이전 바이너리로 되돌리려면 migration 전 백업을 복원해야 합니다. 이전 바이너리와 제거된 스키마를 혼용하는 부분 rollback은 지원하지 않습니다.
