// Package youtube는 네트워크 조회 없이 명시된 공개 YouTube 영상 URL을 식별한다.
package youtube

import (
	"errors"
	"net/url"
	"regexp"
	"slices"
	"strings"
)

// MaxVideos는 Gemini 네이티브 입력의 요청당 영상 한도다.
const MaxVideos = 10

var (
	ErrNotVideo        = errors.New("not a supported YouTube video URL")
	ErrInvalidVideoURL = errors.New("invalid YouTube video URL")
	ErrTooManyVideos   = errors.New("at most ten YouTube videos can be attached to one request")
	urlPattern         = regexp.MustCompile(`(?i)https?://[^\s<>"'()\[\]{}]+`)
)

// Extract는 현재 사용자 입력에서 중복 없는 정규 영상 URL을 반환한다.
func Extract(text string) ([]string, error) {
	var videos []string

	for _, raw := range urlPattern.FindAllString(text, -1) {
		canonical, err := CanonicalURL(strings.TrimRight(raw, ".,;:!?"))
		if errors.Is(err, ErrNotVideo) {
			continue
		}

		if err != nil {
			return nil, err
		}

		if slices.Contains(videos, canonical) {
			continue
		}

		if len(videos) == MaxVideos {
			return nil, ErrTooManyVideos
		}

		videos = append(videos, canonical)
	}

	return videos, nil
}

// CanonicalURL은 추적·재생목록·재생 위치 매개변수를 제거하며 영상 자체는 자르지 않는다.
// 알려진 YouTube 호스트와 ASCII 영상 ID만 허용한다.
func CanonicalURL(raw string) (string, error) {
	u, err := url.Parse(raw)
	if err != nil {
		if recognizedAuthority(raw) {
			return "", ErrInvalidVideoURL
		}

		return "", ErrNotVideo
	}

	if !knownHost(strings.ToLower(u.Hostname())) {
		return "", ErrNotVideo
	}

	if (u.Scheme != "https" && u.Scheme != "http") || u.User != nil || u.Port() != "" {
		return "", ErrInvalidVideoURL
	}

	id, err := videoID(u)
	if err != nil {
		return "", err
	}

	if !validVideoID(id) {
		return "", ErrInvalidVideoURL
	}

	return "https://www.youtube.com/watch?v=" + id, nil
}

func recognizedAuthority(raw string) bool {
	_, authority, ok := strings.Cut(raw, "://")
	if !ok {
		return false
	}

	if end := strings.IndexAny(authority, "/?#"); end >= 0 {
		authority = authority[:end]
	}

	if _, host, hasUser := strings.CutLast(authority, "@"); hasUser {
		authority = host
	}

	host, _, _ := strings.Cut(authority, ":")

	return knownHost(strings.ToLower(host))
}

func knownHost(host string) bool {
	switch host {
	case "youtube.com", "www.youtube.com", "m.youtube.com", "music.youtube.com", "youtu.be", "www.youtu.be", "youtube-nocookie.com", "www.youtube-nocookie.com":
		return true
	default:
		return false
	}
}

func videoID(u *url.URL) (string, error) {
	path := strings.TrimSuffix(u.Path, "/")
	host := strings.ToLower(u.Hostname())

	if host == "youtu.be" || host == "www.youtu.be" {
		return strings.TrimPrefix(path, "/"), nil
	}

	if path == "/watch" {
		values := u.Query()["v"]
		if len(values) != 1 {
			return "", ErrInvalidVideoURL
		}

		return values[0], nil
	}

	kind, rest, ok := strings.Cut(strings.TrimPrefix(path, "/"), "/")
	if !ok {
		return "", ErrNotVideo
	}

	switch kind {
	case "shorts", "embed", "live":
		return rest, nil
	default:
		return "", ErrNotVideo
	}
}

func validVideoID(id string) bool {
	if len(id) != 11 {
		return false
	}

	for _, ch := range id {
		switch {
		case ch >= 'a' && ch <= 'z', ch >= 'A' && ch <= 'Z', ch >= '0' && ch <= '9', ch == '_', ch == '-':
		default:
			return false
		}
	}

	return true
}
