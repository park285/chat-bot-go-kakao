package webhookinbox

import (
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
	if terminal.Dead != 1 || terminal.OldestDeadAge < time.Hour {
		t.Fatalf("terminal snapshot = %#v, want one dead row aged >= 1h", terminal)
	}
}
