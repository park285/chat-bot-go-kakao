package image

import (
	"bytes"
	"encoding/json"
	"errors"
	"testing"
)

func logEntries(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	lines := bytes.Split(bytes.TrimSpace(buf.Bytes()), []byte("\n"))
	if len(lines) == 1 && len(lines[0]) == 0 {
		return nil
	}

	entries := make([]map[string]any, 0, len(lines))
	for _, line := range lines {
		var entry map[string]any
		if err := json.Unmarshal(line, &entry); err != nil {
			t.Fatalf("decode log entry %q: %v", string(line), err)
		}
		entries = append(entries, entry)
	}

	return entries
}

func mustStorePendingImage(t *testing.T, h *imageControllerHarness, prompt string, meta *MessageMeta) {
	t.Helper()

	if err := h.pending.Store(t.Context(), prompt, meta); err != nil {
		t.Fatalf("pending.Store() error = %v", err)
	}
}

var errGuardBlocked = errors.New("blocked")
