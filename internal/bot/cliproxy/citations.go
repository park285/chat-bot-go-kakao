package cliproxy

import (
	"net"
	"net/netip"
	"net/url"
	"regexp"
	"strings"

	"github.com/openai/openai-go/v3/responses"
)

var unsafeCitationIPPrefixes = []netip.Prefix{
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

var completionHTTPSURLPattern = regexp.MustCompile(`https://[^\s<>"\]\)]+`)

const (
	maxCompletionCitations        = 8
	maxCitationURLBytes           = 2048
	responseAnnotationURLCitation = "url_citation"
	responseOutputContentTypeText = "output_text"
	responseOutputItemTypeMessage = "message"
)

func extractResponseCitations(items []responses.ResponseOutputItemUnion) CitationMetadata {
	citations := CitationMetadata{}
	seen := make(map[string]struct{}, maxCompletionCitations)

	for i := range items {
		item := &items[i]
		if item.Type != responseOutputItemTypeMessage {
			continue
		}

		for j := range item.Content {
			content := &item.Content[j]
			if content.Type != responseOutputContentTypeText {
				continue
			}

			for k := range content.Annotations {
				annotation := &content.Annotations[k]
				if annotation.Type != responseAnnotationURLCitation {
					continue
				}

				citation, key, ok := normalizeCitationURL(annotation.URL)
				if !ok {
					continue
				}

				if _, exists := seen[key]; exists {
					continue
				}

				seen[key] = struct{}{}
				citations.URLs[citations.Count] = citation
				citations.Count++

				if citations.Count == maxCompletionCitations {
					return citations
				}
			}
		}
	}

	return citations
}

func normalizeCitationURL(raw string) (string, string, bool) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" || len(trimmed) > maxCitationURLBytes {
		return "", "", false
	}

	parsed, err := url.ParseRequestURI(trimmed)
	if err != nil || !strings.EqualFold(parsed.Scheme, "https") || parsed.User != nil {
		return "", "", false
	}

	hostname := strings.TrimSuffix(strings.ToLower(parsed.Hostname()), ".")
	if !validCitationHostname(hostname) {
		return "", "", false
	}

	if ip := net.ParseIP(hostname); ip != nil && unsafeCitationIP(ip) {
		return "", "", false
	}

	normalized := *parsed

	normalized.Scheme = "https"
	normalized.Host = strings.ToLower(parsed.Host)

	return trimmed, normalized.String(), true
}

func stripOpenAITrackingParams(text string) string {
	return completionHTTPSURLPattern.ReplaceAllStringFunc(text, stripOpenAITrackingParam)
}

func stripOpenAITrackingParam(raw string) string {
	parsed, err := url.Parse(raw)
	if err != nil || parsed.Scheme != "https" || parsed.Host == "" || parsed.RawQuery == "" {
		return raw
	}

	queryStart := strings.IndexByte(raw, '?')
	if queryStart < 0 {
		return raw
	}

	queryEnd := len(raw)
	if fragmentOffset := strings.IndexByte(raw[queryStart+1:], '#'); fragmentOffset >= 0 {
		queryEnd = queryStart + 1 + fragmentOffset
	}

	pairs := strings.Split(raw[queryStart+1:queryEnd], "&")
	kept := make([]string, 0, len(pairs))
	removed := false

	for _, pair := range pairs {
		rawKey, rawValue, hasValue := strings.Cut(pair, "=")
		key, keyErr := url.QueryUnescape(rawKey)
		value, valueErr := url.QueryUnescape(rawValue)

		if hasValue && keyErr == nil && valueErr == nil && key == "utm_source" &&
			strings.EqualFold(strings.TrimSpace(value), "openai") {
			removed = true

			continue
		}

		kept = append(kept, pair)
	}

	if !removed {
		return raw
	}

	if len(kept) == 0 {
		return raw[:queryStart] + raw[queryEnd:]
	}

	return raw[:queryStart+1] + strings.Join(kept, "&") + raw[queryEnd:]
}

func validCitationHostname(hostname string) bool {
	if hostname == "" || len(hostname) > 253 || hostname == "localhost" || strings.HasSuffix(hostname, ".localhost") {
		return false
	}

	if net.ParseIP(hostname) != nil {
		return true
	}

	for label := range strings.SplitSeq(hostname, ".") {
		if len(label) == 0 || len(label) > 63 || label[0] == '-' || label[len(label)-1] == '-' {
			return false
		}

		for _, char := range label {
			if (char < 'a' || char > 'z') && (char < '0' || char > '9') && char != '-' {
				return false
			}
		}
	}

	return true
}

func unsafeCitationIP(ip net.IP) bool {
	addr, ok := netip.AddrFromSlice(ip)
	if !ok {
		return true
	}

	addr = addr.Unmap()
	if !addr.IsGlobalUnicast() {
		return true
	}

	for _, prefix := range unsafeCitationIPPrefixes {
		if prefix.Contains(addr) {
			return true
		}
	}

	return false
}
