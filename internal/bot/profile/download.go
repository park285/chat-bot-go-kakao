package profile

import (
	"context"
	"errors"
	"fmt"
	"io"
	"mime"
	"net/http"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
)

const contentTypeVideoMP4 = "video/mp4"

func DownloadMedia(ctx context.Context, mediaURL string) (*image.ImageDownloadResult, error) {
	if _, err := image.ValidateImageDownloadURL(mediaURL); err != nil {
		return nil, fmt.Errorf("validate profile media url: %w", err)
	}

	result, err := DownloadMediaWithClient(ctx, mediaURL, image.ImageHTTPClient)
	if err != nil {
		return nil, fmt.Errorf("download profile media with default client: %w", err)
	}

	return result, nil
}

func DownloadMediaWithClient(ctx context.Context, mediaURL string, client *http.Client) (*image.ImageDownloadResult, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, mediaURL, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("create profile media download request: %w", err)
	}

	if client == nil {
		client = image.ImageHTTPClient
	}

	resp, err := client.Do(req)
	if err != nil {
		return nil, fmt.Errorf("download profile media: %w", err)
	}

	if resp == nil {
		return nil, errors.New("download profile media: empty response")
	}

	defer resp.Body.Close() //nolint:errcheck // HTTP 응답 body close 에러는 여기서 대응할 수 없다.

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("download profile media status %d", resp.StatusCode)
	}

	reader := io.LimitReader(resp.Body, image.MaxImageDownloadSize+1)

	data, err := io.ReadAll(reader)
	if err != nil {
		return nil, fmt.Errorf("read profile media body: %w", err)
	}

	if len(data) > image.MaxImageDownloadSize {
		return nil, fmt.Errorf("profile media exceeds %d bytes", image.MaxImageDownloadSize)
	}

	mediaType, err := profileMediaContentType(resp.Header.Get("Content-Type"), data)
	if err != nil {
		return nil, fmt.Errorf("resolve profile media content type: %w", err)
	}

	return &image.ImageDownloadResult{Data: data, MIMEType: mediaType}, nil
}

func profileMediaContentType(rawContentType string, data []byte) (string, error) {
	mimeType := strings.TrimSpace(rawContentType)

	mediaType, _, err := mime.ParseMediaType(mimeType)
	if err != nil {
		return "", fmt.Errorf("%w: %s", image.ErrImageDownloadContentType, mimeType)
	}

	mediaType = strings.ToLower(strings.TrimSpace(mediaType))
	if mediaType == "application/octet-stream" {
		if sniffed := detectProfileMediaContentType(data); sniffed != "" {
			return sniffed, nil
		}
	}

	if !strings.HasPrefix(mediaType, "image/") && mediaType != contentTypeVideoMP4 {
		return "", fmt.Errorf("%w: %s", image.ErrImageDownloadContentType, mimeType)
	}

	return mediaType, nil
}

func detectProfileMediaContentType(data []byte) string {
	switch {
	case len(data) >= 4 && data[0] == 0x89 && data[1] == 'P' && data[2] == 'N' && data[3] == 'G':
		return "image/png"
	case len(data) >= 3 && data[0] == 0xFF && data[1] == 0xD8 && data[2] == 0xFF:
		return "image/jpeg"
	case len(data) >= 12 && string(data[0:4]) == "RIFF" && string(data[8:12]) == "WEBP":
		return "image/webp"
	case len(data) >= 4 && string(data[0:4]) == "GIF8":
		return "image/gif"
	case len(data) >= 12 && string(data[4:8]) == "ftyp":
		return contentTypeVideoMP4
	default:
		return ""
	}
}
