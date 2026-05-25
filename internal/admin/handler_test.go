package admin

import (
	"context"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type fakeSessions struct {
	resetRoom   string
	resetThread string
	resetUser   string
	loaded      session.Session
}

type fakeMemoryManager struct {
	listScope     string
	listLimit     int
	listItems     []memory.Record
	deleteID      string
	migrateFrom   string
	migrateTo     string
	migrateResult memory.MigrationResult
}

type fakeAuditLog struct {
	entries []audit.AuditEntry
}

func (f *fakeAuditLog) Append(_ context.Context, entry *audit.AuditEntry) error {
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

func (f *fakeMemoryManager) ListByScope(_ context.Context, scopeKey string, opts ...memory.ListOptions) (memory.ListResult, error) {
	f.listScope = scopeKey

	if len(opts) > 0 {
		f.listLimit = opts[0].Limit
	}

	return memory.ListResult{Records: f.listItems}, nil
}

func (f *fakeMemoryManager) DeleteByID(_ context.Context, id string) error {
	f.deleteID = id
	return nil
}

func (f *fakeMemoryManager) MigrateScope(_ context.Context, fromScope, toScope string) (memory.MigrationResult, error) {
	f.migrateFrom = fromScope

	f.migrateTo = toScope
	if f.migrateResult.FromScope == "" {
		f.migrateResult = memory.MigrationResult{FromScope: fromScope, ToScope: toScope}
	}

	return f.migrateResult, nil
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
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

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
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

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
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, &fakeMemoryManager{}, auditLog)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1","threadId":"thread-1","userId":"user-1"}`))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	if sessions.resetRoom != "room-1" || sessions.resetThread != "thread-1" || sessions.resetUser != "user-1" {
		t.Fatalf("reset args = (%q,%q,%q)", sessions.resetRoom, sessions.resetThread, sessions.resetUser)
	}

	if len(auditLog.entries) != 1 || auditLog.entries[0].Action != "session_reset" || auditLog.entries[0].AdminUserID != testAdminID {
		t.Fatalf("audit entries = %#v", auditLog.entries)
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
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, &fakeMemoryManager{}, &fakeAuditLog{})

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

func TestHandlerMemoryAdminFlow(t *testing.T) {
	t.Parallel()

	memoryManager := &fakeMemoryManager{
		listItems: []memory.Record{{ID: "m1", ScopeKey: "user::user-1", Title: "Title"}},
		migrateResult: memory.MigrationResult{
			FromScope: "room-1::user-1",
			ToScope:   "user::user-1",
			Processed: 1,
			Deleted:   1,
		},
	}
	auditLog := &fakeAuditLog{}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, memoryManager, auditLog)

	listReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/memories?userId=user-1&limit=10", http.NoBody)
	listReq.Header.Set(HeaderAdminToken, "secret")
	listReq.Header.Set(HeaderAdminUserID, testAdminID)

	listRec := httptest.NewRecorder()
	handler.ServeHTTP(listRec, listReq)
	assertMemoryListResponse(t, listRec, memoryManager)

	deleteReq := httptest.NewRequestWithContext(t.Context(), http.MethodDelete, "/admin/memories?id=m1", http.NoBody)
	deleteReq.Header.Set(HeaderAdminToken, "secret")
	deleteReq.Header.Set(HeaderAdminUserID, testAdminID)

	deleteRec := httptest.NewRecorder()
	handler.ServeHTTP(deleteRec, deleteReq)
	assertMemoryDeleteResponse(t, deleteRec, memoryManager)

	migrateReq := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/memories/migrate-scope", strings.NewReader(`{"roomId":"room-1","userId":"user-1"}`))
	migrateReq.Header.Set(HeaderAdminToken, "secret")
	migrateReq.Header.Set(HeaderAdminUserID, testAdminID)
	migrateReq.Header.Set("Content-Type", "application/json")

	migrateRec := httptest.NewRecorder()
	handler.ServeHTTP(migrateRec, migrateReq)
	assertMemoryMigrationResponse(t, migrateRec, memoryManager, auditLog)
}

func TestHandlerSessionResetRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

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
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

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

func assertMemoryListResponse(t *testing.T, rec *httptest.ResponseRecorder, memoryManager *fakeMemoryManager) {
	t.Helper()

	if rec.Code != http.StatusOK || !strings.Contains(rec.Body.String(), `"scopeKey":"user::user-1"`) {
		t.Fatalf("list memories = %d %q", rec.Code, rec.Body.String())
	}

	if strings.Contains(rec.Body.String(), `"Body":"`) {
		t.Fatalf("list memories leaked raw body: %q", rec.Body.String())
	}

	if memoryManager.listScope != "user::user-1" || memoryManager.listLimit != 10 {
		t.Fatalf("list args = scope:%q limit:%d", memoryManager.listScope, memoryManager.listLimit)
	}
}

func assertMemoryDeleteResponse(t *testing.T, rec *httptest.ResponseRecorder, memoryManager *fakeMemoryManager) {
	t.Helper()

	if rec.Code != http.StatusOK || memoryManager.deleteID != "m1" {
		t.Fatalf("delete memory = %d id=%q", rec.Code, memoryManager.deleteID)
	}
}
