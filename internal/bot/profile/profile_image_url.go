package profile

import (
	"net/url"
	"strings"
)

func profileImageDownloadCandidates(rawURL string) []string {
	trimmed := strings.TrimSpace(rawURL)
	if trimmed == "" {
		return nil
	}

	originalCandidate := kakaoOriginalProfileImageURL(trimmed)
	if originalCandidate == "" || originalCandidate == trimmed {
		return []string{trimmed}
	}

	return []string{originalCandidate, trimmed}
}

func kakaoOriginalProfileImageURL(rawURL string) string {
	parsed, err := url.Parse(rawURL)
	if err != nil {
		return ""
	}

	if !isKakaoProfileImageCandidateURL(parsed) {
		return ""
	}

	if !hasKakaoThumbnailQuery(parsed.Query()) {
		return ""
	}

	parsed.RawQuery = ""
	parsed.Fragment = ""

	return parsed.String()
}

func isKakaoProfileImageCandidateURL(parsed *url.URL) bool {
	host := strings.ToLower(parsed.Hostname())
	if !isKakaoCDNHost(host) {
		return false
	}

	path := strings.ToLower(parsed.EscapedPath())
	if path == "" || path == "/" {
		return false
	}

	return strings.Contains(path, "/profile_resource/") ||
		strings.Contains(path, "profile") ||
		hasImagePathExtension(path)
}

func isKakaoCDNHost(host string) bool {
	return host == "kakaocdn.net" || strings.HasSuffix(host, ".kakaocdn.net")
}

func hasKakaoThumbnailQuery(query url.Values) bool {
	if strings.EqualFold(query.Get("type"), "thumb") {
		return true
	}

	for _, key := range []string{"opt", "width", "height", "w", "h", "resize", "thumbnail", "thumb", "sz"} {
		if strings.TrimSpace(query.Get(key)) != "" {
			return true
		}
	}

	return false
}

func hasImagePathExtension(path string) bool {
	for _, suffix := range []string{".jpg", ".jpeg", ".png", ".webp", ".gif"} {
		if strings.HasSuffix(path, suffix) {
			return true
		}
	}

	return false
}
