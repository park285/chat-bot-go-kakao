package longtext

import (
	"bytes"
	"context"
	"errors"
	"mime"
	"net/http"
	"net/url"
	"path"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
)

func attachmentURL(metadata attachment) (string, error) {
	if metadata.Size <= 0 || metadata.Size > maxBytes || len(metadata.Path) > 1024 ||
		!strings.HasPrefix(metadata.Path, "/") || strings.HasPrefix(metadata.Path, "//") ||
		path.Clean(metadata.Path) != metadata.Path || !strings.HasSuffix(metadata.Path, ".txt") {
		return "", ErrAttachment
	}

	for _, c := range metadata.Path {
		if !allowedPathRune(c) {
			return "", ErrAttachment
		}
	}

	return (&url.URL{Scheme: "https", Host: "dn-m.talk.kakao.com", Path: metadata.Path}).String(), nil
}

func allowedPathRune(c rune) bool {
	return c == '/' || c == '.' || c == '-' || c == '_' ||
		(c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
}

func (r Resolver) download(ctx context.Context, metadata attachment, preview string) (string, error) {
	endpoint, err := attachmentURL(metadata)
	if err != nil {
		return "", err
	}

	if r.Client == nil {
		return "", ErrDownload
	}

	client := *r.Client

	client.Jar = nil
	client.CheckRedirect = func(*http.Request, []*http.Request) error { return http.ErrUseLastResponse }

	result, err := media.DownloadMediaWithClient(media.WithDownloadByteLimit(ctx, maxBytes), endpoint, &client,
		func(rawContentType string, body []byte) (string, error) {
			return validateContent(rawContentType, body, metadata.Size, preview)
		})
	if err != nil {
		if errors.Is(err, ErrContent) {
			return "", ErrContent
		}

		// URL 오류에는 첨부 capability 경로가 들어 있으므로 외부로 감싸서 전파하지 않는다.
		return "", ErrDownload
	}

	return string(result.Data), nil
}

func validateContent(rawContentType string, body []byte, size int64, preview string) (string, error) {
	contentType, _, err := mime.ParseMediaType(rawContentType)
	if err != nil || contentType != "longtext/plain" {
		return "", ErrContent
	}

	if int64(len(body)) != size || !utf8.Valid(body) || bytes.ContainsRune(body, '\x00') {
		return "", ErrContent
	}

	text := string(body)
	if len(text) <= len(preview) || !strings.HasPrefix(text, strings.TrimSpace(preview)) {
		return "", ErrContent
	}

	return contentType, nil
}
