package webhookinbox

import (
	"context"
	"errors"
	"fmt"

	"github.com/park285/shared-go/postgres/pgxdb"
)

var _ Store = (*Repository)(nil)

func (r *Repository) ReadActiveBacklogSnapshot(ctx context.Context) (ActiveBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return ActiveBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var oldestRetrySeconds float64

	if err := pgxdb.QueryRow(ctx, r.pool, readActiveBacklogSnapshotSQL).Scan(&oldestRetrySeconds); err != nil {
		return ActiveBacklogSnapshot{}, fmt.Errorf("read active webhook inbox backlog snapshot: %w", err)
	}

	return ActiveBacklogSnapshot{OldestRetryAge: backlogAge(oldestRetrySeconds)}, nil
}

func (r *Repository) ReadTerminalBacklogSnapshot(ctx context.Context) (TerminalBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return TerminalBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot          TerminalBacklogSnapshot
		oldestDeadSeconds float64
	)

	if err := pgxdb.QueryRow(ctx, r.pool, readTerminalBacklogSnapshotSQL).Scan(
		&snapshot.Dead,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return TerminalBacklogSnapshot{}, fmt.Errorf("read terminal webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}
