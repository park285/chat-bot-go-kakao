package mentioninbox

import (
	"errors"
	"fmt"
	"strings"
	"time"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

const maxDisplayNameRunes = 80

var markdownSpecial = map[rune]struct{}{
	'\\': {}, '`': {}, '*': {}, '_': {}, '{': {}, '}': {}, '[': {}, ']': {},
	'(': {}, ')': {}, '#': {}, '+': {}, '-': {}, '.': {}, '!': {}, '|': {},
	'>': {}, '~': {}, '=': {},
}

func RenderDigest(claim Claim, items []Item, canonicalNames map[string]string) (string, error) {
	if len(items) == 0 {
		return "", errors.New("mention digest requires at least one item")
	}

	if len(items) > MaxClaimItems {
		return "", fmt.Errorf("mention digest item count %d exceeds limit %d", len(items), MaxClaimItems)
	}

	var builder strings.Builder

	fmt.Fprintf(&builder, "**놓친 멘션 %d건**\n\n", len(items))

	for index := range items {
		item := &items[index]
		name := strings.TrimSpace(canonicalNames[item.SenderUserID])

		if name == "" {
			name = item.SenderNameSnapshot
		}

		name = sanitizeDisplayName(name)
		if name == "" {
			name = "알 수 없는 사용자"
		}

		link, label, linked, err := BuildSourceLink(
			item.RoomID,
			item.SourceMessageID,
			item.SourceThreadID,
			item.SourceThreadScope,
		)
		if err != nil {
			return "", fmt.Errorf("build mention source link: %w", err)
		}

		if linked {
			fmt.Fprintf(
				&builder,
				"- %s · %s · [%s](%s)\n",
				escapeDisplayName(name),
				relativeTime(claim.ReturnedAt, item.MentionedAt),
				label,
				link,
			)
		} else {
			fmt.Fprintf(
				&builder,
				"- %s · %s · %s\n",
				escapeDisplayName(name),
				relativeTime(claim.ReturnedAt, item.MentionedAt),
				label,
			)
		}
	}

	if claim.RemainingCount > 0 {
		fmt.Fprintf(&builder, "\n아직 %d건이 남아 있습니다. 다음 활동 때 이어서 알려드립니다.\n", claim.RemainingCount)
	}

	body := strings.TrimSpace(builder.String())
	if utf8.RuneCountInString(body) > MaxMarkdownRunes {
		return "", fmt.Errorf("mention digest body exceeds %d Unicode code points", MaxMarkdownRunes)
	}

	return body, nil
}

func sanitizeDisplayName(name string) string {
	name = strings.TrimSpace(plaintext.StripBidiControls(name))
	if name == "" {
		return ""
	}

	var builder strings.Builder

	lastSpace := false

	for _, value := range name {
		if unicode.IsControl(value) || unicode.IsSpace(value) {
			if builder.Len() > 0 && !lastSpace {
				builder.WriteByte(' ')

				lastSpace = true
			}

			continue
		}

		builder.WriteRune(value)

		lastSpace = false
	}

	cleaned := strings.TrimSpace(builder.String())
	runes := []rune(cleaned)

	if len(runes) > maxDisplayNameRunes {
		cleaned = string(runes[:maxDisplayNameRunes])
	}

	return strings.TrimSpace(cleaned)
}

func escapeDisplayName(value string) string {
	var builder strings.Builder

	rendered := 0

	for _, character := range value {
		width := 1

		if _, special := markdownSpecial[character]; special {
			width = 2
		}

		if rendered+width > maxDisplayNameRunes {
			break
		}

		if width == 2 {
			builder.WriteByte('\\')
		}

		builder.WriteRune(character)

		rendered += width
	}

	return strings.TrimSpace(builder.String())
}

func relativeTime(returnedAt, mentionedAt time.Time) string {
	delta := max(returnedAt.Sub(mentionedAt), 0)

	minutes := int(delta / time.Minute)
	if minutes < 60 {
		if minutes < 1 {
			minutes = 1
		}

		return fmt.Sprintf("%d분 전", minutes)
	}

	hours := int(delta / time.Hour)
	if hours < 24 {
		return fmt.Sprintf("%d시간 전", hours)
	}

	return fmt.Sprintf("%d일 전", int(delta/(24*time.Hour)))
}
