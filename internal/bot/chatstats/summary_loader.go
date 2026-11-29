package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const chatSummaryMaxLookback = 7 * 24 * time.Hour

type chatSummaryMessageCollector struct {
	messages        []iris.RecentMessage
	afterID         int64
	triggerID       int64
	progressMessage string
}

func (c Controller) loadChatSummaryMessages(ctx context.Context, meta *types.MessageContext, roomID int64, scope Scope) ([]iris.RecentMessage, bool, error) {
	afterID := c.loadChatSummaryCursor(ctx, scope)

	resp, err := c.Deps.Analytics.QueryRecentMessages(ctx, buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageLimit))
	if err != nil {
		return nil, false, fmt.Errorf("load latest chat summary messages: %w", err)
	}

	if !hasChatSummaryMessages(resp) {
		return nil, false, nil
	}

	rebaseCursor := afterID > 0 && maxChatSummaryMessageID(resp.Messages) < afterID
	if rebaseCursor {
		afterID = 0
	}

	collector := &chatSummaryMessageCollector{
		afterID:         afterID,
		triggerID:       parseOptionalSummaryInt64(meta.ChatLogID),
		progressMessage: c.Deps.Messages.Get(chatSummaryProgressMessageKey),
	}
	collector.add(resp.Messages)

	sortChatSummaryMessages(collector.messages)

	return filterChatSummaryRecency(collector.messages, time.Now().Add(-chatSummaryMaxLookback).Unix()), rebaseCursor, nil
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

func (c Controller) loadChatSummaryCursor(ctx context.Context, scope Scope) int64 {
	storedCursor, ok, err := c.Deps.Cursors.Load(ctx, scope)
	if err != nil {
		c.Deps.Logger.Warn(
			"chat_summary_cursor_load_failed",
			slog.Any("error", err),
			slog.String("room", scope.RoomID),
			slog.String("user_id", privacylog.Ref(scope.UserID)),
			slog.String("thread_id", scope.ThreadID),
		)

		return 0
	}

	if !ok || storedCursor <= 0 {
		return 0
	}

	return storedCursor
}

func hasChatSummaryMessages(resp *iris.RecentMessagesResponse) bool {
	return resp != nil && len(resp.Messages) > 0
}

func (col *chatSummaryMessageCollector) add(messages []iris.RecentMessage) {
	for _, msg := range messages {
		if msg.SequenceID <= col.afterID || (col.triggerID > 0 && msg.SequenceID == col.triggerID) {
			continue
		}

		if !isUsefulChatSummaryMessage(msg.Message, col.progressMessage) {
			continue
		}

		col.messages = append(col.messages, msg)
	}
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope Scope, limit int) iris.QueryRecentMessagesRequest {
	untilCreatedAt := time.Now().Unix()
	sinceCreatedAt := time.Unix(untilCreatedAt, 0).Add(-chatSummaryMaxLookback).Unix()
	req := iris.QueryRecentMessagesRequest{
		ChatID:         roomID,
		Limit:          limit,
		SinceCreatedAt: &sinceCreatedAt,
		UntilCreatedAt: &untilCreatedAt,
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
