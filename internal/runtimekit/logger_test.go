package runtimekit

import (
	"bufio"
	jsonv2 "encoding/json/v2"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"go.opentelemetry.io/otel/trace"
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

	traceID, err := trace.TraceIDFromHex("1234567890abcdef1234567890abcdef")
	if err != nil {
		t.Fatal(err)
	}

	spanID, err := trace.SpanIDFromHex("1234567890abcdef")
	if err != nil {
		t.Fatal(err)
	}

	ctx := trace.ContextWithSpanContext(t.Context(), trace.NewSpanContext(trace.SpanContextConfig{
		TraceID: traceID, SpanID: spanID, TraceFlags: trace.FlagsSampled,
	}))
	logger.InfoContext(ctx, "rotation_probe")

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

	if !strings.Contains(string(data), traceID.String()) || !strings.Contains(string(data), spanID.String()) {
		t.Fatal("request trace correlation is missing from the runtime log")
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

	logger.Info("format_probe", slog.String("token", "private-value"))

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
