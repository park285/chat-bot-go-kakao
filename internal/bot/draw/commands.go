package draw

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
	lockSlack                  = 15 * time.Second
)

func (s Controller) handleDrawImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), ReplyPolicy{
			FailureLog: "send_draw_unavailable_message_failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(parsed.Prompt, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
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
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_waiting"), ReplyPolicy{
			FailureLog: "send_draw_edit_waiting_message_failed",
		})

		return
	}

	release, ok := s.userLock(ctx, meta, LockScopeDraw, drawImageTimeout+lockSlack)
	if !ok {
		return
	}

	acceptedMessageKey := drawAcceptedMessageKey(request)
	if !s.enqueueDraw(ctx, meta, parsed.Prompt, request, acceptedMessageKey, release) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), ReplyPolicy{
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
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, remaining, release)
	}); !ok {
		s.metrics.ObserveDrawQueueFull()
		logDrawQueueFull(s.logger, meta)

		return false
	}

	quotaRemaining, ok := s.reserveDrawQuota(ctx, meta)
	if !ok {
		release()

		start <- false

		return true
	}

	remaining = quotaRemaining

	s.metrics.ObserveDrawAccepted()
	s.metrics.ObserveBotAskAccepted()
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(acceptedMessageKey), ReplyPolicy{
		FailureLog: "send_draw_accepted_message_failed",
	})

	start <- true

	return true
}

func (s Controller) enqueueDrawEdit(ctx context.Context, meta *MessageMeta, promptText string, request drawGenerationRequest, release func(), observeAccepted bool) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, remaining, release)
	}); !ok {
		s.metrics.ObserveDrawQueueFull()
		logDrawQueueFull(s.logger, meta)

		return false
	}

	quotaRemaining, ok := s.reserveDrawQuota(ctx, meta)
	if !ok {
		release()

		start <- false

		return true
	}

	remaining = quotaRemaining

	if observeAccepted {
		s.metrics.ObserveDrawAccepted()
		s.metrics.ObserveBotAskAccepted()
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_accepted"), ReplyPolicy{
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
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.usage"), ReplyPolicy{
		FailureLog: "send_draw_usage_message_failed",
	})
}

func (s Controller) HandleDrawImageTipCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	s.handleDrawImageTipCommand(ctx, meta, parsed)
}

func (s Controller) acquireDrawSnapshotLock(ctx context.Context, meta *MessageMeta) (func(), bool) {
	releaseAsk, ok := s.userLock(ctx, meta, LockScopeAsk, s.askTimeout())
	if !ok {
		return nil, false
	}

	releaseImage, ok := s.userLock(ctx, meta, LockScopeImage, s.imageTimeout())
	if !ok {
		releaseAsk()

		return nil, false
	}

	return func() {
		releaseImage()
		releaseAsk()
	}, true
}
