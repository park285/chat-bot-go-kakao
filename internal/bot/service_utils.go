package bot

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func positiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

func positiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func withChildTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	ctx = nonNilContext(ctx)

	if timeout <= 0 {
		return ctx, func() {}
	}

	return context.WithTimeout(ctx, timeout)
}

func withDetachedCleanupTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(nonNilContext(ctx))

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func nonNilContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}

	return ctx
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

type managedTaskQueue interface {
	TrySubmit(workerpool.JobSpec) bool
	CloseContext(context.Context) error
}

type managedResultTaskQueue interface {
	TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult
}

func trySubmitManagedTask(queue interface{ TrySubmit(workerpool.JobSpec) bool }, job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	if resultQueue, ok := queue.(managedResultTaskQueue); ok {
		return resultQueue.TrySubmitResult(job)
	}

	return workerpool.ManagedSubmitResult{Accepted: queue.TrySubmit(job)}
}

type IncomingMessage = bottypes.IncomingMessage

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type MentionTarget = bottypes.MentionTarget

type ReplyCommand = bottypes.ReplyCommand

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand = bottypes.MarkdownReplyCommand
