package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const chatSummaryMaxLookback = 7 * 24 * time.Hour

type chatSummaryPageMode int

const (
	chatSummaryPageModeLatest chatSummaryPageMode = iota
	chatSummaryPageModeAfter
)

type chatSummaryPageCursor struct {
	mode chatSummaryPageMode
	id   int64
}

type chatSummaryMessageCollector struct {
	messages        []iris.RecentMessage
	triggerID       int64
	progressMessage string
}

func (c Controller) loadChatSummaryMessages(ctx context.Context, meta *types.MessageContext, roomID int64, scope Scope) ([]iris.RecentMessage, bool, error) {
	pageCursor := c.initialChatSummaryPageCursor(ctx, scope)
	rebaseCursor := false

	if pageCursor.mode == chatSummaryPageModeAfter {
		messages, done, rebase, err := c.tryIncrementalFetch(ctx, meta, roomID, scope, pageCursor)
		if err != nil {
			return nil, false, fmt.Errorf("try incremental fetch: %w", err)
		} else if done {
			return messages, false, nil
		}

		rebaseCursor = rebase
	}

	messages, err := c.fetchSinglePage(ctx, meta, roomID, scope, chatSummaryPageCursor{})
	if err != nil {
		return nil, false, fmt.Errorf("load latest chat summary messages: %w", err)
	}

	return filterChatSummaryRecency(messages, time.Now().Add(-chatSummaryMaxLookback).Unix()), rebaseCursor, nil
}

func filterChatSummaryRecency(messages []iris.RecentMessage, minCreatedAt int64) []iris.RecentMessage {
	kept := messages[:0]

	for _, msg := range messages {
		if msg.CreatedAt >= minCreatedAt {
			kept = append(kept, msg)
		}
	}

	return kept
}

func (c Controller) tryIncrementalFetch(ctx context.Context, meta *types.MessageContext, roomID int64, scope Scope, pageCursor chatSummaryPageCursor) ([]iris.RecentMessage, bool, bool, error) {
	messages, err := c.fetchSinglePage(ctx, meta, roomID, scope, pageCursor)
	if err != nil {
		return nil, false, false, fmt.Errorf("load chat summary messages after cursor: %w", err)
	}

	// afterId는 오름차순이다. 꽉 찬 첫 페이지도 처리해야 미요약 구간을 건너뛰지 않는다.
	if len(messages) > 0 {
		return messages, true, false, nil
	}

	fallback, err := c.shouldFallbackChatSummaryCursorToLatest(ctx, roomID, scope, pageCursor.id)
	if err != nil {
		return nil, false, false, fmt.Errorf("check chat summary cursor fallback: %w", err)
	}

	return nil, !fallback, fallback, nil
}

func (c Controller) fetchSinglePage(ctx context.Context, meta *types.MessageContext, roomID int64, scope Scope, pageCursor chatSummaryPageCursor) ([]iris.RecentMessage, error) {
	recentReq := buildChatSummaryRecentMessagesRequest(roomID, scope, pageCursor, chatSummaryPageLimit)

	resp, err := c.Deps.Analytics.QueryRecentMessages(ctx, recentReq)
	if err != nil {
		return nil, fmt.Errorf("query recent messages: %w", err)
	}

	if !hasChatSummaryMessages(resp) {
		return nil, nil
	}

	collector := newChatSummaryMessageCollector(parseOptionalSummaryInt64(meta.ChatLogID), c.Deps.Messages.Get(chatSummaryProgressMessageKey))
	collector.add(resp.Messages)

	sortChatSummaryMessages(collector.messages)

	return collector.messages, nil
}

func (c Controller) initialChatSummaryPageCursor(ctx context.Context, scope Scope) chatSummaryPageCursor {
	storedCursor, ok, err := c.Deps.Cursors.Load(ctx, scope)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn(
				"chat_summary_cursor_load_failed",
				slog.Any("error", err),
				slog.String("room", scope.RoomID),
				slog.String("user_id", privacylog.Ref(scope.UserID)),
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

func (c Controller) shouldFallbackChatSummaryCursorToLatest(ctx context.Context, roomID int64, scope Scope, storedCursor int64) (bool, error) {
	if storedCursor <= 0 {
		return false, nil
	}

	recentReq := buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageCursor{}, 1)

	resp, err := c.Deps.Analytics.QueryRecentMessages(ctx, recentReq)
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

func newChatSummaryMessageCollector(triggerID int64, progressMessage string) *chatSummaryMessageCollector {
	return &chatSummaryMessageCollector{triggerID: triggerID, progressMessage: progressMessage}
}

func (col *chatSummaryMessageCollector) add(messages []iris.RecentMessage) {
	for _, msg := range messages {
		if col.triggerID > 0 && msg.SequenceID == col.triggerID {
			continue
		}

		if !isUsefulChatSummaryMessage(msg.Message, col.progressMessage) {
			continue
		}

		col.messages = append(col.messages, msg)
	}
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope Scope, cursor chatSummaryPageCursor, limit int) iris.QueryRecentMessagesRequest {
	untilCreatedAt := time.Now().Unix()
	sinceCreatedAt := time.Unix(untilCreatedAt, 0).Add(-chatSummaryMaxLookback).Unix()
	req := iris.QueryRecentMessagesRequest{
		ChatID:         roomID,
		Limit:          limit,
		SinceCreatedAt: &sinceCreatedAt,
		UntilCreatedAt: &untilCreatedAt,
	}

	if cursor.mode == chatSummaryPageModeAfter {
		afterID := cursor.id

		req.AfterID = &afterID
	}

	if scope.ThreadID == "" {
		return req
	}

	threadID := strings.TrimSpace(scope.ThreadID)

	req.ThreadID = &threadID

	return req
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

func isUsefulChatSummaryMessage(text, progressMessage string) bool {
	trimmed := strings.TrimSpace(text)
	if trimmed == "" {
		return false
	}

	if parse.ParseCommand(trimmed).Kind == parse.CommandChatSummary || trimmed == strings.TrimSpace(progressMessage) {
		return false
	}

	return !strings.HasPrefix(trimmed, chatSummaryReplyHeading)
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
