package admin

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

	writeJSON(rec, http.StatusAccepted, map[string]string{"status": "ok"})

	res := rec.Result()

	t.Cleanup(func() {
		if err := res.Body.Close(); err != nil {
			t.Errorf("Close() error = %v", err)
		}
	})

	if res.StatusCode != http.StatusAccepted {
		t.Fatalf("writeJSON() status = %d, want %d", res.StatusCode, http.StatusAccepted)
	}

	if got := res.Header.Get("Content-Type"); got != "application/json" {
		t.Fatalf("writeJSON() Content-Type = %q, want %q", got, "application/json")
	}

	body, err := io.ReadAll(res.Body)
	if err != nil {
		t.Fatalf("ReadAll() error = %v", err)
	}

	if got, want := string(body), "{\"status\":\"ok\"}\n"; got != want {
		t.Fatalf("writeJSON() body = %q, want %q", got, want)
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

	writeJSON(rec, http.StatusOK, make(chan int))

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single admin_json_encode_failed entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "admin_json_encode_failed" {
		t.Fatalf("msg = %#v, want admin_json_encode_failed", entry["msg"])
	}

	if entry["level"] != "ERROR" {
		t.Fatalf("level = %#v, want ERROR", entry["level"])
	}

	errText, _ := entry["error"].(string)
	if !strings.Contains(errText, "unsupported type") {
		t.Fatalf("error = %#v, want unsupported type", entry["error"])
	}
}

func TestDecodeAdminJSONPolicy(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		body        string
		contentType string
		wantOK      bool
		wantStatus  int
		wantBody    string
	}{
		{
			name:   "missing content type with unknown field accepted",
			body:   `{"roomId":"room-1","extra":true}`,
			wantOK: true,
		},
		{
			name:        "unsupported media type rejected",
			body:        `{"roomId":"room-1"}`,
			contentType: "text/plain",
			wantStatus:  http.StatusUnsupportedMediaType,
			wantBody:    "content type must be application/json",
		},
		{
			name:        "multiple JSON values rejected",
			body:        `{"roomId":"room-1"}{"roomId":"room-2"}`,
			contentType: "application/json",
			wantStatus:  http.StatusBadRequest,
			wantBody:    "invalid admin test request",
		},
		{
			name:        "body cap rejected",
			body:        `{"roomId":"` + strings.Repeat("x", 64<<10) + `"}`,
			contentType: "application/json",
			wantStatus:  http.StatusRequestEntityTooLarge,
			wantBody:    "request body too large",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			var payload struct {
				RoomID string `json:"roomId"`
			}

			rec := httptest.NewRecorder()
			req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/test", strings.NewReader(tt.body))

			if tt.contentType != "" {
				req.Header.Set("Content-Type", tt.contentType)
			}

			ok := decodeAdminJSON(rec, req, &payload, "invalid admin test request")
			if ok != tt.wantOK {
				t.Fatalf("decodeAdminJSON() ok = %v, want %v", ok, tt.wantOK)
			}

			if tt.wantOK {
				if payload.RoomID != "room-1" {
					t.Fatalf("RoomID = %q, want room-1", payload.RoomID)
				}

				return
			}

			if rec.Code != tt.wantStatus {
				t.Fatalf("status = %d, want %d", rec.Code, tt.wantStatus)
			}

			if body := rec.Body.String(); !strings.Contains(body, tt.wantBody) {
				t.Fatalf("body = %q, want to contain %q", body, tt.wantBody)
			}
		})
	}
}
