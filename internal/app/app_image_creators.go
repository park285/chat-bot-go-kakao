package app

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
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
	editModel  string
	size       string
	moderation string
}

type ima2ImageCreatorAdapter struct {
	client *ima2.Client
}

func (a *ima2ImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, _ string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, withVisibleTextContract(userPrompt))
	if err != nil {
		return nil, fmt.Errorf("generate image: %w", mapIMA2ImageError(err))
	}

	return &bot.DrawImageResult{ImageData: result.ImageData, MIMEType: result.MIMEType}, nil
}

func (a *ima2ImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.client.EditImage(ctx, ima2.EditRequest{
		Prompt:    withVisibleTextContract(req.Prompt),
		ImageData: append([]byte(nil), req.BaseImage.Data...),
		MIMEType:  req.BaseImage.MIMEType,
	})
	if err != nil {
		return nil, fmt.Errorf("generate image edit: %w", mapIMA2ImageError(err))
	}

	return &bot.DrawImageResult{ImageData: result.ImageData, MIMEType: result.MIMEType}, nil
}

func mapIMA2ImageError(err error) error {
	if errors.Is(err, ima2.ErrSafetyRefusal) {
		return draw.ErrImageGenerationRefused
	}

	return err
}

func withVisibleTextContract(prompt string) string {
	prompt = strings.TrimSpace(prompt)

	if strings.Contains(prompt, "Visible text contract:") {
		return prompt
	}

	contract := "Visible text contract:\n" + imageGenerationVisibleTextContract()

	if prompt == "" {
		return contract
	}

	return prompt + "\n\n" + contract
}

func (a *cliproxyImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextContract() + "\n\n"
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
		Quality:      imageGenerationHigh,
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
