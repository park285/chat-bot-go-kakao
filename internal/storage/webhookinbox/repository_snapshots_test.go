package webhookinbox

import (
	"strings"
	"testing"
	"time"
)

func TestRepositorySplitBacklogSnapshotsPreserveCombinedSemantics(t *testing.T) {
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

	active, err := repo.readActiveBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("readActiveBacklogSnapshot() error = %v", err)
	}

	terminal, err := repo.readTerminalBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("readTerminalBacklogSnapshot() error = %v", err)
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
	repo, db := newTestRepository(t)
	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, ordering_partition, payload, status, available_at, created_at)
		VALUES
			('ready-first', 'room:one', 'lane:a', '{}'::jsonb, 'pending', NOW(), NOW() - INTERVAL '2 minutes'),
			('blocked-second', 'room:one', 'lane:a', '{}'::jsonb, 'pending', NOW(), NOW()),
			('future-retry', 'room:two', 'lane:b', '{}'::jsonb, 'retry', NOW() + INTERVAL '1 hour', NOW() - INTERVAL '1 hour'),
			('ready-retry', 'room:three', 'lane:c', '{}'::jsonb, 'retry', NOW(), NOW() - INTERVAL '1 minute'),
			('unpartitioned', 'room:four', NULL, '{}'::jsonb, 'pending', NOW(), NOW())`); err != nil {
		t.Fatalf("seed ready snapshot rows: %v", err)
	}

	snapshot, err := repo.ReadReadySnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadReadySnapshot() error = %v", err)
	}

	if snapshot.Depth != 3 || snapshot.OldestAge < 2*time.Minute {
		t.Fatalf("ReadReadySnapshot() = %#v, want three claimable rows and oldest age >= 2m", snapshot)
	}
}

func TestRepositorySplitBacklogSnapshotQueriesUsePartialCoveringIndex(t *testing.T) {
	_, db := newTestRepository(t)

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, payload, status, completed_at
		)
		SELECT 'terminal-' || value, 'room:terminal', '{}'::jsonb, 'succeeded', NOW()
		FROM generate_series(1, 20000) AS value`); err != nil {
		t.Fatalf("seed terminal rows: %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status)
		VALUES
			('active-pending', 'room:active', '{}'::jsonb, 'pending'),
			('active-retry', 'room:active', '{}'::jsonb, 'retry'),
			('active-processing', 'room:active', '{}'::jsonb, 'processing'),
			('active-dead', 'room:active', '{}'::jsonb, 'dead')`); err != nil {
		t.Fatalf("seed split snapshot rows: %v", err)
	}

	if _, err := db.Exec(t.Context(), `VACUUM (ANALYZE) webhook_inbox`); err != nil {
		t.Fatalf("vacuum webhook_inbox: %v", err)
	}

	for _, test := range []struct {
		name  string
		query string
	}{
		{name: "active", query: queryReadActiveBacklogSnapshot},
		{name: "terminal", query: queryReadTerminalBacklogSnapshot},
		{name: "combined", query: queryReadBacklogSnapshot},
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

			if !strings.Contains(plan.String(), "Index Only Scan using idx_webhook_inbox_backlog_snapshot") {
				t.Fatalf("%s snapshot plan did not use covering index:\n%s", test.name, plan.String())
			}

			t.Logf("%s snapshot plan:\n%s", test.name, plan.String())
		})
	}
}
