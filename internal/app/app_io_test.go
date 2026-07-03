package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func TestWriteJSON(t *testing.T) {
	t.Parallel()

	recorder := httptest.NewRecorder()
	writeJSON(recorder, http.StatusCreated, map[string]any{"status": "ok", "count": 3})

	if got := recorder.Code; got != http.StatusCreated {
		t.Fatalf("writeJSON() status = %d, want %d", got, http.StatusCreated)
	}

	if got := recorder.Header().Get("Content-Type"); got != "application/json" {
		t.Fatalf("writeJSON() content-type = %q, want %q", got, "application/json")
	}

	var payload map[string]any

	if err := json.Unmarshal(recorder.Body.Bytes(), &payload); err != nil {
		t.Fatalf("json.Unmarshal() error = %v", err)
	}

	if got := payload["status"]; got != "ok" {
		t.Fatalf("writeJSON() payload status = %#v, want %q", got, "ok")
	}
}

func TestNewValkeyClientRejectsInvalidURL(t *testing.T) {
	t.Parallel()

	_, err := newValkeyClient("://bad", true)
	if err == nil || !strings.Contains(err.Error(), "parse valkey url") {
		t.Fatalf("newValkeyClient() error = %v", err)
	}
}

func TestNewLoggerAndClose(t *testing.T) {
	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	dir := t.TempDir()

	logger, closer, err := newLogger(slog.LevelWarn, "text", dir, "test.log", testLogRotation())
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}

	if logger == nil || closer == nil {
		t.Fatalf("logger=%v closer=%v", logger, closer)
	}

	if slog.Default() != logger {
		t.Fatal("slog.Default() was not replaced with app logger")
	}

	logger.Warn("test_init")

	if _, err := os.Stat(filepath.Join(dir, "test.log")); err != nil {
		t.Fatalf("log file stat error = %v", err)
	}

	if err := closer.Close(); err != nil {
		t.Fatalf("closer.Close() error = %v", err)
	}
}

func testLogRotation() runtimekit.LogRotation {
	return runtimekit.LogRotation{MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30, Compress: true}
}
