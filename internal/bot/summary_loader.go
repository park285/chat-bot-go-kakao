package bot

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
	// chatSummaryPageModeLatest는 저장 커서가 없을 때 최신 페이지에서 시작한다.
	chatSummaryPageModeLatest chatSummaryPageMode = iota
	// chatSummaryPageModeAfter는 저장 커서 이후의 새 메시지를 앞으로 읽는다.
	chatSummaryPageModeAfter
	// chatSummaryPageModeBefore는 최신 페이지를 읽은 뒤 과거 방향으로 이어 읽는다.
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
func (s summaryController) loadChatSummaryMessages(ctx context.Context, meta *messageContext, roomID int64, scope chatSummaryScope) ([]iris.RecentMessage, bool, error) {
	pageCursor := s.initialChatSummaryPageCursor(ctx, scope)

	messages, hitLimit, err := s.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, pageCursor)
	if err != nil {
		return nil, false, fmt.Errorf("load chat summary messages from cursor: %w", err)
	}

	if len(messages) > 0 || pageCursor.mode != chatSummaryPageModeAfter {
		return messages, hitLimit, nil
	}

	fallbackToLatest, err := s.shouldFallbackChatSummaryCursorToLatest(ctx, roomID, scope, pageCursor.id)
	if err != nil {
		return nil, false, fmt.Errorf("check chat summary cursor fallback: %w", err)
	}

	if !fallbackToLatest {
		return messages, hitLimit, nil
	}

	messages, hitLimit, err = s.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, chatSummaryPageCursor{})
	if err != nil {
		return nil, false, fmt.Errorf("load latest chat summary messages: %w", err)
	}

	return messages, hitLimit, nil
}

func (s summaryController) initialChatSummaryPageCursor(ctx context.Context, scope chatSummaryScope) chatSummaryPageCursor {
	if s.chatSummaryCursors == nil {
		return chatSummaryPageCursor{}
	}

	storedCursor, ok, err := s.chatSummaryCursors.Load(ctx, scope)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn(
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
func (s summaryController) loadChatSummaryMessagesFromCursor(ctx context.Context, meta *messageContext, roomID int64, scope chatSummaryScope, pageCursor chatSummaryPageCursor) ([]iris.RecentMessage, bool, error) {
	collector := newChatSummaryMessageCollector(parseOptionalSummaryInt64(meta.chatLogID))

	for {
		recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, pageCursor, chatSummaryPageLimit)
		if err != nil {
			return nil, false, fmt.Errorf("build chat summary recent messages request: %w", err)
		}

		recentReq = collector.applyWindowToRequest(recentReq)

		resp, err := s.chatAnalytics.QueryRecentMessages(ctx, recentReq)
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

func (s summaryController) shouldFallbackChatSummaryCursorToLatest(ctx context.Context, roomID int64, scope chatSummaryScope, storedCursor int64) (bool, error) {
	if storedCursor <= 0 {
		return false, nil
	}

	recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageCursor{}, 1)
	if err != nil {
		return false, fmt.Errorf("build latest chat summary message request: %w", err)
	}

	resp, err := s.chatAnalytics.QueryRecentMessages(ctx, recentReq)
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

func (c *chatSummaryPageCursor) advance(messages []iris.RecentMessage) bool {
	switch c.mode {
	case chatSummaryPageModeAfter:
		nextAfterID := maxChatSummaryMessageID(messages)
		if nextAfterID <= 0 || nextAfterID <= c.id {
			return false
		}

		c.id = nextAfterID

		return true
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		nextBeforeID := minChatSummaryMessageID(messages)
		if nextBeforeID <= 0 || (c.mode == chatSummaryPageModeBefore && nextBeforeID >= c.id) {
			return false
		}

		c.mode = chatSummaryPageModeBefore
		c.id = nextBeforeID

		return true
	default:
		return false
	}
}

func newChatSummaryMessageCollector(triggerID int64) *chatSummaryMessageCollector {
	return &chatSummaryMessageCollector{seen: map[int64]struct{}{}, triggerID: triggerID}
}

func (c *chatSummaryMessageCollector) add(messages []iris.RecentMessage) {
	for _, msg := range messages {
		if !c.shouldInclude(&msg) {
			continue
		}

		c.seen[msg.SequenceID] = struct{}{}
		c.messages = append(c.messages, msg)
	}
}

func (c *chatSummaryMessageCollector) shouldInclude(msg *iris.RecentMessage) bool {
	if c.triggerID > 0 && msg.SequenceID == c.triggerID {
		return false
	}

	if !c.isWithinWindow(msg.CreatedAt) {
		return false
	}

	if !isUsefulChatSummaryMessage(msg.Message) {
		return false
	}

	_, ok := c.seen[msg.SequenceID]

	return !ok
}

func (c *chatSummaryMessageCollector) observePage(messages []iris.RecentMessage, mode chatSummaryPageMode) {
	if c == nil || c.windowSet {
		return
	}

	switch mode {
	case chatSummaryPageModeAfter:
		start := minChatSummaryCreatedAt(messages)
		if start <= 0 {
			return
		}

		c.windowStart = start
		c.windowEnd = start + chatSummaryWindow
		c.windowSet = true
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		end := maxChatSummaryCreatedAt(messages)
		if end <= 0 {
			return
		}

		c.windowEnd = end
		c.windowStart = end - chatSummaryWindow
		c.windowSet = true
	}
}

func (c *chatSummaryMessageCollector) shouldStopAfterPage(messages []iris.RecentMessage, mode chatSummaryPageMode) bool {
	if c == nil || !c.windowSet {
		return false
	}

	switch mode {
	case chatSummaryPageModeAfter:
		return maxChatSummaryCreatedAt(messages) > c.windowEnd
	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
		oldest := minChatSummaryCreatedAt(messages)

		return oldest > 0 && oldest < c.windowStart
	default:
		return true
	}
}

func (c *chatSummaryMessageCollector) isWithinWindow(createdAt int64) bool {
	if c == nil || !c.windowSet || createdAt <= 0 {
		return true
	}

	return createdAt >= c.windowStart && createdAt <= c.windowEnd
}

func (c *chatSummaryMessageCollector) applyWindowToRequest(req iris.QueryRecentMessagesRequest) iris.QueryRecentMessagesRequest {
	if c == nil || !c.windowSet {
		return req
	}

	if c.windowStart > 0 {
		sinceCreatedAt := c.windowStart

		req.SinceCreatedAt = &sinceCreatedAt
	}

	if c.windowEnd > 0 {
		untilCreatedAt := c.windowEnd

		req.UntilCreatedAt = &untilCreatedAt
	}

	return req
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope chatSummaryScope, cursor chatSummaryPageCursor, limit int) (iris.QueryRecentMessagesRequest, error) {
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

func minChatSummaryMessageID(messages []iris.RecentMessage) int64 {
	var minID int64

	for _, msg := range messages {
		if msg.SequenceID <= 0 {
			continue
		}

		if minID == 0 || msg.SequenceID < minID {
			minID = msg.SequenceID
		}
	}

	return minID
}

func maxChatSummaryCreatedAt(messages []iris.RecentMessage) int64 {
	var maxCreatedAt int64

	for _, msg := range messages {
		if msg.CreatedAt > maxCreatedAt {
			maxCreatedAt = msg.CreatedAt
		}
	}

	return maxCreatedAt
}

func minChatSummaryCreatedAt(messages []iris.RecentMessage) int64 {
	var minCreatedAt int64

	for _, msg := range messages {
		if msg.CreatedAt <= 0 {
			continue
		}

		if minCreatedAt == 0 || msg.CreatedAt < minCreatedAt {
			minCreatedAt = msg.CreatedAt
		}
	}

	return minCreatedAt
}
