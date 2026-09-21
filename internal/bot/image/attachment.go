package image

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

// WithDownloadByteLimit은 미디어 다운로드에 기본 20 MiB보다 작은 양의 바이트 상한을 적용한다.
// 범위 밖 값은 기존 기본 상한을 유지하며, 반환 context는 다운로드 요청에 전달해야 한다.
func WithDownloadByteLimit(ctx context.Context, maxBytes int) context.Context {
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

	if err := jsonv2.Unmarshal([]byte(raw), &att); err != nil {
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

	if err := jsonv2.Unmarshal([]byte(raw), &payload); err != nil {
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

	if err := jsonv2.Unmarshal([]byte(trimmed), &payload); err != nil {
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

// ContentTypeResolver는 응답 Content-Type 헤더와 본문으로 허용할 MIME 타입을 결정한다.
type ContentTypeResolver func(rawContentType string, data []byte) (string, error)

// ImageContentType은 image/* 응답만 허용하고 헤더 값을 그대로 돌려주는 기본 정책이다.
func ImageContentType(rawContentType string, _ []byte) (string, error) {
	if !strings.HasPrefix(rawContentType, "image/") {
		return "", fmt.Errorf("%w: %s", ErrImageDownloadContentType, rawContentType)
	}

	return rawContentType, nil
}

func DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	result, err := DownloadMedia(ctx, imageURL, ImageContentType)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	return result, nil
}

// DownloadMedia는 URL을 검증한 뒤 기본 클라이언트로 미디어를 내려받고 resolve로 MIME 타입을 결정한다.
func DownloadMedia(ctx context.Context, mediaURL string, resolve ContentTypeResolver) (*types.ImageDownloadResult, error) {
	if _, err := ValidateImageDownloadURL(mediaURL); err != nil {
		return nil, fmt.Errorf("validate image url: %w", err)
	}

	result, err := DownloadMediaWithClient(ctx, mediaURL, ImageHTTPClient, resolve)
	if err != nil {
		return nil, fmt.Errorf("download image with default client: %w", err)
	}

	return result, nil
}

func DownloadImageWithClient(ctx context.Context, imageURL string, client *http.Client) (*types.ImageDownloadResult, error) {
	result, err := DownloadMediaWithClient(ctx, imageURL, client, ImageContentType)
	if err != nil {
		return nil, fmt.Errorf("download image with client: %w", err)
	}

	return result, nil
}

// DownloadMediaWithClient는 단일 다운로드 코어다. 바이트 상한은 ctx의 제한을 따르고 MIME 허용 여부는 resolve가 정한다.
func DownloadMediaWithClient(ctx context.Context, mediaURL string, client *http.Client, resolve ContentTypeResolver) (*types.ImageDownloadResult, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, mediaURL, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("create image download request: %w", err)
	}

	if client == nil {
		client = ImageHTTPClient
	}

	if resolve == nil {
		resolve = ImageContentType
	}

	resp, err := client.Do(req)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	if resp == nil {
		return nil, errors.New("download image returned nil response")
	}

	defer resp.Body.Close()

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

	mimeType, err := resolve(resp.Header.Get("Content-Type"), data)
	if err != nil {
		return nil, fmt.Errorf("resolve image content type: %w", err)
	}

	return &types.ImageDownloadResult{Data: data, MIMEType: mimeType}, nil
}
