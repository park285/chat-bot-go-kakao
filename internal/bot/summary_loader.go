package bot

import (
	"context"
	"fmt"
	"sort"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
)

type chatSummaryPageCursor struct {
	useAfterID  bool
	afterID     int64
	useBeforeID bool
	beforeID    int64
	lastAfterID int64
}

type chatSummaryMessageCollector struct {
	messages  []iris.RecentMessage
	seen      map[int64]struct{}
	triggerID int64
}

//nolint:gocritic // 메시지 목록과 한도 도달 여부를 함께 반환하는 내부 로더다.
func (s summaryController) loadChatSummaryMessages(ctx context.Context, meta *messageContext, roomID int64, scope chatSummaryScope, cursor int64, hasCursor bool) ([]iris.RecentMessage, bool, error) {
	pageCursor := newChatSummaryPageCursor(cursor, hasCursor)
	collector := newChatSummaryMessageCollector(parseOptionalSummaryInt64(meta.chatLogID))
	recoveredCursor := false

	for collector.remaining() > 0 {
		pageLimit := min(chatSummaryPageLimit, collector.remaining())

		recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, pageCursor, pageLimit)
		if err != nil {
			return nil, false, fmt.Errorf("build chat summary recent messages request: %w", err)
		}

		resp, err := s.chatAnalytics.QueryRecentMessages(ctx, recentReq)
		if err != nil {
			return nil, false, fmt.Errorf("query recent messages: %w", err)
		}

		shouldContinue, err := s.consumeChatSummaryPage(ctx, roomID, scope, resp, collector, &pageCursor, &recoveredCursor, pageLimit)
		if err != nil {
			return nil, false, fmt.Errorf("consume chat summary page: %w", err)
		}

		if !shouldContinue {
			break
		}
	}

	sortChatSummaryMessages(collector.messages)

	return collector.messages, len(collector.messages) >= chatSummaryLimit, nil
}

func (s summaryController) consumeChatSummaryPage(
	ctx context.Context,
	roomID int64,
	scope chatSummaryScope,
	resp *iris.RecentMessagesResponse,
	collector *chatSummaryMessageCollector,
	pageCursor *chatSummaryPageCursor,
	recoveredCursor *bool,
	pageLimit int,
) (bool, error) {
	if hasChatSummaryMessages(resp) {
		collector.add(resp.Messages)

		return pageCursor.advance(resp.Messages), nil
	}

	nextCursor, ok, err := s.recoverChatSummaryEmptyPage(ctx, roomID, scope, *pageCursor, *recoveredCursor, pageLimit)
	if err != nil {
		return false, fmt.Errorf("recover chat summary cursor: %w", err)
	}

	if !ok {
		return false, nil
	}

	*pageCursor = nextCursor
	*recoveredCursor = true

	return true, nil
}

func (s summaryController) recoverChatSummaryEmptyPage(
	ctx context.Context,
	roomID int64,
	scope chatSummaryScope,
	cursor chatSummaryPageCursor,
	alreadyRecovered bool,
	limit int,
) (chatSummaryPageCursor, bool, error) {
	if !cursor.useAfterID || alreadyRecovered {
		return chatSummaryPageCursor{}, false, nil
	}

	nextCursor, ok, err := s.recoverChatSummaryCursor(ctx, roomID, scope, cursor.afterID, limit)
	if err != nil {
		return chatSummaryPageCursor{}, false, fmt.Errorf("recover chat summary cursor: %w", err)
	}

	return nextCursor, ok, nil
}

func (s summaryController) recoverChatSummaryCursor(ctx context.Context, roomID int64, scope chatSummaryScope, cursor int64, limit int) (chatSummaryPageCursor, bool, error) {
	probeReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageCursor{}, limit)
	if err != nil {
		return chatSummaryPageCursor{}, false, fmt.Errorf("build chat summary cursor recovery request: %w", err)
	}

	resp, err := s.chatAnalytics.QueryRecentMessages(ctx, probeReq)
	if err != nil {
		return chatSummaryPageCursor{}, false, fmt.Errorf("query recent messages for cursor recovery: %w", err)
	}

	if resp == nil || len(resp.Messages) == 0 {
		return chatSummaryPageCursor{}, false, nil
	}

	if recovered, ok := recoverChatSummaryLegacyChatLogCursor(cursor, resp.Messages); ok {
		return newChatSummaryPageCursor(recovered, true), true, nil
	}

	latestID := maxChatSummaryMessageID(resp.Messages)
	if latestID > 0 && cursor > latestID {
		return chatSummaryPageCursor{}, true, nil
	}

	return chatSummaryPageCursor{}, false, nil
}

func hasChatSummaryMessages(resp *iris.RecentMessagesResponse) bool {
	return resp != nil && len(resp.Messages) > 0
}

func newChatSummaryPageCursor(cursor int64, hasCursor bool) chatSummaryPageCursor {
	if !hasCursor {
		return chatSummaryPageCursor{}
	}

	return chatSummaryPageCursor{useAfterID: true, afterID: cursor, lastAfterID: cursor}
}

func (c *chatSummaryPageCursor) advance(messages []iris.RecentMessage) bool {
	if c.useAfterID {
		nextAfterID := maxChatSummaryMessageID(messages)
		if nextAfterID <= c.lastAfterID {
			return false
		}

		c.lastAfterID = nextAfterID
		c.afterID = nextAfterID

		return true
	}

	nextBeforeID := minChatSummaryMessageID(messages)
	if nextBeforeID <= 0 || (c.useBeforeID && nextBeforeID >= c.beforeID) {
		return false
	}

	c.useBeforeID = true
	c.beforeID = nextBeforeID

	return true
}

func newChatSummaryMessageCollector(triggerID int64) *chatSummaryMessageCollector {
	return &chatSummaryMessageCollector{seen: map[int64]struct{}{}, triggerID: triggerID}
}

func recoverChatSummaryLegacyChatLogCursor(cursor int64, messages []iris.RecentMessage) (int64, bool) {
	legacyChatLogID := strconv.FormatInt(cursor, 10)

	for _, msg := range messages {
		if msg.SequenceID > 0 && strings.TrimSpace(msg.ChatLogID) == legacyChatLogID {
			return msg.SequenceID, true
		}
	}

	return 0, false
}

func (c *chatSummaryMessageCollector) remaining() int {
	return chatSummaryLimit - len(c.messages)
}

func (c *chatSummaryMessageCollector) add(messages []iris.RecentMessage) {
	for _, msg := range messages {
		if c.remaining() <= 0 {
			return
		}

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

	if !isUsefulChatSummaryMessage(msg.Message) {
		return false
	}

	_, ok := c.seen[msg.SequenceID]

	return !ok
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope chatSummaryScope, cursor chatSummaryPageCursor, limit int) (iris.QueryRecentMessagesRequest, error) {
	req := iris.QueryRecentMessagesRequest{
		ChatID: roomID,
		Limit:  limit,
	}

	if cursor.useAfterID {
		afterID := cursor.afterID

		req.AfterID = &afterID
	}

	if cursor.useBeforeID {
		beforeID := cursor.beforeID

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
	sort.SliceStable(messages, func(i, j int) bool {
		return lessChatSummaryMessage(&messages[i], &messages[j])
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
