package gemini

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"google.golang.org/genai"
)

const (
	mimeImagePNG    = "image/png"
	mimeImageJPEG   = "image/jpeg"
	messageRoleUser = "user"
)

type ImageGenerationResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
}

// ErrNoImagePart는 모델이 이미지 없이 텍스트만 반환했을 때 발생한다.
var ErrNoImagePart = errors.New("gemini image generate returned no image part")

var allowedImageMIME = map[string]bool{
	mimeImagePNG:  true,
	mimeImageJPEG: true,
}

func (c *Client) GenerateImage(ctx context.Context, prompt, systemInstruction string) (*ImageGenerationResult, error) {
	if c.imageGenModel == "" {
		return nil, errors.New("image generation model not configured")
	}

	config := buildImageGenConfig(systemInstruction)
	contents := []*genai.Content{{
		Role:  messageRoleUser,
		Parts: []*genai.Part{{Text: prompt}},
	}}

	resp, err := c.imageAPI().GenerateContent(ctx, c.imageGenModel, contents, config)
	if err != nil {
		return nil, fmt.Errorf("gemini image generate: %w", err)
	}

	result, err := parseImageGenResponse(resp)
	if err != nil {
		return nil, fmt.Errorf("parse image generation response: %w", err)
	}

	return result, nil
}

func buildImageGenConfig(systemInstruction string) *genai.GenerateContentConfig {
	config := &genai.GenerateContentConfig{
		ResponseModalities: []string{"TEXT", "IMAGE"},
		ImageConfig: &genai.ImageConfig{
			ImageSize: "1K",
		},
		Tools: []*genai.Tool{
			{GoogleSearch: &genai.GoogleSearch{}},
		},
	}

	if trimmed := strings.TrimSpace(systemInstruction); trimmed != "" {
		config.SystemInstruction = &genai.Content{
			Parts: []*genai.Part{{Text: trimmed}},
		}
	}

	return config
}

func parseImageGenResponse(resp *genai.GenerateContentResponse) (*ImageGenerationResult, error) {
	parts, err := imageGenParts(resp)
	if err != nil {
		return nil, fmt.Errorf("extract image generation parts: %w", err)
	}

	result, textParts, err := collectImageGenParts(parts)
	if err != nil {
		return nil, fmt.Errorf("collect image generation parts: %w", err)
	}

	if result.ImageData == nil {
		return nil, ErrNoImagePart
	}

	result.Text = strings.Join(textParts, "\n")

	return result, nil
}

func imageGenParts(resp *genai.GenerateContentResponse) ([]*genai.Part, error) {
	if resp == nil || len(resp.Candidates) == 0 {
		return nil, errors.New("gemini image generate returned empty response")
	}

	candidate := resp.Candidates[0]
	if candidate == nil || candidate.Content == nil {
		return nil, errors.New("gemini image generate returned empty response")
	}

	return candidate.Content.Parts, nil
}

func collectImageGenParts(parts []*genai.Part) (*ImageGenerationResult, []string, error) {
	result := &ImageGenerationResult{}
	textParts := make([]string, 0, len(parts))

	for _, part := range parts {
		if part != nil && part.Thought {
			continue
		}

		appendImageGenText(&textParts, part)

		if err := assignImageGenInlineData(result, part); err != nil {
			return nil, nil, fmt.Errorf("assign image generation inline data: %w", err)
		}
	}

	return result, textParts, nil
}

func appendImageGenText(textParts *[]string, part *genai.Part) {
	if part == nil {
		return
	}

	if trimmed := strings.TrimSpace(part.Text); trimmed != "" {
		*textParts = append(*textParts, trimmed)
	}
}

func assignImageGenInlineData(result *ImageGenerationResult, part *genai.Part) error {
	if part == nil || part.InlineData == nil || result.ImageData != nil {
		return nil
	}

	if len(part.InlineData.Data) == 0 {
		return errors.New("gemini image generate returned empty image data")
	}

	if !allowedImageMIME[part.InlineData.MIMEType] {
		return fmt.Errorf("unsupported image MIME type: %s", part.InlineData.MIMEType)
	}

	result.ImageData = part.InlineData.Data
	result.MIMEType = part.InlineData.MIMEType

	return nil
}
