package convert

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

type MessageMeta struct {
	RoomID      string
	ThreadID    string
	ThreadScope int
	ChatLogID   string
	UserID      string
}

type Runtime interface {
	RejectIfBanned(meta *MessageMeta) bool
	SendMarkdownReplyWithPolicy(ctx context.Context, meta *MessageMeta, markdown, failureLog string) bool
	SendConvertUsageReply(ctx context.Context, meta *MessageMeta, markdown string) bool
}

type Deps struct {
	Runtime  Runtime
	Messages *messageprovider.Provider
}

type Controller struct {
	Deps Deps
}

func (c Controller) HandleConvertTipCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	c.Deps.Runtime.SendConvertUsageReply(ctx, meta, c.Deps.Messages.Get("bot.convert.usage"))
}

func (c Controller) HandleConvertCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	converted := plaintext.RenderKakao(parsed.Prompt)

	c.Deps.Runtime.SendMarkdownReplyWithPolicy(ctx, meta, converted, "send convert reply failed")
}
