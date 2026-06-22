package audit

import (
	"fmt"
	"testing"
	"time"
)

func TestValkeyAuditLogPrunesExpiredEntriesOutsideTail_76f6db7f(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, time.Hour)
	appendAuditEntries(t.Context(), t, env.log,
		AuditEntry{
			Action:      testActionSessionReset,
			AdminUserID: testAdminID,
			CreatedAt:   env.now.Add(-2 * time.Hour).Format(time.RFC3339),
		},
		AuditEntry{
			Action:      auditActionMemoryDelete,
			AdminUserID: testAdminID,
			CreatedAt:   env.now.Add(-30 * time.Minute).Format(time.RFC3339),
		},
		AuditEntry{
			Action:      testActionSessionReset,
			AdminUserID: testAdminID,
			CreatedAt:   env.now.Add(-90 * time.Minute).Format(time.RFC3339),
		},
	)

	if _, err := env.log.List(t.Context(), AuditListOptions{Limit: 10}); err != nil {
		t.Fatalf("List() error = %v", err)
	}

	length, err := env.client.Do(t.Context(), env.client.B().Llen().Key(env.log.key).Build()).ToInt64()
	if err != nil {
		t.Fatalf("LLEN audit log error = %v", err)
	}

	if length != 1 {
		t.Fatalf("raw audit list length = %d, want 1 after pruning expired head and tail entries", length)
	}
}

func TestValkeyAuditLogPrunesExpiredEntriesAcrossChunks_76f6db7f(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, 0)

	env.log.maxEntries = AuditListChunkSize*2 + 16

	appendAuditEntries(t.Context(), t, env.log, AuditEntry{
		Action:      auditActionMemoryDelete,
		AdminUserID: testAdminID,
		CreatedAt:   env.now.Add(-30 * time.Minute).Format(time.RFC3339),
	})

	expired := make([]AuditEntry, AuditListChunkSize+6)
	for i := range expired {
		expired[i] = AuditEntry{
			Action:      testActionSessionReset,
			AdminUserID: testAdminID,
			UserID:      fmt.Sprintf("expired-user-%02d", i),
			CreatedAt:   env.now.Add(-2 * time.Hour).Format(time.RFC3339),
		}
	}

	appendAuditEntries(t.Context(), t, env.log, expired...)

	env.log.retention = time.Hour

	page, err := env.log.List(t.Context(), AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if page.TotalCount != 1 {
		t.Fatalf("page.TotalCount = %d, want 1 after chunked pruning", page.TotalCount)
	}

	length, err := env.client.Do(t.Context(), env.client.B().Llen().Key(env.log.key).Build()).ToInt64()
	if err != nil {
		t.Fatalf("LLEN audit log error = %v", err)
	}

	if length != 1 {
		t.Fatalf("raw audit list length = %d, want 1 after chunked pruning", length)
	}
}
