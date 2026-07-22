package response

import (
	"fmt"
	"regexp"
	"strings"
)

var (
	markdownCitationPattern = regexp.MustCompile(`\[([^\]]+)\]\((https://[^)\s]+)\)`)
	plainCitationPattern    = regexp.MustCompile(`(?i)\b(?:www\.)?[a-z0-9](?:[a-z0-9.-]{0,251}[a-z0-9])?\(\s*(https://[^)\s]+)\s*\)`)
)

func compactCitationLinks(body string, sources []Source) string {
	if strings.TrimSpace(body) == "" || len(sources) == 0 {
		return body
	}

	indices := make(map[string]int, len(sources))
	for i, source := range sources {
		if sourceURL := strings.TrimSpace(source.URL); sourceURL != "" {
			indices[sourceURL] = i + 1
		}
	}

	body = replaceCitationPattern(body, markdownCitationPattern, 2, indices)
	body = replaceCitationPattern(body, plainCitationPattern, 1, indices)

	for sourceURL, index := range indices {
		body = strings.ReplaceAll(body, sourceURL, fmt.Sprintf("[%d]", index))
	}

	return body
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
