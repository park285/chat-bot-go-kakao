package webhookinbox

import (
	"fmt"
	"testing"
	"time"
)

func TestRepositoryPruneTerminalBeforeIsBoundedAndPreservesLiveRows(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	old := time.Now().Add(-8 * 24 * time.Hour)
	recent := time.Now().Add(-time.Hour)

	for index, status := range []string{"completed", "manual_review", "completed"} {
		_, err := db.Exec(t.Context(), `
			INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, terminal_reason, terminal_at, created_at, updated_at)
			VALUES ('chatbotgo', $1, $2, '{}'::jsonb, $3, 'fixture terminal', $4, $4, $4)
		`, fmt.Sprintf("old-%d", index), fmt.Sprintf("order-%d", index), status, old)
		if err != nil {
			t.Fatalf("insert old terminal row: %v", err)
		}
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, terminal_at)
		VALUES ('chatbotgo', 'recent-terminal', 'recent-order', '{}'::jsonb, 'completed', $1)
	`, recent); err != nil {
		t.Fatalf("insert recent terminal row: %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status)
		VALUES ('chatbotgo', 'pending-live', 'pending-order', '{}'::jsonb, 'pending')
	`); err != nil {
		t.Fatalf("insert pending row: %v", err)
	}

	deleted, err := repo.PruneTerminalBefore(t.Context(), time.Now().Add(-7*24*time.Hour), 2)
	if err != nil || deleted != 2 {
		t.Fatalf("first PruneTerminalBefore() = %d, %v, want 2, nil", deleted, err)
	}

	deleted, err = repo.PruneTerminalBefore(t.Context(), time.Now().Add(-7*24*time.Hour), 2)
	if err != nil || deleted != 1 {
		t.Fatalf("second PruneTerminalBefore() = %d, %v, want 1, nil", deleted, err)
	}

	var remaining int

	if err := db.QueryRow(t.Context(), `SELECT COUNT(*) FROM iris_webhook_inbox`).Scan(&remaining); err != nil {
		t.Fatalf("count remaining rows: %v", err)
	}

	if remaining != 2 {
		t.Fatalf("remaining rows = %d, want recent terminal + pending", remaining)
	}
}
