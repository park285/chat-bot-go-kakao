package app

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
)

const imageGenerationModel = "gpt-5.5"

// imageCreatorIface mirrors bot.imageCreator for use in the app wiring layer.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*bot.DrawImageResult, error)
}

type geminiImageCreatorAdapter struct {
	client *gemini.Client
}

func (a *geminiImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, userPrompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

type cliproxyImageCreatorAdapter struct {
	client *cliproxy.Client
}

type ima2ImageCreatorAdapter struct {
	client *ima2.Client
}

func (a *ima2ImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, _ string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, withVisibleTextContract(userPrompt))
	if err != nil {
		if errors.Is(err, ima2.ErrSafetyRefusal) {
			return nil, imageGenerationRefusedError{err: err}
		}

		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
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
		if errors.Is(err, ima2.ErrSafetyRefusal) {
			return nil, imageGenerationRefusedError{err: err}
		}

		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return &bot.DrawImageResult{
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func withVisibleTextContract(promptText string) string {
	sanitized := stripVisibleTextContractMarkers(strings.TrimSpace(promptText))
	if sanitized == "" {
		return visibleTextContract()
	}

	return strings.TrimSpace(sanitized + "\n\n" + visibleTextContract())
}

func stripVisibleTextContractMarkers(promptText string) string {
	if !strings.Contains(promptText, "Visible text contract:") {
		return promptText
	}

	lines := strings.Split(promptText, "\n")
	kept := lines[:0]

	for _, line := range lines {
		if isVisibleTextContractMarkerLine(line) {
			continue
		}

		kept = append(kept, line)
	}

	return strings.TrimSpace(strings.Join(kept, "\n"))
}

func isVisibleTextContractMarkerLine(line string) bool {
	trimmed := strings.TrimSpace(line)

	return strings.HasPrefix(trimmed, "Visible text contract:") ||
		strings.HasPrefix(trimmed, "- Allowed visible text:") ||
		strings.HasPrefix(trimmed, "- For zero visible text") ||
		strings.HasPrefix(trimmed, "- Visible text is protected literal.") ||
		strings.HasPrefix(trimmed, "- Preserve spelling") ||
		strings.HasPrefix(trimmed, "- Add only allowed visible text")
}

func visibleTextContract() string {
	return `Visible text contract:
- Allowed visible text: only exact visible text explicitly requested by the user in the prompt above.
- For zero visible text, keep the image text-free.
- Visible text is protected literal.
- Preserve spelling, capitalization, punctuation, line breaks, and language for allowed visible text.
- Add only allowed visible text; keep letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out.`
}

type imageGenerationRefusedError struct {
	err error
}

func (e imageGenerationRefusedError) Error() string {
	return "generate image: " + e.err.Error()
}

func (e imageGenerationRefusedError) Unwrap() error {
	return e.err
}

func (e imageGenerationRefusedError) Is(target error) bool {
	return target == draw.ErrImageGenerationRefused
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
		Model:        imageGenerationModel,
		Size:         "1024x1024",
		Quality:      "high",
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
		return gemini.ErrNoImagePart
	}

	return nil
}

func (a *cliproxyImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.generateImageEdit(ctx, req, "high")
	if err != nil && isUnsupportedInputFidelityModelError(err) {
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
		Model:         "gpt-5.5",
		Size:          "1024x1024",
		Quality:       "high",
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

func isUnsupportedInputFidelityModelError(err error) bool {
	if err == nil {
		return false
	}

	message := err.Error()

	return strings.Contains(message, "invalid_input_fidelity_model") ||
		strings.Contains(message, "does not support the 'input_fidelity' parameter")
}

func imageGenerationVisibleTextToolInstruction() string {
	return "The visible text contract is a hard constraint. Preserve allowed visible text exactly during prompt revision or optimization. Add only allowed visible text; keep other letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, and fake writing out."
}
