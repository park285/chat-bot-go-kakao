package progress

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type Notifier struct {
	Deps contracts.Deps
}

func (n Notifier) Run(
	ctx context.Context,
	meta *types.MessageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	doneCh := make(chan struct{})

	var notifierWG sync.WaitGroup

	notifierWG.Go(func() {
		panicguard.Run(n.Deps.Logger, panicguard.Goroutine, "stream_notifiers", func() {
			n.RunStream(ctx, meta, doneCh)
		})
	})

	defer func() {
		close(doneCh)
		notifierWG.Wait()
	}()

	answer, err := generate()
	if err != nil {
		return answer, fmt.Errorf("progress-notified generation: %w", err)
	}

	return answer, nil
}

func (n Notifier) RunStream(ctx context.Context, meta *types.MessageContext, doneCh <-chan struct{}) {
	firstTimer := time.NewTimer(n.Deps.StreamNotifyFirstDelay)
	defer firstTimer.Stop()

	select {
	case <-firstTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		n.maybeSend(ctx, meta, "bot.notify.progress")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}

	remaining := n.Deps.StreamNotifySecondDelay - n.Deps.StreamNotifyFirstDelay

	secondTimer := time.NewTimer(remaining)
	defer secondTimer.Stop()

	select {
	case <-secondTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		n.maybeSend(ctx, meta, "bot.notify.progress_extended")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}
}

func (n Notifier) maybeSend(ctx context.Context, meta *types.MessageContext, msgKey string) {
	if ctx.Err() != nil {
		n.log(meta, msgKey, "skipped_ctx_done")

		return
	}

	if n.Deps.Runtime.SendReplyWithPolicy(ctx, meta, n.Deps.Messages.Get(msgKey), "send_stream_notify_failed") {
		n.log(meta, msgKey, "sent")
	} else {
		n.log(meta, msgKey, "send_failed")
	}
}

func (n Notifier) log(meta *types.MessageContext, msgKey, event string) {
	if n.Deps.Logger == nil {
		return
	}

	n.Deps.Logger.Debug("stream_notify",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}
