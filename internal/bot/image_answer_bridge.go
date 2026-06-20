package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s *Service) runImageAnswer(ctx context.Context, pending *pendingImageQuestionCompat, result *image.ImageDownloadResult) {
	meta := &pending.meta
	ac := answer.Controller{Deps: answerDepsVal(s)}

	ac.RunAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		req := cliproxy.CompletionRequest{
			Messages:       messages,
			InputImages:    []cliproxy.ImageGenerationInputImage{{Data: result.Data, MIMEType: result.MIMEType, Detail: "auto"}},
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: s.webSearchEnabled,
			Model:          meta.SessionModel,
		}

		return ac.RunWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
			return s.generator.Complete(ctx, &req)
		})
	})
}
