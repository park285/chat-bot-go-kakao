package question

import (
	"strings"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

type StatusSnapshot struct{ Thread, Image, Usage string }

func RenderDashboard(messages *messageprovider.Provider, meta *types.MessageContext, includeHelp bool, status StatusSnapshot) string {
	name := SanitizedStatusName(meta)
	help := questionhelp.Plaintext()
	templateKey := "bot.status.dashboard"

	if includeHelp {
		templateKey = "bot.status.dashboard_with_help"

		if messages.Get(templateKey) == templateKey {
			templateKey = "bot.status.dashboard"
		}
	}

	template := messages.Get(templateKey)

	if template == templateKey {
		return help
	}

	return messages.Get(templateKey,
		messageprovider.P("Name", name),
		messageprovider.P("Thread", status.Thread),
		messageprovider.P("Image", status.Image),
		messageprovider.P("Usage", status.Usage),
		messageprovider.P("Help", help),
	)
}

func OnOff(enabled bool) string {
	if enabled {
		return "ON"
	}

	return "OFF"
}

func SanitizedStatusName(meta *types.MessageContext) string {
	if meta == nil {
		return "사용자"
	}

	name := strings.Map(func(r rune) rune {
		if unicode.IsControl(r) {
			return -1
		}

		return r
	}, strings.TrimSpace(plaintext.StripBidiControls(meta.SenderName)))

	if name == "" {
		return "사용자"
	}

	if utf8.RuneCountInString(name) > 40 {
		name = string([]rune(name)[:40])
	}

	return name
}
