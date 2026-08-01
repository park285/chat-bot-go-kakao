package main

import (
	"bytes"
	"errors"
	"io"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestReportAppRunFailureLogsErrorEvent(t *testing.T) {
	var buf bytes.Buffer

	closedDefault := &closedLogSink{}

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(closedDefault, nil)))

	t.Cleanup(func() { slog.SetDefault(previous) })

	reportAppRunFailure(&buf, errors.New("boom"))

	if closedDefault.writeCalls != 0 {
		t.Fatalf("closed default logger write calls = %d, want 0", closedDefault.writeCalls)
	}

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single app_run_failed entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "app_run_failed" {
		t.Fatalf("msg = %#v, want app_run_failed", entry["msg"])
	}

	if entry["level"] != "ERROR" {
		t.Fatalf("level = %#v, want ERROR", entry["level"])
	}

	if entry["error"] != "boom" {
		t.Fatalf("error = %#v, want boom", entry["error"])
	}
}

func TestReportAppRunFailureRedactsCredentials(t *testing.T) {
	const redactionMarker = "***REDACTED***"

	canaries := []string{"url-canary", "query-canary", "password-canary"}
	err := errors.New(
		"connect postgres://user:url-canary@example.test/db?token=query-canary password=password-canary",
	)

	var buf bytes.Buffer

	reportAppRunFailure(&buf, err)

	for index, canary := range canaries {
		if strings.Contains(buf.String(), canary) {
			t.Fatalf("app_run_failed output leaked credential canary at index %d", index)
		}
	}

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %d, want 1", len(entries))
	}

	safeError, ok := entries[0]["error"].(string)
	if !ok {
		t.Fatalf("error field type = %T, want string", entries[0]["error"])
	}

	if strings.Count(safeError, redactionMarker) < len(canaries) {
		t.Fatalf("error redaction marker count = %d, want at least %d", strings.Count(safeError, redactionMarker), len(canaries))
	}
}

func TestReportStartupFailureRedactsCredentialsOnEveryStage(t *testing.T) {
	const redactionMarker = "***REDACTED***"

	for _, stage := range []string{"load config", "build app"} {
		t.Run(stage, func(t *testing.T) {
			canaries := []string{"url-canary", "query-canary", "password-canary"}
			err := errors.New(
				"resolve postgres://user:url-canary@example.test/db?token=query-canary password=password-canary",
			)

			var buf bytes.Buffer

			reportStartupFailure(&buf, stage, err)

			for index, canary := range canaries {
				if strings.Contains(buf.String(), canary) {
					t.Fatalf("startup failure output leaked credential canary at index %d", index)
				}
			}

			entries := testutil.DecodeJSONLogLines(t, buf.String())
			if len(entries) != 1 {
				t.Fatalf("log entries = %d, want 1", len(entries))
			}

			if entries[0]["msg"] != "app_run_failed" {
				t.Fatalf("msg = %#v, want app_run_failed", entries[0]["msg"])
			}

			if entries[0]["level"] != "ERROR" {
				t.Fatalf("level = %#v, want ERROR", entries[0]["level"])
			}

			safeError, ok := entries[0]["error"].(string)
			if !ok {
				t.Fatalf("error field type = %T, want string", entries[0]["error"])
			}

			if !strings.HasPrefix(safeError, stage+": ") {
				t.Fatalf("error = %q, want %q stage prefix", safeError, stage)
			}

			if strings.Count(safeError, redactionMarker) < len(canaries) {
				t.Fatalf("error redaction marker count = %d, want at least %d", strings.Count(safeError, redactionMarker), len(canaries))
			}
		})
	}
}

type closedLogSink struct {
	writeCalls int
}

func (s *closedLogSink) Write(_ []byte) (int, error) {
	s.writeCalls++

	return 0, io.ErrClosedPipe
}
