package bot

import (
	"context"
	"fmt"
	"log/slog"
	"sort"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const (
	chatSummaryLimit     = 300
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
	ThreadID string
}

type chatSummarySourceMessage struct {
	ID        int64
	UserID    int64
	Speaker   string
	Message   string
	CreatedAt int64
}

func (s *Service) handleChatSummaryCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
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

func (s *Service) runChatSummary(ctx context.Context, meta *messageContext) error {
	roomID, err := parseSummaryInt64(meta.roomID, "room id")
	if err != nil {
		return fmt.Errorf("parse chat summary room id: %w", err)
	}

	scope := chatSummaryScopeFromMeta(meta)

	cursor, hasCursor, err := s.chatSummaryCursors.Load(ctx, scope)
	if err != nil {
		return fmt.Errorf("load chat summary cursor: %w", err)
	}

	recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, cursor, hasCursor)
	if err != nil {
		return fmt.Errorf("build chat summary recent messages request: %w", err)
	}

	resp, err := s.chatAnalytics.QueryRecentMessages(ctx, recentReq)
	if err != nil {
		return fmt.Errorf("query recent messages: %w", err)
	}

	messages := normalizeChatSummaryMessages(resp, meta, cursor, hasCursor)
	if len(messages) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.chat_summary.empty"), replyPolicy{failureLog: "send empty chat summary message failed"})
		return nil
	}

	nicknames := s.loadChatSummaryNicknames(ctx, meta, roomID)
	sourceMessages := buildChatSummarySourceMessages(messages, nicknames)

	summary, err := s.generateChatSummary(ctx, scope, sourceMessages)
	if err != nil {
		return fmt.Errorf("generate chat summary answer: %w", err)
	}

	if err := validateGeneratedAnswer(summary); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)
		return nil
	}

	finalReply := renderChatSummaryReply(len(sourceMessages), summary, len(messages) >= chatSummaryLimit)
	if !s.sendReplyWithPolicy(ctx, meta, finalReply, replyPolicy{failureLog: "send chat summary final failed"}) {
		return nil
	}

	if err := s.chatSummaryCursors.Store(ctx, scope, maxChatSummaryMessageID(messages)); err != nil {
		if s.logger != nil {
			s.logger.Warn("chat_summary_cursor_store_failed", slog.Any("error", err), slog.String("room", meta.roomID), slog.String("thread_id", scope.ThreadID))
		}
	}

	return nil
}

func buildChatSummaryRecentMessagesRequest(roomID int64, scope chatSummaryScope, cursor int64, hasCursor bool) (iris.QueryRecentMessagesRequest, error) {
	req := iris.QueryRecentMessagesRequest{
		ChatID: roomID,
		Limit:  chatSummaryLimit,
	}

	if hasCursor {
		req.AfterID = &cursor
	}

	if scope.ThreadID == "" {
		return req, nil
	}

	threadID, err := parseSummaryInt64(scope.ThreadID, "thread id")
	if err != nil {
		return iris.QueryRecentMessagesRequest{}, fmt.Errorf("parse chat summary thread id: %w", err)
	}

	req.ThreadID = &threadID

	return req, nil
}

func (s *Service) generateChatSummary(ctx context.Context, scope chatSummaryScope, messages []chatSummarySourceMessage) (string, error) {
	systemPrompt, err := s.prompts.Static("chat_summary.system")
	if err != nil {
		return "", fmt.Errorf("load chat summary system prompt: %w", err)
	}

	userPrompt, err := s.prompts.Render("chat_summary.user", map[string]string{
		"roomId":       scope.RoomID,
		"threadId":     summaryPromptThreadID(scope.ThreadID),
		"messageCount": strconv.Itoa(len(messages)),
		"messages":     renderChatSummaryPromptMessages(messages),
	})
	if err != nil {
		return "", fmt.Errorf("render chat summary user prompt: %w", err)
	}

	generationCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	result, err := s.generator.Complete(generationCtx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		CacheKey: "chat-summary:" + truncatedHash(scope.RoomID+":"+scope.ThreadID+":"+strconv.Itoa(len(messages))),
	})
	if err != nil {
		s.metrics.ObserveBotGenerationFailure()
		return "", fmt.Errorf("generate chat summary: %w", err)
	}

	return strings.TrimSpace(result.Text), nil
}

func (s *Service) handleChatVolumeCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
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

func (s *Service) sendChatAnalyticsError(ctx context.Context, meta *messageContext, detail string) {
	s.sendLoggedFailureReply(ctx, meta, "chat_analytics_failed", detail, "bot.errors.generation_failed", "send chat analytics error failed")
}

func chatSummaryScopeFromMeta(meta *messageContext) chatSummaryScope {
	if meta == nil {
		return chatSummaryScope{}
	}

	return chatSummaryScope{
		RoomID:   strings.TrimSpace(meta.roomID),
		ThreadID: strings.TrimSpace(meta.observedThreadID),
	}
}

func parseSummaryInt64(raw, label string) (int64, error) {
	value, err := strconv.ParseInt(strings.TrimSpace(raw), 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse %s: %w", label, err)
	}

	return value, nil
}

func normalizeChatSummaryMessages(resp *iris.RecentMessagesResponse, meta *messageContext, cursor int64, hasCursor bool) []iris.RecentMessage {
	if resp == nil {
		return nil
	}

	out := make([]iris.RecentMessage, 0, len(resp.Messages))
	triggerID := parseOptionalSummaryInt64(meta.chatLogID)

	for _, msg := range resp.Messages {
		if hasCursor && msg.ID <= cursor {
			continue
		}

		if triggerID > 0 && msg.ID == triggerID {
			continue
		}

		if !isUsefulChatSummaryMessage(msg.Message) {
			continue
		}

		out = append(out, msg)
	}

	sort.SliceStable(out, func(i, j int) bool {
		if out[i].ID == out[j].ID {
			return out[i].CreatedAt < out[j].CreatedAt
		}

		return out[i].ID < out[j].ID
	})

	return out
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

func (s *Service) loadChatSummaryNicknames(ctx context.Context, meta *messageContext, roomID int64) map[int64]string {
	members, err := s.chatAnalytics.GetMembers(ctx, roomID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("chat_summary_member_lookup_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		return nil
	}

	if members == nil {
		return nil
	}

	out := make(map[int64]string, len(members.Members))
	for _, member := range members.Members {
		if member.Nickname == nil {
			continue
		}

		if nickname := strings.TrimSpace(*member.Nickname); nickname != "" {
			out[member.UserID] = nickname
		}
	}

	return out
}

func buildChatSummarySourceMessages(messages []iris.RecentMessage, nicknames map[int64]string) []chatSummarySourceMessage {
	out := make([]chatSummarySourceMessage, 0, len(messages))
	for _, msg := range messages {
		out = append(out, chatSummarySourceMessage{
			ID:        msg.ID,
			UserID:    msg.UserID,
			Speaker:   chatSummarySpeaker(msg.UserID, nicknames),
			Message:   strings.TrimSpace(msg.Message),
			CreatedAt: msg.CreatedAt,
		})
	}

	return out
}

func chatSummarySpeaker(userID int64, nicknames map[int64]string) string {
	if nickname := strings.TrimSpace(nicknames[userID]); nickname != "" {
		return nickname
	}

	return "user:" + strconv.FormatInt(userID, 10)
}

func renderChatSummaryPromptMessages(messages []chatSummarySourceMessage) string {
	var b strings.Builder

	for i, msg := range messages {
		if i > 0 {
			b.WriteByte('\n')
		}

		b.WriteString(msg.Speaker)
		b.WriteString(": ")
		b.WriteString(msg.Message)
	}

	return b.String()
}

func renderChatSummaryReply(count int, summary string, hasMore bool) string {
	var b strings.Builder
	b.WriteString("✅ 채팅 ")
	b.WriteString(strconv.Itoa(count))
	b.WriteString("건의 요약 완료\n\n")
	b.WriteString(chatSummarySeparator)
	b.WriteString("\n\n\n")
	b.WriteString(strings.TrimSpace(summary))

	if hasMore {
		b.WriteString("\n\n남은 미요약 채팅이 있을 수 있습니다. 다음 !요약에서 이어서 처리합니다.")
	}

	b.WriteString("\n\n")
	b.WriteString(chatSummarySeparator)

	return b.String()
}

func maxChatSummaryMessageID(messages []iris.RecentMessage) int64 {
	var maxID int64

	for _, msg := range messages {
		if msg.ID > maxID {
			maxID = msg.ID
		}
	}

	return maxID
}

func summaryPromptThreadID(threadID string) string {
	if strings.TrimSpace(threadID) == "" {
		return "root"
	}

	return strings.TrimSpace(threadID)
}

func renderChatVolumeReply(resp *iris.StatsResponse) string {
	if resp == nil || len(resp.TopMembers) == 0 {
		return "최근 7일 채팅량 Top 10\n\n집계된 채팅이 없습니다."
	}

	members := append([]iris.MemberStats(nil), resp.TopMembers...)
	sort.SliceStable(members, func(i, j int) bool {
		return members[i].MessageCount > members[j].MessageCount
	})

	if len(members) > 10 {
		members = members[:10]
	}

	var b strings.Builder
	b.WriteString("최근 7일 채팅량 Top 10\n")
	b.WriteString("총 ")
	b.WriteString(strconv.Itoa(resp.TotalMessages))
	b.WriteString("건 · 참여 ")
	b.WriteString(strconv.Itoa(resp.ActiveMembers))
	b.WriteString("명\n\n")

	for i, member := range members {
		b.WriteString(strconv.Itoa(i + 1))
		b.WriteString(". ")
		b.WriteString(memberStatsDisplayName(member))
		b.WriteString(" - ")
		b.WriteString(strconv.Itoa(member.MessageCount))
		b.WriteString("건")

		if i < len(members)-1 {
			b.WriteByte('\n')
		}
	}

	return b.String()
}

func memberStatsDisplayName(member iris.MemberStats) string {
	if member.Nickname != nil {
		if nickname := strings.TrimSpace(*member.Nickname); nickname != "" {
			return nickname
		}
	}

	return "user:" + strconv.FormatInt(member.UserID, 10)
}
