package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"time"
)

func (r *Repository) ReadBacklogSnapshot(ctx context.Context) (BacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return BacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot           BacklogSnapshot
		oldestSeconds      float64
		oldestRetrySeconds float64
		oldestDeadSeconds  float64
	)

	if err := r.pool.QueryRow(ctx, queryReadBacklogSnapshot).Scan(
		&snapshot.Pending,
		&snapshot.Processing,
		&oldestSeconds,
		&snapshot.Dead,
		&oldestRetrySeconds,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return BacklogSnapshot{}, fmt.Errorf("read webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestAge = backlogAge(oldestSeconds)
	snapshot.OldestRetryAge = backlogAge(oldestRetrySeconds)
	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}

func (r *Repository) ReadReadySnapshot(ctx context.Context) (ReadySnapshot, error) {
	if r == nil || r.pool == nil {
		return ReadySnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot      ReadySnapshot
		oldestSeconds float64
	)

	if err := r.pool.QueryRow(ctx, queryReadReadySnapshot).Scan(&snapshot.Depth, &oldestSeconds); err != nil {
		return ReadySnapshot{}, fmt.Errorf("read webhook inbox ready snapshot: %w", err)
	}

	snapshot.OldestAge = backlogAge(oldestSeconds)

	return snapshot, nil
}

func backlogAge(seconds float64) time.Duration {
	if seconds <= 0 {
		return 0
	}

	return time.Duration(seconds * float64(time.Second))
}
