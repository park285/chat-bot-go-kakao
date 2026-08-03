package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

// imageCreatorIface는 app 배선 계층에서 쓰려고 bot.imageCreator를 미러링한 것이다.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*draw.DrawImageResult, error)
}

const (
	imageEditApplyInstruction = "Apply this edit to the provided input image:\n"
	imageOutputFormatPNG      = "png"
)

type cliproxyImageCreatorAdapter struct {
	client            *cliproxy.Client
	imagesClient      *cliproxy.ImagesAPIClient
	groundingClient   *cliproxy.Client
	backend           string
	model             string
	apiGroundingModel string
	apiModel          string
	editModel         string
	size              string
	quality           string
	moderation        string
	grounding         string
	logger            *slog.Logger
}

func (a *cliproxyImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*draw.DrawImageResult, error) {
	groundedPrompt, err := a.groundImagePrompt(ctx, userPrompt)
	if err != nil {
		return nil, fmt.Errorf("ground image prompt: %w", err)
	}

	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextContract() + "\n\n"
	instructions += imageGroundingTrustBoundaryInstruction()

	request := &cliproxy.ImageGenerationRequest{
		Prompt:       groundedPrompt,
		Instructions: instructions,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "generate",
		OutputFormat: imageOutputFormatPNG,
	}

	var result *cliproxy.ImageGenerationResult

	switch a.backend {
	case config.ImageGenerationBackendResponses:
		request.Instructions += "\n\nUse the image_generation tool to create the requested image. Return the image generation result."

		request.Model = a.model
		result, err = a.client.GenerateImage(ctx, request)
	case config.ImageGenerationBackendImagesAPI:
		request.Model = a.apiModel
		result, err = a.imagesClient.GenerateImage(ctx, request)
	default:
		return nil, fmt.Errorf("generate image: unsupported backend %q", a.backend)
	}

	if err != nil {
		if mapped := mapCliproxyImageError(err); mapped != nil {
			return nil, fmt.Errorf("generate image: %w", mapped)
		}

		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &draw.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func mapCliproxyImageError(err error) error {
	if errors.Is(err, cliproxy.ErrImageGenerationRefused) {
		return draw.ErrImageGenerationRefused
	}

	if errors.Is(err, cliproxy.ErrNoGeneratedImage) || errors.Is(err, cliproxy.ErrIncompleteImageStream) {
		return draw.ErrNoImageGenerated
	}

	return nil
}

func (a *cliproxyImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.generateImageEdit(ctx, req)
	if err != nil && errors.Is(err, cliproxy.ErrImageGenerationRefused) {
		result, err = a.retryRefusedImageEdit(ctx, req, err)
	}

	if err != nil {
		if mapped := mapCliproxyImageError(err); mapped != nil {
			return nil, fmt.Errorf("generate image edit: %w", mapped)
		}

		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return &draw.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func (a *cliproxyImageCreatorAdapter) generateImageEdit(ctx context.Context, req *draw.DrawImageEditRequest) (*cliproxy.ImageGenerationResult, error) {
	prompt := imageGenerationVisibleTextContract() + "\n\n" + imageEditApplyInstruction + strings.TrimSpace(req.Prompt)

	result, err := a.client.GenerateImageEdit(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       prompt,
		Model:        a.editModel,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "edit",
		OutputFormat: imageOutputFormatPNG,
		InputImages:  imageEditInputImages(req),
	})
	if err != nil {
		return nil, fmt.Errorf("generate cliproxy image edit: %w", err)
	}

	return result, nil
}

// 안전 거절은 설계상 터미널이라 재시도가 버그처럼 보이지만, 업스트림 입력 모더레이션의
// 거짓 양성이 확인된 예외라 Responses 경로 재시도가 의도된 것이다.
func (a *cliproxyImageCreatorAdapter) retryRefusedImageEdit(ctx context.Context, req *draw.DrawImageEditRequest, refusal error) (*cliproxy.ImageGenerationResult, error) {
	result, err := a.generateImageEditViaResponses(ctx, req)
	if err != nil {
		a.logImageEditFallback(ctx, slog.LevelWarn, "failed", err)

		return nil, refusal
	}

	a.logImageEditFallback(ctx, slog.LevelInfo, "success", nil)

	return result, nil
}

func (a *cliproxyImageCreatorAdapter) generateImageEditViaResponses(ctx context.Context, req *draw.DrawImageEditRequest) (*cliproxy.ImageGenerationResult, error) {
	instructions := strings.TrimSpace(req.SystemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextContract() + "\n\n"
	instructions += "Use the image_generation tool to apply the requested edit to the provided input image. Return the image generation result."

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       imageEditApplyInstruction + strings.TrimSpace(req.Prompt),
		Instructions: instructions,
		Model:        a.model,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "edit",
		OutputFormat: imageOutputFormatPNG,
		InputImages:  imageEditInputImages(req),

		ExcludeFailuresFromBreaker: true,
	})
	if err != nil {
		return nil, fmt.Errorf("generate image edit via responses: %w", err)
	}

	return result, nil
}

func imageEditInputImages(req *draw.DrawImageEditRequest) []cliproxy.ImageGenerationInputImage {
	return []cliproxy.ImageGenerationInputImage{
		{
			Data:     append([]byte(nil), req.BaseImage.Data...),
			MIMEType: req.BaseImage.MIMEType,
			Detail:   "auto",
		},
	}
}

func (a *cliproxyImageCreatorAdapter) logImageEditFallback(ctx context.Context, level slog.Level, outcome string, err error) {
	if a.logger == nil {
		return
	}

	attrs := []slog.Attr{slog.String("outcome", outcome)}

	if err != nil {
		attrs = append(attrs, slog.String("error", err.Error()))
	}

	a.logger.LogAttrs(ctx, level, "image_edit_refusal_fallback", attrs...)
}

func imageGenerationVisibleTextContract() string {
	return "Allowed visible text is only exact visible text explicitly requested by the user. If no visible text was requested, keep the image text-free. Preserve spelling, capitalization, punctuation, line breaks, and language exactly. Add only allowed visible text; keep other letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out."
}
