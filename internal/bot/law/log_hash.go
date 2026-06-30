package law

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/loghash"
)

func hashForLog(value string) string {
	return loghash.Hash(value)
}

type lazyHash string

func (h lazyHash) LogValue() slog.Value {
	return slog.StringValue(hashForLog(string(h)))
}
