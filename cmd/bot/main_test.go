package main

import (
	"bytes"
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestReportAppRunFailureLogsErrorEvent(t *testing.T) {
	var buf bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(&buf, nil)))

	t.Cleanup(func() { slog.SetDefault(previous) })

	reportAppRunFailure(errors.New("boom"))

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
