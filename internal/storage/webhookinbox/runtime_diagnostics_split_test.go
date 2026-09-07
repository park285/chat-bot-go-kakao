package webhookinbox

import (
	"context"
	"errors"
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
	terminalErrs  []error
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

	read := store.terminalReads
	store.terminalReads++

	if read < len(store.terminalErrs) && store.terminalErrs[read] != nil {
		return terminalBacklogSnapshot{}, store.terminalErrs[read]
	}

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
			Dead:           7,
			UnresolvedDead: 3,
			OldestDeadAge:  3 * time.Hour,
		},
	}
	runtime := &Runtime{store: store, logger: slog.Default()}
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

	if backlog.Pending != 3 || backlog.Processing != 2 || backlog.Dead != 7 || backlog.UnresolvedDead != 3 {
		t.Fatalf("backlog counts = %#v, want active and terminal snapshots merged", backlog)
	}

	if backlog.OldestAge != 4*time.Minute || backlog.OldestRetryAge != 2*time.Minute || backlog.OldestDeadAge != 3*time.Hour {
		t.Fatalf("backlog ages = %#v, want active and terminal ages preserved", backlog)
	}
}

func TestRuntimeRetriesFailedTerminalSnapshotWithoutRefreshingSuccessTooEarly(t *testing.T) {
	store := &splitSnapshotFakeStore{
		fakeStore: newFakeStore(),
		terminal: terminalBacklogSnapshot{
			Dead:           7,
			UnresolvedDead: 3,
			OldestDeadAge:  3 * time.Hour,
		},
		terminalErrs: []error{errors.New("terminal snapshot unavailable")},
	}
	runtime := &Runtime{
		store:  store,
		logger: slog.Default(),
		backlog: BacklogSnapshot{
			Dead:           1,
			UnresolvedDead: 1,
			OldestDeadAge:  time.Hour,
		},
	}
	started := time.Unix(1_700_000_000, 0)

	runtime.refreshTerminalBacklogIfDue(t.Context(), started, store)
	assertTerminalSnapshotReads(t, store, 1)
	assertTerminalBacklog(t, runtime, 1, 1, time.Hour)

	runtime.refreshTerminalBacklogIfDue(
		t.Context(),
		started.Add(terminalBacklogSnapshotRetryInterval-time.Nanosecond),
		store,
	)
	assertTerminalSnapshotReads(t, store, 1)

	retriedAt := started.Add(terminalBacklogSnapshotRetryInterval)
	runtime.refreshTerminalBacklogIfDue(t.Context(), retriedAt, store)
	assertTerminalSnapshotReads(t, store, 2)
	assertTerminalBacklog(t, runtime, 7, 3, 3*time.Hour)

	runtime.refreshTerminalBacklogIfDue(
		t.Context(),
		retriedAt.Add(terminalBacklogSnapshotRefreshInterval-time.Nanosecond),
		store,
	)
	assertTerminalSnapshotReads(t, store, 2)

	runtime.refreshTerminalBacklogIfDue(
		t.Context(),
		retriedAt.Add(terminalBacklogSnapshotRefreshInterval),
		store,
	)
	assertTerminalSnapshotReads(t, store, 3)
}

func assertTerminalSnapshotReads(t *testing.T, store *splitSnapshotFakeStore, want int) {
	t.Helper()

	store.mu.Lock()
	defer store.mu.Unlock()

	if store.terminalReads != want {
		t.Fatalf("terminal snapshot reads = %d, want %d", store.terminalReads, want)
	}
}

func TestRuntimeRefreshesResolvedDeadAtExistingTerminalCadence(t *testing.T) {
	store := &splitSnapshotFakeStore{
		fakeStore: newFakeStore(),
		terminal:  terminalBacklogSnapshot{Dead: 8, UnresolvedDead: 8, OldestDeadAge: time.Hour},
	}
	runtime := &Runtime{store: store, logger: slog.Default()}
	started := time.Unix(1_700_000_000, 0)
	runtime.refreshBacklogIfDue(t.Context(), started)
	assertTerminalBacklog(t, runtime, 8, 8, time.Hour)

	store.mu.Lock()

	store.terminal.UnresolvedDead = 0
	store.mu.Unlock()
	runtime.refreshBacklogIfDue(t.Context(), started.Add(time.Minute-time.Nanosecond))
	assertTerminalBacklog(t, runtime, 8, 8, time.Hour)
	runtime.refreshBacklogIfDue(t.Context(), started.Add(time.Minute))
	assertTerminalBacklog(t, runtime, 8, 0, time.Hour)
}

func assertTerminalBacklog(t *testing.T, runtime *Runtime, wantDead, wantUnresolved int, wantOldestDeadAge time.Duration) {
	t.Helper()

	diagnostics := runtime.Diagnostics()
	if diagnostics.DeadRows != wantDead || diagnostics.UnresolvedDeadRows != wantUnresolved || diagnostics.OldestDeadAge != wantOldestDeadAge {
		t.Fatalf("terminal diagnostics = %#v, want dead=%d unresolved=%d oldest_dead_age=%v", diagnostics, wantDead, wantUnresolved, wantOldestDeadAge)
	}
}
