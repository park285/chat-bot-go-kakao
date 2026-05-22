package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
)

func (s drawController) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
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
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_waiting"), replyPolicy{
			failureLog: "send draw edit waiting message failed",
		})

		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !ok {
		return
	}

	acceptedMessageKey := drawAcceptedMessageKey(request)
	if !s.enqueueDraw(ctx, meta, parsed.Prompt, request, acceptedMessageKey, release) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func drawAcceptedMessageKey(request drawGenerationRequest) string {
	if request.edit != nil {
		return "bot.draw.edit_accepted"
	}

	return "bot.draw.accepted"
}

func (s drawController) enqueueDraw(ctx context.Context, meta *messageContext, promptText string, request drawGenerationRequest, acceptedMessageKey string, release func()) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, remaining, release)
	}); !ok {
		return false
	}

	quotaRemaining, ok := s.reserveDrawQuota(ctx, meta)
	if !ok {
		release()

		start <- false

		return true
	}

	remaining = quotaRemaining

	s.metrics.ObserveBotAskAccepted()
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(acceptedMessageKey), replyPolicy{
		failureLog: "send draw accepted message failed",
	})

	start <- true

	return true
}

func (s drawController) enqueueDrawEdit(ctx context.Context, meta *messageContext, promptText string, request drawGenerationRequest, release func(), observeAccepted bool) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobRequest := cloneDrawGenerationRequest(request)
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, jobRequest, remaining, release)
	}); !ok {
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
		s.metrics.ObserveBotAskAccepted()
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_accepted"), replyPolicy{
		failureLog: "send draw edit accepted message failed",
	})

	start <- true

	return true
}

func (s drawController) handleDrawImageTipCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.usage"), replyPolicy{
		failureLog: "send draw usage message failed",
	})
}

func (s drawController) acquireDrawSnapshotLock(ctx context.Context, meta *messageContext) (func(), bool) {
	releaseAsk, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, s.askLockTimeout())
	if !ok {
		return nil, false
	}

	releaseImage, ok := s.acquireUserLock(ctx, meta, userLockScopeImage, s.imageLockTimeout())
	if !ok {
		releaseAsk()

		return nil, false
	}

	return func() {
		releaseImage()
		releaseAsk()
	}, true
}
