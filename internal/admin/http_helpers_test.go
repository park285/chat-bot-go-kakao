package admin

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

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
