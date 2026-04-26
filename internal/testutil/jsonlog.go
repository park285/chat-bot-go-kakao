package testutil

import (
	"strings"
	"testing"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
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
		if err := jsonx.Unmarshal([]byte(line), &entry); err != nil {
			tb.Fatalf("json.Unmarshal(log line) error = %v, line=%q", err, line)
		}

		entries = append(entries, entry)
	}

	return entries
}
