package app

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

const (
	imageGenerationHigh = "high"
)

// imageCreatorIface는 app 배선 계층에서 쓰려고 bot.imageCreator를 미러링한 것이다.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*bot.DrawImageResult, error)
}

type cliproxyImageCreatorAdapter struct {
	client     *cliproxy.Client
	model      string
	size       string
	moderation string
}

func (a *cliproxyImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextToolInstruction() + "\n\n"
	instructions += "Use the image_generation tool to create the requested image. Return the image generation result."

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       userPrompt,
		Instructions: instructions,
		Model:        a.model,
		Size:         a.size,
		Quality:      imageGenerationHigh,
		Moderation:   a.moderation,
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		if mapped := mapCliproxyTerminalNoImage(err); mapped != nil {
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

func mapCliproxyTerminalNoImage(err error) error {
	if errors.Is(err, cliproxy.ErrNoGeneratedImage) || errors.Is(err, cliproxy.ErrIncompleteImageStream) {
		return draw.ErrNoImageGenerated
	}

	return nil
}

func (a *cliproxyImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.generateImageEdit(ctx, req, imageGenerationHigh)
	if err != nil && shouldRetryWithoutInputFidelity(err) {
		result, err = a.generateImageEdit(ctx, req, "")
	}

	if err != nil {
		if mapped := mapCliproxyTerminalNoImage(err); mapped != nil {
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

func (a *cliproxyImageCreatorAdapter) generateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest, inputFidelity string) (*cliproxy.ImageGenerationResult, error) {
	instructions := strings.TrimSpace(req.SystemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextToolInstruction() + "\n\n"
	instructions += "Use the image_generation tool with the provided input image. Return the image generation result."

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:        req.Prompt,
		Instructions:  instructions,
		Model:         a.model,
		Size:          a.size,
		Quality:       imageGenerationHigh,
		Moderation:    a.moderation,
		Action:        "edit",
		OutputFormat:  "png",
		InputFidelity: inputFidelity,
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

func shouldRetryWithoutInputFidelity(err error) bool {
	return cliproxy.IsProviderStatus(err, http.StatusBadRequest)
}

func imageGenerationVisibleTextToolInstruction() string {
	return "The visible text contract is a hard constraint. Preserve allowed visible text exactly during prompt revision or optimization. Add only allowed visible text; keep other letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out."
}
