package bot

import (
	"log/slog"
	"strings"
	"unicode/utf8"
)

func latestLookupResultTimestamp(history []NicknameHistoryEntry) int64 {
	var latest int64

	for i := range history {
		if ts := normalizeEventTimestamp(history[i].Timestamp); ts > latest {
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

func (s whoController) logWhoLookupFailure(meta *messageContext, targetNickname, targetUserID string, err error) {
	if s.Service == nil || s.logger == nil {
		return
	}

	s.logger.Warn("who_nickname_history_lookup_failed",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("target_nickname", strings.TrimSpace(targetNickname)),
		slog.String("target_user_id", strings.TrimSpace(targetUserID)),
		slog.Any("error", err),
	)
}
