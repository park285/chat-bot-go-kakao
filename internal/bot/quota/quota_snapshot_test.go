package quota

import (
	"errors"
	"testing"
	"time"
)

func TestSnapshotReadsKSTUsageWithoutReservation(t *testing.T) {
	repo := &stubRepo{usage: 2}
	enforcer := NewEnforcer(repo, 3, nil)

	enforcer.now = func() time.Time { return time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC) }

	snapshot, err := enforcer.Snapshot(t.Context(), "user-1")
	if err != nil {
		t.Fatalf("Snapshot() error = %v", err)
	}

	if snapshot.Used != 2 || snapshot.Limit != 3 || snapshot.UsedDate.Day() != 19 {
		t.Fatalf("Snapshot() = %#v, want 2/3 on KST July 19", snapshot)
	}

	if repo.usageCalls != 1 || repo.reserveCalls != 0 {
		t.Fatalf("repo calls = usage %d, reserve %d; want 1, 0", repo.usageCalls, repo.reserveCalls)
	}
}

func TestSnapshotFailsWhenUnavailable(t *testing.T) {
	_, err := NewUnavailableEnforcer(3, true, nil).Snapshot(t.Context(), "user-1")
	if !errors.Is(err, ErrUnavailable) {
		t.Fatalf("Snapshot() error = %v, want ErrUnavailable", err)
	}
}
