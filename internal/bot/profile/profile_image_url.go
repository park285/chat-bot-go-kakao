package profile

import (
	"strings"
)

func profileImageDownloadCandidates(rawURL string) []string {
	trimmed := strings.TrimSpace(rawURL)
	if trimmed == "" {
		return nil
	}

	return []string{trimmed}
}
