package testutil

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"testing"
)

func DecodeJSONLogLines(tb testing.TB, text string) []map[string]any {
	tb.Helper()

	lines := strings.Split(strings.TrimSpace(text), "\n")
	entries := make([]map[string]any, 0, len(lines))

	for _, line := range lines {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}

		var entry map[string]any

		if err := jsonv2.Unmarshal([]byte(line), &entry); err != nil {
			tb.Fatalf("jsonv2.Unmarshal(log line) error = %v, line=%q", err, line)
		}

		entries = append(entries, entry)
	}

	return entries
}
