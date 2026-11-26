# Durable webhook inbox runbook

## Contract

Execution lane, persisted partition encoding, paid-work admission, timeout, draw-state, and provider breaker invariants are defined in [`../architecture/execution-partitions.md`](../architecture/execution-partitions.md). Treat that document as a correctness contract, not a tuning guide.

`POST /webhook/iris` returns `200 OK` only after the HMAC-verified original Iris webhook body is committed to PostgreSQL `iris_webhook_inbox`. A commit failure returns `503`, so Iris keeps its existing outbox retry contract. `X-Iris-Message-Id` is the unique idempotency key. The stored payload is the Iris body itself, not an SDK struct encoding; a claim restores it with iris-client-go `webhook.DecodeMessage`, and a row that cannot be restored goes to `manual_review` without retry.

The runtime uses shared-go `pgstore` for all common inbox writes: admission, claims, transitions,
recovery, and terminal pruning. Bot-owned bounded recovery keeps the inbox candidate locks and
calls the required `RecoveryReconciler` (`quota.InboxDrawReconciler`) in the same transaction: it locks the
candidates' `draw_operations`, expires lease-expired draws through `quota.ExpireDraws` (the single owner of the
draw expiry transition and grouped quota refunds), and returns pre-transition draw states. Inbox SQL only
classifies with that evidence and skips candidates whose draw is locked elsewhere or still leased. It returns decisions
with the exact inbox identity, attempt, claim-token, and lease snapshot to transaction-bound
`ApplyInboxRecovery`, then updates bot metadata in at most five outcome groups. Any lost snapshot
fence or missing metadata rolls back the inbox, draw, quota, and metadata changes together.
The common table has four states:

- `pending`: waiting for the first attempt or a scheduled retry
- `processing`: owned by a claim token and `lease_until`
- `completed`: handling completed or the inbox age expired (`terminal_reason = 'inbox age exceeded'`)
- `manual_review`: permanent failure, decode failure, exhausted attempts, or a durable draw with an unknown provider outcome; no automatic replay

Public transition labels remain `succeeded`, `retry`, `dead`, and `stale`. The metadata side table
`chatbot_webhook_inbox_metadata` stores failure detail, retry observation, and operational
resolution. `retry_scheduled` distinguishes a scheduled retry from an unattempted queue return;
it does not own claim eligibility. The core row owns status, identity, attempts, lease, and retention.

Claim 수는 managed inbox queue의 실제 빈 slot로 제한하므로 local pool 포화가 실행 attempt를 소비하지 않습니다. `ordering_key`는 `<room/thread digest>:<user/lane partition digest>`입니다. 기존 두 digest의 입력과 encoding은 보존합니다. user identity가 없으면 기존 canonical builder의 room/thread partition을 사용합니다. 구 schema의 NULL partition 활성 행은 전환 전에 drain하며 새 runtime은 구 테이블을 읽지 않습니다. Queue rejection remains retryable so a durably admitted command is not lost. The overload notice says the command will be retried automatically; `queueFullNoticeSuppressWindow` suppresses repeated notices while the same durable row is retried. 억제 창은 Valkey `chatbot:queue-full-notice:{<room>}:<message key>`의 `SET NX PX 60000`이라 재시작과 writer 인계 뒤에도 이어지고, 안내 전송이 실패하면 `DELIFEQ`로 자기 창만 지워 다음 재시도가 다시 알립니다. 이 해제마저 Valkey 오류로 실패하면 `queue_full_notice_release_failed` 경고 로그를 남기고, 창이 60초 TTL로 만료될 때까지 같은 방·안내 종류의 재알림이 억제될 수 있습니다. 창 확인이 Valkey 오류로 실패하면 안내를 보내고(fail-open) `queue_full_notice_gate_failed` 경고 로그를 남기므로, 장애 중에는 재시도마다 안내가 중복될 수 있습니다. 오류여도 `SET NX`가 서버에 적용됐을 수 있으므로, 그 뒤 안내 전송이 실패하면 같은 token으로 `DELIFEQ`를 보내 그 창을 닫습니다. Command timeout은 cancellation-independent cleanup context로 실패 안내 전송에 성공하면 terminal 처리하고, 안내 전송도 실패한 경우에만 retry합니다. `command.ask_timeout_ms`는 항상 `AI_STREAM_TIMEOUT + command.cleanup_timeout_ms` 이상이어야 합니다. `command.image_timeout_ms`는 `30s cumulative referenced image download + IMAGE_VISION_TIMEOUT + 15s execution margin` 이상이어야 하며 cancellation-independent cleanup은 별도 processing lease 예산으로 계산합니다. Shutdown/panic/cancellation은 retryable입니다. A processing lease must be strictly greater than the full lifetime after claim: inbox queue age and handler execution, followed by the longest child command/draw/summary queue and execution path, its reserved finalizer queue and cleanup, and inbox database settlement. Finalizer wait uses the configured capacity and concurrency; parent cancellation does not end managed child work. The committed test profile has a 1875000ms upper bound and a 1920000ms processing lease. These are fixture values, not evidence of the active production profile. Prepare the operating profile explicitly and validate it with `--check-worker-profile` before deployment; invalid values are rejected without substitution. Draw cleanup must also cover the cancellation-independent 3000ms quota release. Expired claims are changed to `retry` on the next consumer maintenance pass, including after restart.

이 계약은 message loss를 막는 at-least-once 처리입니다. 외부 reply나 상태 변경이 성공한 뒤 core `completed` 기록 전에 process가 종료되면 lease recovery 후 같은 message가 다시 실행될 수 있습니다. 따라서 `message_id`와 downstream `ClientRequestID` idempotency를 유지해야 하며, 모든 side effect가 원자적으로 묶였다는 별도 증거 없이 end-to-end exactly-once로 표현하지 않습니다.

staged-reply outbox는 응답 생성 비용과 재사용 가치가 큰 ask 경로에만 사용하며 모든 비-ask 명령으로 확대하지 않습니다. 비-ask 명령에서 프로세스 종료 후 중복 발송 사고가 관측되거나 upstream이 idempotency receipt를 제공하면 이 범위를 재검토합니다.

Draw recovery does not depend on dispatching an over-age message back to its handler. Expired claim
recovery, pending stale sweeps, and token-fenced stale submissions classify its durable receipt:
`provider_started` becomes `outcome_unknown`/`manual_review`; existing unknown remains manual review;
known handoff/failure completes; an expired unattempted reservation is released/refunded once.
The existing age and attempt policy still applies to safe unattempted work. Live or contended draw
claims are not overwritten. Reconciliation progress counts matched operations, not grouped quota
refund rows, so a full batch continues within the existing maintenance budget.

Resolving an inbox manually does not authorize replaying or deleting its unknown draw receipt.
The receipt has its own retention contract; the inbox payload and identity retain the policy below.

Terminal transitions (`completed`, `manual_review`) immediately replace `payload` with an empty JSON object. The row keeps only the idempotency identity and operational state needed to reject duplicate delivery and diagnose lifecycle state; retryable rows retain the payload until they reach a terminal state.

Terminal identity rows are retained for the worker profile `webhook_inbox.terminal_retention_ms`, which must be longer than the Iris admission retention of 168 hours (`iris.ReplyAdmissionRetention`, so at least 604800001ms) and at most 30 days; both `--check-worker-profile` and repository construction reject other values. Rows are then pruned automatically in bounded batches. Each maintenance pass deletes at most 10 batches of 1,000 `completed` or `manual_review` rows whose `terminal_at` is older than the retention cutoff. Non-terminal rows are never selected. This bounds long-term table/index growth while keeping the duplicate-delivery window longer than the Iris admission window; changing the retention requires an explicit review against the Iris redelivery SLA.

## Startup prerequisite

신규 설치는 `0055_chatbotgo_baseline.sql`로 현재 inbox를 직접 만듭니다. 기존 full head에는 이관 SQL을 실행하지 않습니다. 아래 0041/0043/0054 작업은 [정상 부분 설치로 확인된 구 릴리스](schema-snapshot.md#전환복구)에만 해당합니다. 운영은 별도 승인과 `chatbotgo-ops`의 배포 절차를 따릅니다. 구 `0041_irisdurable_inbox.sql`은
종단 receipt만 일회성 이관하며 active 행을 복사·폐기하지 않습니다.

1. 승인된 점검 창에서 상위 전달/admission을 중지하고 기존 worker를 drain합니다. 상위 Iris의
   재시도·보존 한계도 소유 runbook에서 확인해야 하며 중단 시간이 무제한이라고 가정하지 않습니다.
2. 구 `webhook_inbox`의 `pending`/`processing`/`retry`가 0인지 본문 없이 확인한 뒤 old writer를
   정상 종료합니다. 종료 중 남은 retry가 있으면 전환을 진행하지 않습니다.
3. 고정한 구 릴리스의 `cmd/db-migrate`가 구 테이블을 잠그고 active=0, 종단 본문 삭제와 종단 시각을 재검사합니다.
   ID·message ID·원래 생성/종단 시각·사유·해결 정보는 새 core/metadata로 원자적으로 복사됩니다.
   schema_migrations receipt도 같은 transaction에 기록하므로 중복 실행은 이관을 반복하지 않습니다.
4. 구 테이블은 보존하고 write guard로 old binary의 쓰기를 거부합니다. 새 runtime은 core 하나를
   사용합니다. schema 검증·health/readiness를 확인한 뒤 승인된 상위 전달을 재개합니다.

Schema verification rejects missing or divergent common inbox/metadata objects before startup.
The repository constructor also rejects retention shorter than the shared replay horizon. The committed
worker profile retains terminal identities for eight days (691200000ms); configuration validation is not evidence that
an operating database has already been migrated.

### 0054: 수락 순번 조회용 인덱스

`0054_webhook_inbox_head_by_id.sql`은 `pending`·`processing` 행에 `(scope, ordering_key, id)`
부분 인덱스 `idx_iris_webhook_inbox_head_by_id`를 추가합니다. 기존 수락 시각 기준 인덱스
`idx_iris_webhook_inbox_head`는 유지합니다. 이 변경만으로 기존 worker의 처리 순서는 바뀌지 않습니다.

아직 0054가 미적용인 정상 구 설치에만 승인된 점검 창에서 구 migrator로 적용합니다. 일반 `CREATE INDEX`가 테이블에 `SHARE` 잠금을
잡는 동안 조회는 가능하지만 신규 웹훅 저장과 worker의 claim·완료 기록은 대기합니다.
잠금 대기 기본값은 10초, 문장 제한은 4분입니다. 실패하면 시간 제한을 늘리거나 부하 중에
반복 실행하지 말고 차단 중인 트랜잭션과 테이블 크기를 확인해 점검 창을 다시 정합니다.

`shared-go/postgres v1.0.3`은 같은 `(scope, ordering_key)`의 미종단 행 중 가장 작은 `id`를
선두로 삼습니다. DB 수락 시각이 역행해도 처리 중인 선두를 추월하지 않습니다. 0054와 스키마
검증을 먼저 마친 뒤 전환합니다. 전환과 롤백 모두 다음 순서를 지킵니다.

1. 새 수락·claim·만료 복구를 멈추고 진행 중인 트랜잭션이 끝날 때까지 기다립니다.
2. [pgstore 전환·롤백 확인 SQL](https://github.com/park285/shared-go/blob/postgres/v1.0.3/README.md#inbox-수락-순서)을 실행합니다.
   결과가 있으면 수락은 닫아 두고 현재 구현으로 해당 파티션을 정산합니다. claim과 만료 복구를
   다시 멈추고 진행 중인 트랜잭션이 끝난 뒤 재검사합니다.
3. 정지 상태에서 조회 결과가 **0행일 때만** 구현을 교체합니다. 구·신 worker를 동시에 실행하지
   않습니다. 교체 뒤 수락·claim·만료 복구를 재개합니다. 롤백하면 시각 역행에 대한 보호도 사라집니다.

## SDK v3 and referenced media cutover

`v6.0.0`은 Iris 생산자가 먼저 canonical webhook을 방출한 뒤 적용합니다. 새 payload는 본문
`messageId`가 필수이고 `X-Iris-Message-Id`와 같아야 합니다. 본문·방은 `Msg`·`Room` 하나로 전달하고
멘션 `userId`는 문자열만 허용합니다. type 2 참조 답장은 양수 `srcLogId`가 있으면 `src_media`를,
없으면 `src_images: []`와 `src_images_truncated: true`를 사용합니다. `src_attachment` URL은
더 이상 이미지 원본으로 소비하지 않으며 type 27·71의 `src_images`는 유지합니다.

1. Iris 생산자를 먼저 배포하고 canonical `messageId` 및 type 2 표현을 확인합니다. 기존 ChatBotGo는
   이 payload의 `src_media`와 이미지 사용 불가 표현을 처리할 수 있습니다. Iris outbox의 구 형식
   전달·재시도도 이 소비자가 처리하도록 두고, 구 형식 backlog가 0건임을 확인합니다.
2. 상위 webhook 전달을 중단하고 구 ChatBotGo worker를 drain합니다. `iris_webhook_inbox`의
   `pending`·`processing`이 0건임을 본문 없이 확인합니다. SDK v2가 저장한 구 webhook JSON에는
   v3에서 거절하는 `MessageJSON.message`·`chat_id`가 있을 수 있으므로 활성 행이 남으면
   `v6.0.0`으로 전환하지 않습니다.
3. 승인된 `v6.0.0` 배포 후 schema 검증과 readiness, 새 수신의 정본 ID·중복 방지 및 type 2
   이미지 사용 가능/불가 결과를 확인한 다음 상위 전달을 재개합니다. 이전 inbox가 남았다면
   배포를 중단하고 old consumer로 drain한 뒤 다시 검증합니다.

Migration이 실패하면 전체 transaction이 rollback되어 구 테이블에 retire guard나 새 receipt가
부분 적용되지 않습니다. 실패 원인을 확인한 뒤 기존 승인 범위에서 복구합니다. 성공 후에는
old binary를 그대로 다시 시작할 수 없습니다. 새 admission 전의 복구도 사전에 검증한
pre-cutover DB snapshot과 old artifact의 일치가 필요합니다. 새 admission 이후에는 새 receipt를
보존하는 별도 복구 검증 없이 과거 DB/구 버전으로 되돌리지 않습니다. guard 삭제·구 테이블
drop·활성 행 초기화는 이 절차의 자동 rollback 경로가 아닙니다.

구 테이블과 retire guard 제거의 owner는 ChatBotGo DB migration 담당입니다. 운영 cutover와
새 revision 채택, 원래 종단 보존 기간 종료를 증명하고 구 테이블 삭제를 별도로 승인받은 후
같은 후속 migration에서 함께 제거합니다. 그 전에는 guard만 해제하지 않습니다.

- 도입 리비전: f4fd90c9b(`0041_irisdurable_inbox.sql`의 `webhook_inbox_retired_write_guard`).
  적용된 migration이므로 guard 해제는 0041을 고치지 않고 후속 migration으로만 합니다.
- 제거 조건: 운영 DB `schema_migrations`의 0041 적용 시각과 구 `webhook_inbox` 최신 종단 시각이 모두
  기존 7일 보존 기간을 넘었고, 구 테이블의 모든 행이 `succeeded`/`dead`/`stale`이며 본문이 비워져
  있어야 합니다. 새 설치처럼 구 행이 0건이면 기다릴 종단 receipt가 없습니다. T18(2026-09-26)에서
  0041 적용 2026-09-18, 구 행 17,581건 모두 종단, 최종 종단 2026-09-18로 확인했으나 적용 직전
  운영 수치로 다시 확인합니다.
- 배포 경계: 구 릴리스 migrator만 그 릴리스 manifest의 미적용 migration을 실행합니다. 현재 migrator는 부분 원장을 거절합니다. `v5.0.0`의 `0043_drop_retired_webhook_inbox.sql`은 구 테이블과 전용
  `reject_retired_webhook_inbox_write()` 함수를 같은 transaction에서 삭제하고 receipt를 남깁니다.
  기존 `0042_revoke_public_session_binding_execute.sql`은 유지합니다. `DROP CASCADE`는 사용하지 않아
  외부 DB 객체가 구 테이블이나 guard 함수에 의존하면 삭제가 실패합니다. 이 drop 전용 릴리스의
  배포 승인이 운영 테이블 삭제 승인입니다.
- 적용 직전: 승인된 운영 DB의 구 테이블 행 수·status별 건수·최신 `completed_at`, 0041 `applied_at`을
  본문 없이 조회하고, 0041 때 이관한 종단 receipt와 대조합니다. 백업의 구 테이블 행 수와 현재 행 수가
  정확히 같은지 CAS로 재확인한 뒤, 백업 복원 검증과 대상·시각·행 수를 배포 기록에 남깁니다.
  값이 다르거나 의존 객체가 발견되면 적용하지 않습니다. migration도 잠금 아래 종단 상태·본문 삭제와
  보존 기간을 재검사합니다. 새 설치의 빈 구 테이블은 행 수 0을 확인하고 같은 migration을 적용합니다.
  삭제 뒤 복구에는 삭제 전 백업에서 구 테이블과 guard를 복원하고 이후 생성된 데이터와 충돌이 없는지
  검증해야 합니다. 단순 바이너리 rollback으로 구 테이블은 돌아오지 않습니다.

## SDK v4 raw-body inbox cutover

iris-client-go v4로 옮긴 릴리스부터 `iris_webhook_inbox.payload`는 HMAC 검증을 통과한 Iris 원본
webhook 본문이며 claim 때 `webhook.DecodeMessage`로 복원합니다. 이전 릴리스가 저장한 SDK 구조체
형식 행은 복원에 실패해 재시도 없이 `manual_review`로 갑니다. 이때 수동 검토 전이가 본문을 `{}`로
지우므로(`DiscardInboxManualReviewPayload`) 되살릴 수 없습니다. 활성 행을 남긴 채 전환하지 않습니다.
같은 릴리스부터 Iris 송신 요청에 `threadScope`를 넣지 않습니다. Iris의 `clientRequestId` semantic
hash가 `thread_scope` 원값을 입력으로 쓰는 동안에는, 전환 전에 `threadScope=2`로 admission된 답장을
전환 뒤 같은 `clientRequestId`로 재발송하면 `CLIENT_REQUEST_ID_PAYLOAD_MISMATCH`가 나고 ChatBotGo는
이를 종단 실패로 확정합니다.

1. Iris semantic hash가 `thread_scope`를 정규화(`thread_id`가 있으면 2, 없으면 없음)하는 Iris
   revision이 먼저 배포됐는지 Iris 소유 절차로 확인합니다. 배포되지 않았다면 이 절차의 2단계에서
   재발송 대상(`question_reply_outbox.state = 'staged'`, `mention_digest_claims.state IN
   ('preparing', 'ready')`)도 0건이 될 때까지 drain합니다.
2. 승인된 점검 창에서 상위 webhook 전달을 중지하고 이전 worker가 남은 행을 끝내게 둡니다. 본문 없이
   `SELECT status, count(*) FROM iris_webhook_inbox WHERE status IN ('pending', 'processing') GROUP BY status;`
   가 0건인지 확인한 뒤 이전 binary를 정상 종료합니다. 0건이 아니면 전환하지 않습니다.
3. 운영 worker profile의 `webhook_inbox.terminal_retention_ms`가 604800000보다 큰지(예: 691200000)
   새 이미지의 `--check-worker-profile`로 확인합니다. 168시간 이하이면 검증과 기동이 모두 실패합니다.
4. 승인된 새 이미지를 배포하고 schema 검증·readiness와 새 수신의 정상 claim을 확인한 다음 상위 전달을
   재개합니다. 전환 뒤 `webhook_inbox_dead_letter`의 `reason=decode_failure`가 늘면 전달을 다시
   중지하고 원인을 확인합니다.

이 전환 뒤 이전 binary로 되돌릴 때도 같은 방식으로 새 형식 활성 행을 먼저 0건으로 drain합니다.
이전 binary는 원본 본문 형식을 복원하지 못합니다.

## Markdown renderer retirement

`!변환`의 구형 전처리기 퇴역과 shared-go 평문 렌더러의 서식 모사 제거는 같은 원문으로 만드는
최종 전송 본문을 바꿉니다. 저장 스키마나 요청 ID가 유지돼도 이미 전송한 요청을 새 렌더러로
다시 만들면 같은 `clientRequestId`에 다른 본문을 보내는 충돌이 발생할 수 있습니다.

- `!변환`은 durable inbox에 저장된 원본 webhook을 다시 처리합니다. 전처리기 교체는 오픈채팅의
  RichText 요청에도 영향을 줍니다.
- 질문 답변과 첨부파일 설명의 outbox는 최종 평문이 아닌 Markdown 본문·`rich_text`·요청 ID를
  저장합니다. `rich_text=false`이면 재전송할 때 현재 `kakaoformat.Render`를 호출합니다.
- 멘션 digest도 Markdown과 그 해시를 저장하고, `rich_text=false`이면 전송할 때 평문을 만듭니다. 전송 실패 후 inbox가
  완료됐어도 claim은 `ready`로 남을 수 있으므로 inbox 건수만으로 전환 여부를 판단하지 않습니다.

1. 상위 webhook 신규 전달을 중지하고 이전 바이너리와 이전 shared-go 버전으로 미완료 작업을
   기존 확인·복구 절차에 따라 처리합니다. 결과가 불명인 작업은 전달 여부를 확인하거나 기존
   manual-review·무재전송 종결 절차를 따릅니다.
2. 다음 세 건수가 **각각 0**인지 확인합니다. 본문을 조회할 필요는 없습니다.

   ```sql
   SELECT 'webhook_inbox' AS queue, count(*) AS active_rows
   FROM iris_webhook_inbox
   WHERE scope = 'chatbotgo' AND status IN ('pending', 'processing')
   UNION ALL
   SELECT 'question_reply_outbox', count(*)
   FROM question_reply_outbox
   WHERE state = 'staged'
   UNION ALL
   SELECT 'mention_digest_claims', count(*)
   FROM mention_digest_claims
   WHERE state IN ('preparing', 'ready');
   ```

3. 활성 작업이 없음을 확인한 뒤 이전 worker를 정상 종료하고 새 버전으로 교체합니다.
   schema 검증·readiness를 확인한 다음 상위 전달을 재개합니다.

활성 행이 남으면 교체를 보류합니다. 정상 종료만으로 drain이 끝났다고 판단하거나, 요청 ID 변경,
본문·상태 강제 수정, Iris receipt 삭제로 이 조건을 맞추지 않습니다. 이전 렌더러로 롤백할 때도
현재 버전의 활성 작업을 같은 절차로 먼저 처리합니다.

## Observation

Use application metrics rather than dumping payloads:

- `iris_stack_worker_queue_depth{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` includes ready durable `pending`/`retry` backlog and excludes future retry/FIFO-blocked rows.
- `iris_stack_worker_in_flight{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` reports PostgreSQL `processing` claims.
- `iris_stack_worker_oldest_queued_age_seconds{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox"}` reports the oldest ready row age.
- `iris_stack_worker_attempts_total{stack_service="chatbotgo",stack_role="bot",worker="webhook_inbox",outcome="..."}` reports common worker outcomes. Storage transition detail remains in the domain families below.
- `chat_bot_worker_inbox_transitions_total{transition="succeeded|retry|dead|stale|claim_lost|failed|released"}` owns storage-transition accounting, including lease recovery and the bulk stale sweep. `claim_lost` means another actor (lease recovery, stale sweep, or a competing consumer) had already moved the row, so this consumer's write matched no `processing` row; `failed` means the write itself failed and the row stays for lease recovery; `released` means a claimed row whose handler never started was returned to pending without consuming an attempt.
- `chat_bot_worker_inbox_dead_total{reason="permanent|max_attempts|decode_failure|outcome_unknown"}` counts dead-letter transitions from both the finalizer and lease recovery. Any increase is permanent message loss and needs triage before the 7-day terminal prune removes the evidence; `outcome_unknown` is a draw whose provider result is unknown and is held in `manual_review` for operator evidence review, never retried or refunded automatically.
- `chat_bot_worker_inbox_dead_rows`, `chat_bot_worker_inbox_oldest_dead_age_seconds` (age since `terminal_at`), and `chat_bot_worker_inbox_oldest_retry_age_seconds` (age since admission `created_at`) expose retained dead rows and the oldest retry/dead ages. Dead rows are excluded from queue depth and backlog age.
- `chat_bot_worker_inbox_unresolved_dead_rows` counts core `status = 'manual_review'`이고 metadata `resolved_at IS NULL`인 행. Operational resolution reduces this gauge while retained dead rows, terminal ages, transition counters, and the common worker metrics keep their existing meaning. The terminal snapshot refreshes once per minute; the next scrape and any existing alert hold time also affect when resolution becomes visible.
- Dead-letter rows are logged once as `webhook_inbox_dead_letter` with `inbox_id`/`reason`, or with `reason=max_attempts, source=lease_recovery, rows=N` for the bulk recovery path. This log is the only per-row triage evidence for decode failures, because the `payload` column is redacted to `{}` on the dead transition.

Counter limitation: the decode-failure dead transition commits in PostgreSQL before the result reaches the consumer. If the connection drops between commit and response, the row is dead in the database while `chat_bot_worker_inbox_dead_total{reason="decode_failure"}` misses that increment. Reconcile against `SELECT count(*) FROM iris_webhook_inbox WHERE scope = 'chatbotgo' AND status = 'manual_review'` when the counter and `chat_bot_worker_inbox_dead_rows` disagree.

For database diagnosis, inspect only identifiers, status, timestamps, and attempt counts. Do not print the `payload` column into shared logs.

```sql
SELECT status, COUNT(*)
FROM iris_webhook_inbox
WHERE scope = 'chatbotgo'
GROUP BY status
ORDER BY status;

SELECT inbox.id, inbox.message_id, inbox.status, inbox.attempts,
       inbox.available_at, inbox.lease_until, inbox.created_at, inbox.terminal_at,
       inbox.terminal_reason, metadata.last_error
FROM iris_webhook_inbox AS inbox
JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
WHERE inbox.scope = 'chatbotgo'
ORDER BY inbox.created_at
LIMIT 100;
```

## Dead 보존 종결

`0041` 이후 `chatbot_webhook_inbox_metadata`가 nullable `resolved_at`, `resolved_by`, `resolution_disposition`을 추가합니다. 세 필드가 모두 `NULL`이면 미종결입니다. 종결은 core `status = 'manual_review'`에서만 허용하며, 세 필드가 모두 존재하고 작업자 이름은 양끝 공백을 제거한 1~128자여야 합니다. disposition은 `closed_without_replay` 하나만 지원합니다.

이 종결은 운영상 처리를 마쳤다는 기록입니다. 전송 성공이나 사용자의 미수신을 확정하지 않습니다. inbox의 `status`, `attempts`, `terminal_at`, `payload`, `message_id`와 metadata의 `last_error`와 outbox의 `reply_text`, canonical identity, `client_request_id`를 보존합니다. 재전송하거나 재시도 큐로 되돌리지 않습니다. `terminal_at` 기준 기존 7일 retention을 그대로 적용하므로 종결 시각부터 보존 기간을 다시 계산하지 않습니다. 별도 감사 테이블이나 추가 보존 기간도 없습니다.

운영 종결은 대상 DB, inbox ID, 작업자와 무재전송 종결 범위에 대한 명시적 승인을 받은 뒤 수행합니다. 먼저 완료된 구 계보 또는 신규 baseline에서 `db-migrate --verify`를 통과시킵니다. 단일 운영 파일 [`scripts/db/maintenance/resolve-webhook-inbox-dead.sql`](../../../scripts/db/maintenance/resolve-webhook-inbox-dead.sql)이 검증과 변경의 원본이며, 로컬 DB 테스트도 그 파일을 그대로 실행합니다. SQL을 별도로 복사·수정해 실행하지 않습니다.

SQL은 공백 없는 `{id,id,...}` 표기로 양의 bigint ID 1~8개와 작업자를 받습니다. 누락·빈 값·잘못된 ID·중복·상한 초과, 존재하지 않거나 dead가 아닌 inbox, 누락되거나 전달 완료·기타 상태인 outbox, artifact가 하나라도 남아 있는 outbox, 충돌하거나 일부만 있는 종결 메타데이터는 전체 거절합니다. 본문을 출력하지 않고 ID·상태·시각·건수와 artifact 존재 여부만 사전 확인합니다.

모든 core inbox와 metadata를 ID 순서로 잠근 뒤 모든 outbox를 canonical identity 순서로 잠그고, 전체 조건을 검사합니다. text-only `staged` outbox만 `blocked`로 바꾸고 `terminal_at = COALESCE(terminal_at, now())`를 설정합니다. 이미 `blocked`인 outbox와 기존 `terminal_at`은 변경하지 않습니다. 종결 메타데이터는 모두 `NULL`인 행에만 설정합니다. 같은 작업자와 disposition으로 재실행하면 기존 감사값과 행을 변경하지 않으며, 이미 종결된 inbox의 outbox가 `staged`이거나 다른 작업자의 기록이 있으면 전체 거절합니다. 행 수와 변경 전후 전체 행을 검사하므로 허용되지 않은 변경이나 중간 실패는 트랜잭션 전체를 실패시킵니다.

저장소 루트에서 승인된 대상에 연결한 `psql` 세션을 사용합니다. 아래 ID와 작업자는 예시이므로 승인된 값으로 바꿉니다. 실행 전후에도 payload, reply text, artifact 본문을 조회하거나 로그로 남기지 않습니다.

```sql
\set ON_ERROR_STOP on
BEGIN;
SET LOCAL lock_timeout = '5s';
SET LOCAL statement_timeout = '30s';
SELECT set_config('chatbotgo.dead_resolution_ids', '{101,102}', true);
SELECT set_config('chatbotgo.dead_resolution_operator', 'operator-name', true);
\i scripts/db/maintenance/resolve-webhook-inbox-dead.sql
SELECT inbox.id, inbox.status, inbox.attempts, inbox.terminal_at,
       metadata.resolved_at, metadata.resolved_by, metadata.resolution_disposition,
       outbox.state AS outbox_state, outbox.terminal_at
FROM iris_webhook_inbox AS inbox
JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
JOIN question_reply_outbox AS outbox ON outbox.canonical_message_id = inbox.message_id
WHERE inbox.id = ANY(current_setting('chatbotgo.dead_resolution_ids')::bigint[])
ORDER BY inbox.id;
COMMIT;
```

검사 실패나 잠금 timeout이면 `ROLLBACK`하고 원인을 확인합니다. commit 전 검토에서 적용을 중단할 때도 `ROLLBACK`하면 됩니다. 연결 단절 등으로 commit 결과가 불명확하면 즉시 다시 실행하지 않습니다. 대상 행의 종결 메타데이터와 outbox 상태를 새 연결에서 본문 없이 확인하여 확정된 결과를 구분합니다. 전체 대상에 같은 작업자·disposition과 `blocked`가 확인되면 이미 완료된 작업입니다. 미종결이 확인된 경우에만 실패 원인과 기존 승인 범위를 검토한 뒤 다시 실행하고, 혼합·충돌·누락 상태는 완료로 간주하지 않습니다.

## Shutdown and recovery

Shutdown order is ingress, admission, maintenance loops, inbox consumer, command/draw/summary/capture pools, compaction, then Iris/DB/Valkey resources. `HTTP_SHUTDOWN_TIMEOUT` is HTTP-owned; the worker shutdown budget is owned only by `webhook_inbox.settings.shutdown_timeout_ms` in `STACK_WORKER_PROFILE_FILE`. Queued jobs are finalized and in-flight jobs are canceled before PostgreSQL closes. Signal cancellation뿐 아니라 listener failure와 writer-guard loss도 동일한 staged shutdown을 실행합니다.

Do not manually change `processing` rows during an ordinary restart. Lease recovery applies the draw-aware classification above before requeueing safe abandoned claims. Manual row mutation, deployment, restart, and static-secret changes require their normal separate approval and owning ops-skill route.
