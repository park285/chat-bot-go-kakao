package app

import (
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func assertAdminStatusReady(t *testing.T, handler http.Handler) {
	t.Helper()

	req := adminRequest(t, http.MethodGet, "/admin/status", http.NoBody)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK || !strings.Contains(rec.Body.String(), `"status":"ready"`) || !strings.Contains(rec.Body.String(), `"adminUserId":"admin-1"`) || !strings.Contains(rec.Body.String(), `"sessionMaxTurns":12`) || !strings.Contains(rec.Body.String(), `"memoryTopK":5`) {
		t.Fatalf("admin status = %d body=%q", rec.Code, rec.Body.String())
	}
}

func requireSessionStore(t *testing.T, store appSessionManager) *session.Store {
	t.Helper()

	typed, ok := store.(*session.Store)
	if !ok {
		t.Fatalf("sessionStore type = %T, want *session.Store", store)
	}

	return typed
}

func assertAdminSessionFlow(t *testing.T, handler http.Handler, store *session.Store) {
	t.Helper()

	resetReq := adminRequest(t, http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-b","threadId":"thread-1","userId":"user-b"}`))
	resetRec := httptest.NewRecorder()
	handler.ServeHTTP(resetRec, resetReq)

	if resetRec.Code != http.StatusOK {
		t.Fatalf("admin reset = %d body=%q", resetRec.Code, resetRec.Body.String())
	}

	if err := store.AppendTurnPair(t.Context(), "room-b", "thread-1", "user-b", strings.Repeat("x", 140), "reply", cliproxy.TokenUsage{}, ""); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}

	sessionsReq := adminRequest(t, http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&limit=1", http.NoBody)
	sessionsRec := httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)

	if sessionsRec.Code != http.StatusOK || !strings.Contains(sessionsRec.Body.String(), `"turnCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"totalCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"truncated":true`) {
		t.Fatalf("admin sessions = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}
}

func adminRequest(t *testing.T, method, target string, body io.Reader) *http.Request {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), method, target, body)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")

	return req
}
