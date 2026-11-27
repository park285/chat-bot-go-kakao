package webhookinbox

import (
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestRepositoryPruneTerminalBeforeIsBoundedAndPreservesLiveRows(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	old := time.Now().Add(-8 * 24 * time.Hour)
	recent := time.Now().Add(-time.Hour)

	for index, status := range []string{"completed", "manual_review", "completed"} {
		statedbtest.Exec(t, db, `
			INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, terminal_reason, terminal_at, available_at, created_at, updated_at)
			VALUES ('chatbotgo', ?1, ?2, '{}', ?3, 'fixture terminal', ?4, ?4, ?4, ?4)
		`, fmt.Sprintf("old-%d", index), fmt.Sprintf("order-%d", index), status, old.UnixMilli())
	}

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, terminal_at, available_at, created_at, updated_at)
		VALUES ('chatbotgo', 'recent-terminal', 'recent-order', '{}', 'completed', ?1, ?1, ?1, ?1)
	`, recent.UnixMilli())

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, available_at, created_at, updated_at)
		VALUES ('chatbotgo', 'pending-live', 'pending-order', '{}', 'pending', ?1, ?1, ?1)
	`, time.Now().UnixMilli())

	deleted, err := repo.PruneTerminalBefore(t.Context(), time.Now().Add(-7*24*time.Hour), 2)
	if err != nil || deleted != 2 {
		t.Fatalf("first PruneTerminalBefore() = %d, %v, want 2, nil", deleted, err)
	}

	deleted, err = repo.PruneTerminalBefore(t.Context(), time.Now().Add(-7*24*time.Hour), 2)
	if err != nil || deleted != 1 {
		t.Fatalf("second PruneTerminalBefore() = %d, %v, want 1, nil", deleted, err)
	}

	var remaining int

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT COUNT(*) FROM iris_webhook_inbox`).Scan(&remaining); err != nil {
		t.Fatalf("count remaining rows: %v", err)
	}

	if remaining != 2 {
		t.Fatalf("remaining rows = %d, want recent terminal + pending", remaining)
	}
}
