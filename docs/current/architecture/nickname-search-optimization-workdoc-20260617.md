# Nickname Search Optimization Workdoc

Status: draft
Date: 2026-06-17
Scope: ChatBotGo `!닉검색`, `!고정닉`, Iris nickname-history read path

## Decision

The optimization should be Iris-centric.

- Iris remains the SSOT for Kakao current member state, current nicknames, and nickname history.
- The static-secret master documented in `../runbooks/designated-user-names.md` remains the SSOT for `DESIGNATED_USER_NAMES`.
- ChatBotGo may keep only derived, delete-and-rebuildable caches or indexes.
- ChatBotGo must not use local nickname state to short-circuit Iris history queries or prove that no history exists.

The five-way cross-debate result changed the original priority:

1. P0 is an Iris-side indexed exact nickname-history search API.
2. P1 is a ChatBotGo validated cache/projection, only after Iris exposes freshness/completeness proof.
3. P2 is local command-path cleanup: request-scoped fetch reuse, short TTL current-member cache, and an in-memory designated-name reverse index.

## Current Evidence

ChatBotGo currently handles `!닉검색` by combining:

- room-scoped designated-name reverse lookup;
- Iris `ListMembers`;
- Iris `SearchNicknameByExact`.

`SearchNicknameByExact` currently calls Iris `GetRoomEventsByType(member_nickname_updated)` and filters the full nickname-event history in Go. This preserves SSOT but makes each exact nickname reverse search scale with event history depth.

Iris already has:

- `sourceLogId`/`source_log_id` as stable nickname-event identity;
- `GetRoomEventsByType`;
- `GetRoomUserEvents`;
- durable `room_member_nickname_events`.

Iris does not currently expose a nickname exact reverse-search endpoint, and the durable nickname event table currently has `(chat_id, user_id, source_log_id)` indexing rather than previous/current display-name indexes.

## P0: Iris Exact Search API

Add an Iris endpoint backed by the durable nickname ledger:

```text
GET /rooms/{chatId}/nickname-history/search?match=exact&name=<trimmed-name>&limit=50
```

Required response semantics:

```json
{
  "complete": true,
  "asOfSourceLogId": 165595,
  "durableHeadSourceLogId": 165595,
  "matches": []
}
```

Rules:

- `name` uses the same trim-space exact-match semantics ChatBotGo currently uses.
- `complete=true` plus empty `matches` is the only authoritative no-history/no-match response.
- Iris transport/storage errors and `complete=false` must not become `not_found` in ChatBotGo.
- The endpoint should be bounded by `limit`; add pagination before any caller depends on unbounded results.
- Add Iris indexes for `(chat_id, previous_display_name, source_log_id)` and `(chat_id, current_display_name, source_log_id)` or an equivalent query shape.

ChatBotGo consumes this API through iris-client-go. The old `GetRoomEventsByType` compatibility fallback has been removed; `IrisRoomClient` requires the nickname history search API.

## P1: Validated ChatBotGo Cache

Use this only if P0 plus local command-path cleanup is still too slow or too expensive.

A ChatBotGo projection/cache is valid only when it carries explicit completeness proof from Iris. A local miss may become `not_found` only when all conditions hold:

```text
complete == true
expires_at > now
as_of_source_log_id >= iris_head_source_log_id
status == "fresh"
```

Any stale, incomplete, expired, or mismatched projection must call Iris exact search or return a lookup failure/partial response. Webhook delivery can warm or invalidate cache rows, but it cannot prove completeness.

## P2: Local Command-Path Cleanup

Low-risk local improvements:

- build `map[roomID]map[designatedName][]userID` from loaded `DESIGNATED_USER_NAMES`;
- sort user id lists deterministically;
- log only redacted counts/hashes, never the full map or real user ids;
- avoid duplicate `GetMembers` calls within one command path;
- add a short TTL current-member cache only for current-nickname enrichment.

Current-member cache rules:

- source is Iris `GetMembers`;
- stale current nicknames are not authoritative;
- history `not_found` must not depend on current-member cache state;
- failure may degrade display to `(현재 닉 불명)`.

## Implementation Boundaries

Expected repositories:

- `Iris/`: add exact search route, ledger query helper, SQLite indexes, runtime tests.
- `iris-client-go/`: add typed client method and exported response types.
- `chat-bot-go-kakao/`: wire `SearchNicknameByExact` to the new client method and preserve fail-closed response semantics.

Do not mutate live static secrets, deploy, restart services, or update production env as part of this work without explicit approval and `chatbotgo-ops` routing.

## Validation

Targeted commands:

```bash
cd /home/kapu/work/iris-stack/Iris
cargo test --manifest-path native/Cargo.toml -p iris-runtime nickname
cargo test --manifest-path native/Cargo.toml -p iris-runtime rooms

cd /home/kapu/work/iris-stack/iris-client-go
go test ./...

cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go test ./internal/bot/profile ./internal/bot
./scripts/pre-commit-go-checks.sh
```

Run broader gates only when the touched files justify them.

## Detailed Plan

The local execution checklist is stored at:

```text
docs/agent-workflows/plans/2026-06-17-nickname-search-optimization.md
```

That path is intentionally ignored by this repository as an agent workflow artifact. This workdoc is the source-controlled architectural record.
