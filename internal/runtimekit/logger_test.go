package runtimekit

import (
	"bufio"
	jsonv2 "encoding/json/v2"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestNewLoggerRejectsZeroRotation(t *testing.T) {
	t.Parallel()

	_, _, err := NewLogger(slog.LevelInfo, "json", t.TempDir(), "reject.log", LogRotation{})
	if err == nil || !strings.Contains(err.Error(), "invalid log config") {
		t.Fatalf("NewLogger() error = %v, want invalid log config", err)
	}
}

func TestNewLoggerWritesFileWithRotationApplied(t *testing.T) {
	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	dir := t.TempDir()

	logger, closer, err := NewLogger(slog.LevelInfo, "json", dir, "rotate.log", LogRotation{
		MaxSizeMB:  5,
		MaxBackups: 5,
		MaxAgeDays: 30,
		Compress:   true,
	})
	if err != nil {
		t.Fatalf("NewLogger() error = %v", err)
	}

	if slog.Default() != logger {
		t.Fatal("slog.Default() was not replaced with file logger")
	}

	logger.InfoContext(t.Context(), "rotation_probe")

	if closer != nil {
		if closeErr := closer.Close(); closeErr != nil {
			t.Fatalf("closer.Close() error = %v", closeErr)
		}
	}

	data, err := os.ReadFile(filepath.Join(dir, "rotate.log")) // #nosec G304 -- 테스트가 만든 임시 파일 읽기.
	if err != nil {
		t.Fatalf("os.ReadFile() error = %v", err)
	}

	if !strings.Contains(string(data), "rotation_probe") {
		t.Fatalf("log file missing rotation_probe: %q", string(data))
	}
}

func TestNewLoggerHonorsConfiguredFormat(t *testing.T) {
	t.Run("json", func(t *testing.T) {
		assertLoggerFormat(t, "json")
	})

	t.Run("text rejected", func(t *testing.T) {
		dir := t.TempDir()
		rotation := LogRotation{MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30, Compress: true}

		if _, _, err := NewLogger(slog.LevelInfo, "text", dir, "format.log", rotation); err == nil {
			t.Fatal("NewLogger(text) error = nil, want JSON-only rejection")
		}
	})
}

func assertLoggerFormat(t *testing.T, format string) {
	t.Helper()

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	dir := t.TempDir()
	rotation := LogRotation{MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30, Compress: true}

	logger, closer, err := NewLogger(slog.LevelInfo, format, dir, "format.log", rotation)
	if err != nil {
		t.Fatalf("NewLogger() error = %v", err)
	}

	logger.Info("format_probe",
		slog.String("token", "private-value"),
		slog.Any("iris_config", config.IrisConfig{IrisBotToken: "private-value", IrisWebhookToken: "private-value"}),
	)

	if closer == nil {
		t.Fatal("closer = nil, want non-nil for file-backed logger")
	}

	if closeErr := closer.Close(); closeErr != nil {
		t.Fatalf("closer.Close() error = %v", closeErr)
	}

	data, err := os.ReadFile(filepath.Join(dir, "format.log")) // #nosec G304 -- 테스트가 만든 임시 파일 읽기.
	if err != nil {
		t.Fatalf("os.ReadFile() error = %v", err)
	}

	contents := string(data)
	if strings.Contains(contents, "private-value") {
		t.Fatalf("sensitive token value was not masked: %q", contents)
	}

	assertLogEncoding(t, contents)

	if !strings.Contains(contents, "format_probe") {
		t.Fatalf("log file missing format_probe: %q", contents)
	}
}

func assertLogEncoding(t *testing.T, contents string) {
	t.Helper()

	scanner := bufio.NewScanner(strings.NewReader(contents))
	for scanner.Scan() {
		line := scanner.Bytes()

		var record map[string]any

		if jsonErr := jsonv2.Unmarshal(line, &record); jsonErr != nil {
			t.Fatalf("JSON log line is invalid: %q: %v", line, jsonErr)
		}
	}

	if err := scanner.Err(); err != nil {
		t.Fatalf("scan log file: %v", err)
	}
}

func TestNewLoggerRejectsUnknownFormat(t *testing.T) {
	_, _, err := NewLogger(slog.LevelInfo, "yaml", t.TempDir(), "invalid.log", LogRotation{
		MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30, Compress: true,
	})
	if err == nil || !strings.Contains(err.Error(), "invalid log format") {
		t.Fatalf("NewLogger() error = %v, want invalid log format", err)
	}
}

func TestNewLoggerPreservesPrivacyThroughBoundGroups(t *testing.T) {
	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	dir := t.TempDir()

	logger, closer, err := NewLogger(slog.LevelInfo, "json", dir, "privacy.log",
		LogRotation{MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30, Compress: true})
	if err != nil {
		t.Fatalf("NewLogger() = %v", err)
	}

	if closer == nil {
		t.Fatal("NewLogger() returned a nil file closer")
	}

	logger.With(slog.String("room", "synthetic-room-private")).WithGroup("delivery").Info("privacy_projection",
		slog.String("thread_id", "synthetic-thread-private"),
		slog.String("session_thread_id", "synthetic-session-private"),
		slog.String("request_id", "request-visible"),
		slog.GroupAttrs("families", slog.Int("count", 2)),
	)

	if closeErr := closer.Close(); closeErr != nil {
		t.Fatalf("Close() = %v", closeErr)
	}

	data, err := os.ReadFile(filepath.Join(dir, "privacy.log")) //nolint:gosec // 테스트가 소유한 임시 디렉터리의 고정 파일만 읽는다.
	if err != nil {
		t.Fatalf("ReadFile() = %v", err)
	}

	assertBoundGroupPrivacyLog(t, data)
}

func assertBoundGroupPrivacyLog(t *testing.T, data []byte) {
	t.Helper()

	for _, private := range []string{"synthetic-room-private", "synthetic-thread-private", "synthetic-session-private"} {
		if strings.Contains(string(data), private) {
			t.Fatal("logger exposed a canonical privacy identifier")
		}
	}

	var record struct {
		Message  string `json:"msg"`
		Delivery struct {
			RequestID string `json:"request_id"`
			Families  struct {
				Count int `json:"count"`
			} `json:"families"`
		} `json:"delivery"`
	}

	scanner := bufio.NewScanner(strings.NewReader(string(data)))
	for scanner.Scan() {
		if jsonErr := jsonv2.Unmarshal(scanner.Bytes(), &record); jsonErr != nil {
			t.Fatalf("decode privacy log: %v", jsonErr)
		}

		if record.Message != "privacy_projection" {
			continue
		}

		if record.Delivery.RequestID != "request-visible" || record.Delivery.Families.Count != 2 {
			t.Fatalf("logger dropped scalar projection: %+v", record)
		}

		return
	}

	if scanErr := scanner.Err(); scanErr != nil {
		t.Fatalf("scan privacy log: %v", scanErr)
	}

	t.Fatal("privacy projection record was not written")
}

func TestNewLoggerDefaultsBlankFilename(t *testing.T) {
	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	dir := t.TempDir()

	logger, closer, err := NewLogger(slog.LevelInfo, "json", dir, "\t", LogRotation{
		MaxSizeMB: 5, MaxBackups: 5, MaxAgeDays: 30,
	})
	if err != nil {
		t.Fatalf("NewLogger() = %v", err)
	}

	if closer == nil {
		t.Fatal("NewLogger() returned no closer for file logging")
	}

	logger.InfoContext(t.Context(), "default_output_probe")

	if closeErr := closer.Close(); closeErr != nil {
		t.Fatalf("Close() = %v", closeErr)
	}

	data, err := os.ReadFile(filepath.Join(dir, config.DefaultLogFile)) // #nosec G304 -- 테스트가 만든 임시 파일 읽기.
	if err != nil {
		t.Fatalf("ReadFile() = %v", err)
	}

	if !strings.Contains(string(data), "default_output_probe") {
		t.Fatalf("default log missing probe: %q", data)
	}
}
