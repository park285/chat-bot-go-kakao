package webhookinbox

import (
	"fmt"
	"testing"
	"time"
)

func TestRepositoryPruneTerminalBeforeIsBoundedAndPreservesLiveRows(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	old := time.Now().Add(-48 * time.Hour)
	recent := time.Now().Add(-time.Hour)

	for index, status := range []string{"succeeded", "dead", "stale"} {
		_, err := db.ExecContext(t.Context(), `
			INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, completed_at, created_at, updated_at)
			VALUES ($1, $2, '{}'::jsonb, $3, $4, $4, $4)
		`, fmt.Sprintf("old-%d", index), fmt.Sprintf("order-%d", index), status, old)
		if err != nil {
			t.Fatalf("insert old terminal row: %v", err)
		}
	}

	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, completed_at)
		VALUES ('recent-terminal', 'recent-order', '{}'::jsonb, 'succeeded', $1)
	`, recent); err != nil {
		t.Fatalf("insert recent terminal row: %v", err)
	}

	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status)
		VALUES ('pending-live', 'pending-order', '{}'::jsonb, 'pending')
	`); err != nil {
		t.Fatalf("insert pending row: %v", err)
	}

	deleted, err := repo.PruneTerminalBefore(t.Context(), time.Now().Add(-24*time.Hour), 2)
	if err != nil || deleted != 2 {
		t.Fatalf("first PruneTerminalBefore() = %d, %v, want 2, nil", deleted, err)
	}

	deleted, err = repo.PruneTerminalBefore(t.Context(), time.Now().Add(-24*time.Hour), 2)
	if err != nil || deleted != 1 {
		t.Fatalf("second PruneTerminalBefore() = %d, %v, want 1, nil", deleted, err)
	}

	var remaining int

	if err := db.QueryRowContext(t.Context(), `SELECT COUNT(*) FROM webhook_inbox`).Scan(&remaining); err != nil {
		t.Fatalf("count remaining rows: %v", err)
	}

	if remaining != 2 {
		t.Fatalf("remaining rows = %d, want recent terminal + pending", remaining)
	}
}
