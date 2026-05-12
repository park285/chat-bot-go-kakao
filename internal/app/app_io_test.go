package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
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
	if err := jsonx.Unmarshal(recorder.Body.Bytes(), &payload); err != nil {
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

func TestValkeyAddressAndServerName(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name           string
		host           string
		wantAddr       string
		wantServerName string
	}{
		{name: "hostname default port", host: "valkey", wantAddr: "valkey:6379", wantServerName: "valkey"},
		{name: "hostname explicit port", host: "valkey:6380", wantAddr: "valkey:6380", wantServerName: "valkey"},
		{name: "ipv4 default port", host: "127.0.0.1", wantAddr: "127.0.0.1:6379", wantServerName: "127.0.0.1"},
		{name: "ipv6 default port", host: "[::1]", wantAddr: "[::1]:6379", wantServerName: "::1"},
		{name: "ipv6 explicit port", host: "[::1]:6380", wantAddr: "[::1]:6380", wantServerName: "::1"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			gotAddr, gotServerName, err := valkeyAddressAndServerName(tt.host)
			if err != nil {
				t.Fatalf("valkeyAddressAndServerName(%q) error = %v", tt.host, err)
			}
			if gotAddr != tt.wantAddr || gotServerName != tt.wantServerName {
				t.Fatalf("valkeyAddressAndServerName(%q) = (%q, %q), want (%q, %q)", tt.host, gotAddr, gotServerName, tt.wantAddr, tt.wantServerName)
			}
		})
	}
}

func TestNewLoggerAndClose(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()

	logger, closer, err := newLogger(slog.LevelWarn, "text", dir, "test.log")
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}

	if logger == nil || closer == nil {
		t.Fatalf("logger=%v closer=%v", logger, closer)
	}

	logger.Warn("test_init")

	if _, err := os.Stat(filepath.Join(dir, "test.log")); err != nil {
		t.Fatalf("log file stat error = %v", err)
	}

	if err := closer.Close(); err != nil {
		t.Fatalf("closer.Close() error = %v", err)
	}
}

func TestNewLoggerUsesKSTTimestamp(t *testing.T) {
	prevLocal := time.Local

	time.Local = time.UTC

	t.Cleanup(func() {
		time.Local = prevLocal
	})

	dir := t.TempDir()

	logger, closer, err := newLogger(slog.LevelInfo, "text", dir, "kst.log")
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}

	logger.Info("kst_check")

	closeErr := closer.Close()
	if closeErr != nil {
		t.Fatalf("closer.Close() error = %v", closeErr)
	}

	logPath := filepath.Join(dir, "kst.log")

	// #nosec G304 -- test reads a temp file created by this test.
	data, err := os.ReadFile(logPath)
	if err != nil {
		t.Fatalf("os.ReadFile() error = %v", err)
	}

	got := string(data)
	if !strings.Contains(got, "+09:00") {
		t.Fatalf("log timestamp = %q, want KST offset +09:00", got)
	}
}
