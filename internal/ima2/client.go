package ima2

import (
	"bytes"
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"io"
	"net/http"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	defaultMaxResponseBytes int64 = 20 << 20
	DefaultImageSize              = "1024x1536"
	safetyRefusalCode             = "SAFETY_REFUSAL"
)

var ErrSafetyRefusal = errors.New("ima2 safety refusal")

type Config struct {
	ServerURL        string
	ImageSize        string
	HTTPClient       *http.Client
	MaxResponseBytes int64
}

type Result struct {
	ImageData []byte
	MIMEType  string
}

type EditRequest struct {
	Prompt    string
	ImageData []byte
	MIMEType  string
}

type Client struct {
	serverURL        string
	imageSize        string
	httpClient       *http.Client
	maxResponseBytes int64
}

func NewClient(config Config) *Client {
	httpClient := config.HTTPClient
	if httpClient == nil {
		httpClient = http.DefaultClient
	}

	imageSize := strings.TrimSpace(config.ImageSize)
	if imageSize == "" {
		imageSize = DefaultImageSize
	}

	maxResponseBytes := config.MaxResponseBytes
	if maxResponseBytes <= 0 {
		maxResponseBytes = defaultMaxResponseBytes
	}

	return &Client{
		serverURL:        strings.TrimRight(strings.TrimSpace(config.ServerURL), "/"),
		imageSize:        imageSize,
		httpClient:       httpClient,
		maxResponseBytes: maxResponseBytes,
	}
}

func (c *Client) GenerateImage(ctx context.Context, prompt string) (*Result, error) {
	body, err := json.Marshal(generateRequest{
		Prompt:     prompt,
		Quality:    "high",
		Size:       c.imageSize,
		Format:     "png",
		Provider:   "oauth",
		Grounding:  "force",
		Moderation: "low",
		Mode:       "direct",
		Count:      1,
	})
	if err != nil {
		return nil, fmt.Errorf("build ima2 generate request: %w", err)
	}

	result, err := c.doImageRequest(ctx, "generate", "/api/generate", body)
	if err != nil {
		return nil, fmt.Errorf("run ima2 generate request: %w", err)
	}

	return result, nil
}

func (c *Client) EditImage(ctx context.Context, req EditRequest) (*Result, error) {
	body, err := json.Marshal(editRequest{
		Prompt:     req.Prompt,
		Image:      encodeImageDataURL(req.MIMEType, req.ImageData),
		Quality:    "high",
		Size:       c.imageSize,
		Format:     "png",
		Provider:   "oauth",
		Action:     "edit",
		Moderation: "low",
		Mode:       "direct",
	})
	if err != nil {
		return nil, fmt.Errorf("build ima2 edit request: %w", err)
	}

	result, err := c.doImageRequest(ctx, "edit", "/api/edit", body)
	if err != nil {
		return nil, fmt.Errorf("run ima2 edit request: %w", err)
	}

	return result, nil
}

func (c *Client) doImageRequest(ctx context.Context, operation, path string, body []byte) (*Result, error) {
	if c == nil || c.serverURL == "" {
		return nil, errors.New("ima2 server URL not configured")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.serverURL+path, bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build ima2 %s request: %w", operation, err)
	}

	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Accept", "application/json")
	req.Header.Set("X-Ima2-Client", "chat-bot-go-kakao")

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, fmt.Errorf("do ima2 %s request: %w", operation, err)
	}

	defer func() {
		_ = resp.Body.Close()
	}()

	responseBody, err := readBoundedResponse(resp.Body, c.maxResponseBytes)
	if err != nil {
		return nil, fmt.Errorf("read ima2 %s response: %w", operation, err)
	}

	if resp.StatusCode < http.StatusOK || resp.StatusCode >= http.StatusMultipleChoices {
		statusErr := fmt.Errorf("ima2 %s failed: status %d", operation, resp.StatusCode)

		if isSafetyRefusalResponse(responseBody) {
			return nil, safetyRefusalError{err: statusErr}
		}

		return nil, statusErr
	}

	rawImage, err := decodeImageResponse(responseBody)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 %s response: %w", operation, err)
	}

	imageData, mimeType, err := decodeImage(rawImage)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 %s image: %w", operation, err)
	}

	return &Result{ImageData: imageData, MIMEType: mimeType}, nil
}

type generateRequest struct {
	Prompt     string `json:"prompt"`
	Quality    string `json:"quality"`
	Size       string `json:"size"`
	Format     string `json:"format"`
	Provider   string `json:"provider"`
	Grounding  string `json:"grounding"`
	Moderation string `json:"moderation"`
	Mode       string `json:"mode"`
	Count      int    `json:"n"`
}

type editRequest struct {
	Prompt     string `json:"prompt"`
	Image      string `json:"image"`
	Quality    string `json:"quality"`
	Size       string `json:"size"`
	Format     string `json:"format"`
	Provider   string `json:"provider"`
	Action     string `json:"action"`
	Moderation string `json:"moderation"`
	Mode       string `json:"mode"`
}

type imageResponse struct {
	Image  string      `json:"image"`
	Images []imageItem `json:"images"`
}

type imageItem struct {
	Image string `json:"image"`
}

type errorResponse struct {
	Code string `json:"code"`
}

type safetyRefusalError struct {
	err error
}

func (e safetyRefusalError) Error() string {
	return e.err.Error()
}

func (e safetyRefusalError) Unwrap() error {
	return e.err
}

func (e safetyRefusalError) Is(target error) bool {
	return target == ErrSafetyRefusal
}

func readBoundedResponse(body io.Reader, maxBytes int64) ([]byte, error) {
	data, err := io.ReadAll(io.LimitReader(body, maxBytes+1))
	if err != nil {
		return nil, fmt.Errorf("read response body: %w", err)
	}

	if int64(len(data)) > maxBytes {
		return nil, fmt.Errorf("response exceeds %d bytes", maxBytes)
	}

	return data, nil
}

func decodeImageResponse(data []byte) (string, error) {
	var response imageResponse

	if err := json.Unmarshal(data, &response); err != nil {
		return "", errors.New("malformed response envelope")
	}

	if image := strings.TrimSpace(response.Image); image != "" {
		return image, nil
	}

	for _, item := range response.Images {
		if image := strings.TrimSpace(item.Image); image != "" {
			return image, nil
		}
	}

	return "", errors.New("response did not include an image")
}

func decodeImage(raw string) ([]byte, string, error) {
	if strings.HasPrefix(strings.TrimSpace(raw), "data:") {
		data, mimeType, err := decodeImageDataURL(raw)
		if err != nil {
			return nil, "", fmt.Errorf("decode image data URL: %w", err)
		}

		return data, mimeType, nil
	}

	data, err := base64.StdEncoding.DecodeString(strings.TrimSpace(raw))
	if err != nil {
		return nil, "", errors.New("image data is not valid base64")
	}

	validated, mimeType, err := validateImage(data, http.DetectContentType(data))
	if err != nil {
		return nil, "", fmt.Errorf("validate image data: %w", err)
	}

	return validated, mimeType, nil
}

func decodeImageDataURL(raw string) ([]byte, string, error) {
	header, payload, ok := strings.Cut(strings.TrimSpace(raw), ",")
	if !ok {
		return nil, "", errors.New("image data URL is malformed")
	}

	parts := strings.Split(strings.TrimPrefix(header, "data:"), ";")
	if len(parts) < 2 || !strings.EqualFold(strings.TrimSpace(parts[len(parts)-1]), "base64") {
		return nil, "", errors.New("image data URL is not base64 encoded")
	}

	data, err := base64.StdEncoding.DecodeString(payload)
	if err != nil {
		return nil, "", errors.New("image data URL payload is invalid")
	}

	validated, mimeType, err := validateImage(data, strings.TrimSpace(parts[0]))
	if err != nil {
		return nil, "", fmt.Errorf("validate image data URL: %w", err)
	}

	return validated, mimeType, nil
}

func validateImage(data []byte, mimeType string) ([]byte, string, error) {
	if len(data) == 0 {
		return nil, "", errors.New("generated image is empty")
	}

	detectedType := http.DetectContentType(data)
	if !strings.HasPrefix(strings.ToLower(mimeType), "image/") || !strings.HasPrefix(detectedType, "image/") {
		return nil, "", errors.New("generated output is not an image")
	}

	return data, detectedType, nil
}

func encodeImageDataURL(mimeType string, data []byte) string {
	return "data:" + strings.TrimSpace(mimeType) + ";base64," + base64.StdEncoding.EncodeToString(data)
}

func isSafetyRefusalResponse(data []byte) bool {
	var response errorResponse

	return json.Unmarshal(data, &response) == nil && strings.EqualFold(strings.TrimSpace(response.Code), safetyRefusalCode)
}
