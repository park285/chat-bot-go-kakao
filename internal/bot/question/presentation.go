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

// StatusSnapshot은 독립 조회한 질문 설정과 사용량의 표시값이다.
type StatusSnapshot struct{ Thread, Image, Usage string }

// RenderDashboard는 기존 template과 help 표시 규칙으로 조회 결과를 렌더링한다.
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

// OnOff는 thread reply 설정의 기존 표시 문자열을 반환한다.
func OnOff(enabled bool) string {
	if enabled {
		return "ON"
	}

	return "OFF"
}

// SanitizedStatusName은 제어 문자와 bidi 문자를 제거하고 표시 이름을 40 rune으로 제한한다.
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
