# Chat Summary And Stats Commands Design

## Goal

Add two optionless Kakao room commands:

- `!요약`: summarize the room messages that have not yet been summarized, up to 1000 messages per run.
- `!채팅량`: show a fixed chat-volume ranking for the current room.
- `!채팅 @멘션`: show the mentioned member's chat statistics in the current room.

The commands must fit the existing exact-prefix command router and preserve the current `!질문`, image, session, admin, and memory flows.

Data-source follow-up:

- Live source check: `docs/CHAT_SUMMARY_DATA_SOURCE_CHECK_20260426.md`
- Iris worktree added cursor-aware `QueryRecentMessages` support and raises the recent-message request cap to 1000.
- Local `iris-client-go` now exposes `afterId`, `beforeId`, and `threadId` request fields.
- Published SDK tags still stop at `v0.11.1`; clean builds outside `/home/kapu/gemini/go.work` need the SDK tag/publish step or an explicit local module replacement.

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

Fixed final format:

- The bot wraps the generated body with the `✅ 채팅 N건의 요약 완료` header and top/bottom `════════════════════` separators.
- The LLM body uses 2 to 5 topic sections.
- Each section starts with one fitting emoji, a concise title, and one short Korean paragraph.

`!채팅량` has no arguments. It returns a fixed recent 7-day Top 10 ranking for the room, sorted by descending message count.

`!채팅 @멘션` returns one mentioned member's current-room statistics. The reply has fixed sections for general stats, hourly stats, weekday stats, and nickname history.

## Scope Rules

`!요약` tracks progress by room and thread scope:

- If a previous successful summary exists, summarize messages after the saved cursor.
- If no saved cursor exists, summarize the latest available messages.
- Summarize at most 1000 messages in one run through the Iris 1000-row recent-message source.
- Update the cursor only after the final summary reply succeeds.
- If there are no unsummarized messages, reply with a short "요약할 새 채팅이 없습니다." message.

The cursor key should include room ID, user ID, and thread ID when the incoming command is thread-bound, so each user advances their own root room and thread summaries independently.

`!채팅량` is fixed:

- period: 7 days
- limit: 10
- no user-facing options or subcommands

`!채팅 @멘션` is fixed:

- user scope: the first normalized Kakao mention target only.
- room scope: the current room only.
- source scope: all retained Iris room events for `(roomId, mentioned userId)`, fetched from cursor `after=0` until the final short page.
- count scope: chat-message events only. Nickname-update and other non-message events are ignored.
- total/hourly/weekday scope: the same counted message set. The hourly sum and weekday sum must equal total chat count.
- today scope: the counted message set whose `createdAt` falls on the current KST calendar day.
- chart count rendering: hourly and weekday chart counts are ungrouped decimal numbers, and very small non-zero bars may render as an empty-width bar when the normalized bar unit rounds to zero.
- nickname-history scope: the current room and mentioned user only, loaded from the nickname history store or Iris profile lookup fallback.

## Data Sources

Use the allowlisted Iris query APIs through the updated local `iris-client-go`:

- `QueryRecentMessages` for recent room messages.
- `QueryMemberStats` for member message-count ranking.
- `GetMembers` for nickname enrichment when available.
- `GetRoomUserEvents` for mention-target chat statistics. The SDK sends `userId` to Iris so the bot does not have to scan the entire room history for one member.

Add a small local Postgres store for summary cursors. The cursor records the latest summarized message ID per summary scope.

The first implementation does not add a full local message ledger in `chat-bot-go-kakao`. Iris provides a 1000-message source page and cursor fields, while the bot owns only the last summarized message cursor per room/user/thread scope.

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
  - first summary uses recent messages up to the source-supported limit
  - subsequent summary uses messages after cursor
  - no unsummarized messages returns the empty-state reply
  - cursor updates only after successful final reply
  - generation failure does not update cursor
  - chat ranking renders Top 10 in descending order
  - mention chat stats fetch current-room user events until the terminal page
  - mention chat stats hourly and weekday sections share the same total-message scope
  - mention chat stats chart rendering preserves the fixed template and ungrouped chart counts
- App wiring tests where practical.

Run focused Go tests for touched packages, then the standard repository gate if the working tree allows it:

```bash
go test ./internal/bot ./internal/app
./scripts/pre-commit-go-checks.sh
```

## Open Decisions

The command UX is decided. The local Iris and SDK worktrees support the required source contract.

The user approved fixed, optionless commands:

- `!요약`: unsummarized scope, maximum 1000 messages.
- `!채팅량`: no options; recent 7-day Top 10.

Required release decision:

- Publish/tag the updated `iris-client-go` module before running chatbotgo builds outside the shared `/home/kapu/gemini/go.work` workspace.
