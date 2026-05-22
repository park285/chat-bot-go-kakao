package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

func (s convertController) handleConvertTipCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendMarkdownReplyWithPolicy(ctx, meta, s.messages.Get("bot.convert.usage"), replyPolicy{
		failureLog: "send convert usage message failed",
		observeSuccess: func(m botMetrics) {
			m.ObserveBotUsageReply()
		},
	})
}

func (s convertController) handleConvertCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	converted := plaintext.RenderKakao(parsed.Prompt)

	s.sendMarkdownReplyWithPolicy(ctx, meta, converted, replyPolicy{
		failureLog: "send convert reply failed",
	})
}
