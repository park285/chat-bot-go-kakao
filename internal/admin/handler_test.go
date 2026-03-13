package admin

import (
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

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
	entries []AuditEntry
}

func (f *fakeAuditLog) Append(_ context.Context, entry AuditEntry) error {
	f.entries = append(f.entries, entry)
	return nil
}

func (f *fakeAuditLog) List(_ context.Context, options AuditListOptions) (AuditListPage, error) {
	entries := append([]AuditEntry(nil), f.entries...)
	if !options.Since.IsZero() {
		filtered := make([]AuditEntry, 0, len(entries))
		for _, entry := range entries {
			createdAt, err := time.Parse(time.RFC3339Nano, entry.CreatedAt)
			if err != nil {
				return AuditListPage{}, err
			}
			if createdAt.Before(options.Since) {
				continue
			}
			filtered = append(filtered, entry)
		}
		entries = filtered
	}
	offset := options.Offset
	if strings.TrimSpace(options.Cursor) != "" {
		parsed, err := decodeAuditCursor(options.Cursor)
		if err != nil {
			return AuditListPage{}, err
		}
		offset = parsed
	}
	if offset > len(entries) {
		return AuditListPage{TotalCount: len(entries)}, nil
	}
	limit := options.Limit
	if limit <= 0 {
		limit = 50
	}
	end := offset + limit
	if end > len(entries) {
		end = len(entries)
	}
	return AuditListPage{
		Items:      append([]AuditEntry(nil), entries[offset:end]...),
		HasMore:    end < len(entries),
		TotalCount: len(entries),
		NextCursor: func() string {
			if end < len(entries) {
				return encodeAuditCursor(end)
			}
			return ""
		}(),
	}, nil
}

func (f *fakeMemoryManager) ListByScope(_ context.Context, scopeKey string, limit int) ([]memory.Record, error) {
	f.listScope = scopeKey
	f.listLimit = limit
	return f.listItems, nil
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

type allowGuard struct{}

func (allowGuard) EnsureSafe(string) error { return nil }

func TestHandlerUnauthorized(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

	req := httptest.NewRequest(http.MethodGet, "/admin/status", nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}
}

func TestHandlerStatus(t *testing.T) {
	t.Parallel()

	startedAt := time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC)
	handler := NewHandler("secret", []string{"admin-1"}, nil, startedAt, func(context.Context) StatusResponse {
		return StatusResponse{Status: "ready", Runtime: RuntimeSummary{TraceConfigured: true}}
	}, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})
	handler.now = func() time.Time { return startedAt.Add(30 * time.Second) }

	req := httptest.NewRequest(http.MethodGet, "/admin/status", nil)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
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
	audit := &fakeAuditLog{}
	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, &fakeMemoryManager{}, audit)

	req := httptest.NewRequest(http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1","threadId":"thread-1","userId":"user-1"}`))
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}
	if sessions.resetRoom != "room-1" || sessions.resetThread != "thread-1" || sessions.resetUser != "user-1" {
		t.Fatalf("reset args = (%q,%q,%q)", sessions.resetRoom, sessions.resetThread, sessions.resetUser)
	}
	if len(audit.entries) != 1 || audit.entries[0].Action != "session_reset" || audit.entries[0].AdminUserID != "admin-1" {
		t.Fatalf("audit entries = %#v", audit.entries)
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
	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, sessions, &fakeMemoryManager{}, &fakeAuditLog{})

	req := httptest.NewRequest(http.MethodGet, "/admin/sessions?roomId=room-1&threadId=thread-1&userId=user-1&limit=1", nil)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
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
	audit := &fakeAuditLog{}
	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, memoryManager, audit)

	listReq := httptest.NewRequest(http.MethodGet, "/admin/memories?userId=user-1&limit=10", nil)
	listReq.Header.Set(HeaderAdminToken, "secret")
	listReq.Header.Set(HeaderAdminUserID, "admin-1")
	listRec := httptest.NewRecorder()
	handler.ServeHTTP(listRec, listReq)
	if listRec.Code != http.StatusOK || !strings.Contains(listRec.Body.String(), `"scopeKey":"user::user-1"`) {
		t.Fatalf("list memories = %d %q", listRec.Code, listRec.Body.String())
	}
	if strings.Contains(listRec.Body.String(), `"Body":"`) {
		t.Fatalf("list memories leaked raw body: %q", listRec.Body.String())
	}
	if memoryManager.listScope != "user::user-1" || memoryManager.listLimit != 10 {
		t.Fatalf("list args = scope:%q limit:%d", memoryManager.listScope, memoryManager.listLimit)
	}

	deleteReq := httptest.NewRequest(http.MethodDelete, "/admin/memories?id=m1", nil)
	deleteReq.Header.Set(HeaderAdminToken, "secret")
	deleteReq.Header.Set(HeaderAdminUserID, "admin-1")
	deleteRec := httptest.NewRecorder()
	handler.ServeHTTP(deleteRec, deleteReq)
	if deleteRec.Code != http.StatusOK || memoryManager.deleteID != "m1" {
		t.Fatalf("delete memory = %d id=%q", deleteRec.Code, memoryManager.deleteID)
	}

	migrateReq := httptest.NewRequest(http.MethodPost, "/admin/memories/migrate-scope", strings.NewReader(`{"roomId":"room-1","userId":"user-1"}`))
	migrateReq.Header.Set(HeaderAdminToken, "secret")
	migrateReq.Header.Set(HeaderAdminUserID, "admin-1")
	migrateRec := httptest.NewRecorder()
	handler.ServeHTTP(migrateRec, migrateReq)
	if migrateRec.Code != http.StatusOK {
		t.Fatalf("migrate scope = %d body=%q", migrateRec.Code, migrateRec.Body.String())
	}
	if memoryManager.migrateFrom != "room-1::user-1" || memoryManager.migrateTo != "user::user-1" {
		t.Fatalf("migrate args = from:%q to:%q", memoryManager.migrateFrom, memoryManager.migrateTo)
	}
	if len(audit.entries) != 2 || audit.entries[0].Action != "memory_delete" || audit.entries[1].Action != "memory_migrate_scope" {
		t.Fatalf("audit entries = %#v", audit.entries)
	}
}

func TestHandlerAuditList(t *testing.T) {
	t.Parallel()

	audit := &fakeAuditLog{
		entries: []AuditEntry{
			{Action: "session_reset", AdminUserID: "admin-1", CreatedAt: "2026-03-13T01:00:00Z"},
			{Action: "memory_migrate_scope", AdminUserID: "admin-1", RoomID: "room-1", UserID: "user-1", FromScope: "room-1::user-1", ToScope: "user::user-1", CreatedAt: "2026-03-13T01:01:00Z"},
			{Action: "memory_delete", AdminUserID: "admin-1", MemoryID: "m1", CreatedAt: "2026-03-13T01:02:00Z"},
		},
	}
	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, audit)

	req := httptest.NewRequest(http.MethodGet, "/admin/audit?limit=1&offset=0&since=2026-03-13T01:01:00Z", nil)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}
	body := rec.Body.String()
	for _, want := range []string{
		`"totalCount":2`,
		`"returnedCount":1`,
		`"offset":0`,
		`"limit":1`,
		`"hasMore":true`,
		`"nextCursor":"`,
		`"since":"2026-03-13T01:01:00Z"`,
		`"adminUserId":"admin-1"`,
		`"adminRole":"admin"`,
		`"action":"memory_migrate_scope"`,
		`"target":{"roomId":"room-1","userId":"user-1"}`,
		`"details":{"fromScope":"room-1::user-1","toScope":"user::user-1"}`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestHandlerAuditListWithCursor(t *testing.T) {
	t.Parallel()

	audit := &fakeAuditLog{
		entries: []AuditEntry{
			{Action: "session_reset", AdminUserID: "admin-1", CreatedAt: "2026-03-13T01:00:00Z"},
			{Action: "memory_migrate_scope", AdminUserID: "admin-1", RoomID: "room-1", UserID: "user-1", FromScope: "room-1::user-1", ToScope: "user::user-1", CreatedAt: "2026-03-13T01:01:00Z"},
			{Action: "memory_delete", AdminUserID: "admin-1", MemoryID: "m1", CreatedAt: "2026-03-13T01:02:00Z"},
		},
	}
	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, audit)

	req := httptest.NewRequest(http.MethodGet, "/admin/audit?limit=1&cursor="+encodeAuditCursor(1), nil)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}
	body := rec.Body.String()
	for _, want := range []string{
		`"totalCount":3`,
		`"returnedCount":1`,
		`"offset":1`,
		`"action":"memory_migrate_scope"`,
		`"nextCursor":"`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestHandlerAuditListInvalidCursor(t *testing.T) {
	t.Parallel()

	handler := NewHandler("secret", []string{"admin-1"}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

	req := httptest.NewRequest(http.MethodGet, "/admin/audit?cursor=bad-cursor", nil)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, "admin-1")
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusBadRequest {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusBadRequest, rec.Body.String())
	}
}
