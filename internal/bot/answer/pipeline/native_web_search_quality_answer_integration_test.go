//go:build integration

package pipeline

import botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"

func nativeQualityAnswerText(raw string) string {
	answer, _ := nativeQualityAnswer(raw)

	return answer
}

func nativeQualityAnswer(raw string) (string, int) {
	parsed, _, err := botresponse.Parse(raw)
	if err == nil {
		return parsed.AnswerBody, len(parsed.Sources)
	}

	return raw, 0
}
