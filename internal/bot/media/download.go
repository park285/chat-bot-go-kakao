package media

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/url"
	"strings"

	"github.com/park285/shared-go/v2/pkg/httputil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

const ImageDownloadTimeout = workerbudget.ReferencedImageDownloadTimeout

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

func WithDownloadByteLimit(ctx context.Context, maxBytes int) context.Context {
	if maxBytes <= 0 || maxBytes >= MaxImageBytes {
		return ctx
	}

	return context.WithValue(ctx, imageDownloadByteLimitContextKey{}, maxBytes)
}

func DownloadByteLimit(ctx context.Context) int {
	if ctx != nil {
		if maxBytes, ok := ctx.Value(imageDownloadByteLimitContextKey{}).(int); ok && maxBytes > 0 && maxBytes < MaxImageBytes {
			return maxBytes
		}
	}

	return MaxImageBytes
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

type ContentTypeResolver func(rawContentType string, data []byte) (string, error)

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

	maxBytes := DownloadByteLimit(ctx)

	data, err := httputil.ReadAllLimited(resp.Body, int64(maxBytes))
	if errors.Is(err, httputil.ErrResponseBodyTooLarge) {
		return nil, fmt.Errorf("image exceeds %d bytes", maxBytes)
	}

	if err != nil {
		return nil, fmt.Errorf("read image body: %w", err)
	}

	mimeType, err := resolve(resp.Header.Get("Content-Type"), data)
	if err != nil {
		return nil, fmt.Errorf("resolve image content type: %w", err)
	}

	return &types.ImageDownloadResult{Data: data, MIMEType: mimeType}, nil
}
