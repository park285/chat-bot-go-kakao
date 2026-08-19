package observed

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type Repository interface {
	StoreSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error
	GetSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error)
}
