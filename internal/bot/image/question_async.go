package image

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (c Controller) EnqueueImageQuestion(ctx context.Context, meta *types.MessageContext, imageURL, prompt string) bool {
	return c.EnqueueImageQuestions(ctx, meta, []string{imageURL}, prompt)
}

func (c Controller) EnqueueImageQuestions(ctx context.Context, meta *types.MessageContext, imageURLs []string, prompt string) bool {
	return c.EnqueueImageSources(ctx, meta, URLSources(imageURLs), prompt)
}

func (c Controller) EnqueueImageSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource, prompt string) bool {
	releaseAsk, ok := c.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeAsk, c.Deps.Runtime.ImageLockTimeout())
	if !ok {
		return false
	}

	releaseImage, ok := c.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeImage, c.Deps.Runtime.ImageLockTimeout())
	if !ok {
		releaseAsk()

		return false
	}

	release := func() {
		releaseImage()
		releaseAsk()
	}

	submitted := c.Deps.Runtime.EnqueueCommandJob(ctx, meta, release, func(jobCtx context.Context) {
		c.ProcessImageSources(jobCtx, meta, media.CloneImageSources(sources), prompt)
	})

	if !submitted {
		c.Deps.Runtime.NotifyQueueFull(ctx, meta, "send_image_queue_full_message_failed")

		return false
	}

	return true
}
