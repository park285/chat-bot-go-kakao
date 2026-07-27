package runtimekit

import (
	"bytes"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestWriteJSONWritesJSONHTTPResponse(t *testing.T) {
	t.Parallel()

	rec := httptest.NewRecorder()

	WriteJSON(rec, http.StatusAccepted, map[string]string{"status": "ok"})

	res := rec.Result()

	t.Cleanup(func() {
		if err := res.Body.Close(); err != nil {
			t.Errorf("Close() error = %v", err)
		}
	})

	if res.StatusCode != http.StatusAccepted {
		t.Fatalf("WriteJSON() status = %d, want %d", res.StatusCode, http.StatusAccepted)
	}

	if got := res.Header.Get("Content-Type"); got != "application/json" {
		t.Fatalf("WriteJSON() Content-Type = %q, want %q", got, "application/json")
	}

	body, err := io.ReadAll(res.Body)
	if err != nil {
		t.Fatalf("ReadAll() error = %v", err)
	}

	if got, want := string(body), "{\"status\":\"ok\"}\n"; got != want {
		t.Fatalf("WriteJSON() body = %q, want %q", got, want)
	}
}

func TestWriteJSONLogsEncodeFailure(t *testing.T) {
	var buf bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(&buf, nil)))
	t.Cleanup(func() {
		slog.SetDefault(previous)
	})

	rec := httptest.NewRecorder()

	WriteJSON(rec, http.StatusOK, make(chan int))

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single app_json_encode_failed entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "app_json_encode_failed" {
		t.Fatalf("msg = %#v, want app_json_encode_failed", entry["msg"])
	}

	if entry["level"] != "ERROR" {
		t.Fatalf("level = %#v, want ERROR", entry["level"])
	}

	errText, _ := entry["error"].(string)
	if !strings.Contains(errText, "unsupported type") {
		t.Fatalf("error = %#v, want unsupported type", entry["error"])
	}
}
