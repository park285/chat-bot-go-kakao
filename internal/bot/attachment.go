package bot

import (
	"context"
	"fmt"
	"io"
	"net/http"
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	imageMessageType     = "2"
	maxImageDownloadSize = 20 << 20 // 20 MB (Gemini InlineData 상한)
)

const imageDownloadTimeout = 15 * time.Second

var imageHTTPClient = &http.Client{
	Timeout: imageDownloadTimeout,
}

type imageAttachment struct {
	URL string `json:"url"`
}

// ImageDownloadResult는 이미지 다운로드 결과를 담는다.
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

// downloadImage는 주어진 URL에서 이미지를 다운로드한다.
func downloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, imageURL, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("create image download request: %w", err)
	}

	resp, err := imageHTTPClient.Do(req)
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
	if mimeType == "" {
		mimeType = "image/jpeg"
	}

	return &ImageDownloadResult{Data: data, MIMEType: mimeType}, nil
}
