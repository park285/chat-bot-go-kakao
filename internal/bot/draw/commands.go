package draw

import (
	"context"
	"log/slog"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
	drawMaxQueueAge            = 30 * time.Second
	lockSlack                  = 15 * time.Second
)

func (s Controller) handleDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	if reflectutil.IsNil(s.Deps.ImageCreator) || reflectutil.IsNil(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), types.ReplyPolicy{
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

	// 준비부터 자식 finalizer 반환까지 소유하며 시간 만료로 다른 쓰기와 겹치지 않는다.
	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeDraw, 0)
	if !ok {
		return
	}

	defer func() { releaseDrawLock(release) }()

	releaseAsk, ok := s.acquireDrawSnapshotLock(ctx, meta)
	if !ok {
		return
	}

	systemInstruction := s.loadDrawSystemInstruction()
	request, err := s.buildDrawGenerationRequest(ctx, meta, parsed.Prompt, systemInstruction)

	releaseAsk()

	if err != nil {
		s.handleDrawGenerationError(ctx, meta, err)

		return
	}

	acceptedMessageKey := drawAcceptedMessageKey(request)
	// enqueue는 거절/예약 실패를 포함해 해제 책임을 인수한다.
	jobRelease := release

	release = nil

	if !s.enqueueDraw(ctx, meta, parsed.Prompt, request, acceptedMessageKey, jobRelease) {
		s.Deps.Runtime.NotifyDrawQueueFull(ctx, meta, "send_draw_queue_full_message_failed")

		return
	}
}

func (s Controller) HandleDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleDrawImageCommand(ctx, meta, parsed)
}

func drawAcceptedMessageKey(request drawGenerationRequest) string {
	if request.edit != nil {
		return "bot.draw.edit_accepted"
	}

	return "bot.draw.accepted"
}

func (s Controller) enqueueDraw(ctx context.Context, meta *types.MessageContext, promptText string, request drawGenerationRequest, acceptedMessageKey string, release func()) bool {
	return s.enqueueDrawJob(ctx, meta, promptText, request, acceptedMessageKey, release, true)
}

func (s Controller) enqueueDrawEdit(ctx context.Context, meta *types.MessageContext, promptText string, request drawGenerationRequest, release func(), observeAccepted bool) bool {
	return s.enqueueDrawJob(ctx, meta, promptText, request, "bot.draw.edit_accepted", release, observeAccepted)
}

type drawJobState struct {
	started           bool
	admissionDenied   bool
	providerAttempted bool
	operation         quota.DrawOperation
	result            quota.DrawState
}

func (s Controller) enqueueDrawJob(
	ctx context.Context,
	meta *types.MessageContext,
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

	if !reservation.New {
		releaseDrawLock(release)

		if reservation.State == quota.DrawReserved || reservation.State == quota.DrawProviderStarted || reservation.State == quota.DrawUnknown {
			webhookinbox.ReportProcessingUnknown(ctx)
		}

		return true
	}

	state := &drawJobState{operation: reservation}
	finishInbox := webhookinbox.BeginManagedChild(ctx)

	var finalizeOnce sync.Once

	finalize := func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
		finalizeOnce.Do(func() {
			durableOutcome := s.finalizeDrawJob(cleanupCtx, jobMeta, reservation, state, release, outcome)
			finishInbox(durableOutcome)
		})
	}
	job := workerpool.JobSpec{
		Context:     ctx,
		Kind:        drawJobKind(jobRequest),
		Timeout:     s.drawJobTimeout(),
		MaxQueueAge: s.drawMaxQueueAge(),
		Run: func(jobCtx context.Context) {
			s.executeDrawJob(jobCtx, jobMeta, promptText, jobRequest, acceptedMessageKey, observeAccepted, state)
		},
		Finalize: func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
			finalize(cleanupCtx, outcome)
		},
	}

	result := s.Deps.DrawPool.TrySubmitResult(job)
	if !result.Accepted && !result.FinalizerClaimed {
		finalize(context.WithoutCancel(ctx), workerpool.JobOutcomeRejected)
	}

	return result.Accepted
}

func (s Controller) executeDrawJob(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	request drawGenerationRequest,
	acceptedMessageKey string,
	observeAccepted bool,
	state *drawJobState,
) {
	if s.Deps.AcquirePaidWork != nil {
		releasePaidWork, admitted := s.Deps.AcquirePaidWork(ctx, meta)
		if !admitted {
			state.admissionDenied = true

			return
		}

		defer releasePaidWork()
	}

	state.started = true

	if observeAccepted {
		s.Deps.Metrics.ObserveDrawAccepted()
		s.Deps.Metrics.ObserveBotAskAccepted()
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get(acceptedMessageKey), types.ReplyPolicy{
		FailureLog:   "send_draw_edit_accepted_message_failed",
		RequestPhase: "draw-accepted",
	})

	if err := s.Deps.Operations.StartDraw(ctx, state.operation); err != nil {
		state.result = quota.DrawUnknown
		return
	}

	state.providerAttempted = true
	ctx = context.WithValue(ctx, drawOperationContextKey{}, state.operation)
	state.result = s.handleDrawRequest(ctx, meta, promptText, request)
}

func (s Controller) finalizeDrawJob(
	ctx context.Context,
	meta *types.MessageContext,
	reservation quota.DrawOperation,
	state *drawJobState,
	release func(),
	outcome workerpool.JobOutcome,
) workerpool.JobOutcome {
	defer releaseDrawLock(release)

	remaining := reservation.Remaining
	result := state.result

	if result == "" {
		if state.providerAttempted {
			result = quota.DrawUnknown
		} else {
			result = quota.DrawReleased
		}
	}

	if err := s.Deps.Operations.FinishDraw(ctx, reservation, result); err != nil {
		result = quota.DrawUnknown

		if s.Deps.Logger != nil {
			s.Deps.Logger.Error("draw_operation_finalize_failed", slog.Any("error", err))
		}
	}

	if result == quota.DrawReleased && remaining >= 0 {
		remaining++
	}

	if result == quota.DrawUnknown {
		if outcome == workerpool.JobOutcomePanic {
			s.Deps.Metrics.ObserveBotGenerationFailure()
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.outcome_unknown"), types.ReplyPolicy{FailureLog: "send_draw_unknown_message_failed", RequestPhase: "draw-outcome-unknown"})

		if state.started {
			s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)
		}

		return webhookinbox.JobOutcomeUnknown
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
	case workerpool.JobOutcomeSuccess, workerpool.JobOutcomeShutdown:
		if state.admissionDenied {
			s.sendDrawFailureReply(ctx, meta)
		}
	}

	if state.started {
		s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)
	}

	return outcome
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

func logDrawQueueFull(logger *slog.Logger, meta *types.MessageContext) {
	if logger == nil || meta == nil {
		return
	}

	logger.Warn("draw_queue_full",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
	)
}

func (s Controller) handleDrawImageTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.usage"), types.ReplyPolicy{
		FailureLog: "send_draw_usage_message_failed",
	})
}

func (s Controller) HandleDrawImageTipCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleDrawImageTipCommand(ctx, meta, parsed)
}

func (s Controller) acquireDrawSnapshotLock(ctx context.Context, meta *types.MessageContext) (func(), bool) {
	releaseAsk, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeAsk, s.Deps.AskLockTimeout)
	if !ok {
		return nil, false
	}

	releaseImage, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeImage, s.Deps.Runtime.ImageLockTimeout())
	if !ok {
		releaseAsk()

		return nil, false
	}

	return func() {
		releaseImage()
		releaseAsk()
	}, true
}
