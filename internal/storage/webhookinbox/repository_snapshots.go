package webhookinbox

import (
	"context"
	"fmt"
	"time"
)

var _ Store = (*Repository)(nil)

func (r *Repository) ReadActiveBacklogSnapshot(ctx context.Context) (ActiveBacklogSnapshot, error) {
	if !r.available() {
		return ActiveBacklogSnapshot{}, errRepositoryUnavailable
	}

	var oldestRetrySeconds float64

	if err := r.db.Reader().QueryRowContext(ctx, readActiveBacklogSnapshotSQL, time.Now().UnixMilli()).Scan(&oldestRetrySeconds); err != nil {
		return ActiveBacklogSnapshot{}, fmt.Errorf("read active webhook inbox backlog snapshot: %w", err)
	}

	return ActiveBacklogSnapshot{OldestRetryAge: backlogAge(oldestRetrySeconds)}, nil
}

func (r *Repository) ReadTerminalBacklogSnapshot(ctx context.Context) (TerminalBacklogSnapshot, error) {
	if !r.available() {
		return TerminalBacklogSnapshot{}, errRepositoryUnavailable
	}

	var (
		snapshot          TerminalBacklogSnapshot
		oldestDeadSeconds float64
	)

	if err := r.db.Reader().QueryRowContext(ctx, readTerminalBacklogSnapshotSQL, time.Now().UnixMilli()).Scan(
		&snapshot.Dead,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return TerminalBacklogSnapshot{}, fmt.Errorf("read terminal webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}
