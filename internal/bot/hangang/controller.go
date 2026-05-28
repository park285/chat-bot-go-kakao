package hangang

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type MessageMeta struct {
	RoomID      string
	ThreadID    string
	UserID      string
	ThreadScope int
	ChatLogID   string
}

type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message, failureLog string) bool
	SendLoggedFailureReply(ctx context.Context, meta *MessageMeta, logKey, detail, messageKey, failureLog string)
}

type Reporter interface {
	Report(ctx context.Context) (string, error)
}

type Deps struct {
	Runtime  Runtime
	Reporter Reporter
}

type Controller struct {
	Deps Deps
}

func (c Controller) HandleHangangCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.Deps.Reporter == nil {
		c.sendHangangError(ctx, meta, "hangang reporter is nil")

		return
	}

	result, err := c.Deps.Reporter.Report(ctx)
	if err != nil {
		c.sendHangangError(ctx, meta, err.Error())

		return
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, result, "send hangang reply failed")
}

func (c Controller) sendHangangError(ctx context.Context, meta *MessageMeta, detail string) {
	c.Deps.Runtime.SendLoggedFailureReply(ctx, meta, "hangang_report_failed", detail, "bot.hangang.error", "send hangang error message failed")
}
