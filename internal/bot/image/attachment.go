package image

import (
	"context"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

const (
	ImageMessageType        = "2"
	ReplyMessageType        = "26"
	MaxImageDownloadSize    = 20 << 20 // 20 MB (Gemini InlineData 상한)
	MaxReferencedImageCount = workerbudget.MaxReferencedImageCount
)

const ImageDownloadTimeout = workerbudget.ReferencedImageDownloadTimeout

const maxReferencedImageAttachmentDepth = 5

var (
	ErrImageDownloadNotHTTPS    = errors.New("image download requires https")
	ErrImageDownloadHostDenied  = errors.New("image download host not allowed")
	ErrImageDownloadRedirect    = errors.New("image download redirect not allowed")
	ErrImageDownloadContentType = errors.New("image download unexpected content type")
)

var ImageDownloadAllowedSuffixes = []string{
	".kakao.com",
	".kakaocdn.net",
}

var ImageHTTPClient = &http.Client{
	Timeout: ImageDownloadTimeout,
	CheckRedirect: func(_ *http.Request, _ []*http.Request) error {
		return ErrImageDownloadRedirect
	},
}

type imageDownloadByteLimitContextKey struct{}

func withImageDownloadByteLimit(ctx context.Context, maxBytes int) context.Context {
	if maxBytes <= 0 || maxBytes >= MaxImageDownloadSize {
		return ctx
	}

	return context.WithValue(ctx, imageDownloadByteLimitContextKey{}, maxBytes)
}

func imageDownloadByteLimit(ctx context.Context) int {
	if ctx != nil {
		if maxBytes, ok := ctx.Value(imageDownloadByteLimitContextKey{}).(int); ok && maxBytes > 0 && maxBytes < MaxImageDownloadSize {
			return maxBytes
		}
	}

	return MaxImageDownloadSize
}

type imageAttachment struct {
	URL string `json:"url"`
}

type ReferencedImageStatus uint8

const (
	ReferencedImageNotApplicable ReferencedImageStatus = iota
	ReferencedImageExplicitReplyResolved
	ReferencedImageExplicitReplyUnavailable
	ReferencedImageThreadResolved
)

type ReferencedImageResolution struct {
	Status ReferencedImageStatus
	URL    string
}

func ExtractImageURL(msgType, attachment string) string {
	if strings.TrimSpace(msgType) != ImageMessageType {
		return ""
	}

	raw := strings.TrimSpace(attachment)
	if raw == "" {
		return ""
	}

	var att imageAttachment

	if err := json.Unmarshal([]byte(raw), &att); err != nil {
		return ""
	}

	return strings.TrimSpace(att.URL)
}

func MayContainReferencedImageAttachment(msgType, threadID string, threadScope int) bool {
	if strings.TrimSpace(msgType) == ReplyMessageType {
		return true
	}

	return threadScope > 1 && strings.TrimSpace(threadID) != ""
}

func ResolveReferencedImage(msgType, attachment, threadID string, threadScope int) ReferencedImageResolution {
	if !MayContainReferencedImageAttachment(msgType, threadID, threadScope) {
		return ReferencedImageResolution{Status: ReferencedImageNotApplicable}
	}

	explicitReply := strings.TrimSpace(msgType) == ReplyMessageType

	raw := strings.TrimSpace(attachment)
	if raw == "" {
		return unavailableReferencedImageResolution(explicitReply)
	}

	var payload map[string]any

	if err := json.Unmarshal([]byte(raw), &payload); err != nil {
		return unavailableReferencedImageResolution(explicitReply)
	}

	imageURL := strings.TrimSpace(referencedImageURLFromMap(payload, false, 0))
	if imageURL == "" {
		return unavailableReferencedImageResolution(explicitReply)
	}

	if explicitReply {
		return ReferencedImageResolution{Status: ReferencedImageExplicitReplyResolved, URL: imageURL}
	}

	return ReferencedImageResolution{Status: ReferencedImageThreadResolved, URL: imageURL}
}

func unavailableReferencedImageResolution(explicitReply bool) ReferencedImageResolution {
	if explicitReply {
		return ReferencedImageResolution{Status: ReferencedImageExplicitReplyUnavailable}
	}

	return ReferencedImageResolution{Status: ReferencedImageNotApplicable}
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

	if err := json.Unmarshal([]byte(trimmed), &payload); err != nil {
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

func ValidateImageDownloadURL(rawURL string) (*url.URL, error) {
	u, err := url.Parse(rawURL)
	if err != nil {
		return nil, fmt.Errorf("parse image url: %w", err)
	}

	if u.Scheme != "https" {
		return nil, ErrImageDownloadNotHTTPS
	}

	if !IsAllowedImageHost(u.Hostname()) {
		return nil, fmt.Errorf("%w: %s", ErrImageDownloadHostDenied, u.Hostname())
	}

	return u, nil
}

func IsAllowedImageHost(host string) bool {
	for _, suffix := range ImageDownloadAllowedSuffixes {
		if host == strings.TrimPrefix(suffix, ".") || strings.HasSuffix(host, suffix) {
			return true
		}
	}

	return false
}

func DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	if _, err := ValidateImageDownloadURL(imageURL); err != nil {
		return nil, fmt.Errorf("validate image url: %w", err)
	}

	result, err := DownloadImageWithClient(ctx, imageURL, ImageHTTPClient)
	if err != nil {
		return nil, fmt.Errorf("download image with default client: %w", err)
	}

	return result, nil
}

func DownloadImageWithClient(ctx context.Context, imageURL string, client *http.Client) (*ImageDownloadResult, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, imageURL, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("create image download request: %w", err)
	}

	if client == nil {
		client = ImageHTTPClient
	}

	resp, err := client.Do(req)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	if resp == nil {
		return nil, errors.New("download image returned nil response")
	}

	defer resp.Body.Close() //nolint:errcheck // HTTP response body close 에러는 무시해도 안전.

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("download image status %d", resp.StatusCode)
	}

	maxBytes := imageDownloadByteLimit(ctx)
	reader := io.LimitReader(resp.Body, int64(maxBytes)+1)

	data, err := io.ReadAll(reader)
	if err != nil {
		return nil, fmt.Errorf("read image body: %w", err)
	}

	if len(data) > maxBytes {
		return nil, fmt.Errorf("image exceeds %d bytes", maxBytes)
	}

	mimeType := resp.Header.Get("Content-Type")
	if !strings.HasPrefix(mimeType, "image/") {
		return nil, fmt.Errorf("%w: %s", ErrImageDownloadContentType, mimeType)
	}

	return &ImageDownloadResult{Data: data, MIMEType: mimeType}, nil
}
