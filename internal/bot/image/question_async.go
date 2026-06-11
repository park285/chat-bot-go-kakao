package image

import (
	"context"
)

func (c Controller) EnqueueImageQuestion(ctx context.Context, meta *MessageMeta, imageURL, prompt string) bool {
	releaseAsk, ok := c.acquireUserLock(ctx, meta, LockScopeAsk, c.lockTimeout())
	if !ok {
		return false
	}

	releaseImage, ok := c.acquireUserLock(ctx, meta, LockScopeImage, c.lockTimeout())
	if !ok {
		releaseAsk()

		return false
	}

	release := func() {
		releaseImage()
		releaseAsk()
	}

	submitted := c.enqueueCommandJob(ctx, meta, func(jobCtx context.Context) {
		defer release()

		c.ProcessImageQuestion(jobCtx, meta, imageURL, prompt)
	})

	if !submitted {
		release()
		c.sendReplyWithPolicy(ctx, meta, c.messages.Get("bot.errors.queue_full"), ReplyPolicy{
			FailureLog: "send_image_queue_full_message_failed",
		})

		return false
	}

	return true
}
