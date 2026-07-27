package bot

import (
	"context"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s *Service) runImageAnswer(ctx context.Context, pending *imageAnswerRequest, result *image.ImageDownloadResult) {
	meta := &pending.meta
	ac := answerpipeline.Controller{Deps: answerDepsVal(s)}

	ac.RunAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		req := cliproxy.CompletionRequest{
			Messages:       messages,
			InputImages:    []cliproxy.ImageGenerationInputImage{{Data: result.Data, MIMEType: result.MIMEType, Detail: "auto"}},
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: false,
			Model:          s.defaultChatModel,
		}

		return ac.RunWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
			return s.generator.Complete(ctx, &req)
		})
	})
}
