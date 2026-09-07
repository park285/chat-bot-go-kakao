package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

var (
	queryReadActiveBacklogSnapshot   = sqlutil.MustQuery(queryFS, "queries/read_active_backlog_snapshot.sql")
	queryReadTerminalBacklogSnapshot = sqlutil.MustQuery(queryFS, "queries/read_terminal_backlog_snapshot.sql")
)

type activeBacklogSnapshot struct {
	Pending        int
	Processing     int
	OldestAge      time.Duration
	OldestRetryAge time.Duration
}

type terminalBacklogSnapshot struct {
	Dead           int
	UnresolvedDead int
	OldestDeadAge  time.Duration
}

var _ splitBacklogSnapshotStore = (*Repository)(nil)

func (r *Repository) readActiveBacklogSnapshot(ctx context.Context) (activeBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return activeBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot           activeBacklogSnapshot
		oldestSeconds      float64
		oldestRetrySeconds float64
	)

	if err := r.pool.QueryRow(ctx, queryReadActiveBacklogSnapshot).Scan(
		&snapshot.Pending,
		&snapshot.Processing,
		&oldestSeconds,
		&oldestRetrySeconds,
	); err != nil {
		return activeBacklogSnapshot{}, fmt.Errorf("read active webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestAge = backlogAge(oldestSeconds)
	snapshot.OldestRetryAge = backlogAge(oldestRetrySeconds)

	return snapshot, nil
}

func (r *Repository) readTerminalBacklogSnapshot(ctx context.Context) (terminalBacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return terminalBacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot          terminalBacklogSnapshot
		oldestDeadSeconds float64
	)

	if err := r.pool.QueryRow(ctx, queryReadTerminalBacklogSnapshot).Scan(
		&snapshot.Dead,
		&oldestDeadSeconds,
		&snapshot.UnresolvedDead,
	); err != nil {
		return terminalBacklogSnapshot{}, fmt.Errorf("read terminal webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}
