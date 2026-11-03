package progress

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

type Notifier struct {
	Deps contracts.Deps
}

func (n Notifier) Run(
	ctx context.Context,
	meta *types.MessageContext,
	generate func() (ai.CompletionResult, error),
) (ai.CompletionResult, error) {
	doneCh := make(chan struct{})

	var notifierWG sync.WaitGroup

	notifierWG.Go(func() {
		panicguard.Run(n.Deps.Logger, goroutinelog.Contract, "stream_notifiers", func() {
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
	notifierStartedAt := time.Now()
	firstProgressCtx, recorder := newFirstProgressRecorderWithMetrics(ctx, meta, n.Deps.Metrics)
	firstTimer := time.NewTimer(n.Deps.StreamNotifyFirstDelay)

	defer firstTimer.Stop()

	select {
	case <-firstTimer.C:
		timerFiredAt := time.Now()

		select {
		case <-doneCh:
			recorder.finish(answermetrics.FirstProgressObservation{Outcome: answermetrics.FirstProgressOutcomeNotTriggered})

			return
		default:
		}

		if !n.maybeSend(firstProgressCtx, meta, "bot.notify.progress", "progress") {
			outcome := answermetrics.FirstProgressOutcomeSendFailed

			if firstProgressCtx.Err() != nil {
				outcome = answermetrics.FirstProgressOutcomeCanceled
			}

			recorder.finish(answermetrics.FirstProgressObservation{Outcome: outcome})
		} else {
			observation, _ := sentFirstProgressObservation(meta, notifierStartedAt, timerFiredAt, time.Now())
			recorder.finish(observation)
		}
	case <-doneCh:
		recorder.finish(answermetrics.FirstProgressObservation{Outcome: answermetrics.FirstProgressOutcomeNotTriggered})

		return
	case <-ctx.Done():
		recorder.finish(answermetrics.FirstProgressObservation{Outcome: answermetrics.FirstProgressOutcomeCanceled})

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

		n.maybeSend(ctx, meta, "bot.notify.progress_extended", "progress_extended")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}
}

func (n Notifier) maybeSend(ctx context.Context, meta *types.MessageContext, msgKey, phase string) bool {
	if ctx.Err() != nil {
		n.log(ctx, meta, msgKey, "skipped_ctx_done")

		return false
	}

	// 진행 안내와 최종 실패 안내의 본문이 다르므로 전송 ID도 단계별로 분리한다.
	sent := n.Deps.Runtime.SendReplyWithPolicy(ctx, meta, n.Deps.Messages.Get(msgKey), types.ReplyPolicy{
		FailureLog: "send_stream_notify_failed", RequestPhase: phase,
	})
	if sent {
		n.log(ctx, meta, msgKey, "sent")
	} else {
		n.log(ctx, meta, msgKey, "send_failed")
	}

	return sent
}

func (n Notifier) log(ctx context.Context, meta *types.MessageContext, msgKey, event string) {
	// Debug가 꺼져 있으면 privacylog.Ref의 해시 계산까지 건너뛴다.
	if n.Deps.Logger == nil || !n.Deps.Logger.Enabled(ctx, slog.LevelDebug) {
		return
	}

	n.Deps.Logger.Debug("stream_notify",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}
