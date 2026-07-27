package app

import (
	"bytes"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func captureDefaultLogger(t *testing.T) *bytes.Buffer {
	t.Helper()

	var buf bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(&buf, nil)))

	t.Cleanup(func() { slog.SetDefault(previous) })

	return &buf
}

func requireLogEvent(t *testing.T, buf *bytes.Buffer, event, level string) map[string]any {
	t.Helper()

	for _, entry := range testutil.DecodeJSONLogLines(t, buf.String()) {
		if entry["msg"] != event {
			continue
		}

		if entry["level"] != level {
			t.Fatalf("level = %#v, want %s for %s", entry["level"], level, event)
		}

		return entry
	}

	t.Fatalf("event %q not logged; log=%q", event, buf.String())

	return nil
}

func TestLoadLawPromptsReadFailureLogsWarn(t *testing.T) {
	t.Chdir(t.TempDir())

	buf := captureDefaultLogger(t)

	bundle := loadLawPrompts()
	if strings.TrimSpace(bundle.system) != "" {
		t.Fatalf("bundle = %#v, want empty on read failure", bundle)
	}

	entry := requireLogEvent(t, buf, "law_prompts_read_failed", "WARN")
	if entry["error"] == nil || entry["error"] == "" {
		t.Fatalf("error attr = %#v, want non-empty", entry["error"])
	}
}

func TestLoadLawPromptsParseFailureLogsWarn(t *testing.T) {
	dir := t.TempDir()

	if err := os.MkdirAll(filepath.Join(dir, "configs"), 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	if err := os.WriteFile(filepath.Join(dir, "configs", "prompts.law.yml"), []byte("law: ["), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	t.Chdir(dir)

	buf := captureDefaultLogger(t)

	bundle := loadLawPrompts()
	if strings.TrimSpace(bundle.system) != "" {
		t.Fatalf("bundle = %#v, want empty on parse failure", bundle)
	}

	entry := requireLogEvent(t, buf, "law_prompts_parse_failed", "WARN")
	if entry["error"] == nil || entry["error"] == "" {
		t.Fatalf("error attr = %#v, want non-empty", entry["error"])
	}
}
