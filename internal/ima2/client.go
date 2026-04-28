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

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	defaultMaxResponseBytes int64 = 20 << 20
	DefaultImageSize              = "1024x1536"
	errorBodyLimit                = 4096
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

	maxResponseBytes := config.MaxResponseBytes
	if maxResponseBytes <= 0 {
		maxResponseBytes = defaultMaxResponseBytes
	}

	imageSize := strings.TrimSpace(config.ImageSize)
	if imageSize == "" {
		imageSize = DefaultImageSize
	}

	return &Client{
		serverURL:        strings.TrimRight(strings.TrimSpace(config.ServerURL), "/"),
		imageSize:        imageSize,
		httpClient:       httpClient,
		maxResponseBytes: maxResponseBytes,
	}
}

func (c *Client) GenerateImage(ctx context.Context, prompt string) (*Result, error) {
	body, err := jsonx.Marshal(newGenerateRequest(prompt, c.imageSize))
	if err != nil {
		return nil, fmt.Errorf("build ima2 generate request: %w", err)
	}

	return c.doImageRequest(ctx, "generate", "/api/generate", body, "image data") //nolint:wrapcheck // 호출자 테스트와 운영 로그가 기존 ima2 에러 문자열을 그대로 사용한다.
}

func (c *Client) EditImage(ctx context.Context, editReq EditRequest) (*Result, error) {
	body, err := jsonx.Marshal(newEditRequest(editReq, c.imageSize))
	if err != nil {
		return nil, fmt.Errorf("build ima2 edit request: %w", err)
	}

	return c.doImageRequest(ctx, "edit", "/api/edit", body, "edited image data") //nolint:wrapcheck // generate와 같은 클라이언트 에러 문자열 계약을 유지한다.
}

func (c *Client) doImageRequest(ctx context.Context, operation, path string, body []byte, imageDecodeLabel string) (*Result, error) {
	if c.serverURL == "" {
		return nil, errors.New("ima2 server URL not configured")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.serverURL+path, bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build ima2 %s http request: %w", operation, err)
	}

	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Accept", "application/json")
	req.Header.Set("X-Ima2-Client", "chat-bot-go-kakao")

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, fmt.Errorf("do ima2 %s request: %w", operation, err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil {
			return
		}
	}()

	responseBody, err := readBoundedResponse(resp.Body, c.maxResponseBytes)
	if err != nil {
		return nil, fmt.Errorf("read ima2 %s response: %w", operation, err)
	}

	if resp.StatusCode < http.StatusOK || resp.StatusCode >= http.StatusMultipleChoices {
		message := fmt.Sprintf("ima2 %s failed: %s", operation, formatErrorResponse(resp.StatusCode, responseBody))
		if isSafetyRefusalResponse(responseBody) {
			return nil, safetyRefusalError{message: message}
		}

		return nil, errors.New(message)
	}

	imageDataURL, err := decodeGenerateResponse(responseBody)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 %s response: %w", operation, err)
	}

	image, err := decodeImageData(imageDataURL)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 %s: %w", imageDecodeLabel, err)
	}

	return &Result{
		ImageData: image.data,
		MIMEType:  image.mimeType,
	}, nil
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

func newGenerateRequest(prompt, imageSize string) generateRequest {
	return generateRequest{
		Prompt:     prompt,
		Quality:    "high",
		Size:       imageSize,
		Format:     "png",
		Provider:   "oauth",
		Grounding:  "force",
		Moderation: "low",
		Mode:       "direct",
		Count:      1,
	}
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

func newEditRequest(req EditRequest, imageSize string) editRequest {
	return editRequest{
		Prompt:     req.Prompt,
		Image:      encodeImageDataURL(req.MIMEType, req.ImageData),
		Quality:    "high",
		Size:       imageSize,
		Format:     "png",
		Provider:   "oauth",
		Action:     "edit",
		Moderation: "low",
		Mode:       "direct",
	}
}

func encodeImageDataURL(mimeType string, imageData []byte) string {
	return "data:" + strings.TrimSpace(mimeType) + ";base64," + base64.StdEncoding.EncodeToString(imageData)
}

func readBoundedResponse(body io.Reader, maxBytes int64) ([]byte, error) {
	limited := io.LimitReader(body, maxBytes+1)

	data, err := io.ReadAll(limited)
	if err != nil {
		return nil, fmt.Errorf("read ima2 generate response: %w", err)
	}

	if int64(len(data)) > maxBytes {
		return nil, fmt.Errorf("ima2 response exceeds %d bytes", maxBytes)
	}

	return data, nil
}

type generateResponse struct {
	Image  string              `json:"image"`
	Images []generateImageItem `json:"images"`
}

type generateImageItem struct {
	Image string `json:"image"`
}

type decodedImage struct {
	data     []byte
	mimeType string
}

func decodeGenerateResponse(data []byte) (string, error) {
	var response generateResponse
	if err := jsonx.Unmarshal(data, &response); err != nil {
		return "", fmt.Errorf("decode ima2 generate response: %w", err)
	}

	if strings.TrimSpace(response.Image) != "" {
		return response.Image, nil
	}

	for _, image := range response.Images {
		if strings.TrimSpace(image.Image) != "" {
			return image.Image, nil
		}
	}

	return "", errors.New("ima2 response did not include an image")
}

func decodeImageData(raw string) (*decodedImage, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return nil, errors.New("ima2 response did not include an image")
	}

	if strings.HasPrefix(trimmed, "data:") {
		image, err := decodeImageDataURL(trimmed)
		if err != nil {
			return nil, fmt.Errorf("decode ima2 image data URL: %w", err)
		}

		return image, nil
	}

	imageData, err := base64.StdEncoding.DecodeString(trimmed)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 image data: %w", err)
	}

	image, err := validateImageData(imageData, http.DetectContentType(imageData))
	if err != nil {
		return nil, fmt.Errorf("validate ima2 image data: %w", err)
	}

	return image, nil
}

func decodeImageDataURL(raw string) (*decodedImage, error) {
	header, payload, ok := strings.Cut(raw, ",")
	if !ok {
		return nil, errors.New("ima2 image data URL is malformed")
	}

	header = strings.TrimPrefix(header, "data:")

	parts := strings.Split(header, ";")

	mimeType := strings.TrimSpace(parts[0])

	if mimeType == "" {
		return nil, errors.New("ima2 image data URL is missing MIME type")
	}

	if !containsDataURLFlag(parts[1:], "base64") {
		return nil, errors.New("ima2 image data URL is not base64 encoded")
	}

	imageData, err := base64.StdEncoding.DecodeString(payload)
	if err != nil {
		return nil, fmt.Errorf("decode ima2 image data: %w", err)
	}

	image, err := validateImageData(imageData, mimeType)
	if err != nil {
		return nil, fmt.Errorf("validate ima2 image data: %w", err)
	}

	return image, nil
}

func containsDataURLFlag(parts []string, want string) bool {
	for _, part := range parts {
		if strings.EqualFold(strings.TrimSpace(part), want) {
			return true
		}
	}

	return false
}

func validateImageData(imageData []byte, mimeType string) (*decodedImage, error) {
	if len(imageData) == 0 {
		return nil, errors.New("generated image is empty")
	}

	if !strings.HasPrefix(mimeType, "image/") {
		return nil, fmt.Errorf("ima2 generated output is not an image: %s", mimeType)
	}

	return &decodedImage{
		data:     imageData,
		mimeType: mimeType,
	}, nil
}

type errorResponse struct {
	Error string `json:"error"`
	Code  string `json:"code"`
}

type safetyRefusalError struct {
	message string
}

func (e safetyRefusalError) Error() string {
	return e.message
}

func (e safetyRefusalError) Is(target error) bool {
	return target == ErrSafetyRefusal
}

func isSafetyRefusalResponse(data []byte) bool {
	var response errorResponse
	if err := jsonx.Unmarshal(data, &response); err != nil {
		return false
	}

	return strings.EqualFold(strings.TrimSpace(response.Code), safetyRefusalCode)
}

func formatErrorResponse(status int, data []byte) string {
	var response errorResponse
	if err := jsonx.Unmarshal(data, &response); err == nil && strings.TrimSpace(response.Error) != "" {
		if strings.TrimSpace(response.Code) != "" {
			return fmt.Sprintf("status %d %s: %s", status, response.Code, response.Error)
		}

		return fmt.Sprintf("status %d: %s", status, response.Error)
	}

	body := truncateForError(data)
	if body == "" {
		return fmt.Sprintf("status %d", status)
	}

	return fmt.Sprintf("status %d: %s", status, body)
}

func truncateForError(data []byte) string {
	trimmed := strings.TrimSpace(string(data))
	if len(trimmed) <= errorBodyLimit {
		return trimmed
	}

	return trimmed[:errorBodyLimit] + " ... (truncated)"
}
