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
	resp          memorytransport.ContextResponse
	err           error
	tag           string
	resetResp     memorytransport.ResetResponse
	resetErr      error
	resetCalled   int
	resetReq      memorytransport.ResetRequest
	prefEnabled   bool
	prefErr       error
	prefGetCalled int
	prefSetCalled int
	prefSetReq    memorytransport.SetPreferenceRequest
	chatResp      memorytransport.ChatSettingsResponse
	chatErr       error
	chatGetCalled int
	chatSetCalled int
	chatSetReq    memorytransport.SetChatSettingsRequest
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

func (s *stubLoader) ResetMemory(ctx context.Context, input memorytransport.ResetRequest) (memorytransport.ResetResponse, error) {
	if value, ok := ctx.Value(testContextKey{}).(string); ok {
		s.tag = value
	}

	s.resetCalled++

	s.resetReq = input

	if strings.TrimSpace(input.RoomID) == "" {
		return memorytransport.ResetResponse{}, errors.New("bad input")
	}

	return s.resetResp, s.resetErr
}

func (s *stubLoader) IsMemoryEnabled(_ context.Context, _ string) (bool, error) {
	s.prefGetCalled++

	return s.prefEnabled, s.prefErr
}

func (s *stubLoader) SetMemoryEnabled(_ context.Context, userID string, enabled bool) error {
	s.prefSetCalled++

	s.prefSetReq = memorytransport.SetPreferenceRequest{UserID: userID, MemoryEnabled: enabled}

	return s.prefErr
}

func (s *stubLoader) GetChatSettings(_ context.Context, _ string) (memorytransport.ChatSettingsResponse, error) {
	s.chatGetCalled++

	return s.chatResp, s.chatErr
}

func (s *stubLoader) SetChatSettings(_ context.Context, input memorytransport.SetChatSettingsRequest) (memorytransport.ChatSettingsResponse, error) {
	s.chatSetCalled++

	s.chatSetReq = input

	if s.chatErr != nil {
		return memorytransport.ChatSettingsResponse{}, s.chatErr
	}

	resp := s.chatResp

	resp.UserID = input.UserID

	if input.ClearModel {
		resp.Model = ""
	}

	if input.Model != nil {
		resp.Model = *input.Model
	}

	if input.ClearTemperature {
		resp.Temperature = nil
	}

	if input.Temperature != nil {
		temp := *input.Temperature

		resp.Temperature = &temp
	}

	s.chatResp = resp

	return resp, nil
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
	req := newAuthorizedJSONRequest(t, "/internal/memory/context", `{"roomId":"","query":""}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusBadRequest {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusBadRequest)
	}
}

func TestHandlerRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	assertHandlerStatusForRequest(t, h, "/internal/memory/context", `{"roomId":"room-1","query":"hello"}`, "text/plain", http.StatusUnsupportedMediaType)
}

func TestHandlerRejectsTooLargeRequest(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	body := `{"roomId":"room-1","query":"` + strings.Repeat("a", 70<<10) + `"}`
	req := newAuthorizedJSONRequest(t, "/internal/memory/context", body)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusRequestEntityTooLarge {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusRequestEntityTooLarge, rec.Body.String())
	}
}

func newAuthorizedJSONRequest(t *testing.T, path, body string) *http.Request {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, path, strings.NewReader(body))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "application/json")

	return req
}

func assertHandlerStatusForRequest(t *testing.T, h *Handler, path, body, contentType string, wantStatus int) {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, path, strings.NewReader(body))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", contentType)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != wantStatus {
		t.Fatalf("status = %d, want %d", rec.Code, wantStatus)
	}
}

func TestHandlerReturnsContext(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{resp: memorytransport.ContextResponse{Personal: memorytransport.SearchBlock{Hits: []memorytransport.SearchHit{{ID: "m1", Score: 0.9}}}}}
	h := NewHandler("secret", loader)
	ctx := context.WithValue(t.Context(), testContextKey{}, "request-context")
	req := httptest.NewRequestWithContext(ctx, http.MethodPost, "/internal/memory/context", strings.NewReader(`{"roomId":"room-1","userId":"user-1","query":"hello"}`))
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

func TestHandlerResetsMemory(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{
		resetResp: memorytransport.ResetResponse{
			ScopeKey: "user::user-1",
			Deleted:  3,
		},
	}
	h := NewHandler("secret", loader)
	ctx := context.WithValue(t.Context(), testContextKey{}, "reset-context")
	req := httptest.NewRequestWithContext(ctx, http.MethodPost, "/internal/memory/reset", strings.NewReader(`{"roomId":"room-1","userId":"user-1"}`))
	req.Header.Set(HeaderServiceAuthorization, "Bearer secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if !strings.Contains(rec.Body.String(), `"scopeKey":"user::user-1"`) || !strings.Contains(rec.Body.String(), `"deleted":3`) {
		t.Fatalf("body = %q", rec.Body.String())
	}

	if loader.resetCalled != 1 {
		t.Fatalf("resetCalled = %d, want 1", loader.resetCalled)
	}

	if loader.resetReq.RoomID != "room-1" || loader.resetReq.UserID != "user-1" {
		t.Fatalf("resetReq = %#v", loader.resetReq)
	}

	if loader.tag != "reset-context" {
		t.Fatalf("loader context tag = %q, want propagated request value", loader.tag)
	}
}

func TestHandlerRejectsBadResetRequest(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	assertHandlerStatusForRequest(t, h, "/internal/memory/reset", `{"roomId":"","userId":"user-1"}`, "application/json", http.StatusBadRequest)
}

func TestHandlerGetPreference(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{prefEnabled: true}
	h := NewHandler("secret", loader)
	req := newAuthorizedJSONRequest(t, "/internal/memory/preference/get", `{"userId":"user-1"}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if !strings.Contains(rec.Body.String(), `"memoryEnabled":true`) {
		t.Fatalf("body = %q", rec.Body.String())
	}

	if loader.prefGetCalled != 1 {
		t.Fatalf("prefGetCalled = %d, want 1", loader.prefGetCalled)
	}
}

func TestHandlerSetPreference(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{}
	h := NewHandler("secret", loader)
	req := newAuthorizedJSONRequest(t, "/internal/memory/preference/set", `{"userId":"user-1","memoryEnabled":false}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if loader.prefSetCalled != 1 {
		t.Fatalf("prefSetCalled = %d, want 1", loader.prefSetCalled)
	}

	if loader.prefSetReq.UserID != "user-1" || loader.prefSetReq.MemoryEnabled != false {
		t.Fatalf("prefSetReq = %#v", loader.prefSetReq)
	}
}

func TestHandlerRejectsBadPreferenceRequest(t *testing.T) {
	t.Parallel()

	h := NewHandler("secret", &stubLoader{})
	assertHandlerStatusForRequest(t, h, "/internal/memory/preference/get", `{"userId":""}`, "application/json", http.StatusBadRequest)
}

func TestHandlerGetChatSettings(t *testing.T) {
	t.Parallel()

	temp := 0.7
	loader := &stubLoader{chatResp: memorytransport.ChatSettingsResponse{UserID: "user-1", Model: "gemini-claude-opus-4-6-thinking", Temperature: &temp}}
	h := NewHandler("secret", loader)
	req := newAuthorizedJSONRequest(t, "/internal/memory/chat-settings/get", `{"userId":"user-1"}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if !strings.Contains(rec.Body.String(), `"model":"gemini-claude-opus-4-6-thinking"`) {
		t.Fatalf("body = %q", rec.Body.String())
	}

	if loader.chatGetCalled != 1 {
		t.Fatalf("chatGetCalled = %d, want 1", loader.chatGetCalled)
	}
}

func TestHandlerSetChatSettings(t *testing.T) {
	t.Parallel()

	loader := &stubLoader{}
	h := NewHandler("secret", loader)
	req := newAuthorizedJSONRequest(t, "/internal/memory/chat-settings/set", `{"userId":"user-1","model":"gpt-5.3-codex-spark","temperature":0.4}`)

	rec := httptest.NewRecorder()
	h.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d body=%q", rec.Code, rec.Body.String())
	}

	if loader.chatSetCalled != 1 {
		t.Fatalf("chatSetCalled = %d, want 1", loader.chatSetCalled)
	}

	if loader.chatSetReq.UserID != "user-1" || loader.chatSetReq.Model == nil || *loader.chatSetReq.Model != "gpt-5.3-codex-spark" {
		t.Fatalf("chatSetReq = %#v", loader.chatSetReq)
	}

	if loader.chatSetReq.Temperature == nil || *loader.chatSetReq.Temperature != 0.4 {
		t.Fatalf("chatSetReq.Temperature = %#v", loader.chatSetReq.Temperature)
	}
}

type testContextKey struct{}
