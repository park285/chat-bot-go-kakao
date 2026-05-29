package admin

import (
	"context"
	"net/http"
	"net/http/httptest"
	"net/url"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

const testUserScope = "user::user-1"

func assertMemoryMigrationResponse(t *testing.T, rec *httptest.ResponseRecorder, memoryManager *fakeMemoryManager, auditLog *fakeAuditLog) {
	t.Helper()

	if rec.Code != http.StatusOK {
		t.Fatalf("migrate scope = %d body=%q", rec.Code, rec.Body.String())
	}

	if memoryManager.migrateFrom != "room-1::user-1" || memoryManager.migrateTo != testUserScope {
		t.Fatalf("migrate args = from:%q to:%q", memoryManager.migrateFrom, memoryManager.migrateTo)
	}

	if len(auditLog.entries) != 2 || auditLog.entries[0].Action != "memory_delete" || auditLog.entries[1].Action != "memory_migrate_scope" {
		t.Fatalf("audit entries = %#v", auditLog.entries)
	}
}

func TestHandlerAuditList(t *testing.T) {
	t.Parallel()

	auditLog := &fakeAuditLog{
		entries: []audit.AuditEntry{
			{Action: "session_reset", AdminUserID: testAdminID, CreatedAt: "2026-03-13T01:00:00Z"},
			{Action: "memory_migrate_scope", AdminUserID: testAdminID, RoomID: "room-1", UserID: "user-1", FromScope: "room-1::user-1", ToScope: testUserScope, CreatedAt: "2026-03-13T01:01:00Z"},
			{Action: "memory_delete", AdminUserID: testAdminID, MemoryID: "m1", CreatedAt: "2026-03-13T01:02:00Z"},
		},
	}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, auditLog)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/audit?limit=1&offset=0&since=2026-03-13T01:01:00Z", http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)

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

	auditLog := &fakeAuditLog{
		entries: []audit.AuditEntry{
			{Action: "session_reset", AdminUserID: testAdminID, CreatedAt: "2026-03-13T01:00:00Z"},
			{Action: "memory_migrate_scope", AdminUserID: testAdminID, RoomID: "room-1", UserID: "user-1", FromScope: "room-1::user-1", ToScope: testUserScope, CreatedAt: "2026-03-13T01:01:00Z"},
			{Action: "memory_delete", AdminUserID: testAdminID, MemoryID: "m1", CreatedAt: "2026-03-13T01:02:00Z"},
		},
	}
	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, auditLog)

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/audit?limit=1&cursor="+audit.EncodeAuditCursor(1), http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)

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

	handler := NewHandler("secret", []string{testAdminID}, nil, time.Now().UTC(), func(context.Context) StatusResponse { return StatusResponse{Status: "ok"} }, &fakeSessions{}, &fakeMemoryManager{}, &fakeAuditLog{})

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/audit?cursor=bad-cursor", http.NoBody)
	req.Header.Set(HeaderAdminToken, "secret")
	req.Header.Set(HeaderAdminUserID, testAdminID)

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusBadRequest {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusBadRequest, rec.Body.String())
	}
}

func TestBuildStatusResponse(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		Session: config.SessionConfig{MaxTurns: 9, MaxCount: 50, MaxPinned: 10, MaxListSize: 20, TemperatureMax: 1.5}, ObservabilityConfig: config.ObservabilityConfig{OTelExporterEndpoint: "otel:4317"}, IrisConfig: config.IrisConfig{
			IrisRequireHTTP2: true,
			IrisTransport:    "h2c",
		}, MemoryStoreConfig: config.MemoryStoreConfig{
			MemoryTopK:         7,
			MemoryContextLimit: 5,
		}, WebhookConfig: config.WebhookConfig{
			WebhookWorkerCount:   4,
			WebhookQueueSize:     32,
			WorkerProfileVersion: 1,
			WorkerProfileHash:    "profile-hash",
		}, GuardConfig: config.GuardConfig{GuardEnabled: true},
	}

	resp := BuildStatusResponse(cfg, nil, DependencyStatus{Valkey: true}, []string{"iris"})

	if resp.Status != "degraded" {
		t.Fatalf("status = %q, want degraded", resp.Status)
	}

	if !resp.Dependencies.Valkey || resp.Runtime.SessionMaxTurns != 9 || resp.Runtime.MemoryTopK != 7 || !resp.Runtime.GuardEnabled || resp.Runtime.WorkerProfileHash != "profile-hash" {
		t.Fatalf("response = %+v", resp)
	}
}

func TestBuildStatusResponseWithWebhookReceive(t *testing.T) {
	t.Parallel()

	resp := BuildStatusResponseWithWebhookReceive(&config.Config{}, nil, DependencyStatus{}, nil, &WebhookReceiveSummary{
		WorkersConfigured: 8,
		QueueSize:         64,
		Pending:           3,
		InFlight:          2,
		EnqueueRejected:   1,
		QueueFullCount:    1,
		HandlerTimeouts:   4,
	})

	if resp.Runtime.WebhookReceive == nil {
		t.Fatal("WebhookReceive = nil, want diagnostics")
	}

	if resp.Runtime.WebhookReceive.Pending != 3 || resp.Runtime.WebhookReceive.InFlight != 2 {
		t.Fatalf("WebhookReceive = %+v", resp.Runtime.WebhookReceive)
	}
}

func TestQueryParsingHelpers(t *testing.T) {
	t.Parallel()

	limit, err := parsePositiveIntQuery(url.Values{"limit": []string{"99"}}, "limit", 10, 50, "bad")
	if err != nil || limit != 50 {
		t.Fatalf("limit = %d err=%v, want 50 nil", limit, err)
	}

	offset, err := parseNonNegativeIntQuery(url.Values{"offset": []string{"3"}}, "offset", 0, "bad")
	if err != nil || offset != 3 {
		t.Fatalf("offset = %d err=%v, want 3 nil", offset, err)
	}

	since, err := parseRFC3339Query(url.Values{"since": []string{"2026-03-13T01:01:00+09:00"}}, "since", "bad")
	if err != nil {
		t.Fatalf("parseRFC3339Query() error = %v", err)
	}

	if got := formatOptionalRFC3339(since); got != "2026-03-12T16:01:00Z" {
		t.Fatalf("formatOptionalRFC3339() = %q", got)
	}
}
