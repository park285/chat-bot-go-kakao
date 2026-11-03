package webhookinbox

import (
	"context"
	"errors"
	"fmt"
)

var _ Store = (*Repository)(nil)

func (r *Repository) ReadActiveBacklogSnapshot(ctx context.Context) (ActiveBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return ActiveBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot           ActiveBacklogSnapshot
		oldestSeconds      float64
		oldestRetrySeconds float64
	)

	if err := r.pool.QueryRow(ctx, readActiveBacklogSnapshotSQL).Scan(
		&snapshot.Pending,
		&snapshot.Processing,
		&oldestSeconds,
		&oldestRetrySeconds,
	); err != nil {
		return ActiveBacklogSnapshot{}, fmt.Errorf("read active webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestAge = backlogAge(oldestSeconds)
	snapshot.OldestRetryAge = backlogAge(oldestRetrySeconds)

	return snapshot, nil
}

func (r *Repository) ReadTerminalBacklogSnapshot(ctx context.Context) (TerminalBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return TerminalBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot          TerminalBacklogSnapshot
		oldestDeadSeconds float64
	)

	if err := r.pool.QueryRow(ctx, readTerminalBacklogSnapshotSQL).Scan(
		&snapshot.Dead,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return TerminalBacklogSnapshot{}, fmt.Errorf("read terminal webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}
