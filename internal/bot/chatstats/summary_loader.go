package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
)

type chatSummaryPageMode int

const (
	chatSummaryPageModeLatest chatSummaryPageMode = iota
	chatSummaryPageModeAfter
	chatSummaryPageModeBefore
)

type chatSummaryPageCursor struct {
	mode chatSummaryPageMode
	id   int64
}

type chatSummaryMessageCollector struct {
	messages    []iris.RecentMessage
	seen        map[int64]struct{}
	triggerID   int64
	windowStart int64
	windowEnd   int64
	windowSet   bool
}

//nolint:gocritic // 메시지 목록과 한도 도달 여부를 함께 반환하는 내부 로더다.
func (c Controller) loadChatSummaryMessages(ctx context.Context, meta *MessageMeta, roomID int64, scope Scope) ([]iris.RecentMessage, bool, error) {
	pageCursor := c.initialChatSummaryPageCursor(ctx, scope)

	messages, hitLimit, err := c.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, pageCursor)
	if err != nil {
		return nil, false, fmt.Errorf("load chat summary messages from cursor: %w", err)
	}

	if len(messages) > 0 || pageCursor.mode != chatSummaryPageModeAfter {
		return messages, hitLimit, nil
	}

	fallbackToLatest, err := c.shouldFallbackChatSummaryCursorToLatest(ctx, roomID, scope, pageCursor.id)
	if err != nil {
		return nil, false, fmt.Errorf("check chat summary cursor fallback: %w", err)
	}

	if !fallbackToLatest {
		return messages, hitLimit, nil
	}

	messages, hitLimit, err = c.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, chatSummaryPageCursor{})
	if err != nil {
		return nil, false, fmt.Errorf("load latest chat summary messages: %w", err)
	}

	return messages, hitLimit, nil
}

func (c Controller) initialChatSummaryPageCursor(ctx context.Context, scope Scope) chatSummaryPageCursor {
	if c.cursors == nil {
		return chatSummaryPageCursor{}
	}

	storedCursor, ok, err := c.cursors.Load(ctx, scope)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn(
				"chat_summary_cursor_load_failed",
				slog.Any("error", err),
				slog.String("room", scope.RoomID),
				slog.String("user_id", scope.UserID),
				slog.String("thread_id", scope.ThreadID),
			)
		}

		return chatSummaryPageCursor{}
	}

	if !ok || storedCursor <= 0 {
		return chatSummaryPageCursor{}
	}

	return chatSummaryPageCursor{mode: chatSummaryPageModeAfter, id: storedCursor}
}

//nolint:gocritic // 메시지 목록과 한도 도달 여부를 함께 반환하는 내부 로더다.
func (c Controller) loadChatSummaryMessagesFromCursor(ctx context.Context, meta *MessageMeta, roomID int64, scope Scope, pageCursor chatSummaryPageCursor) ([]iris.RecentMessage, bool, error) {
	collector := newChatSummaryMessageCollector(parseOptionalSummaryInt64(meta.ChatLogID))

	for {
		recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, pageCursor, chatSummaryPageLimit)
		if err != nil {
			return nil, false, fmt.Errorf("build chat summary recent messages request: %w", err)
		}

		recentReq = collector.applyWindowToRequest(recentReq)

		resp, err := c.analytics.QueryRecentMessages(ctx, recentReq)
		if err != nil {
			return nil, false, fmt.Errorf("query recent messages: %w", err)
		}

		if !hasChatSummaryMessages(resp) {
			break
		}

		collector.observePage(resp.Messages, pageCursor.mode)
		collector.add(resp.Messages)

		if collector.shouldStopAfterPage(resp.Messages, pageCursor.mode) {
			break
		}

		if !pageCursor.advance(resp.Messages) {
			break
		}
	}

	sortChatSummaryMessages(collector.messages)

	return collector.messages, false, nil
}

func (c Controller) shouldFallbackChatSummaryCursorToLatest(ctx context.Context, roomID int64, scope Scope, storedCursor int64) (bool, error) {
	if storedCursor <= 0 {
		return false, nil
	}

	recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageCursor{}, 1)
	if err != nil {
		return false, fmt.Errorf("build latest chat summary message request: %w", err)
	}

	resp, err := c.analytics.QueryRecentMessages(ctx, recentReq)
	if err != nil {
		return false, fmt.Errorf("query latest chat summary message: %w", err)
	}

	if !hasChatSummaryMessages(resp) {
		return false, nil
	}

	latestID := maxChatSummaryMessageID(resp.Messages)

	return latestID > 0 && latestID < storedCursor, nil
}

func hasChatSummaryMessages(resp *iris.RecentMessagesResponse) bool {
	return resp != nil && len(resp.Messages) > 0
}

func (cursor *chatSummaryPageCursor) advance(messages []iris.RecentMessage) bool {
	switch cursor.mode {
	case chatSummaryPageModeAfter:
		nextAfterID := maxChatSummaryMessageID(messages)
		if nextAfterID <= 0 || nextAfterID <= cursor.id {
			return false
		}

		cursor.id = nextAfterID

		return true
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		nextBeforeID := minChatSummaryMessageID(messages)
		if nextBeforeID <= 0 || (cursor.mode == chatSummaryPageModeBefore && nextBeforeID >= cursor.id) {
			return false
		}

		cursor.mode = chatSummaryPageModeBefore
		cursor.id = nextBeforeID

		return true
	default:
		return false
	}
}

func newChatSummaryMessageCollector(triggerID int64) *chatSummaryMessageCollector {
	return &chatSummaryMessageCollector{seen: map[int64]struct{}{}, triggerID: triggerID}
}

func (col *chatSummaryMessageCollector) add(messages []iris.RecentMessage) {
	for _, msg := range messages {
		if !col.shouldInclude(&msg) {
			continue
		}

		col.seen[msg.SequenceID] = struct{}{}
		col.messages = append(col.messages, msg)
	}
}

func (col *chatSummaryMessageCollector) shouldInclude(msg *iris.RecentMessage) bool {
	if col.triggerID > 0 && msg.SequenceID == col.triggerID {
		return false
	}

	if !col.isWithinWindow(msg.CreatedAt) {
		return false
	}

	if !isUsefulChatSummaryMessage(msg.Message) {
		return false
	}

	_, ok := col.seen[msg.SequenceID]

	return !ok
}

func (col *chatSummaryMessageCollector) observePage(messages []iris.RecentMessage, mode chatSummaryPageMode) {
	if col == nil || col.windowSet {
		return
	}

	switch mode {
	case chatSummaryPageModeAfter:
		start := minChatSummaryCreatedAt(messages)
		if start <= 0 {
			return
		}

		col.windowStart = start
		col.windowEnd = start + ChatSummaryWindow
		col.windowSet = true
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		end := maxChatSummaryCreatedAt(messages)
		if end <= 0 {
			return
		}

		col.windowEnd = end
		col.windowStart = end - ChatSummaryWindow
		col.windowSet = true
	}
}

func (col *chatSummaryMessageCollector) shouldStopAfterPage(messages []iris.RecentMessage, mode chatSummaryPageMode) bool {
	if col == nil || !col.windowSet {
		return false
	}

	switch mode {
	case chatSummaryPageModeAfter:
		return maxChatSummaryCreatedAt(messages) > col.windowEnd
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		oldest := minChatSummaryCreatedAt(messages)

		return oldest > 0 && oldest < col.windowStart
	default:
		return true
	}
}

func (col *chatSummaryMessageCollector) isWithinWindow(createdAt int64) bool {
	if col == nil || !col.windowSet || createdAt <= 0 {
		return true
	}

	return createdAt >= col.windowStart && createdAt <= col.windowEnd
}

func (col *chatSummaryMessageCollector) applyWindowToRequest(req iris.QueryRecentMessagesRequest) iris.QueryRecentMessagesRequest {
	if col == nil || !col.windowSet {
		return req
	}

	if col.windowStart > 0 {
		sinceCreatedAt := col.windowStart

		req.SinceCreatedAt = &sinceCreatedAt
	}

	if col.windowEnd > 0 {
		untilCreatedAt := col.windowEnd

		req.UntilCreatedAt = &untilCreatedAt
	}

	return req
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope Scope, cursor chatSummaryPageCursor, limit int) (iris.QueryRecentMessagesRequest, error) {
	req := iris.QueryRecentMessagesRequest{
		ChatID: roomID,
		Limit:  limit,
	}

	switch cursor.mode {
	case chatSummaryPageModeAfter:
		afterID := cursor.id

		req.AfterID = &afterID
	case chatSummaryPageModeBefore:
		beforeID := cursor.id

		req.BeforeID = &beforeID
	}

	if scope.ThreadID == "" {
		return req, nil
	}

	threadID := strings.TrimSpace(scope.ThreadID)

	req.ThreadID = &threadID

	return req, nil
}

func sortChatSummaryMessages(messages []iris.RecentMessage) {
	slices.SortStableFunc(messages, func(a, b iris.RecentMessage) int {
		switch {
		case lessChatSummaryMessage(&a, &b):
			return -1
		case lessChatSummaryMessage(&b, &a):
			return 1
		default:
			return 0
		}
	})
}

func lessChatSummaryMessage(a, b *iris.RecentMessage) bool {
	if a.SequenceID == b.SequenceID {
		return a.CreatedAt < b.CreatedAt
	}

	return a.SequenceID < b.SequenceID
}

func parseOptionalSummaryInt64(raw string) int64 {
	value, err := strconv.ParseInt(strings.TrimSpace(raw), 10, 64)
	if err != nil {
		return 0
	}

	return value
}

func isUsefulChatSummaryMessage(text string) bool {
	trimmed := strings.TrimSpace(text)
	if trimmed == "" {
		return false
	}

	if trimmed == "!요약" || trimmed == "채팅 요약 중..." {
		return false
	}

	return !strings.HasPrefix(trimmed, "✅ 채팅 ")
}

func maxChatSummaryMessageID(messages []iris.RecentMessage) int64 {
	var maxID int64

	for _, msg := range messages {
		if msg.SequenceID > maxID {
			maxID = msg.SequenceID
		}
	}

	return maxID
}
