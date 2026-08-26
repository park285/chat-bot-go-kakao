package admin

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type fakeSessions struct {
	resetRoom   string
	resetThread string
	resetUser   string
	loaded      session.Session
}

type fakeAuditLog struct {
	entries   []audit.AuditEntry
	appendErr error
	onAppend  func()
}

func (f *fakeAuditLog) Append(_ context.Context, entry *audit.AuditEntry) error {
	if f.onAppend != nil {
		f.onAppend()
	}

	if f.appendErr != nil {
		return f.appendErr
	}

	f.entries = append(f.entries, *entry)

	return nil
}

func (f *fakeAuditLog) List(_ context.Context, options audit.AuditListOptions) (audit.AuditListPage, error) {
	entries, err := filterAuditEntriesSince(f.entries, options.Since)
	if err != nil {
		return audit.AuditListPage{}, fmt.Errorf("filter audit entries: %w", err)
	}

	offset, err := resolveAuditOffset(options)
	if err != nil {
		return audit.AuditListPage{}, fmt.Errorf("resolve audit offset: %w", err)
	}

	return buildFakeAuditListPage(entries, offset, options.Limit), nil
}

func filterAuditEntriesSince(entries []audit.AuditEntry, since time.Time) ([]audit.AuditEntry, error) {
	filtered := append([]audit.AuditEntry(nil), entries...)

	if since.IsZero() {
		return filtered, nil
	}

	filtered = filtered[:0]

	for i := range entries {
		entry := entries[i]

		createdAt, err := time.Parse(time.RFC3339Nano, entry.CreatedAt)
		if err != nil {
			return nil, fmt.Errorf("parse audit entry timestamp: %w", err)
		}

		if createdAt.Before(since) {
			continue
		}

		filtered = append(filtered, entry)
	}

	return filtered, nil
}

func resolveAuditOffset(options audit.AuditListOptions) (int, error) {
	if strings.TrimSpace(options.Cursor) == "" {
		return options.Offset, nil
	}

	offset, err := audit.DecodeAuditCursor(options.Cursor)
	if err != nil {
		return 0, fmt.Errorf("decode audit cursor: %w", err)
	}

	return offset, nil
}

func buildFakeAuditListPage(entries []audit.AuditEntry, offset, limit int) audit.AuditListPage {
	if offset > len(entries) {
		return audit.AuditListPage{TotalCount: len(entries)}
	}

	if limit <= 0 {
		limit = 50
	}

	end := min(offset+limit, len(entries))

	return audit.AuditListPage{
		Items:      append([]audit.AuditEntry(nil), entries[offset:end]...),
		HasMore:    end < len(entries),
		TotalCount: len(entries),
		NextCursor: nextAuditCursor(end, len(entries)),
	}
}

func nextAuditCursor(end, total int) string {
	if end < total {
		return audit.EncodeAuditCursor(end)
	}

	return ""
}

func (f *fakeSessions) Load(context.Context, string, string, string) (session.Session, error) {
	return f.loaded, nil
}

func (f *fakeSessions) Reset(_ context.Context, roomID, threadID, userID string) error {
	f.resetRoom = roomID
	f.resetThread = threadID
	f.resetUser = userID

	return nil
}

func TestHandlerUnauthorized(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{testAdminID}, nil, time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeAuditLog{})

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}
}

func TestHandlerStatus(t *testing.T) {
	t.Parallel()

	startedAt := time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC)
	handler := NewHandler("secret", []string{testAdminID}, nil, startedAt, func(context.Context) StatusResponse {
		return StatusResponse{Status: "ready", Runtime: RuntimeSummary{TraceConfigured: true}}
	}, &fakeSessions{}, &fakeAuditLog{})

	handler.now = func() time.Time { return startedAt.Add(30 * time.Second) }

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	body := rec.Body.String()

	for _, want := range []string{`"status":"ready"`, `"uptimeSeconds":30`, `"traceConfigured":true`, `"adminUserId":"admin-1"`, `"adminRole":"admin"`} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestHandlerSessionReset(t *testing.T) {
	t.Parallel()

	sessions := &fakeSessions{}
	auditLog := &fakeAuditLog{}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, auditLog)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1","threadId":"thread-1","userId":"user-1"}`))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()

	auditLog.onAppend = func() {
		if rec.Body.Len() != 0 || rec.Header().Get("Content-Type") != "" {
			t.Fatal("success response was committed before audit persistence")
		}
	}

	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	if sessions.resetRoom != testRoomID || sessions.resetThread != "thread-1" || sessions.resetUser != "user-1" {
		t.Fatalf("reset args = (%q,%q,%q)", sessions.resetRoom, sessions.resetThread, sessions.resetUser)
	}

	if len(auditLog.entries) != 1 || auditLog.entries[0].Action != "session_reset" || auditLog.entries[0].AdminUserID != testAdminID {
		t.Fatalf("audit entries = %#v", auditLog.entries)
	}
}

func TestHandlerSessionResetFailsClosedWhenAuditAppendFails(t *testing.T) {
	t.Parallel()

	sessions := &fakeSessions{}
	auditLog := &fakeAuditLog{appendErr: errors.New("sensitive backend detail")}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, auditLog)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusInternalServerError {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusInternalServerError)
	}

	body := rec.Body.String()
	if strings.Contains(body, "sensitive backend detail") || strings.Contains(body, `"status":"ok"`) {
		t.Fatalf("body exposes backend detail or success: %s", body)
	}

	if sessions.resetRoom != testRoomID {
		t.Fatalf("reset room = %q, want mutation attempted once before audit failure", sessions.resetRoom)
	}
}

func TestHandlerSessionsGet(t *testing.T) {
	t.Parallel()

	sessions := &fakeSessions{
		loaded: session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: strings.Repeat("가", 140), CreatedAt: time.Date(2026, time.March, 13, 1, 0, 0, 0, time.UTC)},
				{Role: "assistant", Content: "답변", CreatedAt: time.Date(2026, time.March, 13, 1, 1, 0, 0, time.UTC)},
			},
		},
	}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, &fakeAuditLog{})

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/sessions?roomId=room-1&threadId=thread-1&userId=user-1&limit=1", http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	body := rec.Body.String()

	for _, want := range []string{`"turnCount":2`, `"totalCount":2`, `"roomId":"room-1"`, `"threadId":"thread-1"`, `"userId":"user-1"`, `"truncated":true`} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestHandlerSessionResetRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeAuditLog{})

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)
	req.Header.Set("Content-Type", "text/plain")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnsupportedMediaType {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusUnsupportedMediaType, rec.Body.String())
	}
}

func TestHandlerSessionResetRejectsTooLargeRequest(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeAuditLog{})

	body := `{"roomId":"` + strings.Repeat("a", 70<<10) + `"}`
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(body))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusRequestEntityTooLarge {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusRequestEntityTooLarge, rec.Body.String())
	}
}
