# Read-receipt Watermark Capture Remediation Specification

> Superseded — normative owner spec: `Iris/docs/read-receipt-ingress-v2.md` (2026-07-18, 본 draft의 SHA-256 기록 보유).

**Document revision:** 2.1
**Protocol:** Read-receipt ingress v2
**Date:** 2026-07-18 (Asia/Seoul)
**Status:** DECISION-COMPLETE WORKING DRAFT; TASKS 0-1 AND OWNER-REPOSITORY RELOCATION REQUIRED
**Supersedes:** `Read-receipt watermark capture remediation plan` and the earlier v1 implementation plan
**Applies to:** KakaoTalk 26.6.0 ReVanced patch and Iris canonical ingestion

**Draft location notice:** This untracked copy is review material only. `chat-bot-go-kakao` does not own this contract. After Iris writer ownership and ref-mutation authority are confirmed, the reviewed specification belongs at `Iris/docs/read-receipt-ingress-v2.md`; do not commit this draft to `chat-bot-go-kakao`.

> **For Codex agents:** This document is the normative implementation contract. Use `subagent-driven-development` only when the user explicitly authorizes subagents for the current execution turn. Otherwise use `executing-plans` or direct execution with `update_plan`. Do not commit, push, install, deploy, restart, create backups, mutate source-generation state, or change repository refs without the matching current approval.

---

## Document map

1. Executive decision
2. Authority, status, and release gate
3. Scope and non-goals
4. Normative terminology
5. Locked architecture and product decisions
6. Global invariants
7. Capture ownership and persistence-outcome model
8. Canonical stream and loss model
9. Protocol v2
10. ReVanced durable state and algorithms
11. Iris canonical state and ingestion algorithm
12. Source-generation authority
13. Migration, rollback, backup, and restore
14. Security and privacy
15. Availability, performance, and storage
16. Observability and diagnostics
17. Test and verification matrix
18. Dependency-ordered execution plan
19. Release and operational handoff
20. Acceptance gates and stop rules
21. Appendices: frame examples, state tables, file map, and change log

---

# 1. Executive decision

## 1.1 Goal

Durably collect analysis-ready observations that KakaoTalk successfully persisted advancing member watermarks, without polling and without storing raw read-receipt packets or message payloads. The design must prevent:

- deletion of evidence before Iris commits it;
- ACK past omitted sequence positions;
- attribution of an unsuccessful or unknown persistence attempt to a later success;
- cross-generation joins selected from wall-clock time;
- silent loss when bounded intermediate storage overflows;
- KakaoTalk persistence or UI failure caused by capture, SQLite, IPC, or Iris faults.

## 1.2 Final architecture

- **ReVanced owns a bounded durable delivery stream**, not canonical history.
- **Iris is the sole canonical long-term writer** for events and confirmed-loss evidence.
- Every issued stream position is represented by exactly one event or one confirmed-loss segment.
- ReVanced claims one durable transfer lease and replays it unchanged until Iris commits and returns an exact full-range ACK.
- Iris advances a per-stream cursor only over a transactionally verified contiguous prefix.
- Capture ownership is a unique explicit call handle, closed on every return and throw path.
- A failed call is requeued only when rollback is proven from the inspected KakaoTalk transaction shape. Unknown outcomes are never attached to later successes.
- Source-generation authority is a capture-time `source_epoch_token`; wall-clock time is evidence only.
- Both Iris ingestion and ReVanced capture are default-off until their separately defined activation gates are enabled.

## 1.3 Decisive changes from the previous plan

This revision closes the remaining ambiguous contracts:

1. Event rows and confirmed-loss segments consume one shared stream coordinate.
2. Confirmed loss and uncertain persistence outcome are separate domains.
3. `false` or `throw` does not imply safe requeue unless rollback is proven.
4. ACK is exact and covers the complete active lease; partial ACK is prohibited.
5. Loss-only frames are valid.
6. One Kakao persistence batch may span multiple frames, with immutable batch metadata repeated and verified.
7. Handshake state detects Iris rollback, ReVanced rollback, epoch mismatch, and impossible cursor positions.
8. Unknown or absent source epoch is always `unattributed`; `active_at_ingest` is not a fallback.
9. The staging hook must validate the actual staged value, not only the key name or method return.
10. ReVanced has a separate runtime activation marker so a patched APK can remain inactive.
11. Poison backlog is durable and cannot be auto-skipped.
12. Token, installation identity, DB, stream epoch, and restore behavior are one reviewed contract.

---

# 2. Authority, status, and release gate

## 2.1 Review authority

The implementation evidence that motivated this specification consists of two local-only snapshots:

| Repository | Base | Feature head | Authority |
|---|---|---|---|
| Iris | `2bcc048dce8866fc0788e8559c4c793ec4bb388c` | `2d3bb265d6cb58225b3e19086924f90e4ff852c3` | Full local snapshot diff |
| ReVanced patches | `a9f10f2270643f695c9f57f552cd9206f22721b3` | `909c54275e9f12dae9d498277bea4403292e7d21` | Full local snapshot diff |

The feature heads are review evidence only. They are not release candidates and are not represented by a remote PR.

## 2.2 Status

**Current implementation status: `URGENT_REMEDIATION_REQUIRED`.**
**This specification status: Tasks 0-1 may prepare the final integration base and executable protocol fixtures. Production implementation work in Task 2 or later remains blocked until both tasks pass and this contract is placed in its owner repository.**

## 2.3 Release gate

Do not build a release APK, install, merge, deploy, enable capture, or mutate source-generation state from the reviewed feature heads. Read-only inspection and the explicitly authorized documentation/fixture preparation in Tasks 0-1 may proceed. Task 2 or later may begin only after all of the following are true:

1. The approved Iris integration branch and commit are identified.
2. Writer ownership is clear for the Iris, ReVanced, and meta checkouts.
3. Fresh `git status --short --branch` and `git reflog -5 --date=iso` evidence is reviewed.
4. The feature is integrated onto the approved latest-main base.
5. The final schema-version and rollback behavior is validated against the actual previous release binary.
6. The language-neutral protocol fixtures and digest vectors are byte-for-byte identical under Java and Rust tests. A Git commit is required only when separately authorized.

---

# 3. Scope and non-goals

## 3.1 In scope

- Observation of strict member watermark advances.
- Binding those advances to the exact KakaoTalk staged `watermarks` value.
- Recording only outcomes proven to belong to a successful persistence call.
- Bounded local durability, loss accounting, lease-safe delivery, exact replay, and exact ACK.
- Immutable Iris canonical event and confirmed-loss storage.
- Capture-time source epoch and boot/session evidence.
- Default-off activation, process ownership, IPC authentication, redacted health, migration, rollback, restore detection, and artifact provenance.

## 3.2 Canonical event meaning

A canonical event means:

> The device observed that KakaoTalk reported success for a persistence invocation whose actual staged `watermarks` value contained the recorded member watermark advance.

`persisted_at_ms` and `persisted_elapsed_ms` are sampled, in that order, immediately after that proven success and before source-marker I/O or capture SQLite work. `persisted_at_ms` is not:

- a server receipt timestamp;
- the exact time a human read a message;
- a reliable source-generation boundary;
- proof that the device wall clock was correct.

## 3.3 Non-goals

- Raw read-receipt packet capture.
- Message payload, nickname, profile, or blocked-user verdict storage.
- Blocked-user scoring or classification.
- Polling KakaoTalk or the local outbox DB.
- Automatic deletion of Iris canonical history in this change.
- Automatic recovery from a conflicting restore, stream rollback, unknown epoch, or poison backlog.
- Weakening shared official APK compatibility to support an unverified delta input.

---

# 4. Normative terminology

The words **MUST**, **MUST NOT**, **SHOULD**, **SHOULD NOT**, and **MAY** are normative.

| Term | Definition |
|---|---|
| Advance | A `(chat_id, user_id, watermark)` value for which KakaoTalk's in-memory watermark manager returned strict advancement. |
| Staged value | The actual value object inserted into the updater's `watermarks` map entry. |
| Persistence invocation | One concrete call to the resolved KakaoTalk persistence method. |
| Call handle | A unique process-local non-zero 64-bit token returned by `enterPersistence` and supplied to every completion or abort hook. |
| Successful batch | Advances proven to be present in the staged value of one persistence invocation that returned `Boolean.TRUE`. |
| Event | One member watermark observation occupying one stream position. |
| Stream position | A positive integer in a single `(installation_id, stream_epoch)` coordinate. |
| Confirmed loss | Evidence known to belong to a successful Kakao persistence result but intentionally or unavoidably omitted from event storage after that success was known. |
| Loss segment | An immutable interval that occupies the stream positions of confirmed lost events. |
| Uncertain outcome | A capture state for which the persistence result or rollback status cannot be proven. It does not occupy stream positions. |
| Installation ID | Stable identity derived from the installation token by a domain-separated HMAC. |
| Stream epoch | Random UUID identifying one local durable stream lifetime. A DB reset creates a new epoch. |
| Source epoch token | Opaque token written by the Iris source-generation owner and captured with the Kakao persistence batch. |
| Transfer lease | Durable claim over one exact stream range and canonical digest. |
| Exact replay | Re-delivery of the same lease ID, range, metadata, events, loss segments, and digest. |
| Poison backlog | Durable state indicating that automatic delivery cannot proceed without operator resolution. |
| Cursor | Highest stream position canonically committed by Iris for one stream epoch. |

---

# 5. Locked architecture and product decisions

1. Iris `read_receipt_events` and `read_receipt_loss_segments` are the sole canonical long-term history.
2. ReVanced storage is a bounded delivery stream. ACKed event and loss rows may be deleted locally.
3. A latest-watermark projection is optional derived state and cannot participate in delivery authority.
4. No polling is allowed. A durable local transaction signals the sender.
5. KakaoTalk is always fail-open. Capture failure must not alter KakaoTalk's original return value or exception.
6. Fail-open never means silent reassignment. Known loss is represented explicitly; uncertain outcome is counted separately.
7. Event and loss coverage is contiguous within a stream epoch.
8. Iris commits before ACK. ReVanced deletes only after exact lease ACK.
9. Partial lease ACK is prohibited in protocol v2.
10. Wall-clock time cannot select a source generation.
11. Unknown source epoch is preserved as `unattributed` and ACKed after canonical commit.
12. ReVanced and Iris activation are independently default-off.
13. An unknown stream epoch, conflicting replay, or rollback is never auto-accepted.
14. Production rollout prefers a full rebuild from the approved original KakaoTalk 26.6.0 APKM.
15. Source-to-artifact provenance is required before installation.

---

# 6. Global invariants

## 6.1 Capture invariants

- **INV-CAP-001** - An event is eligible only after a strict in-memory watermark advance.
- **INV-CAP-002** - Eligibility alone is insufficient; the actual staged `watermarks` value must contain the corresponding advance.
- **INV-CAP-003** - One persistence invocation has one unique call handle. Updater identity and thread-local stack position are not authority.
- **INV-CAP-004** - Every normal return closes its handle exactly once. Every throw aborts its handle exactly once and rethrows the original exception unchanged.
- **INV-CAP-005** - A handle that was never created cannot complete an older invocation.
- **INV-CAP-006** - Unknown outcome is never requeued or attached to a later success.
- **INV-CAP-007** - Requeue is permitted only when KakaoTalk bytecode and transaction behavior prove rollback or pre-commit failure.
- **INV-CAP-008** - All events in one successful batch share immutable batch metadata and both sampled clocks.

## 6.2 Stream invariants

- **INV-STR-001** - Within `(installation_id, stream_epoch)`, issued positions are strictly increasing and never reused.
- **INV-STR-002** - For every position in `(last_acked_sequence, highest_issued_sequence]`, exactly one local event row or one local loss segment covers that position.
- **INV-STR-003** - Event rows occupy one position. Loss segments occupy a complete non-empty interval.
- **INV-STR-004** - Loss segments cannot overlap events or other loss segments.
- **INV-STR-005** - Conflicting or ignored inserts do not consume positions.
- **INV-STR-006** - A confirmed-loss conversion reuses the original positions when replacing existing event rows.
- **INV-STR-007** - A confirmed loss discovered before event insertion allocates a new contiguous interval equal to the known dropped event count.
- **INV-STR-008** - Uncertain outcomes consume no positions and create no canonical loss segment.

## 6.3 Lease and ACK invariants

- **INV-ACK-001** - At most one active or poisoned transfer lease exists per local stream.
- **INV-ACK-002** - Reconnect replays the exact durable lease.
- **INV-ACK-003** - Pruning cannot delete a leased event, leased loss segment, or any unacknowledged row from a batch touched by the active lease.
- **INV-ACK-004** - A protocol v2 ACK is valid only when `through_sequence == lease.last_sequence`.
- **INV-ACK-005** - ACK identity must match installation, stream epoch, lease ID, range, and digest.
- **INV-ACK-006** - Iris advances the cursor only after one transaction validates and commits the full lease range.
- **INV-ACK-007** - ReVanced deletes only the rows covered by the exact ACKed lease.
- **INV-ACK-008** - A conflicting replay produces durable poison state and no ACK.

## 6.4 Generation, privacy, and operation invariants

- **INV-GEN-001** - `persisted_at_ms` and `persisted_elapsed_ms` are evidence, not generation authority.
- **INV-GEN-002** - Known source epoch tokens map to exactly one source generation record, including pending or rejected lifecycle states.
- **INV-GEN-003** - Unknown or absent source epoch is `unattributed`; no active-at-ingest fallback is permitted.
- **INV-PRV-001** - Routine logs and health output contain no chat ID, user ID, watermark, event ID, batch ID, lease ID, source token, installation token, or payload.
- **INV-OPS-001** - Disabled ReVanced capture performs no outbox DB open, token creation, socket bind, or capture-state allocation beyond the bounded activation-marker check.
- **INV-OPS-002** - Disabled Iris ingestion performs no token read, socket connection, or read-receipt DB mutation beyond separately approved additive schema repair.
- **INV-OPS-003** - No rollback, restore, epoch reset, or poison resolution is automatic.

---

# 7. Capture ownership and persistence-outcome model

## 7.1 Required hook API

The extension API MUST use explicit handles:

```text
long enterPersistence(Object updater, Object values)
void markWatermarksStaged(Object updater, Object key, Object actualValue)
void completePersistence(long handle, Object result)
void abortPersistence(long handle, Throwable original)
```

Rules:

- `enterPersistence` returns `0` when capture is disabled, unavailable, or cannot safely bind a batch.
- A non-zero handle is unique within the process lifetime.
- `completePersistence(0, result)` and `abortPersistence(0, error)` are no-ops.
- The patch stores the returned handle in a dedicated local register.
- Every `RETURN_OBJECT` path invokes `completePersistence(handle, result)` before returning the original result.
- One catch-all handler invokes `abortPersistence(handle, original)` and immediately rethrows `original`.
- Extension methods catch their own internal failures but MUST NOT catch or replace KakaoTalk's original exception.

## 7.2 Exact staging requirement

Hooking every method return or checking only `key == "watermarks"` is insufficient. The patch MUST identify the one canonical mutation that writes the actual updater values map.

The hook must run immediately after the exact `Map.put(key, actualValue)` call and pass the real `actualValue`. The coordinator binds only advances proven to be represented in that value.

Acceptable strategies, in preference order:

1. Parse the actual staged watermark value and select only matching `(user_id, watermark)` entries.
2. Capture an immutable watermark snapshot at the canonical serializer-input construction point and bind that snapshot to the updater.
3. Bind a verified map revision token created at snapshot construction and consumed by the persistence call.

If the staged value cannot be interpreted or structurally proven for KakaoTalk 26.6.0, implementation MUST stop. Draining every pending advance for the room is prohibited.

## 7.3 Invocation states

```text
UNBOUND
  -> READY          exact staged value matched eligible advances
  -> DROPPED        capture capacity or structural proof failed

READY
  -> IN_FLIGHT      enterPersistence created a unique handle
  -> DROPPED        owner/capacity state became ambiguous before entry

IN_FLIGHT
  -> SUCCEEDED      result is Boolean.TRUE
  -> ROLLED_BACK    failure is proven to imply rollback or pre-commit exit
  -> UNCERTAIN      result or rollback cannot be proven
```

## 7.4 Outcome disposition matrix

| Observed condition | Required classification | Requeue? | Stream positions? |
|---|---|---:|---:|
| `Boolean.TRUE` with exact bound staged value | Successful batch | No | Events or confirmed-loss interval if local durability cannot be retained |
| `Boolean.FALSE` with proven rollback | Rolled back | Yes | No |
| Throw with proven rollback/pre-commit exit | Rolled back | Yes | No |
| `Boolean.FALSE` without proof | Uncertain outcome | No | No |
| Throw without proof | Uncertain outcome | No | No |
| Missing/mismatched handle | Uncertain outcome | No | No |
| Capacity eviction of ready/in-flight state | Uncertain capture disposition | No | No |
| Exact staged value cannot be decoded | Capture drop | No | No |
| Local durable queue later overflows after success | Confirmed loss | No | Yes |

## 7.5 Required bytecode proof

Before allowing false or throw requeue, the patch owner MUST inspect the complete KakaoTalk 26.6.0 persistence method and prove at least one of the following:

- the path occurs before the transaction success marker;
- the API guarantees rollback on that return/throw path;
- commit cannot have occurred before the path;
- a more authoritative transaction-result hook proves non-commit.

The proof, method fingerprint, instruction landmarks, and expected handler structure MUST be documented in the patch test fixture. An unproven path is `UNCERTAIN`, even when it appears to be a failure.

## 7.6 Capacity behavior

- Ready and in-flight state MUST have hard bounds.
- In-flight state MUST NOT be silently evicted and requeued.
- Eviction records aggregate uncertain/capture-drop counters by category.
- The coordinator MUST remain fail-open and bounded under reentry, concurrency, and hook mismatch.

---

# 8. Canonical stream and loss model

## 8.1 Shared stream coordinate

Events and confirmed-loss segments share one stream coordinate.

Example:

```text
101        EVENT
102..104   LOSS_SEGMENT
105        EVENT
```

A frame beginning at 105 is valid only when the same lease includes canonical loss coverage for 102 through 104 or Iris already committed that coverage.

## 8.2 Local suffix coverage

For the unacknowledged suffix:

```text
(last_acked_sequence, highest_issued_sequence]
```

ReVanced MUST maintain complete, non-overlapping coverage with event rows and loss segments. A startup integrity check MUST verify this before any socket bind. Failure creates local poison state.

## 8.3 Confirmed loss versus uncertain outcome

### Confirmed loss

Confirmed loss means Kakao persistence success is known, but individual events will not remain available for canonical transfer. Examples:

- bounded pruning of unacknowledged event rows;
- committed-batch retry compaction after local DB failure;
- an oversized proven-success batch intentionally represented only as loss;
- a hard local memory safety decision after success is already known.

Confirmed loss:

- consumes stream positions;
- carries dropped event and batch counts;
- is transferred to and permanently stored by Iris;
- advances the cursor after canonical commit;
- is deleted locally only after exact ACK.

### Uncertain outcome

Uncertain outcome means the system cannot prove whether Kakao committed. Examples:

- owner mismatch;
- missing call handle;
- timeout;
- unproven false or throw path;
- in-flight capacity eviction;
- malformed instrumentation state.

Uncertain outcome:

- consumes no stream positions;
- creates no canonical event or confirmed-loss segment;
- increments separate aggregate counters;
- cannot be attached to a later success.

## 8.4 Sequence allocation

### New event batch

1. Verify the batch ID and event IDs are new or exactly equal to an existing durable batch.
2. Reserve `event_count` contiguous positions in one transaction.
3. Insert immutable batch metadata.
4. Insert one event at each reserved position.
5. Advance `next_sequence` only if every insert and invariant succeeds.

### Ambiguous local retry

A retry first loads by `batch_id` and event IDs.

- Exact equality returns the existing range.
- Any different clock, event, source epoch, boot/session, count, or digest is a local integrity conflict and poisons the stream.
- No conflict-ignore path may advance counters or sequence state.

### Pruning existing events

In one transaction:

1. Select the oldest complete unleased remaining batch suffix.
2. Determine its exact position interval and count.
3. Insert an immutable loss segment covering those positions.
4. Delete the replaced event rows.
5. Increment cumulative confirmed-loss counters exactly once.
6. Preserve batch metadata until the loss segment is ACKed.

### Confirmed loss before event insertion

When success is known but the implementation chooses not to store individual events:

1. Allocate a contiguous interval equal to the known event count.
2. Insert batch metadata when retained.
3. Insert a loss segment for the interval.
4. Advance `next_sequence` in the same transaction.

If the DB is unavailable, the process retains a lightweight pending-loss record. Process death before that record becomes durable is part of the unavoidable pre-local-commit gap and MUST be counted when observable.

## 8.5 Loss-segment shape

A loss segment includes:

```text
loss_receipt_id
stream_epoch
first_sequence
last_sequence
dropped_event_count
dropped_batch_count
batch_id nullable
reason
persisted_at_ms nullable
persisted_elapsed_ms nullable
capture_session_id nullable
capture_boot_id nullable
source_epoch_token nullable
created_at_ms
content_digest
```

Constraints:

- `last_sequence - first_sequence + 1 == dropped_event_count` for normal event-position loss.
- A batch-scoped segment has `batch_id != NULL` and normally `dropped_batch_count == 1`.
- A last-resort pre-durable aggregate may have `batch_id == NULL` and `dropped_batch_count > 1`.
- Loss intervals never overlap.
- A reason is one of:
  - `bounded_prune`
  - `retry_compaction`
  - `oversized_batch`
  - `precommit_memory_compaction`
  - `operator_approved_rollback_gap`

No other reason may be added without protocol and schema review.

## 8.6 Large Kakao persistence batches

One Kakao batch may exceed a frame. The contract is:

- One `batch_id` may span multiple leases and frames.
- Batch metadata is immutable and repeated in every frame that references the batch.
- Iris creates the batch row on first sight and requires exact equality on all later frames.
- A lease may cover only a prefix or middle-free suffix chunk of the local unacknowledged batch.
- Because delivery is always oldest-first and ACK is a prefix, local remaining rows for a batch are always a suffix.
- Pruning a partially ACKed batch converts the entire remaining suffix into one loss segment.

Hard safety limits:

- Maximum event records in one Kakao successful batch retained individually: **16,384**.
- A larger successful batch is represented by one confirmed-loss segment with reason `oversized_batch`.
- This limit may be lowered by measured performance evidence but MUST NOT be raised without a separate review.

---

# 9. Protocol v2

## 9.1 Transport

- Android abstract Unix-domain socket through `LocalSocket`/Unix stream.
- UTF-8 JSON frames for transport compatibility.
- Every frame is prefixed by one unsigned 32-bit big-endian byte length. Zero length is invalid. The receiver rejects a length above the applicable control/stream bound before allocating the payload buffer.
- Maximum control frame: 16 KiB.
- Maximum stream frame: 256 KiB.
- Maximum event records per stream frame: 256.
- Maximum batch metadata records and loss-segment records per stream frame: 256 each.
- A stream frame may contain zero events when it contains one or more loss segments.
- Both lists empty is invalid.
- Client and server read/write timeouts are mandatory.
- Only one authenticated client session is served at a time.

## 9.2 Authentication and endpoint identity

- ReVanced accepts only peer UID 0.
- A random 32-byte installation token is stored in KakaoTalk `noBackupFilesDir` with owner-only permissions.
- `installation_id` is derived from `HMAC-SHA-256(token, ASCII("read-receipt-installation-id-v2"))`. Copy the first 16 digest bytes, set the high nibble of byte 6 to `0x8` (UUID version 8), and set the high two bits of byte 8 to `0b10` (RFC 4122 variant), preserving all other bits.
- The abstract socket name is ASCII `iris_rr_v2_` followed by the lowercase hexadecimal encoding of the first 16 bytes of `HMAC-SHA-256(token, ASCII("read-receipt-socket-v2"))`; it is never logged.
- `client_nonce` and `server_nonce` are independently generated 32-byte random values encoded as lowercase hexadecimal.
- `server_proof = HMAC-SHA-256(token, canonical("read-receipt-server-proof-v2", client_nonce, server_nonce, installation_id, state_digest))`.
- `client_proof = HMAC-SHA-256(token, canonical("read-receipt-client-proof-v2", client_nonce, server_nonce, installation_id, stream_epoch, state_digest, known_stream_epoch, last_committed_sequence, stream_status))`.
- A proof from one direction is never accepted in the other direction. Nonces and proofs are single-connection values and are not replayable.
- HMAC comparison is constant-time.

## 9.3 Canonical content digest

`lease_digest` MUST be independent of JSON object key order. All digest and proof inputs use the canonical encoder below; raw JSON bytes are never authenticated or hashed as canonical content.

Both implementations compute SHA-256 over a canonical binary encoding:

- every structure begins with its domain label encoded as a canonical string;
- signed 64-bit integers: two's-complement big-endian;
- non-negative counts, sequence values, and timestamps MUST fit in signed 64-bit range;
- UUIDs: 16 raw bytes;
- arbitrary octet strings: 32-bit big-endian byte length followed by raw bytes; hexadecimal nonces and digests are decoded to their 32 raw bytes before canonical encoding;
- nullable values: one presence byte followed by the canonical value;
- strings: 32-bit big-endian byte length followed by UTF-8 bytes;
- lists: 32-bit count followed by elements in stream order;
- enums: their exact lowercase ASCII protocol literal encoded as a canonical string;
- events: fixed field order from this specification;
- loss segments: fixed field order from this specification;
- batch metadata: sorted by `(first_sequence, batch_id)`.

Digest preimages are fixed as follows:

- `metadata_digest`: domain `read-receipt-batch-metadata-v2`, followed exactly by `batch_id`, `first_sequence`, `last_sequence`, `event_count`, `persisted_at_ms`, `persisted_elapsed_ms`, `capture_session_id`, nullable `capture_boot_id`, and nullable `source_epoch_token`.
- `content_digest`: domain `read-receipt-loss-content-v2`, followed exactly by `loss_receipt_id`, `first_sequence`, `last_sequence`, `dropped_event_count`, `dropped_batch_count`, nullable `batch_id`, `reason`, nullable `persisted_at_ms`, nullable `persisted_elapsed_ms`, nullable `capture_session_id`, nullable `capture_boot_id`, nullable `source_epoch_token`, and `created_at_ms`.
- `lease_digest`: domain `read-receipt-lease-v2`, followed by protocol version, installation ID, stream epoch, lease ID, first/last/previous sequence, all six cumulative diagnostic counters, sorted batch metadata including `metadata_digest`, ordered events, and ordered loss segments including `content_digest`.
- `state_digest`: domain `read-receipt-state-v2`, followed by installation ID, stream epoch, last ACKed sequence, highest issued sequence, nullable active-lease ID/range/digest/state, all six cumulative diagnostic counters, and stream status.

An event inside `lease_digest` is encoded exactly as `sequence`, `event_id`, `batch_id`, `chat_id`, `user_id`, and `watermark`. A batch or loss element includes both its listed fields and its independently verified digest. UUID fields are encoded as UUIDs, identifiers such as `chat_id`, `user_id`, and `watermark` are signed 64-bit integers, and counters/sequences/timestamps are non-negative signed 64-bit integers.

The six counters are confirmed dropped event/batch, uncertain outcome event/batch, and capture-drop event/batch counts. Digest fields never include themselves, and a local timestamp or retry count not present in the wire schema never enters a wire digest.

The protocol fixture directory MUST contain concrete binary-preimage hexadecimal and resulting SHA-256/HMAC vectors consumed unchanged by Java and Rust tests. Task 2 is blocked until both implementations reproduce every vector.

## 9.4 Handshake

### 9.4.1 `HELLO` - Iris to ReVanced

```json
{
  "type": "hello",
  "version": 2,
  "client_nonce": "64 lowercase hex characters"
}
```

### 9.4.2 `CHALLENGE` - ReVanced to Iris

```json
{
  "type": "challenge",
  "version": 2,
  "server_nonce": "64 lowercase hex characters",
  "installation_id": "uuid",
  "stream_epoch": "uuid",
  "last_acked_sequence": 0,
  "highest_issued_sequence": 0,
  "active_lease": null,
  "confirmed_dropped_event_count": 0,
  "confirmed_dropped_batch_count": 0,
  "uncertain_outcome_event_count": 0,
  "uncertain_outcome_batch_count": 0,
  "capture_drop_event_count": 0,
  "capture_drop_batch_count": 0,
  "stream_status": "active",
  "state_digest": "64 lowercase hex characters",
  "proof": "64 lowercase hex characters"
}
```

When present, `active_lease` contains only redaction-safe protocol state: lease ID, first/last sequence, digest, and state. It contains no chat/user/event payload.

### 9.4.3 `AUTH` - Iris to ReVanced

```json
{
  "type": "auth",
  "version": 2,
  "proof": "64 lowercase hex characters",
  "known_stream_epoch": null,
  "last_committed_sequence": 0,
  "stream_status": "new"
}
```

`stream_status` is one of `new`, `active`, or `poisoned`.

### 9.4.4 `AUTHENTICATED` or handshake `NACK`

ReVanced returns `authenticated` only when the rollback matrix below accepts the state. Otherwise it returns a bounded NACK and marks local poison when appropriate.

## 9.5 Rollback and restore matrix

| Condition | Classification | Automatic action |
|---|---|---|
| Iris has no stream; sender `last_acked == 0` | New stream | Accept |
| Iris has no stream; sender `last_acked > 0` | Iris DB rollback/loss | Poison |
| Same epoch; Iris cursor == sender last ACK | Normal | Accept |
| Same epoch; Iris cursor > sender last ACK and exact active lease ends at Iris cursor | ACK-loss replay | Accept exact replay |
| Same epoch; Iris cursor > sender last ACK without matching active lease | Sender state rollback/inconsistency | Poison |
| Same epoch; Iris cursor < sender last ACK | Iris rollback | Poison |
| Iris cursor > sender highest issued | ReVanced rollback or wrong restore | Poison |
| Iris cursor lies strictly inside active lease | Impossible partial commit/legacy conflict | Poison |
| Different epoch for known installation | Stream reset requiring operator review | Poison unless an explicit reset authorization exists |
| Unknown installation and new epoch with zero cursor | New installation | Accept |

No side may silently change its cursor or epoch to make the other side appear consistent.

## 9.6 `STREAM_BATCH`

The frame replaces the earlier event-only frame.

```json
{
  "type": "stream_batch",
  "version": 2,
  "installation_id": "uuid",
  "stream_epoch": "uuid",
  "lease_id": "uuid",
  "first_sequence": 1,
  "last_sequence": 2,
  "previous_sequence": 0,
  "lease_digest": "64 lowercase hex characters",
  "confirmed_dropped_event_count": 0,
  "confirmed_dropped_batch_count": 0,
  "uncertain_outcome_event_count": 0,
  "uncertain_outcome_batch_count": 0,
  "capture_drop_event_count": 0,
  "capture_drop_batch_count": 0,
  "batches": [],
  "events": [],
  "loss_segments": []
}
```

Validation rules:

1. Installation, epoch, lease, range, and digest match the active local lease.
2. `previous_sequence == first_sequence - 1`.
3. Events and loss segments are sorted and provide exact non-overlapping coverage of the entire lease range.
4. Event count is at most 256.
5. Serialized frame size is at most 256 KiB.
6. Every referenced batch has exactly one metadata entry in `batches`.
7. Batch metadata matches every event and batch-scoped loss segment.
8. Same `batch_id` across frames must have identical metadata and digest.
9. Cumulative counters are monotonic and canonical.
10. Unknown fields are rejected unless a later protocol version explicitly permits them.

## 9.7 `STATE_UPDATE`

When cumulative uncertain-outcome or capture-drop counters change while no stream lease is available, ReVanced sends an authenticated `STATE_UPDATE` without waiting for a reconnect:

```json
{
  "type": "state_update",
  "version": 2,
  "installation_id": "uuid",
  "stream_epoch": "uuid",
  "last_acked_sequence": 0,
  "highest_issued_sequence": 0,
  "confirmed_dropped_event_count": 0,
  "confirmed_dropped_batch_count": 0,
  "uncertain_outcome_event_count": 0,
  "uncertain_outcome_batch_count": 0,
  "capture_drop_event_count": 0,
  "capture_drop_batch_count": 0,
  "stream_status": "active",
  "state_digest": "64 lowercase hex characters"
}
```

`STATE_UPDATE` is cumulative and idempotent and is sent only when there is no active lease. Iris validates the authenticated stream identity, digest, non-decreasing counters, `last_acked_sequence`, `highest_issued_sequence`, and stream status without advancing the canonical cursor. It persists the aggregate state in one transaction and returns no stream ACK. A lost update is recovered by the next update, `CHALLENGE`, or `STREAM_BATCH`. Counter regression is a non-retryable conflict.

## 9.8 `ACK`

```json
{
  "type": "ack",
  "version": 2,
  "installation_id": "uuid",
  "stream_epoch": "uuid",
  "lease_id": "uuid",
  "through_sequence": 2,
  "lease_digest": "64 lowercase hex characters"
}
```

An ACK is valid only when:

- every identity field matches;
- `through_sequence == active_lease.last_sequence`;
- the digest matches;
- the lease is `active`, not `poisoned`;
- Iris has committed the exact lease content.

Partial ACK and ACK past the lease are protocol errors.

## 9.9 `NACK`

```json
{
  "type": "nack",
  "version": 2,
  "category": "sequence_hole",
  "expected_cursor": 100,
  "retryable": false
}
```

Allowed categories are bounded and non-sensitive:

- `sequence_hole`
- `range_mismatch`
- `lease_mismatch`
- `digest_mismatch`
- `conflicting_replay`
- `batch_conflict`
- `counter_regression`
- `stream_rollback`
- `unknown_epoch`
- `schema_unavailable`
- `internal_transient`

All categories except `schema_unavailable` and `internal_transient` create durable poison state. Transient NACKs preserve the active lease and use bounded retry backoff.

The `retryable` field MUST be `true` only for `schema_unavailable` and `internal_transient`; any category/boolean mismatch is itself a malformed protocol frame.

## 9.10 Exact replay

If Iris committed a lease but the ACK was lost:

1. ReVanced reconnects with the same lease.
2. The handshake cursor equals the lease end.
3. ReVanced sends the exact same stream frame.
4. Iris validates the stored committed lease digest and canonical rows.
5. Iris returns the same exact ACK without inserting duplicates.

A changed event, loss segment, batch field, range, or digest is a conflict.

---

# 10. ReVanced durable state and algorithms

## 10.1 Files and activation

The user-visible intermediate DB path remains the requested contract. Identity and marker files use `noBackupFilesDir`; the database stays under Android's database directory and is explicitly excluded from backup:

```text
<noBackupFilesDir>/iris_read_receipt_v2.enabled
<noBackupFilesDir>/iris_read_receipt_v2.token
/data/user/0/com.kakao.talk/databases/iris_read_receipts.db
<noBackupFilesDir>/iris_source_epoch_v1.marker
```

Changing the database path or filename requires a separate product decision and migration review. Android `data-extraction-rules`/backup rules MUST exclude `databases/iris_read_receipts.db`; moving the DB silently is not an acceptable substitute.

### Activation marker

- Absent, malformed, wrong owner, wrong type, symlink, or wrong mode means disabled.
- Marker contents are the exact ASCII string `enabled-v2\n`.
- Enabling or disabling requires a KakaoTalk process restart.
- The only permitted synchronous `Application.onCreate` I/O is one bounded no-follow open/stat/read of this marker, maximum 64 bytes.
- When disabled, hooks return immediately and no token, DB, socket, coordinator, or worker is initialized.

The patch's `default = false` remains a build-time opt-in and does not replace this runtime gate.

## 10.2 Identity and stream lifetime

- Token creation uses exclusive create, no-follow semantics, owner-only mode, file fsync, atomic rename when needed, and directory fsync.
- On DB open, the derived installation ID must equal the value stored in DB state.
- A new DB creates a new random `stream_epoch` and starts at sequence 1.
- Deleting or resetting the DB without the reviewed reset workflow is prohibited.
- Token rotation is an installation identity change and requires an explicit operation.

## 10.3 Logical schema

### `read_receipt_stream_state`

Singleton row:

```text
installation_id
stream_epoch
next_sequence
last_acked_sequence
highest_issued_sequence
confirmed_dropped_event_count
confirmed_dropped_batch_count
uncertain_outcome_event_count
uncertain_outcome_batch_count
capture_drop_event_count
capture_drop_batch_count
stream_status active|poisoned
poison_category nullable
created_at_ms
updated_at_ms
```

### `read_receipt_batches`

```text
stream_epoch
batch_id
first_sequence
last_sequence
event_count
persisted_at_ms
persisted_elapsed_ms
capture_session_id
capture_boot_id nullable
source_epoch_token nullable
metadata_digest
created_at_ms
PRIMARY KEY(stream_epoch, batch_id)
```

### `read_receipt_outbox`

```text
stream_epoch
sequence
event_id
batch_id
chat_id
user_id
watermark
PRIMARY KEY(stream_epoch, sequence)
UNIQUE(event_id)
FOREIGN KEY(stream_epoch, batch_id) -> read_receipt_batches
```

### `read_receipt_loss_segments`

Fields from Section 8.5, with uniqueness on `(stream_epoch, loss_receipt_id)` and non-overlap enforcement through transaction validation.

### `read_receipt_transfer_lease`

Singleton row:

```text
lease_id
stream_epoch
first_sequence
last_sequence
lease_digest
state active|poisoned
nack_category nullable
expected_cursor nullable
attempt_count
created_at_ms
updated_at_ms
```

### `read_receipt_diagnostic_counters`

Aggregate category counters only. No identifiers or payloads.

## 10.4 DB open integrity check

Before binding the socket, one read transaction verifies:

- stream state identity and numeric monotonicity;
- complete event/loss coverage of the unacknowledged suffix;
- no overlap;
- every outbox row references an exact batch;
- every active lease range is fully covered;
- lease digest can be reproduced;
- cumulative counters do not regress;
- no ACKed position remains in event or loss tables.

Failure sets durable `stream_status='poisoned'`. The server may expose redacted health but must not send data.

## 10.5 Committing a successful batch

### Fast path

After Kakao returns `Boolean.TRUE`:

1. Build one immutable committed batch with stable event IDs, batch ID, both clocks, capture session/boot, and source epoch.
2. If DB is ready, batch size is at most 256, and the immediate writer lock is available, attempt one synchronous transaction with SQLite busy timeout 0.
3. The synchronous path performs only prepared inserts and state updates. It does not open/migrate the DB, prune, scan file size, checkpoint WAL, create token/socket files, or drain unrelated retries.
4. On success, signal the sender.
5. On any local failure, enqueue the same immutable batch to the single background writer.

### Background writer

- Exactly one writer owns durable retries, pruning, size maintenance, and WAL maintenance.
- It uses bounded exponential backoff with jitter.
- It retries without requiring another watermark event.
- Ambiguous commit retries verify exact durable contents before mutation.
- Queue state exposes aggregate depth and oldest age.

### In-memory compaction

- Maximum retained full event records: 16,384.
- When the queue exceeds the record limit, the oldest confirmed-success batch is compacted into a lightweight pending-loss batch while preserving count, clocks, batch ID when possible, session/boot, and source epoch.
- Maximum pending batch records: 4,096.
- Beyond that, adjacent pending losses may coalesce into an aggregate precommit-loss record containing only counts and time bounds.
- On DB recovery, pending losses allocate stream positions and become durable loss segments.
- Process death before durable insertion remains the unavoidable pre-local-commit gap.

## 10.6 Claiming a lease

In one immediate transaction:

1. If a lease exists, return its exact stored range and reproduce its digest.
2. Otherwise select the oldest stream suffix starting at `last_acked_sequence + 1`.
3. Add events until 256 event records or the 256 KiB serialized limit would be exceeded.
4. Include any loss segment whose first position is next; a loss segment counts as one frame record even when it covers many positions.
5. Include immutable metadata for every referenced batch.
6. Compute the canonical digest.
7. Insert the active lease.
8. Commit and return the exact frame model.

The lease may include multiple batches and may split one large batch across frames.

## 10.7 Exact ACK transaction

One transaction verifies:

```text
installation_id matches derived identity
stream_epoch matches
lease_id matches
through_sequence == lease.last_sequence
lease_digest matches
lease.state == active
coverage is unchanged
```

Then it:

1. Deletes only leased event rows.
2. Deletes only fully ACKed loss segments.
3. Sets `last_acked_sequence = lease.last_sequence`.
4. Deletes batch rows with no remaining event/loss references.
5. Clears the lease.
6. Commits.

No `sequence <= through` bulk deletion is permitted without lease scope.

## 10.8 Pruning and storage caps

Hard caps:

- 250,000 unacknowledged event rows.
- 128 MiB across DB main file and WAL.

Rules:

1. Pruning is background-only.
2. It removes the oldest complete unleased remaining batch suffix.
3. It converts removed positions into durable loss segments in the same transaction.
4. It cannot touch any batch referenced by the active lease.
5. It runs until both caps are satisfied or no eligible batch remains.
6. If only a leased/protected batch and the current commit remain, temporary overage is allowed.
7. Overage is bounded by one protected batch plus one current transaction. A batch above 16,384 events is already represented as loss and cannot create row overage.
8. WAL checkpoint and file-size measurement run only on the maintenance writer.

## 10.9 Poison state

A local poison state is durable. It records only category, expected cursor, timestamps, and attempt count.

While poisoned:

- no new lease is created;
- an existing poisoned lease is not deleted or skipped;
- event capture may continue only if storage caps can still be maintained without touching poisoned data;
- health reports the poison category;
- operator action is required.

## 10.10 Process ownership

Before release, inspect the KakaoTalk manifest and runtime process names.

- If the persistence method runs only in the main process, gate activation to that exact process.
- If persistence can run elsewhere, implement a process-safe single writer and notification mechanism.
- Multiple independent process-local sockets or coordinators writing the same stream are prohibited.

---

# 11. Iris canonical state and ingestion algorithm

## 11.1 Logical schema

### `read_receipt_streams`

```text
installation_id
stream_epoch
last_committed_sequence
last_sender_acked_sequence
highest_sender_issued_sequence
reported_confirmed_dropped_event_count
reported_confirmed_dropped_batch_count
reported_uncertain_outcome_event_count
reported_uncertain_outcome_batch_count
reported_capture_drop_event_count
reported_capture_drop_batch_count
stream_status active|poisoned
poison_category nullable
first_seen_at_ms
last_seen_at_ms
PRIMARY KEY(installation_id, stream_epoch)
```

### `read_receipt_ingest_leases`

```text
installation_id
stream_epoch
lease_id
first_sequence
last_sequence
lease_digest
committed_at_ms
PRIMARY KEY(installation_id, stream_epoch, lease_id)
UNIQUE(installation_id, stream_epoch, first_sequence, last_sequence)
```

Committed lease receipts are retained to prove exact ACK-loss replay.

### `read_receipt_batches`

```text
installation_id
stream_epoch
batch_id
first_sequence
last_sequence
event_count
persisted_at_ms
persisted_elapsed_ms
capture_session_id
capture_boot_id nullable
source_epoch_token nullable
source_generation_id nullable
metadata_digest
PRIMARY KEY(installation_id, stream_epoch, batch_id)
```

### `read_receipt_events`

```text
event_id PRIMARY KEY
installation_id
stream_epoch
sequence
batch_id
chat_id
user_id
watermark
received_at_ms
UNIQUE(installation_id, stream_epoch, sequence)
FOREIGN KEY to read_receipt_batches
```

Batch clocks and source metadata are stored once in `read_receipt_batches`, avoiding inconsistent per-event copies.

### `read_receipt_loss_segments`

Canonical copy of every ACKed confirmed-loss segment, unique by receipt ID and stream range.

### `read_receipt_source_epochs`

```text
source_epoch_token PRIMARY KEY
source_generation_id UNIQUE
lifecycle_state
created_at_ms
activated_at_ms nullable
retired_at_ms nullable
```

The source-generation owner writes this mapping before publishing the marker.

## 11.2 Ingestion transaction

For each `STREAM_BATCH`, one immediate transaction performs the following in order:

1. Load or create the stream row.
2. Verify installation, epoch, sender state, and poison status.
3. Validate lease identity, range, digest, frame bounds, event IDs, loss IDs, and canonical coverage.
4. Require one of:
   - `first_sequence == last_committed_sequence + 1`; or
   - exact replay of a previously committed lease.
5. Validate cumulative counters are monotonic and compatible with included loss receipts.
6. Insert or exactly verify immutable batch metadata.
7. Resolve known source epoch tokens. Unknown/absent tokens remain null and unattributed.
8. Insert or exactly verify loss segments.
9. Insert or exactly verify events.
10. Verify that the transaction now has complete canonical coverage through `last_sequence`.
11. Insert or exactly verify the ingest lease receipt.
12. Advance `last_committed_sequence` to `last_sequence` only for a new contiguous lease.
13. Update aggregate sender state.
14. Commit.
15. Return an exact ACK for `last_sequence` and the lease digest.

Any conflict rolls back the entire transaction and produces NACK. There is no partial commit and no partial ACK.

## 11.3 Replay handling

- Exact event, loss, batch, and lease equality is idempotent.
- A duplicate event ID at a different sequence is a conflict.
- A duplicate sequence with different content is a conflict.
- A duplicate batch with different metadata is a conflict.
- A duplicate lease with a different digest or range is a conflict.
- A replay lower than the cursor that is not an exact stored lease is a conflict.

## 11.4 Poison state

Protocol/data conflicts set the stream to `poisoned` in a separate bounded transaction after the failed ingest transaction rolls back. Poison metadata contains no event identifiers.

While poisoned:

- no ACK is sent;
- the worker does not auto-skip or advance;
- retries are rate-limited;
- health exposes category and expected cursor;
- operator resolution is required.

Transient SQLite availability errors do not poison the stream and return a retryable NACK or disconnect.

`STATE_UPDATE` uses the same stream row and monotonic-counter validation in a separate immediate transaction. It never inserts an ingest lease, changes `last_committed_sequence`, or produces a stream ACK.

## 11.5 Analysis indexes

Required indexes include:

- `read_receipt_batches(source_generation_id, persisted_at_ms, installation_id, stream_epoch, batch_id)`;
- `read_receipt_events(installation_id, stream_epoch, batch_id, chat_id, user_id, watermark)`;
- `(installation_id, stream_epoch, sequence)`;
- `(installation_id, stream_epoch, batch_id)`;
- loss segments by stream range and reason;
- unattributed batches by received time.

SQLite cannot create a cross-table index. Analysis queries first constrain `read_receipt_batches` by generation/time and then join events through `(installation_id, stream_epoch, batch_id)`. Do not claim or generate an index whose columns span batch and event tables. Add `EXPLAIN QUERY PLAN` fixtures for the generation/member and generation/watermark query shapes before finalizing the physical schema; a derived projection is permitted only if those fixtures demonstrate that the two-table plan misses the documented analysis budget.

Queries MUST exclude unattributed batches by default unless explicitly requested.

---

# 12. Source-generation authority

## 12.1 Prohibited behavior

Remove and prohibit all historical generation selection based on `persisted_at_ms`. No wall-clock interval query may assign a retired generation.

`active_at_ingest` is not an emergency fallback because pre-reset backlog can arrive after a source reset.

## 12.2 Source epoch lifecycle

The source-generation owner performs this ordered transition:

1. Create the new source generation record in pending state.
2. Generate a random opaque source epoch token.
3. Insert the unique token-to-generation mapping in Iris DB.
4. Commit the mapping.
5. Write a temporary marker in the Kakao sandbox.
6. Fsync the marker.
7. Atomically rename it to the live marker path.
8. Fsync the containing directory.
9. Read back and verify the marker.
10. Activate the generation and retire the previous generation according to the existing lifecycle owner.

Because the mapping exists before publication, an event captured during a crash window can still map to the pending/rejected generation record. Analysis can use generation lifecycle state to decide whether to include it.

## 12.3 Marker format

The marker is small, versioned, and non-secret:

```text
version=1
source_epoch_token=<uuid>
```

Rules:

- regular file only;
- no symlink;
- owner/mode checks;
- maximum 256 bytes;
- strict parser;
- unknown version means no token;
- immediately after KakaoTalk returns `Boolean.TRUE` and the two persistence clocks are sampled, perform one bounded no-follow open, descriptor `fstat`, and maximum-256-byte read of the live marker; the token observed by that read belongs to the batch;
- open/read failure, malformed content, or an unavailable marker produces `unattributed`; a stale cached token MUST NOT be substituted;
- an optimization may cache parsed bytes only when every successful batch still performs a descriptor-based identity/version check proving that the live file is unchanged;
- token is stored in batch metadata but never logged.

## 12.4 Unknown token behavior

Unknown or absent token:

- event/loss evidence is still canonically committed;
- batch `source_generation_id` remains `NULL`;
- assignment is `unattributed`;
- ACK proceeds after commit;
- analysis excludes it by default;
- no automatic later wall-clock attribution occurs.

A separately reviewed append-only attribution receipt may be introduced later, but canonical rows are not silently rewritten.

## 12.5 Boot and session evidence

- `capture_session_id` is a random UUID created on each Kakao process start after activation.
- `capture_boot_id` is read from `/proc/sys/kernel/random/boot_id` when permitted.
- If unavailable, store `NULL`.
- `persisted_elapsed_ms` is comparable only within the same verified boot ID; when boot ID is null, compare only within the same capture session.

---

# 13. Migration, rollback, backup, and restore

## 13.1 Iris schema version strategy

The read-receipt schema is additive. Therefore:

- Do not increment `PRAGMA user_version` solely for these tables if the final main supports additive same-version repair.
- Integrate the tables into the current-schema repair/bootstrap path.
- Prove that the previous release binary opens and operates on a DB containing the additional tables.

If final-main repository contracts make same-version additive repair impossible:

1. Do not directly ship a future schema version that the current release rejects.
2. First ship a forward-compatible runtime that can open the future version or ignore the future additive objects.
3. Only then ship the schema-advancing release.

A direct un-staged version bump is prohibited.

## 13.2 ReVanced DB migration

The reviewed draft schema was not a released contract. The implementation should prefer a clean v2 schema for fresh installs.

If execution-time evidence finds a real legacy DB:

- never `DROP TABLE` automatically;
- rename legacy tables to a preserved read-only name;
- record row counts and schema hash;
- import only through a separately reviewed, idempotent path;
- retain unimported evidence until explicit cleanup approval.

## 13.3 Backup exclusion

Token, activation marker, and source marker MUST be stored in `noBackupFilesDir`. The required database path `/data/user/0/com.kakao.talk/databases/iris_read_receipts.db` MUST be excluded by Android `data-extraction-rules` and legacy backup rules. Accidental Auto Backup restore is not a supported recovery path.

## 13.4 Restore unit

The ReVanced recovery unit is:

```text
installation token + stream DB + activation marker
```

The source epoch marker is owned by the source-generation lifecycle and is restored through that lifecycle, not as arbitrary app data.

## 13.5 Restore conflict behavior

| Restore condition | Required behavior |
|---|---|
| DB and token restored together, state matches Iris | Resume after exact handshake |
| DB restored without matching token | New installation identity; old stream remains separate; operator review |
| Token restored without DB | Same installation, new epoch; handshake poisons until explicit stream reset approval |
| Iris DB rolled back behind sender ACK | Poison; restore newer Iris backup or create operator-approved rollback loss record |
| ReVanced DB rolled back behind Iris cursor | Poison; restore matching outbox backup or explicitly reset stream |
| Both restored to a mutually consistent point | Resume after exact state verification |

No component may silently mint a new epoch to hide a conflict.

## 13.6 Operator-approved rollback gap

When exact data cannot be recovered and the owner explicitly approves continuation:

- record an append-only operational decision;
- create a canonical loss segment with reason `operator_approved_rollback_gap` covering the exact unrecoverable positions;
- preserve previous and new cursor evidence;
- require a new stream epoch when exact positions cannot be reconstructed safely.

This is never automatic.

---

# 14. Security and privacy

## 14.1 Token file hardening

Use Android/Linux primitives in this order:

1. `android.system.Os.open` with exclusive/no-follow flags when available.
2. File-descriptor `fstat` to verify regular file, owner UID, mode, and size.
3. Read through the verified descriptor.
4. Fsync file and parent directory after creation.

If a platform primitive is unavailable, document the exact fallback and add a test that proves symlink and replacement attacks are rejected as far as the API permits.

## 14.2 Socket hardening

- Derived random abstract name.
- UID 0 peer check.
- HMAC mutual proof.
- One authenticated session.
- Read/write/connect timeouts.
- Frame bounds before allocation.
- Strict UUID, integer, enum, range, counter, and digest validation.
- Server teardown clears restartable static state.
- Authentication failures are rate-limited and do not reveal state.

## 14.3 Data minimization

Canonical and local event data contains only:

```text
chat_id
user_id
watermark
batch persistence clocks
capture session/boot evidence
source epoch token
stream/event/batch identifiers
receive time
```

It contains no message text, packet payload, nickname, profile, or classification verdict.

## 14.4 Logging

Routine logs use category and aggregate counts only.

Recommended rate-limit state:

```text
error_category
first_seen_at_ms
last_seen_at_ms
suppressed_count
```

- First occurrence may include a stack trace in debug builds.
- Production repeated errors are summarized.
- Identifiers, tokens, ranges, and payloads are never printed.

## 14.5 Access and retention

- Iris canonical history has no automatic deletion in this change because long-term analysis is an explicit product requirement.
- Access controls and backups follow existing Iris sensitive-data controls.
- Health endpoints expose aggregate state only.
- Any future retention policy requires a separate product and migration decision.

---

# 15. Availability, performance, and storage

## 15.1 Fail-open requirements

Capture, DB, token, socket, serialization, retry, NACK, and Iris failure MUST NOT:

- change KakaoTalk's return value;
- swallow or replace KakaoTalk's original exception;
- block indefinitely;
- crash the process intentionally;
- alter the existing reader-list UI behavior.

## 15.2 Hot-path restrictions

The synchronous Kakao path MUST NOT perform:

- DB open or migration;
- token creation;
- socket creation;
- pruning;
- file-size scan;
- WAL checkpoint;
- retry queue drain;
- source-generation mutation;
- network or socket I/O.

Allowed synchronous work when enabled and ready:

- bounded map/snapshot matching;
- immutable object construction;
- one bounded no-follow source-marker descriptor check/read of at most 256 bytes immediately after proven persistence success;
- optional immediate SQLite transaction for at most 256 events with busy timeout 0;
- signaling the background writer/sender.

## 15.3 Performance release budgets

Measure on the target Android/Redroid environment with the final APK:

| Path | Release budget |
|---|---:|
| Disabled hook p99 overhead | < 0.05 ms per hook |
| Enabled staged-value binding p99, 1/10/100 members | < 0.2 / 0.8 / 3 ms |
| Synchronous fast commit p99, 1/10/100 members | < 2 / 4 / 12 ms |
| Maximum observed synchronous callback | < 25 ms |
| Activation marker check p99 | < 2 ms |
| Source epoch marker observation p99 | < 2 ms |
| 256-event local IPC transfer and Iris commit p99 | < 250 ms excluding reconnect backoff |
| Worker shutdown after cancellation | < 2 seconds |

A budget miss blocks release or requires a reviewed architecture adjustment. Tests must record baseline and patched deltas.

## 15.4 Storage behavior

### ReVanced

- Event rows: maximum 250,000.
- Main DB + WAL: maximum 128 MiB, except bounded protected overage.
- Loss rows remain small and are deleted after ACK.
- Cumulative counters remain after ACK.

### Iris

No automatic deletion. Expose warnings for:

- canonical event row count;
- canonical loss row count;
- DB bytes;
- daily growth;
- oldest and newest observation time;
- unattributed count;
- poison stream count.

---

# 16. Observability and diagnostics

## 16.1 ReVanced aggregate health

Expose internally or through the authenticated protocol:

```text
activation_state
process_owner_state
db_ready
stream_status
last_acked_sequence
highest_issued_sequence
active_lease_state
active_lease_age_ms
active_lease_position_count
backlog_event_rows
backlog_loss_segments
backlog_bytes
retry_full_event_count
retry_pending_loss_count
retry_oldest_age_ms
confirmed_dropped_event_count
confirmed_dropped_batch_count
uncertain_outcome_event_count
uncertain_outcome_batch_count
capture_drop_event_count
poison_category
last_redacted_error_category
```

Do not expose actual IDs or payload values.

## 16.2 Iris aggregate health

```text
ingress_enabled
connection_state
authentication_state
stream_status
last_sender_acked_sequence
last_committed_sequence
highest_sender_issued_sequence
active_or_last_lease_age_ms
duplicate_replay_count
rejected_frame_count
nack_category_counts
confirmed_loss_event_count
confirmed_loss_batch_count
uncertain_sender_count
capture_drop_event_count
capture_drop_batch_count
unattributed_event_count
canonical_event_rows
canonical_loss_rows
poison_stream_count
```

## 16.3 Alert conditions

At minimum alert on:

- poison backlog;
- cursor or epoch conflict;
- active lease older than the configured threshold;
- backlog above 80 percent of row or byte cap;
- retry oldest age above threshold;
- any confirmed loss;
- increasing uncertain outcomes;
- unknown source epoch volume;
- repeated authentication failure;
- previous-runtime rollback smoke failure.

---

# 17. Test and verification matrix

P0 tests run before broad repository suites. Cross-language protocol tests consume the same fixtures and digest vectors.

## 17.1 Capture ownership tests

| ID | Test | Required result |
|---|---|---|
| CAP-001 | Exact staged value contains only a subset of pending room advances | Only represented advances bind |
| CAP-002 | Advance occurs after staged snapshot creation | It waits for the next updater |
| CAP-003 | Early return before `Map.put` | No ready state |
| CAP-004 | Same updater concurrent calls | Distinct handles; no cross-completion |
| CAP-005 | Nested/reentrant calls | Each handle closes its own state |
| CAP-006 | Begin hook fails and later completion runs | No older call is completed |
| CAP-007 | Throw path | Original exception rethrown unchanged; handle closed |
| CAP-008 | Unproven false/throw | Uncertain counter only; no requeue or event |
| CAP-009 | Proven rollback path | Exact advances requeued once |
| CAP-010 | 33 nested calls and 257 tracked updaters | Bounded; no unknown state reassigned |
| CAP-011 | UI-only sender/current-user synthesis | Never reaches capture hook |

## 17.2 Stream and lease model tests

| ID | Test | Required result |
|---|---|---|
| STR-001 | Events 101 and 103 without loss 102 | Reject, no ACK |
| STR-002 | Event 101, loss 102, event 103 | Commit and ACK through 103 |
| STR-003 | Loss-only frame | Commit and ACK exact range |
| STR-004 | Overlapping event/loss positions | Reject and poison |
| STR-005 | Active lease, cap exceeded, pruning runs, disconnect | Exact lease replays unchanged |
| STR-006 | ACK below lease end | Reject; rows remain |
| STR-007 | ACK above lease end | Reject; rows remain |
| STR-008 | ACK exact lease | Delete only lease rows and advance exact cursor |
| STR-009 | Commit succeeds, ACK lost | Exact replay produces same ACK |
| STR-010 | Same lease ID with different digest | Conflict and poison |
| STR-011 | One batch over 256 events | Multiple frames, immutable batch equality |
| STR-012 | Partially ACKed large batch then pruning | Remaining suffix becomes one loss segment |
| STR-013 | Oversized batch above 16,384 | Confirmed-loss segment, no event rows |

## 17.3 Retry and failure tests

| ID | Test | Required result |
|---|---|---|
| RET-001 | First local SQLite persist fails; no later event | Background retry commits same IDs |
| RET-002 | Commit result ambiguous | Exact content verification; no duplicate sequence |
| RET-003 | Retry full-event queue overflow | Oldest batch compacts to pending loss |
| RET-004 | Pending loss queue overflow | Aggregate precommit loss, bounded memory |
| RET-005 | DB recovers after compaction | Durable loss positions and counters written once |
| RET-006 | Process dies before local durable commit | Documented unavoidable gap; no false canonical row |
| RET-007 | DB/WAL exceeds byte cap | Complete unleased suffix pruning only |

## 17.4 Iris ingestion tests

| ID | Test | Required result |
|---|---|---|
| ING-001 | New stream, position 1 | Commit and ACK 1 |
| ING-002 | Exact duplicate delivery | Idempotent exact ACK |
| ING-003 | Duplicate sequence with different event | Rollback, poison, no ACK |
| ING-004 | Batch metadata changes across frames | Rollback, poison |
| ING-005 | Loss receipt conflict | Rollback, poison |
| ING-006 | Cursor lies inside lease | Handshake poison |
| ING-007 | Iris cursor behind sender last ACK | Handshake poison |
| ING-008 | Iris cursor ahead of sender highest issued | Handshake poison |
| ING-009 | ACK-loss exact active lease | Accept replay |
| ING-010 | Transaction commit fault before ACK | No ACK; replay safe |
| ING-011 | Transient SQLite unavailable | Retryable failure, no poison |
| ING-012 | Counter-only `STATE_UPDATE` while no lease exists | Aggregate counters persist; cursor unchanged; no stream ACK |
| ING-013 | Counter regression in `STATE_UPDATE` | Reject and poison; cursor unchanged |

## 17.5 Source-generation tests

| ID | Test | Required result |
|---|---|---|
| GEN-001 | Wall-clock rollback | No historical generation lookup |
| GEN-002 | Pre-reset backlog arrives after reset | Capture token maps to original generation or unattributed |
| GEN-003 | Unknown token | Canonical commit with null generation; ACK |
| GEN-004 | Marker written, crash before activation | Token maps to pending generation record |
| GEN-005 | Marker absent | Unattributed |
| GEN-006 | Different boot IDs | Elapsed times not compared across boots |
| GEN-007 | Boot ID unavailable | Session-only elapsed comparison |

## 17.6 Security and activation tests

| ID | Test | Required result |
|---|---|---|
| SEC-001 | ReVanced marker absent/invalid | No DB/token/socket/capture allocation |
| SEC-002 | Iris flag false/unset/blank/zero/invalid | No token read/socket/worker |
| SEC-003 | Token symlink/wrong mode/wrong owner/wrong length | Reject |
| SEC-004 | Non-root socket client | Reject |
| SEC-005 | Wrong HMAC | Reject without state leak |
| SEC-006 | Socket squatter without token | Iris rejects proof; derived endpoint limits collision |
| SEC-007 | Oversized or malformed frame | Reject before SQLite mutation |
| SEC-008 | Server/client timeout | Connection closes; lease remains |
| SEC-009 | Server thread exits | Static state clears and restart is possible |

## 17.7 Migration, restore, and artifact tests

| ID | Test | Required result |
|---|---|---|
| MIG-001 | Fresh ReVanced schema | All constraints and coverage checks pass |
| MIG-002 | Legacy tables present | Preserved/renamed; no drop |
| MIG-003 | New Iris DB | Additive read-receipt schema present |
| MIG-004 | Current Iris DB missing additive table | Repair creates it transactionally |
| MIG-005 | Previous release binary opens new DB | Passes rollback smoke |
| RST-001 | Iris rollback behind sender ACK | Poison |
| RST-002 | ReVanced rollback behind Iris cursor | Poison |
| RST-003 | DB/token mismatch | Operator-review state |
| APK-001 | Approved original APKM full patch | Build succeeds and hooks match expected counts |
| APK-002 | Exact approved delta input, if retained | Hash/signer/version gate passes |
| APK-003 | Different resigned APK | Rejected before mutation |
| APK-004 | Double application | Fails before first mutation |
| APK-005 | Output provenance | Input/output hash, signer, heads, tree, tools recorded |

## 17.8 Property and fault-injection tests

Model generators should produce random valid and invalid sequences of:

- event insertion;
- confirmed loss conversion;
- lease claim;
- disconnect;
- exact replay;
- ACK;
- pruning;
- local commit ambiguity;
- Iris transaction fault;
- DB restore and cursor rollback.

Properties:

1. No ACKed position lacks canonical event/loss coverage.
2. No local unacknowledged position lacks event/loss coverage.
3. A leased position is never pruned.
4. Cursor never decreases or skips uncovered positions.
5. Exact replay is idempotent.
6. Conflicting replay never advances state.
7. Unknown outcome never becomes an event or confirmed loss.
8. Cumulative counters never decrease or double-increment on retry.

Fault injection points must cover every transaction statement boundary in lease claim, local batch commit, pruning conversion, Iris ingest, and ACK deletion.

---

# 18. Dependency-ordered execution plan

## Task 0 - Establish the final integration base

- [ ] Confirm final Iris branch/commit and checkout writer ownership.
- [ ] Record fresh status and reflog evidence for all relevant checkouts.
- [ ] Integrate onto approved latest main only after ref mutation approval.
- [ ] Re-read current schema version, repair contract, release version, and previous binary behavior.
- [ ] Move the reviewed draft to `Iris/docs/read-receipt-ingress-v2.md` only after Iris writer ownership is available; never commit the staging copy to `chat-bot-go-kakao`.
- [ ] Stop on base movement or overlapping dirty files.

## Task 1 - Commit the protocol specification and fixtures

- [ ] Store this normative protocol in `Iris/docs/read-receipt-ingress-v2.md`.
- [ ] Add language-neutral fixtures and canonical digest vectors.
- [ ] Fix the unsigned 32-bit big-endian frame prefix, version-8 installation UUID bits, proof preimages, and all digest field orders in executable fixtures.
- [ ] Add failing Rust and Java model tests for every handshake, stream, loss, replay, ACK, and rollback case.
- [ ] Prove event/loss shared-coordinate behavior before DB implementation.

## Task 2 - Implement ReVanced activation, identity, and DB schema

- [ ] Add default-off runtime marker.
- [ ] Add hardened token and derived installation/socket identity.
- [ ] Implement stream, batch, event, loss, lease, and diagnostic tables.
- [ ] Add startup integrity and poison-state checks.
- [ ] Add backup exclusion.

## Task 3 - Close capture ownership and outcome classification

- [ ] Replace implicit stack ownership with explicit handles.
- [ ] Inject all-return completion and catch-all abort/rethrow.
- [ ] Hook the exact staged value mutation.
- [ ] Document and test rollback proof for each requeue path.
- [ ] Separate uncertain outcomes from confirmed loss.

## Task 4 - Implement durable writer, retry, lease, ACK, and pruning

- [ ] Implement bounded fast commit and single background writer.
- [ ] Implement exact ambiguous-retry verification.
- [ ] Implement full-event to pending-loss compaction.
- [ ] Implement lease claim/replay and canonical digest.
- [ ] Implement exact full-lease ACK deletion.
- [ ] Implement row/byte caps and lease-safe loss conversion.

## Task 5 - Implement Iris canonical schema and contiguous ingestion

- [ ] Add stream, lease receipt, batch, event, loss, and source epoch tables.
- [ ] Implement one-transaction validation and commit.
- [ ] Implement cumulative `STATE_UPDATE` ingestion without cursor advancement.
- [ ] Implement exact replay and poison state.
- [ ] Implement exact ACK only after commit.
- [ ] Add aggregate metrics through existing worker metrics owners.

## Task 6 - Implement source epoch lifecycle

- [ ] Add token mapping before marker publication.
- [ ] Implement atomic marker write/read contract through the existing source-generation owner.
- [ ] Remove wall-clock generation lookup.
- [ ] Preserve unknown tokens as unattributed.
- [ ] Verify analysis queries exclude unattributed data by default.

## Task 7 - Close migration, rollback, and restore

- [ ] Use additive same-version repair when supported.
- [ ] Run the actual previous binary against the new DB.
- [ ] Preserve any discovered legacy ReVanced tables.
- [ ] Implement handshake rollback matrix.
- [ ] Document operator-approved reset/loss procedures.

## Task 8 - Harden IPC, process ownership, and hot paths

- [ ] Add derived endpoint, UID/HMAC proof, strict parsers, and timeouts.
- [ ] Verify one process owner or implement process-safe notification.
- [ ] Remove DB/token/socket/pruning work from hot paths.
- [ ] Add server restartability and rate-limited diagnostics.

## Task 9 - Close APK compatibility and provenance

- [ ] Prefer full rebuild from approved original APKM.
- [ ] If a delta lane remains, pin exact input hash, signer, package, version, and extension marker.
- [ ] Inspect hook counts and handler structure at dex level.
- [ ] Verify double application fails before mutation.
- [ ] Generate local provenance manifest.

## Task 10 - Run P0 and repository gates

- [ ] Pass all CAP, STR, RET, ING, GEN, SEC, MIG, RST, and APK P0 tests.
- [ ] Pass property tests and crash-boundary fault injection.
- [ ] Pass performance budgets on the target environment.
- [ ] Run focused ReVanced tests and Android patch build.
- [ ] Run focused Iris tests, formatting, Clippy/build, and repository contracts.
- [ ] Run full repository verification only after P0 and focused gates pass.

---

# 19. Release and operational handoff

After code completion, use the current Iris operational runbooks. Before any live mutation:

1. Re-check Redroid, Iris, Zygisk/LSPosed, source-generation, and quarantine state read-only.
2. Stop on an active writer, open quarantine candidate, stale source-generation evidence, or unreviewed backup state.
3. Obtain approval for a fresh data-preserving backup when runtime state changed.
4. Present exact APK/runtime artifacts, hashes, signer, source heads/trees, impact, rollback point, and install strategy.
5. Verify both ReVanced and Iris are inactive before enablement.
6. Enable ReVanced marker and Iris flag only in the approved order.
7. Restart only the explicitly approved process/service.
8. Smoke one real persistence observation through:
   - exact staged-value capture;
   - durable local stream commit;
   - lease creation;
   - Iris canonical transaction;
   - exact ACK;
   - reconnect replay after forced ACK loss.
9. Print no identifiers during smoke validation.
10. Keep push, install, restart, source-generation apply, backup creation, reset, poison resolution, and cleanup behind explicit gates.

Recommended activation order:

```text
Iris schema/runtime deployed with ingress flag off
-> verify previous-runtime rollback point
-> approved patched APK installed with ReVanced marker absent
-> verify both sides inactive
-> create ReVanced activation marker
-> restart KakaoTalk
-> enable Iris ingress flag
-> verify handshake and empty/new stream
-> perform bounded smoke
```

The order may be reversed only when a reviewed operational reason proves no evidence can be emitted before Iris is ready.

---

# 20. Acceptance gates and stop rules

## 20.1 Implementation acceptance

The implementation is ready for release review only when all are true:

- Events and confirmed loss share one contiguous stream coordinate.
- Uncertain outcome is separate and cannot become canonical evidence.
- Exact staged-value matching is proven for KakaoTalk 26.6.0.
- Every invocation has a unique handle closed on all paths.
- Requeue occurs only on proven rollback.
- One durable lease replays unchanged.
- ACK is exact full lease only.
- Loss-only frames work.
- Large batches split safely across frames.
- Handshake detects both sides' rollback and epoch mismatch.
- Unknown source epoch remains unattributed.
- ReVanced and Iris default-off behavior is tested.
- Poison state is durable and cannot be auto-skipped.
- Row and byte caps are enforced without touching leased evidence.
- Previous-runtime rollback smoke passes.
- Artifact provenance ties the reviewed tree to the exact output.
- All P0 tests, model properties, fault injection, and performance budgets pass.

## 20.2 Stop rules

Stop implementation or release immediately if any path can:

- delete a leased row or loss segment;
- ACK a partial lease or non-contiguous prefix;
- accept `[101, 103]` without loss coverage for 102;
- attach an unknown outcome to a later success;
- infer source generation from wall clock;
- auto-accept unknown epoch or rollback;
- silently reset stream identity;
- drop legacy evidence during migration;
- access DB/token/socket while disabled beyond the activation-marker contract;
- perform unbounded maintenance on KakaoTalk's synchronous path;
- build from an APK whose hash/signer/provenance is not approved;
- mutate source-generation lifecycle outside its current owner;
- proceed while the integration base or writer ownership is uncertain.

External writes, commits, pushes, installs, deployments, restarts, backups, resets, poison resolutions, and source-generation mutations require explicit current-turn authorization.

---

# Appendix A. Example stream frames

## A.1 New event-only stream

```json
{
  "type": "stream_batch",
  "version": 2,
  "installation_id": "11111111-1111-4111-8111-111111111111",
  "stream_epoch": "22222222-2222-4222-8222-222222222222",
  "lease_id": "33333333-3333-4333-8333-333333333333",
  "first_sequence": 1,
  "last_sequence": 2,
  "previous_sequence": 0,
  "lease_digest": "<fixture digest>",
  "confirmed_dropped_event_count": 0,
  "confirmed_dropped_batch_count": 0,
  "uncertain_outcome_event_count": 0,
  "uncertain_outcome_batch_count": 0,
  "capture_drop_event_count": 0,
  "capture_drop_batch_count": 0,
  "batches": [
    {
      "batch_id": "44444444-4444-4444-8444-444444444444",
      "first_sequence": 1,
      "last_sequence": 2,
      "event_count": 2,
      "persisted_at_ms": 1000,
      "persisted_elapsed_ms": 2000,
      "capture_session_id": "55555555-5555-4555-8555-555555555555",
      "capture_boot_id": null,
      "source_epoch_token": null,
      "metadata_digest": "<fixture digest>"
    }
  ],
  "events": [
    {
      "sequence": 1,
      "event_id": "66666666-6666-4666-8666-666666666666",
      "batch_id": "44444444-4444-4444-8444-444444444444",
      "chat_id": 10,
      "user_id": 20,
      "watermark": 30
    },
    {
      "sequence": 2,
      "event_id": "77777777-7777-4777-8777-777777777777",
      "batch_id": "44444444-4444-4444-8444-444444444444",
      "chat_id": 10,
      "user_id": 21,
      "watermark": 31
    }
  ],
  "loss_segments": []
}
```

## A.2 Loss-only frame

```json
{
  "type": "stream_batch",
  "version": 2,
  "installation_id": "11111111-1111-4111-8111-111111111111",
  "stream_epoch": "22222222-2222-4222-8222-222222222222",
  "lease_id": "88888888-8888-4888-8888-888888888888",
  "first_sequence": 3,
  "last_sequence": 5,
  "previous_sequence": 2,
  "lease_digest": "<fixture digest>",
  "confirmed_dropped_event_count": 3,
  "confirmed_dropped_batch_count": 1,
  "uncertain_outcome_event_count": 0,
  "uncertain_outcome_batch_count": 0,
  "capture_drop_event_count": 0,
  "capture_drop_batch_count": 0,
  "batches": [],
  "events": [],
  "loss_segments": [
    {
      "loss_receipt_id": "99999999-9999-4999-8999-999999999999",
      "first_sequence": 3,
      "last_sequence": 5,
      "dropped_event_count": 3,
      "dropped_batch_count": 1,
      "batch_id": null,
      "reason": "precommit_memory_compaction",
      "persisted_at_ms": null,
      "persisted_elapsed_ms": null,
      "capture_session_id": null,
      "capture_boot_id": null,
      "source_epoch_token": null,
      "created_at_ms": 3000,
      "content_digest": "<fixture digest>"
    }
  ]
}
```

## A.3 Mixed frame

```text
cursor before frame: 100
lease coverage:
  101 EVENT
  102..104 LOSS_SEGMENT
  105 EVENT
ACK after commit: 105
```

## A.4 Invalid sequence hole

```text
cursor before frame: 100
frame events: 101, 103
loss segments: none
result: NACK sequence_hole, expected_cursor=100, no ACK
```

---

# Appendix B. Core state transitions

## B.1 ReVanced lease

```text
NONE
  -> ACTIVE       claim exact range
ACTIVE
  -> NONE         exact ACK committed locally
  -> ACTIVE       disconnect/replay
  -> POISONED     non-retryable NACK or local integrity conflict
POISONED
  -> POISONED     retries/health only
  -> NONE         explicit reviewed operator resolution
```

## B.2 Iris stream

```text
NEW
  -> ACTIVE       first contiguous lease committed
ACTIVE
  -> ACTIVE       next contiguous lease or exact replay
  -> POISONED     conflicting replay, rollback, epoch/range/digest conflict
POISONED
  -> POISONED     no automatic cursor change
  -> ACTIVE/NEW   explicit reviewed restore or reset procedure
```

## B.3 Capture call

```text
READY
  -> IN_FLIGHT(handle)
IN_FLIGHT
  -> SUCCESS      Boolean.TRUE
  -> ROLLBACK     proven false/throw rollback
  -> UNCERTAIN    every unproven outcome
```

---

# Appendix C. Repository file map

## ReVanced patches

- `patches/src/main/kotlin/app/revanced/patches/kakaotalk/chatlog/RecordReadReceiptTimestampsPatch.kt`
- `patches/src/main/kotlin/app/revanced/patches/kakaotalk/chatlog/fingerprints/ReadReceiptCaptureFingerprint.kt`
- `extensions/kakaotalk/src/main/java/app/revanced/extension/kakaotalk/chatlog/readreceipt/ReadReceiptPersistence.java`
- `extensions/kakaotalk/src/main/java/app/revanced/extension/kakaotalk/chatlog/readreceipt/ReadReceiptPersistenceCoordinator.java`
- `extensions/kakaotalk/src/main/java/app/revanced/extension/kakaotalk/chatlog/readreceipt/ReadReceiptDatabase.java`
- `extensions/kakaotalk/src/main/java/app/revanced/extension/kakaotalk/chatlog/readreceipt/ReadReceiptOutboxServer.java`
- focused coordinator, protocol model, Android SQLite, patch-structure, and dex verification tests
- `extensions/kakaotalk/build.gradle.kts`
- `gradle/libs.versions.toml`
- Android backup exclusion resources/manifest as required

## Iris

- `docs/read-receipt-ingress-v2.md`
- `native/iris-runtime/src/runtime/workers/read_receipt_ingress.rs`
- `native/iris-runtime/src/sqlite/read_receipt.rs`
- `native/iris-runtime/src/sqlite/iris_db/schema/read_receipts.rs`
- read-receipt SQL schema assets
- `native/iris-runtime/src/sqlite/iris_db/migration.rs`
- `native/iris-runtime/src/sqlite/iris_db/repair/schema_catalog.rs`
- existing worker metrics owners under `native/iris-runtime/src/runtime/workers/metrics/`
- focused worker and SQLite tests
- `tools/iris-control/src/env_contract.rs`
- `README.md`
- `docs/operations/current.md`
- existing source-generation owner and operations contract for marker lifecycle

---

# Appendix D. Change log from the previous remediation plan

| Previous ambiguity | Revision 2.1 decision |
|---|---|
| Dense sequence applied only to events | Events and confirmed-loss segments share one coordinate |
| False/throw could be requeued generally | Requeue only when rollback is proven |
| Unknown outcomes were described as loss | Uncertain outcomes are separate and consume no positions |
| ACK could advance or partially clear a lease | Exact full-lease ACK only |
| Event frame required events | Loss-only stream frame is valid |
| Large batch/frame relationship incomplete | One batch may span frames; metadata is immutable and repeated |
| Restore tests lacked handshake fields | Sender/receiver cursors, epoch, highest issued, and lease are compared during auth |
| `active_at_ingest` remained an emergency option | Unknown epoch is always unattributed |
| Hook targeted method returns/key name | Hook exact `Map.put` and validate actual staged value |
| Only Iris had a runtime flag | ReVanced has a separate default-off activation marker |
| Poison backlog was conceptual | Poison is durable DB state and cannot auto-skip |
| Token, DB, and identity restore were loosely related | Token-derived installation ID and one restore unit are normative |
| Hot-path guidance was qualitative | Forbidden operations and measurable budgets are specified |
| Logging guidance lacked suppression | Category-based rate limiting and suppression counters are required |
| Requested DB path was silently replaced by a `noBackupFilesDir` filename | Keep `/data/user/0/com.kakao.talk/databases/iris_read_receipts.db` and exclude it through Android backup rules |
| HMAC, length prefix, and digest preimages were descriptive | Fix frame endianness, proof domains, UUID bits, field order, and cross-language vectors |
| Source marker freshness conflicted with hot-path restrictions | Sample clocks first, then permit one bounded descriptor-based marker observation per successful batch |
| Uncertain/capture counters were visible only during handshake | Add cumulative authenticated `STATE_UPDATE` without cursor advancement |
| Analysis index spanned two SQLite tables | Use concrete batch/event indexes and require `EXPLAIN QUERY PLAN` fixtures |
| Execution gate depended on a fixture created by Task 1 | Permit Tasks 0-1 as preparation and gate Task 2+ on fixture parity |

---

**End of specification**
