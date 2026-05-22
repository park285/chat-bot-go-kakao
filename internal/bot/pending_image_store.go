package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type pendingImageRepository interface {
	Store(ctx context.Context, prompt string, meta *messageContext) error
	StoreWithKind(ctx context.Context, prompt string, kind parse.CommandKind, meta *messageContext) error
	Take(ctx context.Context, meta *messageContext) (*pendingImageQuestion, bool, error)
}
