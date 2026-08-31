# Durable webhook inbox runbook

## Contract

Execution lane, persisted partition encoding, paid-work admission, timeout, draw-state, and provider breaker invariants are defined in [`../architecture/execution-partitions.md`](../architecture/execution-partitions.md). Treat that document as a correctness contract, not a tuning guide.

`POST /webhook/iris` returns `200 OK` only after the decoded message is committed to PostgreSQL `webhook_inbox`. A commit failure returns `503`, so Iris keeps its existing outbox retry contract. `X-Iris-Message-Id` is promoted into the canonical message payload and used as the unique idempotency key.

The runtime claims rows with `FOR UPDATE SKIP LOCKED` and records these states:

- `pending`: committed and waiting for claim
- `processing`: claimed; `attempts` incremented and `claimed_at` recorded
- `retry`: a timeout, panic, cancellation, or shutdown requires another attempt
- `succeeded`: synchronous handling or the routed command/draw/summary managed finalizer completed
- `dead`: `max_attempts` was exhausted or processing reached a confirmed permanent failure
- `stale`: the configured inbox/managed queue age was exceeded

Claim 수는 managed inbox queue의 실제 빈 slot로 제한하므로 local pool 포화가 실행 attempt를 소비하지 않습니다. `ordering_key`는 `room + thread`, `ordering_partition`은 `user + execution lane`을 각각 bounded SHA-256 digest로 저장합니다. 서로 다른 사용자는 병렬 처리할 수 있고, 같은 사용자의 `standard` lane은 일반 대화와 상태 변경 명령의 순서를 보존합니다. 장기 이미지 작업만 별도 `draw` lane으로 분리되어 같은 사용자의 일반 응답을 막지 않습니다. user identity가 없거나 이전 runtime이 admission한 row의 partition은 `NULL`로 두어 해당 room/thread를 기존 방식대로 fail closed합니다. Queue rejection remains retryable so a durably admitted command is not lost. The overload notice says the command will be retried automatically; `queueFullNoticeSuppressWindow` suppresses repeated notices while the same durable row is retried. Command timeout은 cancellation-independent cleanup context로 실패 안내 전송에 성공하면 terminal 처리하고, 안내 전송도 실패한 경우에만 retry합니다. `command.ask_timeout_ms`는 항상 `CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms` 이상이어야 합니다. `command.image_timeout_ms`는 `30s cumulative referenced image download + IMAGE_VISION_TIMEOUT + 15s execution margin` 이상이어야 하며 cancellation-independent cleanup은 별도 processing lease 예산으로 계산합니다. Shutdown/panic/cancellation은 retryable입니다. A processing lease must be strictly greater than the largest complete envelope among the inbox and every downstream worker, where each envelope is configured queue max age plus attempt timeout plus cleanup timeout. The current profile's largest envelope is 735000ms and its processing lease is 1440000ms. Expired claims are changed to `retry` on the next consumer maintenance pass, including after restart.

이 계약은 message loss를 막는 at-least-once 처리입니다. 외부 reply나 상태 변경이 성공한 뒤 `succeeded` 기록 전에 process가 종료되면 lease recovery 후 같은 message가 다시 실행될 수 있습니다. 따라서 `message_id`와 downstream `ClientRequestID` idempotency를 유지해야 하며, 모든 side effect가 원자적으로 묶였다는 별도 증거 없이 end-to-end exactly-once로 표현하지 않습니다.

Terminal transitions (`succeeded`, `dead`, `stale`) immediately replace `payload` with an empty JSON object. The row keeps only the idempotency identity and operational state needed to reject duplicate delivery and diagnose lifecycle state; retryable rows retain the payload until they reach a terminal state.

Terminal identity rows are retained for 7 days, then pruned automatically in bounded batches. Each maintenance pass deletes at most 10 batches of 1,000 `succeeded`, `dead`, or `stale` rows whose `completed_at` is older than the retention cutoff. Non-terminal rows are never selected. This bounds long-term table/index growth while preserving a seven-day duplicate-delivery window; changing the retention requires an explicit review against the Iris redelivery SLA.

## Startup prerequisite

Apply all pending migrations through the normal migration binary before starting the bot. This includes `0027_webhook_inbox_ordering_partition.sql` for partition-aware parallel claims:

```bash
go run ./cmd/db-migrate
```

Schema verification fails startup when `webhook_inbox` is absent. Do not bypass this check or create the table manually with a divergent schema.

For rollback, keep the table and indexes intact. After the new runtime has admitted any row, do not downgrade to a build that does not consume `webhook_inbox` while `pending`, `processing`, or `retry` rows remain. Stop delivery/admission first and drain or explicitly account for every non-terminal row before such a rollback.

## Observation

Use application metrics rather than dumping payloads:

- `iris_stack_worker_queue_depth{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` includes ready durable `pending`/`retry` backlog and excludes future retry/FIFO-blocked rows.
- `iris_stack_worker_in_flight{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` reports PostgreSQL `processing` claims.
- `iris_stack_worker_oldest_queued_age_seconds{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` reports the oldest ready row age.
- `iris_stack_worker_attempts_total{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox",outcome="..."}` reports common worker outcomes. Storage transition detail remains in the domain families below.
- `chat_bot_worker_inbox_transitions_total{transition="succeeded|retry|dead|stale|claim_lost|failed"}` owns storage-transition accounting, including lease recovery and the bulk stale sweep. `claim_lost` means another actor (lease recovery, stale sweep, or a competing consumer) had already moved the row, so this consumer's write matched no `processing` row; `failed` means the write itself failed and the row stays for lease recovery.
- `chat_bot_worker_inbox_dead_total{reason="permanent|max_attempts|decode_failure"}` counts dead-letter transitions from both the finalizer and lease recovery. Any increase is permanent message loss and needs triage before the 7-day terminal prune removes the evidence.
- `chat_bot_worker_inbox_dead_rows`, `chat_bot_worker_inbox_oldest_dead_age_seconds` (age since `completed_at`), and `chat_bot_worker_inbox_oldest_retry_age_seconds` (age since admission `created_at`) expose retained dead rows and the oldest retry/dead ages. Dead rows are excluded from queue depth and backlog age.
- Dead-letter rows are logged once as `webhook_inbox_dead_letter` with `inbox_id`/`reason`, or with `reason=max_attempts, source=lease_recovery, rows=N` for the bulk recovery path. This log is the only per-row triage evidence for decode failures, because the `payload` column is redacted to `{}` on the dead transition.

Counter limitation: the decode-failure dead transition commits in PostgreSQL before the result reaches the consumer. If the connection drops between commit and response, the row is dead in the database while `chat_bot_worker_inbox_dead_total{reason="decode_failure"}` misses that increment. Reconcile against `SELECT count(*) FROM webhook_inbox WHERE status = 'dead'` when the counter and `chat_bot_worker_inbox_dead_rows` disagree.

For database diagnosis, inspect only identifiers, status, timestamps, and attempt counts. Do not print the `payload` column into shared logs.

```sql
SELECT status, COUNT(*)
FROM webhook_inbox
GROUP BY status
ORDER BY status;

SELECT id, message_id, status, attempts, available_at, claimed_at, created_at, last_error
FROM webhook_inbox
WHERE status IN ('pending', 'processing', 'retry', 'dead', 'stale')
ORDER BY created_at
LIMIT 100;
```

## Shutdown and recovery

Shutdown order is ingress, admission, maintenance loops, inbox consumer, command/draw/summary/capture pools, compaction, then Iris/DB/Valkey/telemetry resources. `HTTP_SHUTDOWN_TIMEOUT` is HTTP-owned; the worker shutdown budget is owned only by `webhook_inbox.settings.shutdown_timeout_ms` in `STACK_WORKER_PROFILE_FILE`. Queued jobs are finalized and in-flight jobs are canceled before PostgreSQL closes. Signal cancellation뿐 아니라 listener failure와 writer-guard loss도 동일한 staged shutdown을 실행합니다.

Do not manually change `processing` rows during an ordinary restart. The lease recovery pass requeues abandoned claims. Manual row mutation, deployment, restart, and static-secret changes require their normal separate approval and owning ops-skill route.
