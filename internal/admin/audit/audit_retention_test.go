package audit

import (
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestStateAuditLogPrunesExpiredEntriesOutsideTail_76f6db7f(t *testing.T) {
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

	length := auditRawLength(t, env)

	if length != 1 {
		t.Fatalf("raw audit list length = %d, want 1 after Append pruned expired head and tail entries", length)
	}
}

func TestStateAuditLogPrunesExpiredEntriesAcrossChunks_76f6db7f(t *testing.T) {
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
		t.Fatalf("page.TotalCount = %d, want 1 with expired entries filtered", page.TotalCount)
	}

	if length := auditRawLength(t, env); length != int64(len(expired)+1) {
		t.Fatalf("raw audit list length after List = %d, want %d (List must not prune)", length, len(expired)+1)
	}

	appendAuditEntries(t.Context(), t, env.log, AuditEntry{
		Action:      testActionSessionReset,
		AdminUserID: testAdminID,
		CreatedAt:   env.now.Format(time.RFC3339),
	})

	if length := auditRawLength(t, env); length != 2 {
		t.Fatalf("raw audit list length after Append = %d, want 2 after chunked pruning", length)
	}
}

func TestIdleAuditRetentionPrunesInBatches(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, time.Hour)

	for range 3 {
		appendAuditEntries(t.Context(), t, env.log, AuditEntry{Action: "expired"})
	}

	reopened := NewStateAuditLog(env.db, 10, time.Hour)

	reopened.now = func() time.Time { return env.now.Add(2 * time.Hour) }

	if page, err := reopened.List(t.Context(), AuditListOptions{}); err != nil || page.TotalCount != 0 {
		t.Fatal("retention after restart depended on an append")
	}

	for _, want := range []int64{2, 1, 0} {
		err := statedb.Write(t.Context(), env.db, func(tx *statedb.Tx) error {
			n, err := reopened.PruneExpired(t.Context(), tx, 2)
			if n != want {
				t.Errorf("pruned %d audit entries, want %d", n, want)
			}

			return err
		})
		if err != nil {
			t.Fatal(err)
		}
	}
}

func auditRawLength(t *testing.T, env auditLogTestEnv) int64 {
	t.Helper()

	var length int64

	if err := env.db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM chatbot_admin_audit`).Scan(&length); err != nil {
		t.Fatal(err)
	}

	return length
}
