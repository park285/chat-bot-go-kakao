package bot

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type detachedRequestDeadlineContextKey = bottypes.DetachedRequestDeadlineContextKey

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

// detachedJobContextWithCeiling은 job 실행 시작 시점에 호출해야 한다 —
// enqueue 시점에 만들면 큐 대기가 ceiling을 소모해 dequeue 직후 만료된 ctx로 실행된다.
func detachedJobContextWithCeiling(ctx context.Context, ceiling time.Duration) (context.Context, context.CancelFunc) {
	base := withoutCancelWithRequestDeadlineValue(ctx)

	if ceiling <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, ceiling)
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
