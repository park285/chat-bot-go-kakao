package response

import (
	"cmp"
	"fmt"
	"maps"
	"net/url"
	"regexp"
	"slices"
	"strings"
	"unicode/utf8"
)

const maxSourceLabelRunes = 40

var (
	markdownCitationPattern = regexp.MustCompile(`\[([^\]]+)\]\((https://[^)\s]+)\)`)
	plainCitationPattern    = regexp.MustCompile(`(?i)\b(?:www\.)?[a-z0-9](?:[a-z0-9.-]{0,251}[a-z0-9])?\(\s*(https://[^)\s]+)\s*\)`)
	inlineHTTPURLPattern    = regexp.MustCompile(`(?i)https?://\S+`)
)

func compactCitationLinks(body string, sources []Source) string {
	if strings.TrimSpace(body) == "" || len(sources) == 0 {
		return body
	}

	_, indices := compactSources(sources)
	if len(indices) == 0 {
		return body
	}

	body = replaceCitationPattern(body, markdownCitationPattern, 2, indices)
	body = replaceCitationPattern(body, plainCitationPattern, 1, indices)

	urls := slices.Collect(maps.Keys(indices))

	slices.SortFunc(urls, func(a, b string) int {
		if byLen := cmp.Compare(len(b), len(a)); byLen != 0 {
			return byLen
		}

		return cmp.Compare(a, b)
	})

	for _, sourceURL := range urls {
		body = strings.ReplaceAll(body, sourceURL, fmt.Sprintf("[%d]", indices[sourceURL]))
	}

	return body
}

func compactSources(sources []Source) ([]string, map[string]int) {
	labels := make([]string, 0, len(sources))
	indices := make(map[string]int, len(sources))
	seenLabels := make(map[string]int, len(sources))

	for _, source := range sources {
		sourceURL := strings.TrimSpace(source.URL)
		label := formatSourceLabel(source)

		if label == "" || sourceURL == "" {
			continue
		}

		key := strings.ToLower(label)
		index, exists := seenLabels[key]

		if !exists {
			labels = append(labels, label)
			index = len(labels)
			seenLabels[key] = index
		}

		if _, recorded := indices[sourceURL]; !recorded {
			indices[sourceURL] = index
		}
	}

	return labels, indices
}

func formatSourceLabel(source Source) string {
	title := strings.Join(strings.Fields(source.Title), " ")
	if title == "" {
		return ""
	}

	if looksLikeHTTPURL(title) {
		if host := cmp.Or(sourceHostname(title), sourceHostname(source.URL)); host != "" {
			title = host
		}
	} else if inlineHTTPURLPattern.MatchString(title) {
		stripped := strings.Join(strings.Fields(inlineHTTPURLPattern.ReplaceAllString(title, " ")), " ")

		title = strings.Trim(stripped, " -–—·:()[]")
		if title == "" {
			title = cmp.Or(sourceHostname(source.Title), sourceHostname(source.URL))
		}
	}

	if utf8.RuneCountInString(title) > maxSourceLabelRunes {
		runes := []rune(title)

		title = strings.TrimSpace(string(runes[:maxSourceLabelRunes])) + "…"
	}

	return markdownLinkText(title)
}

func looksLikeHTTPURL(value string) bool {
	lower := strings.ToLower(strings.TrimSpace(value))

	return strings.HasPrefix(lower, "https://") || strings.HasPrefix(lower, "http://")
}

func sourceHostname(rawURL string) string {
	parsed, err := url.Parse(strings.TrimSpace(rawURL))
	if err != nil {
		return ""
	}

	host := strings.TrimSuffix(strings.ToLower(strings.TrimSpace(parsed.Hostname())), ".")

	return strings.TrimPrefix(host, "www.")
}

func replaceCitationPattern(body string, pattern *regexp.Regexp, urlGroup int, indices map[string]int) string {
	return pattern.ReplaceAllStringFunc(body, func(match string) string {
		parts := pattern.FindStringSubmatch(match)
		if len(parts) <= urlGroup {
			return match
		}

		index, ok := indices[strings.TrimSpace(parts[urlGroup])]
		if !ok {
			return match
		}

		return fmt.Sprintf("[%d]", index)
	})
}
