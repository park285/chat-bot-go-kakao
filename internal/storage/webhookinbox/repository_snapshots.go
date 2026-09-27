package webhookinbox

import (
	"context"
	"errors"
	"fmt"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

var (
	queryReadActiveBacklogSnapshot   = sqlutil.MustQuery(queryFS, "queries/read_active_backlog_snapshot.sql")
	queryReadTerminalBacklogSnapshot = sqlutil.MustQuery(queryFS, "queries/read_terminal_backlog_snapshot.sql")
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

	if err := r.pool.QueryRow(ctx, queryReadActiveBacklogSnapshot).Scan(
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

	if err := r.pool.QueryRow(ctx, queryReadTerminalBacklogSnapshot).Scan(
		&snapshot.Dead,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return TerminalBacklogSnapshot{}, fmt.Errorf("read terminal webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}
