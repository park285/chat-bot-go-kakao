package bot

import (
	"encoding/json"
	"strings"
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
