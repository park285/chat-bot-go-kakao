package bot

import (
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

func incomingMentionTargetsFromAttachment(attachment string) []IncomingMentionTarget {
	rawAttachment := strings.TrimSpace(attachment)
	if rawAttachment == "" {
		return nil
	}

	var payload struct {
		Mentions []struct {
			UserID      json.RawMessage `json:"user_id"`
			UserIDAlt   json.RawMessage `json:"userId"`
			Nickname    string          `json:"nickname"`
			NicknameAlt string          `json:"name"`
			At          []int           `json:"at"`
			Len         int             `json:"len"`
		} `json:"mentions"`
	}

	if err := json.Unmarshal([]byte(rawAttachment), &payload); err != nil {
		return nil
	}

	targets := make([]IncomingMentionTarget, 0, len(payload.Mentions))
	for _, mention := range payload.Mentions {
		userID := mentionUserIDText(mention.UserID)
		if userID == "" {
			userID = mentionUserIDText(mention.UserIDAlt)
		}

		if userID == "" {
			continue
		}

		nickname := strings.TrimSpace(mention.Nickname)
		if nickname == "" {
			nickname = strings.TrimSpace(mention.NicknameAlt)
		}

		targets = append(targets, IncomingMentionTarget{
			UserID:   userID,
			Nickname: nickname,
			At:       append([]int(nil), mention.At...),
			Len:      mention.Len,
		})
	}

	return targets
}

func mentionUserIDText(raw json.RawMessage) string {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return ""
	}

	var text string

	if err := json.Unmarshal(raw, &text); err == nil {
		return strings.TrimSpace(text)
	}

	for _, ch := range trimmed {
		if ch < '0' || ch > '9' {
			return ""
		}
	}

	return trimmed
}

func normalizedIncomingMentionTargets(targets []IncomingMentionTarget) []IncomingMentionTarget {
	if len(targets) == 0 {
		return nil
	}

	out := make([]IncomingMentionTarget, 0, len(targets))
	for _, target := range targets {
		userID := strings.TrimSpace(target.UserID)
		if userID == "" {
			continue
		}

		out = append(out, IncomingMentionTarget{
			UserID:   userID,
			Nickname: strings.TrimSpace(target.Nickname),
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
	}

	return out
}

func incomingMentionTargetsWithPromptNames(prompt string, targets []IncomingMentionTarget) []IncomingMentionTarget {
	normalized := normalizedIncomingMentionTargets(targets)
	if len(normalized) == 0 {
		return nil
	}

	for i := range normalized {
		if name := incomingMentionPromptName(prompt, normalized[i], i); name != "" {
			normalized[i].Nickname = name
		}
	}

	return normalized
}

func incomingMentionPromptName(prompt string, target IncomingMentionTarget, targetIndex int) string {
	runes := []rune(prompt)
	if len(runes) == 0 || target.Len <= 0 {
		return ""
	}

	for _, at := range target.At {
		if name := mentionTextNameAt(runes, at, target.Len); name != "" {
			return name
		}
	}

	return mentionTextNameByOrdinal(runes, targetIndex, target.Len)
}

func mentionTextNameByOrdinal(runes []rune, ordinal, length int) string {
	if ordinal < 0 {
		return ""
	}

	seen := 0

	for i, r := range runes {
		if r != '@' {
			continue
		}

		if seen == ordinal {
			return mentionTextNameAt(runes, i, length)
		}

		seen++
	}

	return ""
}

func mentionTextNameAt(runes []rune, at, length int) string {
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
