package answer

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func (s Controller) runWithProgressNotifiers(
	ctx context.Context,
	meta *messageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	doneCh := make(chan struct{})

	var notifierWG sync.WaitGroup

	notifierWG.Go(func() {
		runtimekit.RecoverLogged(s.Deps.Logger, "stream_notifiers", func() {
			s.runStreamNotifiers(ctx, meta, doneCh)
		})
	})

	defer func() {
		close(doneCh)
		notifierWG.Wait()
	}()

	answer, err := generate()
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("progress-notified generation: %w", err)
	}

	return answer, nil
}

func (s Controller) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
	firstTimer := time.NewTimer(s.Deps.StreamNotifyFirstDelay)
	defer firstTimer.Stop()

	select {
	case <-firstTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}

	remaining := s.Deps.StreamNotifySecondDelay - s.Deps.StreamNotifyFirstDelay

	secondTimer := time.NewTimer(remaining)
	defer secondTimer.Stop()

	select {
	case <-secondTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress_extended")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}
}

func (s Controller) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
	if ctx.Err() != nil {
		s.logNotifyEvent(meta, msgKey, "skipped_ctx_done")

		return
	}

	if s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get(msgKey), "send_stream_notify_failed") {
		s.logNotifyEvent(meta, msgKey, "sent")
	} else {
		s.logNotifyEvent(meta, msgKey, "send_failed")
	}
}

func (s Controller) logNotifyEvent(meta *messageContext, msgKey, event string) {
	if s.Deps.Logger == nil {
		return
	}

	s.Deps.Logger.Debug("stream_notify",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}
