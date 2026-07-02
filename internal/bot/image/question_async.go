package image

import (
	"context"
)

func (c Controller) EnqueueImageQuestion(ctx context.Context, meta *MessageMeta, imageURL, prompt string) bool {
	releaseAsk, ok := c.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeAsk, c.Deps.Runtime.ImageLockTimeout())
	if !ok {
		return false
	}

	releaseImage, ok := c.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeImage, c.Deps.Runtime.ImageLockTimeout())
	if !ok {
		releaseAsk()

		return false
	}

	release := func() {
		releaseImage()
		releaseAsk()
	}

	submitted := c.Deps.Runtime.EnqueueCommandJob(ctx, meta, func(jobCtx context.Context) {
		defer release()

		c.ProcessImageQuestion(jobCtx, meta, imageURL, prompt)
	})

	if !submitted {
		release()
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.queue_full"), ReplyPolicy{
			FailureLog: "send_image_queue_full_message_failed",
		})

		return false
	}

	return true
}
