package bot

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s *Service) runImageAnswer(ctx context.Context, pending *imageAnswerRequest, prepare botimage.PrepareAnswerImages) {
	meta := &pending.meta

	var inputImages []cliproxy.ImageGenerationInputImage

	ac := answerpipeline.Controller{
		Deps: answerDepsVal(s),
		PrepareGeneration: func(prepareCtx context.Context) contracts.GenerationPreparation {
			prepared := prepare(prepareCtx)
			if !prepared.Ready {
				return contracts.GenerationPreparation{ReplyText: prepared.ReplyText}
			}

			inputImages = make([]cliproxy.ImageGenerationInputImage, 0, len(prepared.Images))
			for _, image := range prepared.Images {
				inputImages = append(inputImages, cliproxy.ImageGenerationInputImage{
					Data: image.Data, MIMEType: image.MIMEType, Detail: "auto",
				})
			}

			return contracts.GenerationPreparation{Ready: true}
		},
	}

	ac.RunAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		req := cliproxy.CompletionRequest{
			Messages:       messages,
			InputImages:    inputImages,
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: false,
			Model:          s.imageAnswerModel(),
			ResponseFormat: s.structuredResponseFormat(parse.CommandAskImage),
		}

		return ac.RunWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
			engine := answergeneration.Engine{Deps: ac.Deps}
			if err := engine.PrepareQuestionRequest(ctx, meta, pending.prompt, parse.CommandAskImage, &req, nil); err != nil {
				return cliproxy.CompletionResult{}, fmt.Errorf("prepare image and video question: %w", err)
			}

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
