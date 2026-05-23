package profile

import (
	"log/slog"
	"strings"
	"unicode/utf8"
)

func latestLookupResultTimestamp(history []NicknameHistoryEntry) int64 {
	var latest int64

	for i := range history {
		if ts := NormalizeEventTimestamp(history[i].Timestamp); ts > latest {
			latest = ts
		}
	}

	return latest
}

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

func (c Controller) logWhoLookupFailure(meta *messageContext, targetNickname, targetUserID string, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn("who_nickname_history_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("target_nickname", strings.TrimSpace(targetNickname)),
		slog.String("target_user_id", strings.TrimSpace(targetUserID)),
		slog.Any("error", err),
	)
}
