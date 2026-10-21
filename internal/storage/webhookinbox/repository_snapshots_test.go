package webhookinbox

import (
	"strings"
	"testing"
	"time"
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

	if active.Pending != 2 || active.Processing != 0 {
		t.Fatalf("active snapshot = %#v, want pending+retry=2 processing=0", active)
	}

	if active.OldestRetryAge < 2*time.Minute {
		t.Fatalf("active oldest retry age = %v, want >= 2m", active.OldestRetryAge)
	}

	if active.OldestAge < 2*time.Minute || active.OldestAge > time.Hour {
		t.Fatalf("active oldest age = %v, want backlog-only age", active.OldestAge)
	}

	if terminal.Dead != 1 || terminal.UnresolvedDead != 1 || terminal.OldestDeadAge < time.Hour {
		t.Fatalf("terminal snapshot = %#v, want one dead row aged >= 1h", terminal)
	}
}

func TestRepositoryReadySnapshotUsesClaimDueAndOrderingPredicate(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, available_at, created_at)
		VALUES
			('chatbotgo', 'ready-first', 'room:one:lane:a', '{}'::jsonb, 'pending', NOW(), NOW() - INTERVAL '2 minutes'),
			('chatbotgo', 'blocked-second', 'room:one:lane:a', '{}'::jsonb, 'pending', NOW(), NOW()),
			('chatbotgo', 'future-retry', 'room:two:lane:b', '{}'::jsonb, 'pending', NOW() + INTERVAL '1 hour', NOW() - INTERVAL '1 hour'),
			('chatbotgo', 'ready-retry', 'room:three:lane:c', '{}'::jsonb, 'pending', NOW(), NOW() - INTERVAL '1 minute'),
			('chatbotgo', 'unpartitioned', 'room:four', '{}'::jsonb, 'pending', NOW(), NOW())`); err != nil {
		t.Fatalf("seed ready snapshot rows: %v", err)
	}

	snapshot, err := repo.ReadReadySnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadReadySnapshot() error = %v", err)
	}

	if snapshot.Depth != 3 || snapshot.OldestAge < 0 || snapshot.OldestAge > 5*time.Second {
		t.Fatalf("ReadReadySnapshot() = %#v, want three newly eligible rows without historical admission age", snapshot)
	}

	active, err := repo.ReadActiveBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadActiveBacklogSnapshot() error = %v", err)
	}

	if active.Pending != 5 || active.Processing != 0 || active.OldestAge < time.Hour {
		t.Fatalf("active backlog = %#v, want all five pending rows including blocked and future work", active)
	}
}

func TestRepositoryBacklogSnapshotQueriesUsePartialCoveringIndex(t *testing.T) {
	_, db := newTestRepository(t)

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, terminal_at
		)
		SELECT 'chatbotgo', 'terminal-' || value, 'room:terminal', '{}'::jsonb, 'completed', NOW()
		FROM generate_series(1, 20000) AS value`); err != nil {
		t.Fatalf("seed terminal rows: %v", err)
	}

	seedSnapshotActiveRows(t, db)

	if _, err := db.Exec(t.Context(), `VACUUM (ANALYZE) iris_webhook_inbox`); err != nil {
		t.Fatalf("vacuum iris_webhook_inbox: %v", err)
	}

	for _, test := range []struct {
		name  string
		query string
	}{
		{name: "active", query: queryReadActiveBacklogSnapshot},
		{name: "terminal", query: queryReadTerminalBacklogSnapshot},
	} {
		t.Run(test.name, func(t *testing.T) {
			rows, err := db.Query(t.Context(), `EXPLAIN (COSTS OFF) `+test.query)
			if err != nil {
				t.Fatalf("explain %s snapshot: %v", test.name, err)
			}

			defer rows.Close()

			var plan strings.Builder

			for rows.Next() {
				var line string

				if scanErr := rows.Scan(&line); scanErr != nil {
					t.Fatalf("scan %s explain plan: %v", test.name, scanErr)
				}

				plan.WriteString(line)
				plan.WriteByte('\n')
			}

			if rows.Err() != nil {
				t.Fatalf("iterate %s explain plan: %v", test.name, rows.Err())
			}

			index := "idx_chatbot_inbox_backlog"

			if test.name == "terminal" {
				index = "idx_iris_webhook_inbox_prune_manual_review"
			}

			if !strings.Contains(plan.String(), "Index Only Scan using "+index) {
				t.Fatalf("%s snapshot plan did not use covering index:\n%s", test.name, plan.String())
			}

			t.Logf("%s snapshot plan:\n%s", test.name, plan.String())
		})
	}
}
