package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// imageCreatorIface는 app 배선 계층에서 쓰려고 bot.imageCreator를 미러링한 것이다.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*bot.DrawImageResult, error)
}

type cliproxyImageCreatorAdapter struct {
	client          *cliproxy.Client
	groundingClient *cliproxy.Client
	model           string
	editModel       string
	size            string
	quality         string
	moderation      string
	grounding       string
	logger          *slog.Logger
}

func (a *cliproxyImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	groundedPrompt, err := a.groundImagePrompt(ctx, userPrompt)
	if err != nil {
		return nil, fmt.Errorf("ground image prompt: %w", err)
	}

	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextContract() + "\n\n"
	instructions += imageGroundingTrustBoundaryInstruction() + "\n\n"
	instructions += "Use the image_generation tool to create the requested image. Return the image generation result."

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       groundedPrompt,
		Instructions: instructions,
		Model:        a.model,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		if mapped := mapCliproxyImageError(err); mapped != nil {
			return nil, fmt.Errorf("generate image: %w", mapped)
		}

		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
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

func (a *cliproxyImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.generateImageEdit(ctx, req)
	if err != nil {
		if mapped := mapCliproxyImageError(err); mapped != nil {
			return nil, fmt.Errorf("generate image edit: %w", mapped)
		}

		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func (a *cliproxyImageCreatorAdapter) generateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*cliproxy.ImageGenerationResult, error) {
	instructions := strings.TrimSpace(req.SystemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextContract() + "\n\n"

	prompt := instructions + "Apply this edit to the provided input image:\n" + strings.TrimSpace(req.Prompt)

	result, err := a.client.GenerateImageEdit(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       prompt,
		Model:        a.editModel,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "edit",
		OutputFormat: "png",
		InputImages: []cliproxy.ImageGenerationInputImage{
			{
				Data:     append([]byte(nil), req.BaseImage.Data...),
				MIMEType: req.BaseImage.MIMEType,
				Detail:   "auto",
			},
		},
	})
	if err != nil {
		return nil, fmt.Errorf("generate cliproxy image edit: %w", err)
	}

	return result, nil
}

func imageGenerationVisibleTextContract() string {
	return "Allowed visible text is only exact visible text explicitly requested by the user. If no visible text was requested, keep the image text-free. Preserve spelling, capitalization, punctuation, line breaks, and language exactly. Add only allowed visible text; keep other letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out."
}
