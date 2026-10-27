package profile

import (
	"log/slog"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func truncateWhoNicknameHistoryReply(message string) string {
	if utf8.RuneCountInString(message) <= maxWhoNicknameHistoryReplyRunes {
		return message
	}

	runes := []rune(message)

	noteRunes := []rune(whoNicknameHistoryTruncatedNote)
	if len(noteRunes) >= maxWhoNicknameHistoryReplyRunes {
		return string(noteRunes[:maxWhoNicknameHistoryReplyRunes])
	}

	limit := maxWhoNicknameHistoryReplyRunes - len(noteRunes)

	return string(runes[:limit]) + whoNicknameHistoryTruncatedNote
}

func (c Controller) logWhoLookupFailure(meta *types.MessageContext, stage string, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn("who_nickname_history_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("chat_log_id", meta.ChatLogID),
		slog.String("stage", stage),
		slog.Any("error", err),
	)
}
