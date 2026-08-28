// Package websearch는 답변 생성 전에 외부 검색 근거를 만드는 grounding 계약을 정의한다.
package websearch

import (
	"context"
	"net"
	"net/url"
	"strings"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const MaxSources = 4

const (
	MaxSourceURLBytes   = 2048
	MaxSourceTitleBytes = 256
)

const (
	GroundingStatusSucceeded = "succeeded"
	GroundingStatusNoSearch  = "no_search"
	GroundingStatusFailed    = "failed"
)

// Result는 한 번의 grounding 호출이 만든 근거 요약과 출처다. Brief는 untrusted 데이터로 취급한다.
type Result struct {
	Brief          string
	Sources        []cliproxy.Citation
	SearchRequests int
}

type Grounder interface {
	Ground(ctx context.Context, query string) (Result, error)
}

func (r Result) Searched() bool {
	return r.SearchRequests > 0 && strings.TrimSpace(r.Brief) != ""
}

// Normalized는 presentation boundary에서 구조 검증할 후보 수만 제한한다.
func (r Result) Normalized() Result {
	out := Result{
		Brief:          strings.TrimSpace(r.Brief),
		SearchRequests: max(r.SearchRequests, 0),
	}

	seen := make(map[string]struct{}, len(r.Sources))

	for _, source := range r.Sources {
		sourceURL := strings.TrimSpace(source.URL)
		if !ValidSourceURL(sourceURL) {
			continue
		}

		key := strings.ToLower(sourceURL)
		if _, exists := seen[key]; exists {
			continue
		}

		seen[key] = struct{}{}

		out.Sources = append(out.Sources, cliproxy.Citation{Title: NormalizeSourceTitle(source.Title, sourceURL), URL: sourceURL})

		if len(out.Sources) == MaxSources {
			break
		}
	}

	return out
}

func ValidSourceURL(sourceURL string) bool {
	if sourceURL == "" || len(sourceURL) > MaxSourceURLBytes || strings.ContainsAny(sourceURL, "\r\n\t") {
		return false
	}

	parsed, err := url.ParseRequestURI(sourceURL)
	if err != nil || !strings.EqualFold(parsed.Scheme, "https") || parsed.Hostname() == "" || parsed.User != nil {
		return false
	}

	hostname := strings.TrimSuffix(strings.ToLower(parsed.Hostname()), ".")
	if hostname == "localhost" || strings.HasSuffix(hostname, ".localhost") || strings.HasSuffix(hostname, ".local") {
		return false
	}

	if address := net.ParseIP(hostname); address != nil && (address.IsLoopback() || address.IsPrivate() || address.IsLinkLocalUnicast() || address.IsUnspecified() || address.IsMulticast()) {
		return false
	}

	return true
}

func NormalizeSourceTitle(title, sourceURL string) string {
	title = strings.Join(strings.FieldsFunc(title, func(char rune) bool {
		return unicode.IsSpace(char) || unicode.IsControl(char) || unicode.Is(unicode.Bidi_Control, char)
	}), " ")
	if title != "" && len(title) <= MaxSourceTitleBytes {
		return title
	}

	parsed, err := url.Parse(sourceURL)
	if err != nil || strings.TrimSpace(parsed.Hostname()) == "" {
		return "Source"
	}

	return strings.TrimPrefix(strings.ToLower(parsed.Hostname()), "www.")
}
