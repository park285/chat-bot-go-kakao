package memoryhttp

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

type stubLoader struct {
	resp memorytransport.ContextResponse
	err  error
}

func (s *stubLoader) LoadContext(_ *http.Request, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	if strings.TrimSpace(input.RoomID) == "" || strings.TrimSpace(input.Query) == "" {
		return memorytransport.ContextResponse{}, errors.New("bad input")
	}

	return s.resp, s.err
}

func TestHandlerRejectsUnauthorized(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"room-1","query":"hello"}`))
	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}
}

func TestHandlerRejectsBadRequest(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"","query":""}`))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusBadRequest {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusBadRequest)
	}
}

func TestHandlerReturnsContext(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{resp: memorytransport.ContextResponse{Personal: memorytransport.SearchBlock{Hits: []memorytransport.SearchHit{{ID: "m1", Score: 0.9}}}}})
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"room-1","userId":"user-1","query":"hello","includeKnowledge":true}`))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if !strings.Contains(rec.Body.String(), `"id":"m1"`) {
		t.Fatalf("body = %q", rec.Body.String())
	}
}
