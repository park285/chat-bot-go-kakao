package webhookinbox

import (
	"context"
	"log/slog"
	"sync"
	"testing"
	"time"
)

type splitSnapshotFakeStore struct {
	*fakeStore

	mu            sync.Mutex
	activeReads   int
	terminalReads int
	active        activeBacklogSnapshot
	terminal      terminalBacklogSnapshot
}

func (store *splitSnapshotFakeStore) readActiveBacklogSnapshot(context.Context) (activeBacklogSnapshot, error) {
	store.mu.Lock()
	defer store.mu.Unlock()

	store.activeReads++

	return store.active, nil
}

func (store *splitSnapshotFakeStore) readTerminalBacklogSnapshot(context.Context) (terminalBacklogSnapshot, error) {
	store.mu.Lock()
	defer store.mu.Unlock()

	store.terminalReads++

	return store.terminal, nil
}

func TestRuntimeRefreshesActiveAndTerminalSnapshotsAtIndependentCadence(t *testing.T) {
	store := &splitSnapshotFakeStore{
		fakeStore: newFakeStore(),
		active: activeBacklogSnapshot{
			Pending:        3,
			Processing:     2,
			OldestAge:      4 * time.Minute,
			OldestRetryAge: 2 * time.Minute,
		},
		terminal: terminalBacklogSnapshot{
			Dead:          7,
			OldestDeadAge: 3 * time.Hour,
		},
	}
	runtime := &Runtime{store: store, logger: slog.New(slog.DiscardHandler)}
	started := time.Unix(1_700_000_000, 0)

	runtime.refreshBacklogIfDue(t.Context(), started)
	runtime.refreshBacklogIfDue(t.Context(), started.Add(4*time.Second))
	runtime.refreshBacklogIfDue(t.Context(), started.Add(5*time.Second))
	runtime.refreshBacklogIfDue(t.Context(), started.Add(59*time.Second))
	runtime.refreshBacklogIfDue(t.Context(), started.Add(time.Minute))

	store.mu.Lock()
	activeReads, terminalReads := store.activeReads, store.terminalReads
	store.mu.Unlock()
	if activeReads != 3 || terminalReads != 2 {
		t.Fatalf("snapshot reads active=%d terminal=%d, want 3/2", activeReads, terminalReads)
	}

	runtime.snapshotMu.RLock()
	backlog := runtime.backlog
	runtime.snapshotMu.RUnlock()
	if backlog.Pending != 3 || backlog.Processing != 2 || backlog.Dead != 7 {
		t.Fatalf("backlog counts = %#v, want active and terminal snapshots merged", backlog)
	}
	if backlog.OldestAge != 4*time.Minute || backlog.OldestRetryAge != 2*time.Minute || backlog.OldestDeadAge != 3*time.Hour {
		t.Fatalf("backlog ages = %#v, want active and terminal ages preserved", backlog)
	}
}
