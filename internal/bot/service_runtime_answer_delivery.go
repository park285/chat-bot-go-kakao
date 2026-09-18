package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (r serviceRuntime) PrepareMentionedAnswer(ctx context.Context, meta *types.MessageContext, answerText string) string {
	return prepareMentionedAnswer(ctx, r.Service, meta, answerText)
}

func (r serviceRuntime) SendAnswer(ctx context.Context, meta *types.MessageContext, answerText string, mention bool) bool {
	return r.sendAnswer(ctx, meta, answerText, mention)
}
