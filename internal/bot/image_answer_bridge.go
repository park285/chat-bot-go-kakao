package bot

import (
	"context"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s *Service) runImageAnswer(ctx context.Context, pending *imageAnswerRequest, images []types.ImageDownloadResult) {
	meta := &pending.meta
	ac := answerpipeline.Controller{Deps: answerDepsVal(s)}
	inputImages := make([]cliproxy.ImageGenerationInputImage, 0, len(images))

	for _, image := range images {
		inputImages = append(inputImages, cliproxy.ImageGenerationInputImage{
			Data: image.Data, MIMEType: image.MIMEType, Detail: "auto",
		})
	}

	ac.RunAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		req := cliproxy.CompletionRequest{
			Messages:       messages,
			InputImages:    inputImages,
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: false,
			Model:          s.imageAnswerModel(),
		}
		if s.shouldUseStructuredOutputs(parse.CommandAskImage) {
			req.ResponseFormat = s.structuredResponseFormat(parse.CommandAskImage)
		}

		return ac.RunWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
			return s.generator.Complete(ctx, &req)
		})
	})
}

func (s *Service) imageAnswerModel() string {
	if s.imageVisionModel != "" {
		return s.imageVisionModel
	}

	return s.defaultChatModel
}
