package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
)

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

func parseSummaryInt64(raw, label string) (int64, error) {
	value, err := strconv.ParseInt(strings.TrimSpace(raw), 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse %s: %w", label, err)
	}

	return value, nil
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

func (s summaryController) loadChatSummaryNicknames(ctx context.Context, meta *messageContext, roomID int64) map[int64]string {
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

func chatSummarySpeaker(userID int64, nicknames map[int64]string) string {
	if nickname := strings.TrimSpace(nicknames[userID]); nickname != "" {
		return nickname
	}

	return "user:" + strconv.FormatInt(userID, 10)
}

func chatSummaryCacheKey(scope chatSummaryScope, messages []chatSummarySourceMessage) string {
	scope = normalizeChatSummaryScope(scope)

	parts := []string{
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
		strconv.Itoa(len(messages)),
		renderChatSummaryPromptMessages(messages),
	}

	return "chat-summary:" + truncatedHash(strings.Join(parts, ":"))
}

func chatSummaryScopeFromMeta(meta *messageContext) chatSummaryScope {
	if meta == nil {
		return chatSummaryScope{}
	}

	scope := chatSummaryScope{
		RoomID:   strings.TrimSpace(meta.roomID),
		UserID:   strings.TrimSpace(meta.userID),
		ThreadID: "",
	}

	if meta.threadScope > 1 {
		scope.ThreadID = strings.TrimSpace(meta.observedThreadID)
	}

	return normalizeChatSummaryScope(scope)
}

func normalizeChatSummaryScope(scope chatSummaryScope) chatSummaryScope {
	return chatSummaryScope{
		RoomID:   strings.TrimSpace(scope.RoomID),
		UserID:   strings.TrimSpace(scope.UserID),
		ThreadID: strings.TrimSpace(scope.ThreadID),
	}
}

func buildChatSummarySourceMessages(messages []iris.RecentMessage, nicknames map[int64]string) []chatSummarySourceMessage {
	out := make([]chatSummarySourceMessage, 0, len(messages))
	for _, msg := range messages {
		out = append(out, chatSummarySourceMessage{
			ID:        msg.SequenceID,
			UserID:    msg.UserID,
			Speaker:   chatSummarySpeaker(msg.UserID, nicknames),
			Message:   strings.TrimSpace(msg.Message),
			CreatedAt: msg.CreatedAt,
		})
	}

	return out
}
