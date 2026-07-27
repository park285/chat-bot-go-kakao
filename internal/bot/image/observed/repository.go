package observed

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type Repository interface {
	Store(ctx context.Context, meta *types.MessageContext, imageURL string) error
	Get(ctx context.Context, meta *types.MessageContext) (string, bool, error)
}
