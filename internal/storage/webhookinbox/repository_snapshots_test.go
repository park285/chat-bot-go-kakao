package webhookinbox

import (
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestRepositoryBacklogSnapshotsSeparateDeadFromBacklog(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "dead-row", "retry-row", "pending-row")

	claim, err := repo.Claim(t.Context(), 2)
	if err != nil || len(claim.Items) != 2 {
		t.Fatalf("Claim() items=%d error=%v, want 2", len(claim.Items), err)
	}

	items := indexTransitionItems(claim.Items)
	if _, markErr := repo.MarkRetry(
		t.Context(),
		items["dead-row"],
		string(JobOutcomePermanentFailure),
		time.Now(),
		6,
	); markErr != nil {
		t.Fatalf("MarkRetry(dead) error = %v", markErr)
	}

	if _, markErr := repo.MarkRetry(
		t.Context(),
		items["retry-row"],
		"failed",
		time.Now().Add(time.Hour),
		6,
	); markErr != nil {
		t.Fatalf("MarkRetry(retry) error = %v", markErr)
	}

	ageBacklogRows(t, db)

	active, err := repo.ReadActiveBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadActiveBacklogSnapshot() error = %v", err)
	}

	terminal, err := repo.ReadTerminalBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadTerminalBacklogSnapshot() error = %v", err)
	}

	if active.OldestRetryAge < 2*time.Minute || active.OldestRetryAge > time.Hour {
		t.Fatalf("active oldest retry age = %v, want retry row age without dead row age", active.OldestRetryAge)
	}

	if terminal.Dead != 1 || terminal.UnresolvedDead != 1 || terminal.OldestDeadAge < time.Hour {
		t.Fatalf("terminal snapshot = %#v, want one dead row aged >= 1h", terminal)
	}
}

func TestRepositoryReadySnapshotUsesClaimDueAndOrderingPredicate(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now()

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, available_at, created_at, updated_at)
		VALUES
			('chatbotgo', 'ready-first', 'room:one:lane:a', '{}', 'pending', ?1, ?2, ?1),
			('chatbotgo', 'blocked-second', 'room:one:lane:a', '{}', 'pending', ?1, ?1, ?1),
			('chatbotgo', 'future-retry', 'room:two:lane:b', '{}', 'pending', ?3, ?4, ?1),
			('chatbotgo', 'ready-retry', 'room:three:lane:c', '{}', 'pending', ?1, ?5, ?1),
			('chatbotgo', 'unpartitioned', 'room:four', '{}', 'pending', ?1, ?1, ?1)`,
		now.UnixMilli(), now.Add(-2*time.Minute).UnixMilli(), now.Add(time.Hour).UnixMilli(), now.Add(-time.Hour).UnixMilli(), now.Add(-time.Minute).UnixMilli())

	snapshot, err := repo.ReadReadySnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadReadySnapshot() error = %v", err)
	}

	if snapshot.Depth != 3 || snapshot.OldestAge < 0 || snapshot.OldestAge > 5*time.Second {
		t.Fatalf("ReadReadySnapshot() = %#v, want three newly eligible rows without historical admission age", snapshot)
	}
}

func TestRepositoryBacklogSnapshotQueriesUsePartialCoveringIndex(t *testing.T) {
	_, db := newTestRepository(t)

	statedbtest.Exec(t, db, `
		WITH RECURSIVE series(value) AS (SELECT 1 UNION ALL SELECT value + 1 FROM series WHERE value < 20000)
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, terminal_at, available_at, created_at, updated_at
		)
		SELECT 'chatbotgo', 'terminal-' || value, 'room:terminal', '{}', 'completed', ?1, ?1, ?1, ?1
		FROM series`, time.Now().UnixMilli())

	seedSnapshotActiveRows(t, db)

	statedbtest.Exec(t, db, `ANALYZE`)

	for _, test := range []struct {
		name  string
		query string
	}{
		{name: "active", query: readActiveBacklogSnapshotSQL},
		{name: "terminal", query: readTerminalBacklogSnapshotSQL},
	} {
		t.Run(test.name, func(t *testing.T) {
			rows, err := db.Reader().QueryContext(t.Context(), `EXPLAIN QUERY PLAN `+test.query, time.Now().UnixMilli())
			if err != nil {
				t.Fatalf("explain %s snapshot: %v", test.name, err)
			}

			defer rows.Close()

			var plan strings.Builder

			for rows.Next() {
				var (
					id, parent, unused int
					line               string
				)

				if scanErr := rows.Scan(&id, &parent, &unused, &line); scanErr != nil {
					t.Fatalf("scan %s explain plan: %v", test.name, scanErr)
				}

				plan.WriteString(line)
				plan.WriteByte('\n')
			}

			if rows.Err() != nil {
				t.Fatalf("iterate %s explain plan: %v", test.name, rows.Err())
			}

			indexes := []string{"idx_chatbot_inbox_backlog", "idx_iris_webhook_inbox_pending_age"}

			if test.name == "terminal" {
				indexes = []string{"idx_iris_webhook_inbox_prune_manual_review"}
			}

			if !slices.ContainsFunc(indexes, func(index string) bool {
				return strings.Contains(plan.String(), "USING COVERING INDEX "+index+" ")
			}) {
				t.Fatalf("%s snapshot plan did not use a partial covering index %v:\n%s", test.name, indexes, plan.String())
			}

			t.Logf("%s snapshot plan:\n%s", test.name, plan.String())
		})
	}
}
