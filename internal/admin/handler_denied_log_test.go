package admin

import (
	"bytes"
	"context"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestServeHTTPDeniedLogsAdminRequestDeniedWithInjectedLogger(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	handler := NewHandlerWithAuthorizer(
		NewAuthorizer("secret", []string{testAdminID}, nil, nil),
		time.Now().UTC(),
		func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} },
		nil,
		&fakeAuditLog{},
		logger,
	)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)
	rec := httptest.NewRecorder()

	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single admin_request_denied entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "admin_request_denied" {
		t.Fatalf("msg = %#v, want admin_request_denied", entry["msg"])
	}

	if entry["level"] != "WARN" {
		t.Fatalf("level = %#v, want WARN", entry["level"])
	}

	if entry["path"] != "/admin/status" {
		t.Fatalf("path = %#v, want /admin/status", entry["path"])
	}

	if entry["method"] != http.MethodGet {
		t.Fatalf("method = %#v, want GET", entry["method"])
	}

	if entry["http_status"] != float64(http.StatusUnauthorized) {
		t.Fatalf("http_status attr = %#v, want 401", entry["http_status"])
	}

	if _, collided := entry["status"]; collided {
		t.Fatalf("status attr resurfaced; it collides with the string-valued feed status key. entry=%#v", entry)
	}
}
