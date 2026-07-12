package draw

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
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

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeDraw, drawImageTimeout+lockSlack)
	if !ok {
		return
	}

	acceptedMessageKey := drawAcceptedMessageKey(request)
	if !s.enqueueDraw(ctx, meta, parsed.Prompt, request, acceptedMessageKey, release) {
		release()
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
	if s.Deps.DrawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
	start := make(chan bool, 1)
	reservation := QuotaReservation{Remaining: -1}

	if ok := s.Deps.DrawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, reservation, release)
	}); !ok {
		s.Deps.Metrics.ObserveDrawQueueFull()
		logDrawQueueFull(s.Deps.Logger, meta)

		return false
	}

	quotaReservation, ok := s.reserveDrawQuota(ctx, meta)
	if !ok {
		release()

		start <- false

		return true
	}

	reservation = quotaReservation

	s.Deps.Metrics.ObserveDrawAccepted()
	s.Deps.Metrics.ObserveBotAskAccepted()
	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get(acceptedMessageKey), ReplyPolicy{
		FailureLog: "send_draw_accepted_message_failed",
	})

	start <- true

	return true
}

func (s Controller) enqueueDrawEdit(ctx context.Context, meta *MessageMeta, promptText string, request drawGenerationRequest, release func(), observeAccepted bool) bool {
	if s.Deps.DrawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
	start := make(chan bool, 1)
	reservation := QuotaReservation{Remaining: -1}

	if ok := s.Deps.DrawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, reservation, release)
	}); !ok {
		s.Deps.Metrics.ObserveDrawQueueFull()
		logDrawQueueFull(s.Deps.Logger, meta)

		return false
	}

	quotaReservation, ok := s.reserveDrawQuota(ctx, meta)
	if !ok {
		release()

		start <- false

		return true
	}

	reservation = quotaReservation

	if observeAccepted {
		s.Deps.Metrics.ObserveDrawAccepted()
		s.Deps.Metrics.ObserveBotAskAccepted()
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.edit_accepted"), ReplyPolicy{
		FailureLog: "send_draw_edit_accepted_message_failed",
	})

	start <- true

	return true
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
