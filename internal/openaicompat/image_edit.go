package openaicompat

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"mime"
	"mime/multipart"
	"net/http"
	"net/textproto"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	imageEditPNGMediaType = "image/png"
)

func (c *Client) GenerateImageEdit(ctx context.Context, req *ai.ImageGenerationRequest) (observedResult *ai.ImageGenerationResult, observedErr error) {
	if c == nil {
		return nil, errors.New("openaicompat client is nil")
	}

	finish := c.observeImage(ctx, req, "image_edit")

	defer func() { finish(observedResult, observedErr) }()

	if c.provider != providerOpenAIResponses {
		return nil, errors.New("openaicompat image edit requires responses provider")
	}

	if err := validateImageEditRequest(req); err != nil {
		return nil, fmt.Errorf("validate image edit request: %w", err)
	}

	body, contentType, err := buildImageEditRequestBody(req)
	if err != nil {
		return nil, fmt.Errorf("build image edit request body: %w", err)
	}

	run := func() (*ai.ImageGenerationResult, error) {
		result, runErr := c.runImageEdit(ctx, body, contentType, req)
		if runErr != nil {
			return result, fmt.Errorf("image edit request: %w", runErr) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
		}

		return result, nil
	}

	result, err := c.breaker.execute(ctx, run)
	if err != nil {
		return result, fmt.Errorf("execute image edit breaker: %w", err) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	return result, nil
}

func validateImageEditRequest(req *ai.ImageGenerationRequest) error {
	if err := validateImageGenerationRequest(req); err != nil {
		return fmt.Errorf("validate base image generation request: %w", err)
	}

	if len(req.InputImages) != 1 || len(req.InputImages[0].Data) == 0 {
		return errors.New("image edit requires exactly one in-memory input image")
	}

	if strings.TrimSpace(req.Model) == "" {
		return errors.New("image edit model is empty")
	}

	return nil
}

func buildImageEditRequestBody(req *ai.ImageGenerationRequest) ([]byte, string, error) {
	var body bytes.Buffer

	w := multipart.NewWriter(&body)
	fields := map[string]string{
		payloadFieldModel:   strings.TrimSpace(req.Model),
		"prompt":            strings.TrimSpace(req.Prompt),
		payloadFieldSize:    defaultImageGenerationSize(req.Size),
		payloadFieldQuality: defaultImageGenerationQuality(req.Quality),
		"moderation":        strings.TrimSpace(req.Moderation),
		payloadFieldOutput:  defaultImageGenerationOutputFormat(req.OutputFormat),
		"stream":            "true",
	}

	for _, field := range []string{payloadFieldModel, "prompt", payloadFieldSize, payloadFieldQuality, "moderation", payloadFieldOutput, "stream"} {
		if fields[field] == "" {
			continue
		}

		if err := w.WriteField(field, fields[field]); err != nil {
			return nil, "", fmt.Errorf("write %s field: %w", field, err)
		}
	}

	input := req.InputImages[0]

	mimeType, filename, err := imageEditFileMetadata(&input)
	if err != nil {
		return nil, "", fmt.Errorf("resolve input image file metadata: %w", err)
	}

	header := make(textproto.MIMEHeader)
	header.Set("Content-Disposition", `form-data; name="image"; filename="`+filename+`"`)
	header.Set("Content-Type", mimeType)

	part, err := w.CreatePart(header)
	if err != nil {
		return nil, "", fmt.Errorf("create input image part: %w", err)
	}

	if _, err := part.Write(input.Data); err != nil {
		return nil, "", fmt.Errorf("write input image part: %w", err)
	}

	if err := w.Close(); err != nil {
		return nil, "", fmt.Errorf("close image edit multipart body: %w", err)
	}

	return body.Bytes(), w.FormDataContentType(), nil
}

func imageEditFileMetadata(input *ai.ImageGenerationInputImage) (string, string, error) {
	raw := strings.TrimSpace(input.MIMEType)
	if raw == "" {
		raw = http.DetectContentType(input.Data)
	}

	mediaType, _, err := mime.ParseMediaType(raw)
	if err != nil {
		return "", "", errors.New("input image media type is invalid")
	}

	switch strings.ToLower(mediaType) {
	case imageEditPNGMediaType:
		return imageEditPNGMediaType, "input.png", nil
	case "image/jpeg", "image/jpg":
		return "image/jpeg", "input.jpg", nil
	case "image/webp":
		return "image/webp", "input.webp", nil
	default:
		return "", "", errors.New("input image media type is unsupported")
	}
}

func (c *Client) runImageEdit(ctx context.Context, body []byte, contentType string, source *ai.ImageGenerationRequest) (*ai.ImageGenerationResult, error) {
	if c == nil || c.imagesHTTP == nil {
		return nil, errors.New("image edit http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/images/edits", bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build image edit request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", contentType)

	resp, err := doHTTP(c.imagesHTTP, req)
	if err != nil {
		return nil, fmt.Errorf("do image edit request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("openaicompat_image_edit_body_close_failed", "error", closeErr)
		}
	}()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("classify image edit provider response: %w", imageAPIProviderError(resp, c.logger, "image edit", "image_edit_moderation_blocked"))
	}

	if mediaErr := requireEventStream(resp.Header); mediaErr != nil {
		return nil, fmt.Errorf("image edit response: %w", mediaErr)
	}

	result, err := consumeImageEditStream(resp.Body, source, c.logger)
	if err != nil {
		return result, fmt.Errorf("consume image edit stream: %w", err) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	return result, nil
}
