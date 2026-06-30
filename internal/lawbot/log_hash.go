package lawbot

import "github.com/kapu/chat-bot-go-kakao/internal/loghash"

func hashForLog(value string) string {
	return loghash.Hash(value)
}
