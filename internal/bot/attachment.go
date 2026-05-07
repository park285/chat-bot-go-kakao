package bot

import (
	"context"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	imageMessageType     = "2"
	replyMessageType     = "26"
	maxImageDownloadSize = 20 << 20 // 20 MB (Gemini InlineData 상한)
)

const imageDownloadTimeout = 15 * time.Second

const maxReferencedImageAttachmentDepth = 5

// 이미지 다운로드 신뢰 경계 — SSRF 방어용 센티넬 에러.
var (
	errImageDownloadNotHTTPS    = errors.New("image download requires https")
	errImageDownloadHostDenied  = errors.New("image download host not allowed")
	errImageDownloadRedirect    = errors.New("image download redirect not allowed")
	errImageDownloadContentType = errors.New("image download unexpected content type")
)

// imageDownloadAllowedSuffixes는 이미지 다운로드를 허용하는 호스트 접미사 목록이다.
var imageDownloadAllowedSuffixes = []string{
	".kakao.com",
	".kakaocdn.net",
}

var imageHTTPClient = &http.Client{
	Timeout: imageDownloadTimeout,
	CheckRedirect: func(_ *http.Request, _ []*http.Request) error {
		return errImageDownloadRedirect
	},
}

type imageAttachment struct {
	URL string `json:"url"`
}

type ImageDownloadResult struct {
	Data     []byte
	MIMEType string
}

// extractImageURL은 Type "2"(사진) 메시지의 attachment JSON에서 이미지 URL을 추출한다.
func extractImageURL(msg *IncomingMessage) string {
	if msg == nil || strings.TrimSpace(msg.Type) != imageMessageType {
		return ""
	}

	raw := strings.TrimSpace(msg.Attachment)
	if raw == "" {
		return ""
	}

	var att imageAttachment
	if err := jsonx.Unmarshal([]byte(raw), &att); err != nil {
		return ""
	}

	return strings.TrimSpace(att.URL)
}

// extractReferencedImageURL은 답장(type 26) attachment에 포함된 원본 이미지 URL을 추출한다.
func extractReferencedImageURL(msg *IncomingMessage) string {
	if !mayContainReferencedImageAttachment(msg) {
		return ""
	}

	raw := strings.TrimSpace(msg.Attachment)
	if raw == "" {
		return ""
	}

	var payload map[string]any
	if err := jsonx.Unmarshal([]byte(raw), &payload); err != nil {
		return ""
	}

	return strings.TrimSpace(referencedImageURLFromMap(payload, false, 0))
}

func mayContainReferencedImageAttachment(msg *IncomingMessage) bool {
	if msg == nil {
		return false
	}

	if strings.TrimSpace(msg.Type) == replyMessageType {
		return true
	}

	return msg.ThreadScope > 1 && strings.TrimSpace(msg.ThreadID) != ""
}

func referencedImageURLFromMap(payload map[string]any, inheritedImage bool, depth int) string {
	if payload == nil || depth > maxReferencedImageAttachmentDepth {
		return ""
	}

	imageContext := inheritedImage || referencedAttachmentIndicatesImage(payload)
	if imageContext {
		if imageURL := firstStringValue(payload, referencedImageURLKeys()); imageURL != "" {
			return imageURL
		}
	}

	for _, key := range referencedImageNestedKeys() {
		nestedImageContext := imageContext || strings.Contains(strings.ToLower(key), "image")
		if imageURL := referencedImageURLFromValue(payload[key], nestedImageContext, depth+1); imageURL != "" {
			return imageURL
		}
	}

	return ""
}

func referencedImageURLFromValue(value any, imageContext bool, depth int) string {
	if value == nil || depth > maxReferencedImageAttachmentDepth {
		return ""
	}

	switch typed := value.(type) {
	case map[string]any:
		return referencedImageURLFromMap(typed, imageContext, depth)
	case string:
		return referencedImageURLFromString(typed, imageContext, depth)
	default:
		return ""
	}
}

func referencedImageURLFromString(raw string, imageContext bool, depth int) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" || !strings.HasPrefix(trimmed, "{") {
		return ""
	}

	var payload map[string]any
	if err := jsonx.Unmarshal([]byte(trimmed), &payload); err != nil {
		return ""
	}

	return referencedImageURLFromMap(payload, imageContext, depth)
}

func referencedAttachmentIndicatesImage(payload map[string]any) bool {
	for _, key := range referencedImageTypeKeys() {
		if referencedImageTypeValue(payload[key]) {
			return true
		}
	}

	return false
}

func referencedImageTypeValue(value any) bool {
	switch typed := value.(type) {
	case string:
		switch strings.ToLower(strings.TrimSpace(typed)) {
		case "2", "image", "img", "photo", "picture":
			return true
		default:
			return false
		}
	case float64:
		return typed == 2
	case int:
		return typed == 2
	case int64:
		return typed == 2
	default:
		return false
	}
}

func firstStringValue(payload map[string]any, keys []string) string {
	for _, key := range keys {
		value, ok := payload[key].(string)
		if !ok {
			continue
		}

		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func referencedImageTypeKeys() []string {
	return []string{
		"src_type", "srcType",
		"source_type", "sourceType",
		"type",
		"media_type", "mediaType",
		"attachment_type", "attachmentType",
	}
}

func referencedImageURLKeys() []string {
	return []string{
		"url",
		"src_url", "srcUrl",
		"source_url", "sourceUrl",
		"image_url", "imageUrl",
		"thumbnail_url", "thumbnailUrl",
	}
}

func referencedImageNestedKeys() []string {
	return []string{
		"src_attachment", "srcAttachment",
		"source_attachment", "sourceAttachment",
		"attachment",
		"source",
		"src",
		"origin",
		"original",
		"image",
		"photo",
		"thumbnail",
	}
}

// validateImageDownloadURL은 URL을 파싱하고 scheme·host 허용 여부를 검증한다.
func validateImageDownloadURL(rawURL string) (*url.URL, error) {
	u, err := url.Parse(rawURL)
	if err != nil {
		return nil, fmt.Errorf("parse image url: %w", err)
	}

	if u.Scheme != "https" {
		return nil, errImageDownloadNotHTTPS
	}

	if !isAllowedImageHost(u.Hostname()) {
		return nil, fmt.Errorf("%w: %s", errImageDownloadHostDenied, u.Hostname())
	}

	return u, nil
}

// isAllowedImageHost는 호스트가 허용된 접미사와 일치하는지 확인한다.
func isAllowedImageHost(host string) bool {
	for _, suffix := range imageDownloadAllowedSuffixes {
		if host == strings.TrimPrefix(suffix, ".") || strings.HasSuffix(host, suffix) {
			return true
		}
	}

	return false
}

// downloadImage는 URL을 검증한 뒤 이미지를 다운로드한다.
func downloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	if _, err := validateImageDownloadURL(imageURL); err != nil {
		return nil, fmt.Errorf("validate image url: %w", err)
	}

	result, err := downloadImageWithClient(ctx, imageURL, imageHTTPClient)
	if err != nil {
		return nil, fmt.Errorf("download image with default client: %w", err)
	}

	return result, nil
}

func downloadImageWithClient(ctx context.Context, imageURL string, client *http.Client) (*ImageDownloadResult, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, imageURL, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("create image download request: %w", err)
	}

	if client == nil {
		client = imageHTTPClient
	}

	resp, err := client.Do(req)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	defer resp.Body.Close() //nolint:errcheck // HTTP response body close 에러는 무시해도 안전.

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("download image status %d", resp.StatusCode)
	}

	reader := io.LimitReader(resp.Body, maxImageDownloadSize+1)

	data, err := io.ReadAll(reader)
	if err != nil {
		return nil, fmt.Errorf("read image body: %w", err)
	}

	if len(data) > maxImageDownloadSize {
		return nil, fmt.Errorf("image exceeds %d bytes", maxImageDownloadSize)
	}

	mimeType := resp.Header.Get("Content-Type")
	if !strings.HasPrefix(mimeType, "image/") {
		return nil, fmt.Errorf("%w: %s", errImageDownloadContentType, mimeType)
	}

	return &ImageDownloadResult{Data: data, MIMEType: mimeType}, nil
}
