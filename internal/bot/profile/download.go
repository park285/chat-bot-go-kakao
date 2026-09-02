package profile

import (
	"fmt"
	"mime"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
)

const contentTypeVideoMP4 = "video/mp4"

// MediaContentType은 프로필 미디어의 MIME 정책이다. 허용 범위는 image/*와 video/mp4이며 application/octet-stream은 매직 바이트로 판별한다.
func MediaContentType(rawContentType string, data []byte) (string, error) {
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
