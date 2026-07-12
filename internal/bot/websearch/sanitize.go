package websearch

import (
	"errors"
	"fmt"
	"io"
	"net"
	"net/netip"
	"net/url"
	"strings"
	"unicode/utf8"

	sharedjson "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/netguard"
	"github.com/park285/shared-go/pkg/outputguard"
	promptguard "github.com/park285/shared-go/pkg/promptguard"
)

var blockedResearchIPPrefixes = []netip.Prefix{
	netip.MustParsePrefix("0.0.0.0/8"),
	netip.MustParsePrefix("100.64.0.0/10"),
	netip.MustParsePrefix("192.0.0.0/24"),
	netip.MustParsePrefix("192.0.2.0/24"),
	netip.MustParsePrefix("198.18.0.0/15"),
	netip.MustParsePrefix("198.51.100.0/24"),
	netip.MustParsePrefix("203.0.113.0/24"),
	netip.MustParsePrefix("240.0.0.0/4"),
	netip.MustParsePrefix("64:ff9b::/96"),
	netip.MustParsePrefix("2001:2::/48"),
	netip.MustParsePrefix("2001:db8::/32"),
}

func (p *Pipeline) sanitize(raw string, protected []string) (string, int, int, error) {
	if len(raw) > MaxEncodedResultBytes {
		return "", 0, 0, ErrInvalidOutput
	}

	if err := p.outputGuard.Validate(outputguard.CheckRequest{Text: raw, ProtectedTexts: protected}); err != nil {
		return "", 0, 0, ErrOutputBlocked
	}

	result, err := decodeResearchResult(raw)
	if err != nil || !validResearchShape(result) {
		return "", 0, 0, ErrInvalidOutput
	}

	for i := range result.Queries {
		result.Queries[i] = strings.TrimSpace(result.Queries[i])
		if !validText(result.Queries[i], MaxQueryRunes) {
			return "", 0, 0, ErrInvalidOutput
		}

		if guardErr := checkResearchText(p.guard, result.Queries[i]); guardErr != nil {
			return "", 0, 0, fmt.Errorf("check research query: %w", guardErr)
		}
	}

	safeSources := make([]Source, 0, len(result.Sources))
	rejected := 0

	for i := range result.Sources {
		source, sourceErr := sanitizeSource(p.guard, result.Sources[i])
		if errors.Is(sourceErr, ErrGuardUnavailable) {
			return "", 0, rejected, fmt.Errorf("sanitize research source %d: %w", i, sourceErr)
		}

		if sourceErr != nil {
			rejected++
			continue
		}

		safeSources = append(safeSources, source)
	}

	if len(safeSources) == 0 {
		return "", 0, rejected, ErrNoSafeSources
	}

	result.Sources = safeSources

	encoded, err := sharedjson.Marshal(result)

	if err != nil || len(encoded) > MaxEncodedResultBytes {
		return "", 0, rejected, ErrInvalidOutput
	}

	if err := checkResearchText(p.guard, string(encoded)); err != nil {
		return "", 0, rejected, fmt.Errorf("check aggregate research result: %w", err)
	}

	return string(encoded), len(safeSources), rejected, nil
}

func decodeResearchResult(raw string) (ResearchResult, error) {
	decoder := sharedjson.NewDecoder(strings.NewReader(raw))
	decoder.DisallowUnknownFields()

	var result ResearchResult

	if err := decoder.Decode(&result); err != nil {
		return ResearchResult{}, fmt.Errorf("decode research result: %w", err)
	}

	if err := decoder.Decode(&struct{}{}); !errors.Is(err, io.EOF) {
		return ResearchResult{}, ErrInvalidOutput
	}

	return result, nil
}

func validResearchShape(result ResearchResult) bool {
	return result.SchemaVersion == SchemaVersion && len(result.Queries) <= MaxQueries && len(result.Sources) <= MaxSources
}

func sanitizeSource(guard Guard, source Source) (Source, error) {
	source.Title = strings.TrimSpace(source.Title)
	source.URL = strings.TrimSpace(source.URL)
	source.Excerpt = strings.TrimSpace(source.Excerpt)

	if !validText(source.Title, MaxTitleRunes) || !validText(source.URL, MaxURLRunes) || !validText(source.Excerpt, MaxExcerptRunes) {
		return Source{}, ErrUnsafeResult
	}

	if !validPublicHTTPSURL(source.URL) {
		return Source{}, ErrUnsafeResult
	}

	for _, value := range []string{source.Title, source.URL, source.Excerpt} {
		if err := checkResearchText(guard, value); err != nil {
			return Source{}, fmt.Errorf("check research source field: %w", err)
		}
	}

	return source, nil
}

func validText(value string, maxRunes int) bool {
	return value != "" && utf8.RuneCountInString(value) <= maxRunes
}

func validPublicHTTPSURL(raw string) bool {
	target, err := url.Parse(raw)
	if err != nil || !validResearchURLTarget(target) {
		return false
	}

	return validPublicResearchHost(target.Hostname())
}

func validResearchURLTarget(target *url.URL) bool {
	if target == nil || target.Scheme != "https" || target.Opaque != "" || target.Hostname() == "" || target.User != nil {
		return false
	}

	if target.Fragment != "" || target.RawFragment != "" {
		return false
	}

	port := target.Port()

	return port == "" || port == "443"
}

func validPublicResearchHost(rawHost string) bool {
	host := strings.TrimSuffix(strings.ToLower(rawHost), ".")
	if blockedResearchHostname(host) {
		return false
	}

	if ip := net.ParseIP(host); ip != nil {
		return !blockedResearchIP(ip)
	}

	return !strings.Contains(host, "%") && strings.Contains(host, ".") && !looksLikeNonCanonicalIPv4(host)
}

func blockedResearchHostname(host string) bool {
	for _, suffix := range []string{"localhost", "local", "internal", "lan", "home", "test", "invalid"} {
		if host == suffix || strings.HasSuffix(host, "."+suffix) {
			return true
		}
	}

	return false
}

func blockedResearchIP(ip net.IP) bool {
	if netguard.IsBlockedIP(ip) {
		return true
	}

	addr, ok := netip.AddrFromSlice(ip)
	if !ok {
		return true
	}

	addr = addr.Unmap()

	for _, prefix := range blockedResearchIPPrefixes {
		if prefix.Contains(addr) {
			return true
		}
	}

	return false
}

func looksLikeNonCanonicalIPv4(host string) bool {
	labels := strings.Split(strings.ToLower(host), ".")
	if len(labels) < 1 || len(labels) > 4 {
		return false
	}

	for _, label := range labels {
		if !numericIPv4Label(label) {
			return false
		}
	}

	return true
}

func numericIPv4Label(label string) bool {
	if label == "" {
		return false
	}

	if after, ok := strings.CutPrefix(label, "0x"); ok {
		label = after
		if label == "" {
			return false
		}

		for _, r := range label {
			if !strings.ContainsRune("0123456789abcdef", r) {
				return false
			}
		}

		return true
	}

	for _, r := range label {
		if r < '0' || r > '9' {
			return false
		}
	}

	return true
}

func checkResearchText(guard Guard, text string) error {
	if guard == nil {
		return ErrGuardUnavailable
	}

	_, err := guard.Check(promptguard.CheckRequest{
		Text: text, Source: promptguard.SourceWebSearchResult, Enforcement: promptguard.EnforcementPersistent,
	})
	if err == nil {
		return nil
	}

	if errors.Is(err, promptguard.ErrGuardUnavailable) {
		return ErrGuardUnavailable
	}

	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		return ErrUnsafeResult
	}

	return ErrGuardUnavailable
}
