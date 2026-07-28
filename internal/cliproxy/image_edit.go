package cliproxy

import (
	"bytes"
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"mime"
	"mime/multipart"
	"net/http"
	"net/textproto"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	maxImageEditResponseBytes      = maxSSEEventBytes
	maxImageEditErrorResponseBytes = 4 << 10
	imageEditFieldModel            = "model"
	imageEditPNGMediaType          = "image/png"
	imageEditModerationBlockedCode = "moderation_blocked"
)

type imageEditResponse struct {
	Data []struct {
		B64JSON string `json:"b64_json"`
	} `json:"data"`
}

type imageEditErrorResponse struct {
	Error struct {
		Code              string `json:"code"`
		ModerationDetails struct {
			ModerationStage string   `json:"moderation_stage"`
			Categories      []string `json:"categories"`
		} `json:"moderation_details"`
	} `json:"error"`
}

func (c *Client) GenerateImageEdit(ctx context.Context, req *ImageGenerationRequest) (*ImageGenerationResult, error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	if c.provider != providerOpenAIResponses {
		return nil, errors.New("cliproxy image edit requires responses provider")
	}

	if err := validateImageEditRequest(req); err != nil {
		return nil, fmt.Errorf("validate image edit request: %w", err)
	}

	body, contentType, err := buildImageEditRequestBody(req)
	if err != nil {
		return nil, fmt.Errorf("build image edit request body: %w", err)
	}

	run := func() (*ImageGenerationResult, error) {
		result, runErr := c.runImageEdit(ctx, body, contentType, req)
		if runErr != nil {
			return nil, fmt.Errorf("image edit request: %w", runErr)
		}

		return result, nil
	}

	if c.breaker == nil {
		result, runErr := run()
		if runErr != nil {
			return nil, fmt.Errorf("run image edit: %w", runErr)
		}

		return result, nil
	}

	result, err := executeWithBreaker(ctx, c.breaker, run)
	if err != nil {
		return nil, fmt.Errorf("execute image edit breaker: %w", err)
	}

	return result, nil
}

func validateImageEditRequest(req *ImageGenerationRequest) error {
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

func buildImageEditRequestBody(req *ImageGenerationRequest) ([]byte, string, error) {
	var body bytes.Buffer

	w := multipart.NewWriter(&body)
	fields := map[string]string{
		imageEditFieldModel: strings.TrimSpace(req.Model),
		"prompt":            strings.TrimSpace(req.Prompt),
		"size":              defaultImageGenerationSize(req.Size),
		"quality":           defaultImageGenerationQuality(req.Quality),
		"moderation":        strings.TrimSpace(req.Moderation),
		"output_format":     defaultImageGenerationOutputFormat(req.OutputFormat),
		"response_format":   "b64_json",
	}

	for _, field := range []string{imageEditFieldModel, "prompt", "size", "quality", "moderation", "output_format", "response_format"} {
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

func imageEditFileMetadata(input *ImageGenerationInputImage) (string, string, error) {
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

func (c *Client) runImageEdit(ctx context.Context, body []byte, contentType string, source *ImageGenerationRequest) (*ImageGenerationResult, error) {
	if c == nil || c.imageEditHTTP == nil {
		return nil, errors.New("image edit http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/images/edits", bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build image edit request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", contentType)

	resp, err := doHTTP(c.imageEditHTTP, req)
	if err != nil {
		return nil, fmt.Errorf("do image edit request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("cliproxy_image_edit_body_close_failed", "error", closeErr)
		}
	}()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("classify image edit provider response: %w", imageEditProviderError(resp, c.logger))
	}

	raw, err := io.ReadAll(io.LimitReader(resp.Body, maxImageEditResponseBytes+1))
	if err != nil {
		return nil, fmt.Errorf("read image edit response: %w", err)
	}

	if len(raw) > maxImageEditResponseBytes {
		return nil, ErrResponseOutputTooLarge
	}

	var decoded imageEditResponse

	decodeErr := json.Unmarshal(raw, &decoded)
	if decodeErr != nil || len(decoded.Data) == 0 {
		return nil, ErrMalformedProviderEnvelope
	}

	imageData, err := base64.StdEncoding.DecodeString(strings.TrimSpace(decoded.Data[0].B64JSON))
	if err != nil || len(imageData) == 0 {
		return nil, ErrMalformedProviderEnvelope
	}

	return &ImageGenerationResult{
		ImageData: imageData,
		MIMEType:  imageGenerationMIMEType(source.OutputFormat),
		Model:     strings.TrimSpace(source.Model),
	}, nil
}

func imageEditProviderError(resp *http.Response, logger *slog.Logger) error {
	if resp == nil {
		return errors.New("image edit provider response is nil")
	}

	statusErr := contentFreeProviderStatusError("image edit", resp.StatusCode)

	raw, err := io.ReadAll(io.LimitReader(resp.Body, maxImageEditErrorResponseBytes+1))
	if err != nil || len(raw) > maxImageEditErrorResponseBytes {
		return statusErr
	}

	var decoded imageEditErrorResponse

	if err := json.Unmarshal(raw, &decoded); err != nil {
		return statusErr
	}

	if strings.TrimSpace(decoded.Error.Code) != imageEditModerationBlockedCode {
		return statusErr
	}

	logImageEditModerationBlock(logger, &decoded)

	return fmt.Errorf("%w: %w", ErrImageGenerationRefused, statusErr)
}

func logImageEditModerationBlock(logger *slog.Logger, decoded *imageEditErrorResponse) {
	if logger == nil {
		return
	}

	logger.Warn("image_edit_moderation_blocked",
		"moderation_stage", strings.TrimSpace(decoded.Error.ModerationDetails.ModerationStage),
		"categories", strings.Join(decoded.Error.ModerationDetails.Categories, ","))
}
