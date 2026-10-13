// Package youtube recognizes explicit public YouTube video URLs without fetching them.
package youtube

import (
	"errors"
	"net/url"
	"regexp"
	"slices"
	"strings"
)

// MaxVideos is the native Gemini limit per request.
const MaxVideos = 10

var (
	ErrNotVideo        = errors.New("not a supported YouTube video URL")
	ErrInvalidVideoURL = errors.New("invalid YouTube video URL")
	ErrTooManyVideos   = errors.New("at most ten YouTube videos can be attached to one request")
	urlPattern         = regexp.MustCompile(`(?i)https?://[^\s<>"'()\[\]{}]+`)
)

// Extract returns distinct canonical video URLs from the current user's input.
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

// CanonicalURL drops tracking, playlist and playback-position parameters; it does
// not clip the video. Only known YouTube hosts and an ASCII video ID are accepted.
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
