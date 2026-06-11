package bot

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type detachedRequestDeadlineContextKey = bottypes.DetachedRequestDeadlineContextKey

func withDetachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func withoutCancelWithRequestDeadlineValue(ctx context.Context) context.Context {
	base := context.WithoutCancel(ctx)
	deadline, ok := ctx.Deadline()

	if !ok {
		return base
	}

	return context.WithValue(base, detachedRequestDeadlineContextKey{}, deadline)
}

func detachedJobContextWithCeiling(ctx context.Context, ceiling time.Duration) (context.Context, context.CancelFunc) {
	base := withoutCancelWithRequestDeadlineValue(ctx)

	if ceiling <= 0 {
		return base, func() {}
	}

	jobDeadline := time.Now().Add(ceiling)

	if inbound, ok := ctx.Deadline(); ok && inbound.Before(jobDeadline) {
		jobDeadline = inbound
	}

	return context.WithDeadline(base, jobDeadline)
}

func (s *Service) sendLoggedFailureReply(ctx context.Context, meta *messageContext, logKey, detail, messageKey, failureLog string) {
	if s.logger != nil {
		s.logger.Warn(logKey,
			slog.String("error", detail),
			slog.String("room", meta.RoomID),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), replyPolicy{
		failureLog: failureLog,
	})
}

type captureTaskQueue interface {
	TrySubmit(task func()) bool
	StopAndWait()
	StopAndWaitContext(ctx context.Context) error
}

type IncomingMessage = bottypes.IncomingMessage

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type MentionTarget = bottypes.MentionTarget

type ReplyCommand = bottypes.ReplyCommand

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand = bottypes.MarkdownReplyCommand
