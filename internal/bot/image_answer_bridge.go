package bot

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func (s *Service) runImageAnswer(ctx context.Context, pending *imageAnswerRequest, prepare botimage.PrepareAnswerImages) {
	meta := &pending.meta

	var inputImages []ai.ImageGenerationInputImage

	ac := answerpipeline.Controller{
		Deps: answerDepsVal(s),
		PrepareGeneration: func(prepareCtx context.Context) contracts.GenerationPreparation {
			prepared := prepare(prepareCtx)
			if !prepared.Ready {
				return contracts.GenerationPreparation{ReplyText: prepared.ReplyText}
			}

			inputImages = make([]ai.ImageGenerationInputImage, 0, len(prepared.Images))
			for _, image := range prepared.Images {
				inputImages = append(inputImages, ai.ImageGenerationInputImage{
					Data: image.Data, MIMEType: image.MIMEType, Detail: "auto",
				})
			}

			return contracts.GenerationPreparation{Ready: true}
		},
	}

	ac.RunAnswerPipeline(ctx, meta, pending.prompt, parse.CommandAskImage, s.imageVisionTimeout, func(ctx context.Context, messages []ai.Message) (ai.CompletionResult, error) {
		req := ai.CompletionRequest{
			Messages:       messages,
			InputImages:    inputImages,
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: false,
			Model:          s.imageAnswerModel(),
			ResponseFormat: s.structuredResponseFormat(parse.CommandAskImage),
		}

		return ac.RunWithProgressNotifiers(ctx, meta, func() (ai.CompletionResult, error) {
			engine := answergeneration.Engine{Deps: ac.Deps}
			if err := engine.PrepareQuestionRequest(ctx, meta, pending.prompt, parse.CommandAskImage, &req, nil); err != nil {
				return ai.CompletionResult{}, fmt.Errorf("prepare image and video question: %w", err)
			}

			// 이미지 분석은 질문 답변의 후처리 단계를 거치지 않는다.
			return engine.Complete(ctx, meta, parse.CommandAskImage, &req, prompt.GenerationProtection{}, answergeneration.CompletionSteps{})
		})
	})
}

func (s *Service) imageAnswerModel() string {
	if s.imageVisionModel != "" {
		return s.imageVisionModel
	}

	return s.defaultChatModel
}
