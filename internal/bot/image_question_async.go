package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s imageController) enqueueImageQuestion(ctx context.Context, meta *messageContext, imageURL, prompt string) bool {
	releaseAsk, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, s.imageLockTimeout())
	if !ok {
		return false
	}

	releaseImage, ok := s.acquireUserLock(ctx, meta, userLockScopeImage, s.imageLockTimeout())
	if !ok {
		releaseAsk()

		return false
	}

	release := func() {
		releaseImage()
		releaseAsk()
	}

	if !enqueueCommandJob(s.Service, ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.processImageQuestion(jobCtx, jobMeta, imageURL, prompt)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send image queue full message failed",
		})

		return false
	}

	return true
}

func (s imageController) runImageAnswer(ctx context.Context, pending *pendingImageQuestion, result *ImageDownloadResult) {
	meta := &pending.meta

	(answerController(s)).runAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		req := cliproxy.CompletionRequest{
			Messages:       messages,
			InputImages:    []cliproxy.ImageGenerationInputImage{{Data: result.Data, MIMEType: result.MIMEType, Detail: "auto"}},
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: true,
			Model:          meta.sessionModel,
		}

		return (answerController(s)).runWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
			return s.generator.Complete(ctx, &req)
		})
	})
}
