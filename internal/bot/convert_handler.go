package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

func (s *Service) handleConvertTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendMarkdownReplyWithPolicy(ctx, meta, s.messages.Get("bot.convert.usage"), types.ReplyPolicy{
		FailureLog: "send_convert_usage_message_failed",
		ObserveSuccess: func(m types.ReplyObserver) {
			m.ObserveBotUsageReply()
		},
	})
}

func (s *Service) handleConvertCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	converted := plaintext.RenderKakao(parsed.Prompt)

	s.sendMarkdownReplyWithPolicy(ctx, meta, converted, types.ReplyPolicy{FailureLog: "send_convert_reply_failed"})
}
