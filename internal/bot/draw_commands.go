package bot

import (
	"context"
	"time"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
)

func (s drawController) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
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

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !ok {
		return
	}

	acceptedMessageKey := s.drawAcceptedMessageKey(ctx, meta, parsed.Prompt)
	if !s.enqueueDraw(ctx, meta, parsed.Prompt, acceptedMessageKey, release) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s drawController) drawAcceptedMessageKey(ctx context.Context, meta *messageContext, promptText string) string {
	if _, ok := s.loadPreviousDrawState(ctx, meta, promptText); ok {
		return "bot.draw.edit_accepted"
	}

	return "bot.draw.accepted"
}

func (s drawController) enqueueDraw(ctx context.Context, meta *messageContext, promptText, acceptedMessageKey string, release func()) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawJob(jobCtx, jobMeta, promptText, remaining, release)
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

func (s drawController) enqueueDrawEdit(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob, release func(), observeAccepted bool) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobBase := DrawImageBlob{
		Data:     append([]byte(nil), baseImage.Data...),
		MIMEType: baseImage.MIMEType,
	}
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan bool, 1)
	remaining := -1

	if ok := s.drawPool.TrySubmit(func() {
		if !<-start {
			return
		}

		s.runDrawEditJob(jobCtx, jobMeta, promptText, jobBase, remaining, release)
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

func (s drawController) handleDrawImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.usage"), replyPolicy{
		failureLog: "send draw usage message failed",
	})
}
