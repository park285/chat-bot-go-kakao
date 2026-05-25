package gemini

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

// CompleteWithImage는 이미지 데이터를 포함한 멀티모달 메시지를 Gemini vision으로 전송한다.
func (c *Client) CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error) {
	if c.visionModel == "" {
		return "", errors.New("vision model not configured")
	}

	config, contents, err := c.buildVisionRequest(ctx, req.Messages, req.ImageData, req.MIMEType)
	if err != nil {
		return "", fmt.Errorf("build vision request: %w", err)
	}

	resp, err := c.imageAPI().GenerateContent(ctx, c.visionModel, contents, config)
	if err != nil {
		return "", wrapVisionGenerateError(ctx, err) //nolint:wrapcheck // helper wraps SDK error and context cause together for errors.Is.
	}

	text := extractGenerateContentText(resp)
	if text == "" {
		return "", errors.New("gemini vision generate returned empty content")
	}

	return text, nil
}

func wrapVisionGenerateError(ctx context.Context, err error) error {
	if ctxErr := ctx.Err(); ctxErr != nil {
		return fmt.Errorf("gemini vision generate: %w: %w", err, ctxErr)
	}

	return fmt.Errorf("gemini vision generate: %w", err)
}

func (c *Client) buildVisionRequest(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (*genai.GenerateContentConfig, []*genai.Content, error) {
	temperature := float32(0.5)
	config := &genai.GenerateContentConfig{
		Temperature: &temperature,
		Tools: []*genai.Tool{
			{GoogleSearch: &genai.GoogleSearch{}},
		},
		ThinkingConfig: &genai.ThinkingConfig{
			ThinkingLevel: genai.ThinkingLevelLow,
		},
	}

	contents := make([]*genai.Content, 0, len(messages))
	for _, message := range messages {
		text := strings.TrimSpace(message.Content)
		if text == "" {
			continue
		}

		switch strings.ToLower(strings.TrimSpace(message.Role)) {
		case "system":
			appendSystemInstruction(config, text)
		case "assistant":
			contents = append(contents, &genai.Content{
				Role:  "model",
				Parts: []*genai.Part{{Text: text}},
			})
		default:
			contents = append(contents, &genai.Content{
				Role:  messageRoleUser,
				Parts: []*genai.Part{{Text: text}},
			})
		}
	}

	if err := c.appendImageToLastUser(ctx, &contents, imageData, mimeType); err != nil {
		return nil, nil, fmt.Errorf("append image to vision request: %w", err)
	}

	return config, contents, nil
}

func appendSystemInstruction(config *genai.GenerateContentConfig, text string) {
	if config.SystemInstruction == nil {
		config.SystemInstruction = &genai.Content{}
	}

	config.SystemInstruction.Parts = append(config.SystemInstruction.Parts, &genai.Part{Text: text})
}

func (c *Client) appendImageToLastUser(ctx context.Context, contents *[]*genai.Content, imageData []byte, mimeType string) error {
	imagePart, err := c.buildVisionImagePart(ctx, imageData, mimeType)
	if err != nil {
		return fmt.Errorf("build vision image part: %w", err)
	}

	for _, content := range slices.Backward(*contents) {
		if content == nil || content.Role != messageRoleUser {
			continue
		}

		content.Parts = append(content.Parts, imagePart)

		return nil
	}

	*contents = append(*contents, &genai.Content{
		Role:  messageRoleUser,
		Parts: []*genai.Part{imagePart},
	})

	return nil
}

func (c *Client) buildVisionImagePart(ctx context.Context, imageData []byte, mimeType string) (*genai.Part, error) {
	imageAPI := c.imageAPI()
	if imageAPI.Backend() == genai.BackendGeminiAPI {
		file, err := imageAPI.UploadFile(ctx, bytes.NewReader(imageData), &genai.UploadFileConfig{
			MIMEType: mimeType,
		})
		if err != nil {
			return nil, fmt.Errorf("upload image: %w", err)
		}

		return &genai.Part{FileData: &genai.FileData{
			FileURI:  file.URI,
			MIMEType: file.MIMEType,
		}}, nil
	}

	return &genai.Part{InlineData: &genai.Blob{Data: imageData, MIMEType: mimeType}}, nil
}
