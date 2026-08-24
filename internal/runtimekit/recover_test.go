package runtimekit

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestRecoverLoggedRecoversPanicAndLogsError(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))

	RecoverLogged(logger, "test_goroutine", func() { panic("boom") })

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single goroutine_panic_recovered entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "goroutine_panic_recovered" {
		t.Fatalf("msg = %#v, want goroutine_panic_recovered", entry["msg"])
	}

	if entry["level"] != "ERROR" {
		t.Fatalf("level = %#v, want ERROR", entry["level"])
	}

	if entry["goroutine"] != "test_goroutine" {
		t.Fatalf("goroutine = %#v, want test_goroutine", entry["goroutine"])
	}

	panicValue := testutil.AssertType[string](t, "panicValue", entry["panic"])

	if !strings.Contains(panicValue, "boom") {
		t.Fatalf("panic = %#v, want to contain boom", entry["panic"])
	}

	stack := testutil.AssertType[string](t, "stack", entry["stack"])

	if strings.TrimSpace(stack) == "" {
		t.Fatalf("stack = %#v, want non-empty", entry["stack"])
	}
}

func TestRecoverLoggedRunsFnWithoutLogging(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	ran := false

	RecoverLogged(logger, "test_goroutine", func() { ran = true })

	if !ran {
		t.Fatal("fn was not executed")
	}

	if entries := testutil.DecodeJSONLogLines(t, buf.String()); len(entries) != 0 {
		t.Fatalf("log entries = %#v, want none", entries)
	}
}
