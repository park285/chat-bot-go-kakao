package gemini

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// CompleteWithImage sends multimodal messages with image data to Gemini vision.
func (c *Client) CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error) {
	if c.visionModel == "" {
		return "", errors.New("vision model not configured")
	}

	visionCtx, cancel := context.WithTimeout(ctx, 2*time.Minute)
	defer cancel()

	config, contents := buildVisionRequest(messages, imageData, mimeType)

	resp, err := c.models.GenerateContent(visionCtx, c.visionModel, contents, config)
	if err != nil {
		return "", fmt.Errorf("gemini vision generate: %w", err)
	}

	text := extractGenerateContentText(resp)
	if text == "" {
		return "", errors.New("gemini vision generate returned empty content")
	}

	return text, nil
}

func buildVisionRequest(messages []cliproxy.Message, imageData []byte, mimeType string) (*genai.GenerateContentConfig, []*genai.Content) {
	temperature := float32(1.0)
	config := &genai.GenerateContentConfig{
		Temperature: &temperature,
		Tools: []*genai.Tool{
			{GoogleSearch: &genai.GoogleSearch{}},
		},
		ThinkingConfig: &genai.ThinkingConfig{
			ThinkingLevel: genai.ThinkingLevelMedium,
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
				Role:  "user",
				Parts: []*genai.Part{{Text: text}},
			})
		}
	}

	appendImageToLastUser(&contents, imageData, mimeType)

	return config, contents
}

func appendSystemInstruction(config *genai.GenerateContentConfig, text string) {
	if config.SystemInstruction == nil {
		config.SystemInstruction = &genai.Content{}
	}

	config.SystemInstruction.Parts = append(config.SystemInstruction.Parts, &genai.Part{Text: text})
}

func appendImageToLastUser(contents *[]*genai.Content, imageData []byte, mimeType string) {
	imagePart := &genai.Part{InlineData: &genai.Blob{Data: imageData, MIMEType: mimeType}}

	for i := len(*contents) - 1; i >= 0; i-- {
		content := (*contents)[i]
		if content == nil || content.Role != "user" {
			continue
		}

		content.Parts = append(content.Parts, imagePart)

		return
	}

	*contents = append(*contents, &genai.Content{
		Role:  "user",
		Parts: []*genai.Part{imagePart},
	})
}
