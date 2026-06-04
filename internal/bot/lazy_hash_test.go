package bot

import (
	"bytes"
	"log/slog"
	"testing"
)

func TestLazyHashLogValueMatchesHashForLog(t *testing.T) {
	t.Parallel()

	const input = "  안녕\n주민번호는  1234 "

	if got, want := lazyHash(input).LogValue().String(), hashForLog(input); got != want {
		t.Fatalf("LogValue() = %q, want %q", got, want)
	}

	if got := lazyHash("   ").LogValue().String(); got != "" {
		t.Fatalf("LogValue(blank) = %q, want empty", got)
	}
}

func TestLazyHashResolvesThroughHandler(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))

	logger.Info("hash_probe", slog.Any("question_hash", lazyHash("hello")))

	entries := logEntries(t, &buf)
	if len(entries) != 1 || entries[0]["question_hash"] != hashForLog("hello") {
		t.Fatalf("entries = %#v, want resolved question_hash", entries)
	}
}
