package draw

import (
	"context"
	"log/slog"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
	drawMaxQueueAge            = 30 * time.Second
	lockSlack                  = 15 * time.Second
)

func (s Controller) handleDrawImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	if s.Deps.Runtime.SkipThreadedImageIfGraftNotReady(meta) {
		return
	}

	if isNilDependency(s.Deps.ImageCreator) || isNilDependency(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), ReplyPolicy{
			FailureLog: "send_draw_unavailable_message_failed",
		})

		return
	}

	if err := checkDrawGuard(s.Deps.Guard, parsed.Prompt, promptguard.SourceImagePrompt, promptguard.EnforcementInteractive); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	if !s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	releaseAsk, ok := s.acquireDrawSnapshotLock(ctx, meta)
	if !ok {
		return
	}

	systemInstruction := s.loadDrawSystemInstruction()
	request := s.buildDrawGenerationRequest(ctx, meta, parsed.Prompt, systemInstruction)

	releaseAsk()

	if request.edit == nil && isDrawEditPrompt(parsed.Prompt) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.edit_waiting"), ReplyPolicy{
			FailureLog: "send_draw_edit_waiting_message_failed",
		})

		return
	}

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeDraw, s.Deps.Runtime.DrawLockTimeout())
	if !ok {
		return
	}

	acceptedMessageKey := drawAcceptedMessageKey(request)
	if !s.enqueueDraw(ctx, meta, parsed.Prompt, request, acceptedMessageKey, release) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.queue_full"), ReplyPolicy{
			FailureLog: "send_draw_queue_full_message_failed",
		})

		return
	}
}

func (s Controller) HandleDrawImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	s.handleDrawImageCommand(ctx, meta, parsed)
}

func drawAcceptedMessageKey(request drawGenerationRequest) string {
	if request.edit != nil {
		return "bot.draw.edit_accepted"
	}

	return "bot.draw.accepted"
}

func (s Controller) enqueueDraw(ctx context.Context, meta *MessageMeta, promptText string, request drawGenerationRequest, acceptedMessageKey string, release func()) bool {
	return s.enqueueDrawJob(ctx, meta, promptText, request, acceptedMessageKey, release, true)
}

func (s Controller) enqueueDrawEdit(ctx context.Context, meta *MessageMeta, promptText string, request drawGenerationRequest, release func(), observeAccepted bool) bool {
	return s.enqueueDrawJob(ctx, meta, promptText, request, "bot.draw.edit_accepted", release, observeAccepted)
}

type drawJobState struct {
	started       bool
	imageAcquired bool
}

func (s Controller) enqueueDrawJob(
	ctx context.Context,
	meta *MessageMeta,
	promptText string,
	request drawGenerationRequest,
	acceptedMessageKey string,
	release func(),
	observeAccepted bool,
) bool {
	if s.Deps.DrawPool == nil {
		releaseDrawLock(release)

		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	reservation, ok := s.reserveDrawQuota(ctx, meta)

	if !ok {
		releaseDrawLock(release)

		return true
	}

	state := &drawJobState{}
	finishInbox := webhookinbox.BeginManagedChild(ctx)

	var finalizeOnce sync.Once

	finalize := func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
		finalizeOnce.Do(func() {
			s.finalizeDrawJob(cleanupCtx, jobMeta, reservation, state, release, outcome)
			finishInbox(outcome)
		})
	}
	job := workerpool.JobSpec{
		Context:     ctx,
		Kind:        drawJobKind(jobRequest),
		Timeout:     s.drawJobTimeout(),
		MaxQueueAge: s.drawMaxQueueAge(),
		Run: func(jobCtx context.Context) {
			state.started = true

			if s.Deps.AcquirePaidWork != nil {
				releasePaidWork, admitted := s.Deps.AcquirePaidWork(jobCtx, jobMeta)
				if !admitted {
					return
				}

				defer releasePaidWork()
			}

			if observeAccepted {
				s.Deps.Metrics.ObserveDrawAccepted()
				s.Deps.Metrics.ObserveBotAskAccepted()
			}

			s.Deps.Runtime.SendReplyWithPolicy(jobCtx, jobMeta, s.Deps.Messages.Get(acceptedMessageKey), ReplyPolicy{
				FailureLog: "send_draw_edit_accepted_message_failed",
			})

			state.imageAcquired = s.handleDrawRequest(jobCtx, jobMeta, promptText, jobRequest)
		},
		Finalize: func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
			finalize(cleanupCtx, outcome)
		},
	}

	result := trySubmitTask(s.Deps.DrawPool, job)
	if !result.Accepted && !result.FinalizerClaimed {
		finalize(context.WithoutCancel(ctx), workerpool.JobOutcomeRejected)
	}

	return result.Accepted
}

func (s Controller) finalizeDrawJob(
	ctx context.Context,
	meta *MessageMeta,
	reservation QuotaReservation,
	state *drawJobState,
	release func(),
	outcome workerpool.JobOutcome,
) {
	releaseDrawLock(release)

	remaining := reservation.Remaining
	if reservation.Remaining >= 0 && !state.imageAcquired && s.Deps.Runtime.ReleaseQuota(ctx, meta.UserID, reservation) {
		remaining++
	}

	switch outcome {
	case workerpool.JobOutcomeRejected:
		s.Deps.Metrics.ObserveDrawQueueFull()
		logDrawQueueFull(s.Deps.Logger, meta)
	case workerpool.JobOutcomePanic:
		s.Deps.Metrics.ObserveBotGenerationFailure()
		s.sendDrawFailureReply(ctx, meta)
	case workerpool.JobOutcomeStale, workerpool.JobOutcomeTimeout, workerpool.JobOutcomeCanceled:
		s.sendDrawFailureReply(ctx, meta)
	}

	if state.started {
		s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)
	}
}

func releaseDrawLock(release func()) {
	if release != nil {
		release()
	}
}

func drawJobKind(request drawGenerationRequest) string {
	if request.edit != nil {
		return "draw.edit"
	}

	return "draw.generate"
}

func (s Controller) drawJobTimeout() time.Duration {
	if s.Deps.JobTimeout > 0 {
		return s.Deps.JobTimeout
	}

	return drawImageTimeout
}

func (s Controller) drawMaxQueueAge() time.Duration {
	if s.Deps.MaxQueueAge > 0 {
		return s.Deps.MaxQueueAge
	}

	return drawMaxQueueAge
}

func logDrawQueueFull(logger *slog.Logger, meta *MessageMeta) {
	if logger == nil || meta == nil {
		return
	}

	logger.Warn("draw_queue_full",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
	)
}

func (s Controller) handleDrawImageTipCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.usage"), ReplyPolicy{
		FailureLog: "send_draw_usage_message_failed",
	})
}

func (s Controller) HandleDrawImageTipCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	s.handleDrawImageTipCommand(ctx, meta, parsed)
}

func (s Controller) acquireDrawSnapshotLock(ctx context.Context, meta *MessageMeta) (func(), bool) {
	releaseAsk, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeAsk, s.Deps.Runtime.AskLockTimeout())
	if !ok {
		return nil, false
	}

	releaseImage, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeImage, s.Deps.Runtime.ImageLockTimeout())
	if !ok {
		releaseAsk()

		return nil, false
	}

	return func() {
		releaseImage()
		releaseAsk()
	}, true
}
