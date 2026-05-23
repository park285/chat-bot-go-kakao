package image

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type PendingRepository interface {
	Store(ctx context.Context, prompt string, meta *MessageMeta) error
	StoreWithKind(ctx context.Context, prompt string, kind parse.CommandKind, meta *MessageMeta) error
	Take(ctx context.Context, meta *MessageMeta) (*PendingQuestion, bool, error)
}
