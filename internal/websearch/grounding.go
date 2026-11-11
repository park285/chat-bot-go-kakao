// Package websearch는 답변 생성 전에 외부 검색 근거를 만드는 grounding 계약을 정의한다.
package websearch

import (
	"context"
	"net/netip"
	"net/url"
	"strings"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const MaxSources = 4

const (
	MaxSourceURLBytes   = 2048
	MaxSourceTitleBytes = 256
)

// unsafeSourcePrefixes는 global unicast이지만 공개 출처로 볼 수 없는 사설·공유·문서·벤치마크·예약 대역이다.
var unsafeSourcePrefixes = []netip.Prefix{
	netip.MustParsePrefix("0.0.0.0/8"),
	netip.MustParsePrefix("10.0.0.0/8"),
	netip.MustParsePrefix("100.64.0.0/10"),
	netip.MustParsePrefix("127.0.0.0/8"),
	netip.MustParsePrefix("169.254.0.0/16"),
	netip.MustParsePrefix("172.16.0.0/12"),
	netip.MustParsePrefix("192.0.0.0/24"),
	netip.MustParsePrefix("192.0.2.0/24"),
	netip.MustParsePrefix("192.88.99.0/24"),
	netip.MustParsePrefix("192.168.0.0/16"),
	netip.MustParsePrefix("198.18.0.0/15"),
	netip.MustParsePrefix("198.51.100.0/24"),
	netip.MustParsePrefix("203.0.113.0/24"),
	netip.MustParsePrefix("224.0.0.0/4"),
	netip.MustParsePrefix("240.0.0.0/4"),
	netip.MustParsePrefix("64:ff9b:1::/48"),
	netip.MustParsePrefix("100::/64"),
	netip.MustParsePrefix("2001::/23"),
	netip.MustParsePrefix("2001:db8::/32"),
	netip.MustParsePrefix("fc00::/7"),
	netip.MustParsePrefix("fe80::/10"),
	netip.MustParsePrefix("ff00::/8"),
}

const (
	GroundingStatusSucceeded = "succeeded"
	GroundingStatusNoSearch  = "no_search"
	GroundingStatusFailed    = "failed"
)

// Result는 한 번의 grounding 호출이 만든 근거 요약과 출처다. Brief는 untrusted 데이터로 취급한다.
type Result struct {
	Brief          string
	Sources        []ai.Citation
	SearchRequests int
}

type Grounder interface {
	Ground(ctx context.Context, query string) (Result, error)
}

func (r Result) Searched() bool {
	return r.SearchRequests > 0 && strings.TrimSpace(r.Brief) != ""
}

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

		out.Sources = append(out.Sources, ai.Citation{Title: NormalizeSourceTitle(source.Title, sourceURL), URL: sourceURL})

		if len(out.Sources) == MaxSources {
			break
		}
	}

	return out
}

// ValidSourceURL은 모든 공급자의 출처 정규화와 답변 표시 경계가 함께 쓰는 유일한 출처 URL 안전성 규칙이다.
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

	if address, parseErr := netip.ParseAddr(hostname); parseErr == nil && unsafeSourceAddress(address) {
		return false
	}

	return true
}

func unsafeSourceAddress(address netip.Addr) bool {
	address = address.Unmap()
	if !address.IsGlobalUnicast() {
		return true
	}

	for _, prefix := range unsafeSourcePrefixes {
		if prefix.Contains(address) {
			return true
		}
	}

	return false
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
