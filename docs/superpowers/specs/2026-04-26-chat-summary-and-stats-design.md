# Chat Summary And Stats Commands Design

## Goal

Add two optionless Kakao room commands:

- `!요약`: summarize the room messages that have not yet been summarized, up to 300 messages per run.
- `!채팅량`: show a fixed chat-volume ranking for the current room.

The commands must fit the existing exact-prefix command router and preserve the current `!질문`, image, session, admin, and memory flows.

## User Experience

`!요약` sends an immediate progress reply, then a final summary reply:

```text
채팅 요약 중...

✅ 채팅 N건의 요약 완료

════════════════════

제목
요약 본문

...
```

The summary style is topic-based. It should group related conversation into concise Korean sections, similar to the sample provided by the user.

`!채팅량` has no arguments. It returns a fixed recent 7-day Top 10 ranking for the room, sorted by descending message count.

## Scope Rules

`!요약` tracks progress by room and thread scope:

- If a previous successful summary exists, summarize messages after the saved cursor.
- If no saved cursor exists, summarize the latest available messages.
- Summarize at most 300 messages in one run.
- Update the cursor only after the final summary reply succeeds.
- If there are no unsummarized messages, reply with a short "요약할 새 채팅이 없습니다." message.

The cursor key should include room ID and thread ID when the incoming command is thread-bound, so root room and thread summaries do not overwrite each other.

`!채팅량` is fixed:

- period: 7 days
- limit: 10
- no user-facing options or subcommands

## Data Sources

Use the existing `iris-client-go v0.11.1` allowlisted query APIs:

- `QueryRecentMessages` for recent room messages.
- `QueryMemberStats` for member message-count ranking.

Add a small local Postgres store for summary cursors. The cursor records the latest summarized message ID per summary scope.

The first implementation should not add a full local message ledger. The current Iris API can return recent messages directly, and the requested maximum is 300 messages. If future requirements need guaranteed coverage beyond Iris' recent-message window, a message ledger can be added later.

## Architecture

Add a new chat analytics boundary in `internal/bot`:

- `chatAnalyticsClient`: wraps Iris recent-message and member-stats queries behind bot-owned types.
- `chatSummaryCursorStore`: stores and loads the last summarized message ID.
- `summary_handler.go`: handles `!요약` and `!채팅량`.

Wire the Iris-backed analytics client and Postgres cursor store in `internal/app`.

The summary generator should reuse the existing `generator` interface with a dedicated prompt message set. It should not go through the normal `!질문` session/memory pipeline, because the command summarizes room messages rather than the caller's personal question session.

## Filtering

For `!요약`, exclude messages that are not useful source material:

- blank messages
- the triggering `!요약` message
- bot progress/final summary messages when they can be identified from text

Keep ordinary user messages, including command-like messages from the room, because they may be relevant to what the room discussed.

When nickname data is unavailable in `RecentMessage`, render speakers as `user:<id>` in the prompt. The final summary should focus on topics rather than exposing user IDs unnecessarily.

## Error Handling

If recent messages cannot be loaded, reply with the standard generation failure style through a dedicated message key.

If generation fails or the generated answer fails safety validation, do not update the cursor.

If the final reply fails, do not update the cursor.

If cursor update fails after a successful final reply, log a warning. The next `!요약` may repeat the same interval, which is safer than losing unsummarized messages.

## Testing

Follow test-first implementation:

- Parser tests for exact `!요약` and `!채팅량`, and rejected suffixed variants.
- Handler tests for:
  - first summary uses recent messages up to 300
  - subsequent summary uses messages after cursor
  - no unsummarized messages returns the empty-state reply
  - cursor updates only after successful final reply
  - generation failure does not update cursor
  - chat ranking renders Top 10 in descending order
- App wiring tests where practical.

Run focused Go tests for touched packages, then the standard repository gate if the working tree allows it:

```bash
go test ./internal/bot ./internal/app
./scripts/pre-commit-go-checks.sh
```

## Open Decisions

None. The user approved fixed, optionless commands:

- `!요약`: unsummarized scope, maximum 300 messages.
- `!채팅량`: no options; recent 7-day Top 10.
