package cliproxy

import (
	"encoding/base64"
	"errors"
	"fmt"
	"net/http"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

func validateImageGenerationRequest(req *ImageGenerationRequest) error {
	if req == nil {
		return errors.New("image generation request is nil")
	}

	if strings.TrimSpace(req.Prompt) == "" {
		return errors.New("image generation prompt is empty")
	}

	return nil
}

func (c *Client) resolvedImageGenerationModel(req *ImageGenerationRequest) string {
	model := strings.TrimSpace(c.defaultModel)
	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	return model
}

func (c *Client) buildImageGenerationRequestBody(req *ImageGenerationRequest) ([]byte, error) {
	content := []map[string]any{
		{
			payloadFieldType: payloadTypeInputText,
			payloadFieldText: strings.TrimSpace(req.Prompt),
		},
	}

	for _, inputImage := range req.InputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			content = append(content, item)
		}
	}

	tool := map[string]any{
		payloadFieldType: "image_generation",
		"action":         defaultImageGenerationAction(req.Action),
		"output_format":  defaultImageGenerationOutputFormat(req.OutputFormat),
		"quality":        defaultImageGenerationQuality(req.Quality),
		"size":           defaultImageGenerationSize(req.Size),
	}
	if inputFidelity := strings.TrimSpace(req.InputFidelity); inputFidelity != "" {
		tool["input_fidelity"] = inputFidelity
	}

	if moderation := strings.TrimSpace(req.Moderation); moderation != "" {
		tool["moderation"] = moderation
	}

	payload := map[string]any{
		"model":               c.resolvedImageGenerationModel(req),
		"store":               false,
		"stream":              true,
		"parallel_tool_calls": false,
		"input": []map[string]any{
			{
				"role":    messageRoleUser,
				"content": content,
			},
		},
		"tools": []map[string]any{tool},
		"tool_choice": map[string]any{
			payloadFieldType: "image_generation",
		},
	}

	if instructions := strings.TrimSpace(req.Instructions); instructions != "" {
		payload["instructions"] = instructions
	}

	raw, err := json.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal image generation payload: %w", err)
	}

	return raw, nil
}

func imageGenerationInputImageContent(input *ImageGenerationInputImage) (map[string]any, bool) {
	if input == nil {
		return nil, false
	}

	item := map[string]any{
		payloadFieldType: "input_image",
	}

	if detail := strings.TrimSpace(input.Detail); detail != "" {
		item["detail"] = detail
	}

	if fileID := strings.TrimSpace(input.FileID); fileID != "" {
		item["file_id"] = fileID

		return item, true
	}

	imageURL, ok := inputImageURL(input)
	if !ok {
		return nil, false
	}

	item["image_url"] = imageURL

	return item, true
}

func inputImageURL(input *ImageGenerationInputImage) (string, bool) {
	if input == nil {
		return "", false
	}

	if imageURL := strings.TrimSpace(input.URL); imageURL != "" {
		return imageURL, true
	}

	if len(input.Data) == 0 {
		return "", false
	}

	mimeType := strings.TrimSpace(input.MIMEType)
	if mimeType == "" {
		mimeType = http.DetectContentType(input.Data)
	}

	return "data:" + mimeType + ";base64," + base64.StdEncoding.EncodeToString(input.Data), true
}

func defaultImageGenerationSize(size string) string {
	if trimmed := strings.TrimSpace(size); trimmed != "" {
		return trimmed
	}

	return defaultSize
}

func defaultImageGenerationQuality(quality string) string {
	if trimmed := strings.TrimSpace(quality); trimmed != "" {
		return trimmed
	}

	return imageGenerationQualityHigh
}

func defaultImageGenerationAction(action string) string {
	if trimmed := strings.TrimSpace(action); trimmed != "" {
		return trimmed
	}

	return defaultAction
}

func defaultImageGenerationOutputFormat(outputFormat string) string {
	if trimmed := strings.TrimSpace(outputFormat); trimmed != "" {
		return trimmed
	}

	return defaultOutputFormat
}

func imageGenerationMIMEType(outputFormat string) string {
	switch strings.ToLower(strings.TrimSpace(outputFormat)) {
	case "jpeg", "jpg":
		return "image/jpeg"
	case "webp":
		return "image/webp"
	default:
		return "image/png"
	}
}
