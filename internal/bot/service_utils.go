package bot

import (
	"context"
	"log/slog"
	"time"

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

func withDetachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func withoutCancelWithRequestDeadlineValue(ctx context.Context) context.Context {
	return bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
}

// enqueue 시점에 만들면 큐 대기가 ceiling을 소모한다.
// Detached deadline 값에 핸들러(webhook receive) deadline을 물려주면 비동기 job의
// generation 예산이 handler_timeout(기본 2m)으로 조기 캡되므로, ceiling 기준으로 다시 잡는다.
func detachedJobContextWithCeiling(ctx context.Context, ceiling time.Duration) (context.Context, context.CancelFunc) {
	if ceiling <= 0 {
		return withoutCancelWithRequestDeadlineValue(ctx), func() {}
	}

	deadline := time.Now().Add(ceiling)
	base := context.WithValue(context.WithoutCancel(ctx), bottypes.DetachedRequestDeadlineContextKey{}, deadline)

	return context.WithDeadline(base, deadline)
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
