package bot

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	chatSummaryLimit     = 1000
	chatSummaryPageLimit = 1000
	chatSummarySeparator = "════════════════════"
)

type chatAnalyticsClient interface {
	QueryRecentMessages(ctx context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error)
	QueryMemberStats(ctx context.Context, req iris.QueryMemberStatsRequest) (*iris.StatsResponse, error)
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
}

type chatSummaryCursorStore interface {
	Load(ctx context.Context, scope chatSummaryScope) (int64, bool, error)
	Store(ctx context.Context, scope chatSummaryScope, cursor int64) error
}

type chatSummaryScope struct {
	RoomID   string
	UserID   string
	ThreadID string
}

type chatSummarySourceMessage struct {
	ID        int64
	UserID    int64
	Speaker   string
	Message   string
	CreatedAt int64
}

func (s summaryController) handleChatSummaryCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.chatAnalytics == nil {
		s.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")
		return
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.chat_summary.progress"), replyPolicy{failureLog: "send chat summary progress failed"}) {
		return
	}

	if err := s.runChatSummary(ctx, meta); err != nil {
		s.sendChatAnalyticsError(ctx, meta, err.Error())
	}
}

func (s summaryController) runChatSummary(ctx context.Context, meta *messageContext) error {
	roomID, err := parseSummaryInt64(meta.roomID, "room id")
	if err != nil {
		return fmt.Errorf("parse chat summary room id: %w", err)
	}

	scope := chatSummaryScopeFromMeta(meta)

	cursor, hasCursor, err := s.chatSummaryCursors.Load(ctx, scope)
	if err != nil {
		return fmt.Errorf("load chat summary cursor: %w", err)
	}

	messages, hitLimit, err := s.loadChatSummaryMessages(ctx, meta, roomID, scope, cursor, hasCursor)
	if err != nil {
		return fmt.Errorf("load chat summary messages: %w", err)
	}

	if len(messages) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.chat_summary.empty"), replyPolicy{failureLog: "send empty chat summary message failed"})
		return nil
	}

	nicknames := s.loadChatSummaryNicknames(ctx, meta, roomID)
	sourceMessages := buildChatSummarySourceMessages(messages, nicknames)

	summary, err := s.generateChatSummary(ctx, scope, sourceMessages, meta.sessionModel)
	if err != nil {
		return fmt.Errorf("generate chat summary answer: %w", err)
	}

	if err := validateGeneratedAnswer(summary); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)
		return nil
	}

	finalReply := renderChatSummaryReply(len(sourceMessages), summary, hitLimit)
	if !s.sendReplyWithPolicy(ctx, meta, finalReply, replyPolicy{failureLog: "send chat summary final failed"}) {
		return nil
	}

	if err := s.chatSummaryCursors.Store(ctx, scope, maxChatSummaryMessageID(messages)); err != nil {
		if s.logger != nil {
			s.logger.Warn(
				"chat_summary_cursor_store_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("user_id", scope.UserID),
				slog.String("thread_id", scope.ThreadID),
			)
		}
	}

	return nil
}

func (s summaryController) handleChatVolumeCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.chatAnalytics == nil {
		s.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")
		return
	}

	roomID, err := parseSummaryInt64(meta.roomID, "room id")
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, err.Error())
		return
	}

	period := "7d"

	resp, err := s.chatAnalytics.QueryMemberStats(ctx, iris.QueryMemberStatsRequest{ChatID: roomID, Period: &period, Limit: 10})
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, fmt.Sprintf("query member stats: %v", err))
		return
	}

	s.sendReplyWithPolicy(ctx, meta, renderChatVolumeReply(resp), replyPolicy{failureLog: "send chat volume reply failed"})
}

func (s summaryController) sendChatAnalyticsError(ctx context.Context, meta *messageContext, detail string) {
	s.sendLoggedFailureReply(ctx, meta, "chat_analytics_failed", detail, "bot.errors.generation_failed", "send chat analytics error failed")
}
