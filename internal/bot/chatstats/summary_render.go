package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

type chatSummaryPromptMessage struct {
	ID        int64  `json:"id"`
	UserID    int64  `json:"user_id"`
	Speaker   string `json:"speaker"`
	Message   string `json:"message"`
	CreatedAt int64  `json:"created_at"`
}

func renderChatSummaryPromptMessagesJSON(messages []chatSummarySourceMessage) string {
	out := make([]chatSummaryPromptMessage, 0, len(messages))
	for _, msg := range messages {
		out = append(out, chatSummaryPromptMessage{
			ID:        msg.ID,
			UserID:    msg.UserID,
			Speaker:   sanitizeChatSummarySpeaker(msg.Speaker, msg.UserID),
			Message:   sanitizeChatSummaryField(msg.Message, 1024),
			CreatedAt: msg.CreatedAt,
		})
	}

	raw, err := json.MarshalIndent(out, "", "  ")
	if err != nil {
		return "[]"
	}

	return string(raw)
}

var chatSummaryFieldReplacer = strings.NewReplacer(
	"\r\n", " ⏎ ",
	"\n", " ⏎ ",
	"\r", " ⏎ ",
	"<", "＜",
	">", "＞",
	"&", "＆",
	"\x00", "",
)

func sanitizeChatSummaryField(value string, maxRunes int) string {
	value = strings.TrimSpace(value)
	if value == "" || maxRunes <= 0 {
		return ""
	}

	value = chatSummaryFieldReplacer.Replace(value)
	value = strings.Join(strings.Fields(value), " ")

	runes := []rune(value)
	if len(runes) > maxRunes {
		value = string(runes[:maxRunes]) + " …[truncated]"
	}

	return value
}

func sanitizeChatSummarySpeaker(value string, userID int64) string {
	value = sanitizeChatSummaryField(chatStatsDisplayName(value), 80)
	if value != "" {
		return value
	}

	return "user:" + strconv.FormatInt(userID, 10)
}

func parseSummaryInt64(raw, label string) (int64, error) {
	value, err := strconv.ParseInt(strings.TrimSpace(raw), 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse %s: %w", label, err)
	}

	return value, nil
}

func RenderChatSummaryReply(count int, summary string) string {
	var b strings.Builder

	b.WriteString("✅ 채팅 ")
	b.WriteString(strconv.Itoa(count))
	b.WriteString("건의 요약 완료\n\n")
	b.WriteString(chatSummarySeparator)
	b.WriteString("\n\n\n")
	b.WriteString(strings.TrimSpace(summary))

	b.WriteString("\n\n")
	b.WriteString(chatSummarySeparator)

	return b.String()
}

func (c Controller) loadChatSummaryNicknames(ctx context.Context, meta *types.MessageContext, roomID int64) map[int64]string {
	members, err := c.Deps.Analytics.GetMembers(ctx, roomID)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("chat_summary_member_lookup_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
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

func chatSummaryCacheKey(scope Scope, messages []chatSummarySourceMessage) string {
	scope = NormalizeScope(scope)

	parts := []string{
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
		strconv.Itoa(len(messages)),
		renderChatSummaryPromptMessages(messages),
	}

	return "chat-summary:" + stringutil.TruncatedHash(strings.Join(parts, ":"))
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
