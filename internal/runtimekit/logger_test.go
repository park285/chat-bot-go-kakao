package runtimekit

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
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

	logger.Info("rotation_probe")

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
