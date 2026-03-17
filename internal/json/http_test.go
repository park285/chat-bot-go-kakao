package json

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

type httpDecodeSample struct {
	RoomID string `json:"roomId"`
	Query  string `json:"query"`
}

func TestDecodeMemoryRequestRejectsMultipleJSONValues(t *testing.T) {
	t.Parallel()

	var payload httpDecodeSample
	assertDecodeStatus(t, DecodeMemoryRequest, "/internal/memory/context", `{"roomId":"room-1","query":"hello"}{"roomId":"room-2"}`, "application/json", &payload, http.StatusBadRequest)
}

func TestDecodeAdminRequestRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	var payload httpDecodeSample
	assertDecodeStatus(t, DecodeAdminRequest, "/admin/sessions/reset", `{"roomId":"room-1","query":"hello"}`, "text/plain", &payload, http.StatusUnsupportedMediaType)
}

func TestDecodeWebhookRequestRejectsMultipleJSONValues(t *testing.T) {
	t.Parallel()

	var payload struct {
		Text string `json:"text"`
		Room string `json:"room"`
	}

	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/webhook/iris", strings.NewReader(`{"text":"hello","room":"room-1"}{"text":"extra"}`))

	req.Header.Set("Content-Type", "application/json")

	status, err := DecodeWebhookRequest(rec, req, 64<<10, &payload)
	if err == nil {
		t.Fatal("DecodeWebhookRequest() error = nil, want error")
	}

	if status != http.StatusBadRequest {
		t.Fatalf("DecodeWebhookRequest() status = %d, want %d", status, http.StatusBadRequest)
	}
}

func assertDecodeStatus(
	t *testing.T,
	decode func(http.ResponseWriter, *http.Request, any) (int, error),
	path, body, contentType string,
	target any,
	wantStatus int,
) {
	t.Helper()

	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, path, strings.NewReader(body))

	req.Header.Set("Content-Type", contentType)

	status, err := decode(rec, req, target)
	if err == nil {
		t.Fatal("decode() error = nil, want error")
	}

	if status != wantStatus {
		t.Fatalf("decode() status = %d, want %d", status, wantStatus)
	}
}
