package mentions

import (
	"strconv"
	"strings"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	maxMentionTargets = 8
	maxUserIDDigits   = 20
)

func canonicalUserID(raw string) string {
	raw = strings.TrimSpace(raw)
	if raw == "" || len(raw) > maxUserIDDigits {
		return ""
	}

	for _, ch := range raw {
		if ch < '0' || ch > '9' {
			return ""
		}
	}

	value, err := strconv.ParseUint(raw, 10, 64)
	if err != nil || value == 0 {
		return ""
	}

	return strconv.FormatUint(value, 10)
}

func NormalizedTargets(targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	if len(targets) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, min(len(targets), maxMentionTargets))
	seen := make(map[string]struct{}, min(len(targets), maxMentionTargets))

	for _, target := range targets {
		userID := canonicalUserID(target.UserID)
		if userID == "" {
			continue
		}

		if _, exists := seen[userID]; exists {
			continue
		}

		seen[userID] = struct{}{}

		out = append(out, bottypes.IncomingMentionTarget{
			UserID:   userID,
			Nickname: strings.TrimSpace(target.Nickname),
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
		if len(out) == maxMentionTargets {
			break
		}
	}

	return out
}

func TargetsWithPromptNames(prompt string, targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	normalized := NormalizedTargets(targets)
	if len(normalized) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, len(normalized))
	for i := range normalized {
		if promptName(prompt, normalized[i], i) != "" {
			out = append(out, normalized[i])
		}
	}

	return out
}

func promptName(prompt string, target bottypes.IncomingMentionTarget, targetIndex int) string {
	runes := []rune(prompt)
	if len(runes) == 0 || target.Len <= 0 {
		return ""
	}

	for _, at := range target.At {
		if name := textNameAt(runes, at, target.Len); name != "" {
			return name
		}
	}

	return textNameByOrdinal(runes, targetIndex, target.Len)
}

func textNameByOrdinal(runes []rune, ordinal, length int) string {
	if ordinal < 0 {
		return ""
	}

	seen := 0

	for i, r := range runes {
		if r != '@' {
			continue
		}

		if seen == ordinal {
			return textNameAt(runes, i, length)
		}

		seen++
	}

	return ""
}

func textNameAt(runes []rune, at, length int) string {
	if at < 0 || at >= len(runes) || length <= 0 {
		return ""
	}

	var start int

	switch {
	case runes[at] == '@':
		start = at + 1
	case at > 0 && runes[at-1] == '@':
		start = at
	default:
		return ""
	}

	end := start + length
	if start < 0 || start >= len(runes) || end > len(runes) {
		return ""
	}

	return strings.TrimSpace(string(runes[start:end]))
}
