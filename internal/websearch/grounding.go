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

const (
	maxSourceHostnameBytes = 253
	maxSourceLabelBytes    = 63
)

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

	indexByKey := make(map[string]int, MaxSources)
	untitled := make([]bool, 0, MaxSources)

	for _, source := range r.Sources {
		sourceURL := strings.TrimSpace(source.URL)
		if !ValidSourceURL(sourceURL) {
			continue
		}

		title, displayable := cleanSourceTitle(source.Title)
		key := strings.ToLower(sourceURL)

		if index, exists := indexByKey[key]; exists {
			if untitled[index] && displayable {
				out.Sources[index].Title = title
				untitled[index] = false
			}

			continue
		}

		if len(out.Sources) == MaxSources {
			continue
		}

		untitled = append(untitled, title == "")
		indexByKey[key] = len(out.Sources)
		out.Sources = append(out.Sources, ai.Citation{Title: NormalizeSourceTitle(source.Title, sourceURL), URL: sourceURL})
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

	if address, parseErr := netip.ParseAddr(hostname); parseErr == nil {
		return !unsafeSourceAddress(address)
	}

	return validSourceHostname(hostname)
}

func validSourceHostname(hostname string) bool {
	if len(hostname) > maxSourceHostnameBytes {
		return false
	}

	for label := range strings.SplitSeq(hostname, ".") {
		if label == "" || len(label) > maxSourceLabelBytes || label[0] == '-' || label[len(label)-1] == '-' {
			return false
		}

		for i := range len(label) {
			char := label[i]
			if (char < 'a' || char > 'z') && (char < '0' || char > '9') && char != '-' {
				return false
			}
		}
	}

	return true
}

func unsafeSourceAddress(address netip.Addr) bool {
	if address.Zone() != "" {
		return true
	}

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
	if cleaned, displayable := cleanSourceTitle(title); displayable {
		return cleaned
	}

	parsed, err := url.Parse(sourceURL)
	if err != nil || strings.TrimSpace(parsed.Hostname()) == "" {
		return "Source"
	}

	return strings.TrimPrefix(strings.ToLower(parsed.Hostname()), "www.")
}

func cleanSourceTitle(raw string) (title string, displayable bool) {
	title = strings.Join(strings.FieldsFunc(raw, func(char rune) bool {
		return unicode.IsSpace(char) || unicode.IsControl(char) || unicode.Is(unicode.Bidi_Control, char)
	}), " ")

	return title, title != "" && len(title) <= MaxSourceTitleBytes
}
