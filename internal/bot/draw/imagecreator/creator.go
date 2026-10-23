package imagecreator

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

const (
	imageEditApplyInstruction = "Apply this edit to the provided input image:\n"
	imageOutputFormatPNG      = "png"
)

type Creator struct {
	client          *openaicompat.Client
	groundingClient *openaicompat.Client
	model           string
	editModel       string
	size            string
	quality         string
	moderation      string
	grounding       string
	logger          *slog.Logger
}

type Config struct {
	Client          *openaicompat.Client
	GroundingClient *openaicompat.Client
	Model           string
	EditModel       string
	Size            string
	Quality         string
	Moderation      string
	Grounding       string
	Logger          *slog.Logger
}

func New(cfg Config) *Creator {
	return &Creator{
		client:          cfg.Client,
		groundingClient: cfg.GroundingClient,
		model:           cfg.Model,
		editModel:       cfg.EditModel,
		size:            cfg.Size,
		quality:         cfg.Quality,
		moderation:      cfg.Moderation,
		grounding:       cfg.Grounding,
		logger:          cfg.Logger,
	}
}

func (a *Creator) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*draw.DrawImageResult, error) {
	groundedPrompt, err := a.groundImagePrompt(ctx, userPrompt)
	if err != nil {
		return nil, fmt.Errorf("ground image prompt: %w", err)
	}

	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += VisibleTextContract() + "\n\n"
	instructions += imageGroundingTrustBoundaryInstruction()

	request := &ai.ImageGenerationRequest{
		Prompt:       groundedPrompt,
		Instructions: instructions,
		Size:         a.size,
		Quality:      a.quality,
		Moderation:   a.moderation,
		Action:       "generate",
		OutputFormat: imageOutputFormatPNG,
	}

	var result *ai.ImageGenerationResult

	request.Instructions += "\n\nUse the image_generation tool to create the requested image. Return the image generation result."

	request.Model = a.model

	result, err = a.client.GenerateImage(ctx, request)
	if err != nil {
		if mapped := MapProviderImageError(err); mapped != nil {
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

func MapProviderImageError(err error) error {
	if errors.Is(err, ai.ErrImageGenerationRefused) {
		return draw.ErrImageGenerationRefused
	}

	if errors.Is(err, ai.ErrNoGeneratedImage) || errors.Is(err, ai.ErrIncompleteImageStream) {
		return draw.ErrNoImageGenerated
	}

	return nil
}

func (a *Creator) GenerateImageEdit(ctx context.Context, req *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.generateImageEdit(ctx, req)
	if err != nil {
		if mapped := MapProviderImageError(err); mapped != nil {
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

func (a *Creator) generateImageEdit(ctx context.Context, req *draw.DrawImageEditRequest) (*ai.ImageGenerationResult, error) {
	prompt := VisibleTextContract() + "\n\n" + imageEditApplyInstruction + strings.TrimSpace(req.Prompt)

	result, err := a.client.GenerateImageEdit(ctx, &ai.ImageGenerationRequest{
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
		return nil, fmt.Errorf("generate openaicompat image edit: %w", err)
	}

	return result, nil
}

func imageEditInputImages(req *draw.DrawImageEditRequest) []ai.ImageGenerationInputImage {
	return []ai.ImageGenerationInputImage{
		{
			Data:     append([]byte(nil), req.BaseImage.Data...),
			MIMEType: req.BaseImage.MIMEType,
			Detail:   "auto",
		},
	}
}

func VisibleTextContract() string {
	return "Allowed visible text is only exact visible text explicitly requested by the user. If no visible text was requested, keep the image text-free. Preserve spelling, capitalization, punctuation, line breaks, and language exactly. Add only allowed visible text; keep other letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out."
}
