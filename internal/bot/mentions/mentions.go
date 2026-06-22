// Package mentions는 들어온 메시지의 멘션 타깃 파싱과 프롬프트 표시 이름 보정을 담당한다.
// Service 내부에 의존하지 않는 self-contained 파싱 로직이므로 별도 패키지로 분리한다.
package mentions

import (
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// TargetsFromAttachment는 attachment JSON에서 멘션 타깃 목록을 추출한다.
func TargetsFromAttachment(attachment string) []bottypes.IncomingMentionTarget {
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

	targets := make([]bottypes.IncomingMentionTarget, 0, len(payload.Mentions))
	for _, mention := range payload.Mentions {
		userID := userIDText(mention.UserID)
		if userID == "" {
			userID = userIDText(mention.UserIDAlt)
		}

		if userID == "" {
			continue
		}

		nickname := strings.TrimSpace(mention.Nickname)
		if nickname == "" {
			nickname = strings.TrimSpace(mention.NicknameAlt)
		}

		targets = append(targets, bottypes.IncomingMentionTarget{
			UserID:   userID,
			Nickname: nickname,
			At:       append([]int(nil), mention.At...),
			Len:      mention.Len,
		})
	}

	return targets
}

func userIDText(raw json.RawMessage) string {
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

// NormalizedTargets는 빈 UserID 항목을 제거하고 필드를 trim한 멘션 타깃을 반환한다.
func NormalizedTargets(targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	if len(targets) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, len(targets))
	for _, target := range targets {
		userID := strings.TrimSpace(target.UserID)
		if userID == "" {
			continue
		}

		out = append(out, bottypes.IncomingMentionTarget{
			UserID:   userID,
			Nickname: strings.TrimSpace(target.Nickname),
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
	}

	return out
}

// TargetsWithPromptNames는 정규화된 멘션 타깃의 표시 이름을 프롬프트 텍스트 기준으로 보정한다.
func TargetsWithPromptNames(prompt string, targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	normalized := NormalizedTargets(targets)
	if len(normalized) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, len(normalized))
	for i := range normalized {
		if name := promptName(prompt, normalized[i], i); name != "" {
			normalized[i].Nickname = name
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
