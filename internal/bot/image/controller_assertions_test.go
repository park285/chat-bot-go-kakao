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

func assertSingleImageReply(t *testing.T, got []string, want string) {
	t.Helper()

	if len(got) != 1 || got[0] != want {
		t.Fatalf("replies = %#v, want single reply %q", got, want)
	}
}

func assertNoImageReplies(t *testing.T, got []string) {
	t.Helper()

	if len(got) != 0 {
		t.Fatalf("replies = %#v, want no replies", got)
	}
}

func assertSingleAnswerCall(t *testing.T, h *imageControllerHarness, prompt, data, mimeType string) imageAnswerCall {
	t.Helper()

	calls := h.answer.snapshotCalls()
	if len(calls) != 1 {
		t.Fatalf("answer calls = %#v, want exactly one", calls)
	}

	call := calls[0]
	if call.prompt != prompt || string(call.data) != data || call.mimeType != mimeType {
		t.Fatalf("answer call = %#v, want prompt=%q data=%q mime=%q", call, prompt, data, mimeType)
	}

	return call
}
