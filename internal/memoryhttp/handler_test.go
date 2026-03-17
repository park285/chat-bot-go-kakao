package memoryhttp

import (
	"context"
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
	tag  string
}

func (s *stubLoader) LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	if value, ok := ctx.Value(testContextKey{}).(string); ok {
		s.tag = value
	}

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
	req := newAuthorizedJSONRequest(t, `{"roomId":"","query":""}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusBadRequest {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusBadRequest)
	}
}

func TestHandlerRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"room-1","query":"hello"}`))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "text/plain")

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnsupportedMediaType {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUnsupportedMediaType)
	}
}

func TestHandlerRejectsTooLargeRequest(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	body := `{"roomId":"room-1","query":"` + strings.Repeat("a", 70<<10) + `"}`
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(body))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusRequestEntityTooLarge {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusRequestEntityTooLarge, rec.Body.String())
	}
}

func newAuthorizedJSONRequest(t *testing.T, body string) *http.Request {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/internal/memory/context", strings.NewReader(body))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "application/json")

	return req
}

func TestHandlerReturnsContext(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{resp: memorytransport.ContextResponse{Personal: memorytransport.SearchBlock{Hits: []memorytransport.SearchHit{{ID: "m1", Score: 0.9}}}}}
	h := NewHandler("secret", loader)
	ctx := context.WithValue(t.Context(), testContextKey{}, "request-context")
	req := httptest.NewRequestWithContext(ctx, http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"room-1","userId":"user-1","query":"hello","includeKnowledge":true}`))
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

	if loader.tag != "request-context" {
		t.Fatalf("loader context tag = %q, want propagated request value", loader.tag)
	}
}

type testContextKey struct{}
