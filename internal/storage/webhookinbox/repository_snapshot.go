package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"time"
)

func (r *Repository) ReadReadySnapshot(ctx context.Context) (ReadySnapshot, error) {
	if r == nil || r.pool == nil {
		return ReadySnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	core, err := r.core(r.pool)
	if err != nil {
		return ReadySnapshot{}, err
	}

	snapshot, err := core.InboxReadySnapshot(ctx)
	if err != nil {
		return ReadySnapshot{}, fmt.Errorf("read webhook inbox ready snapshot: %w", err)
	}

	return ReadySnapshot{Depth: int(snapshot.Ready), OldestAge: snapshot.OldestAge}, nil
}

func backlogAge(seconds float64) time.Duration {
	if seconds <= 0 {
		return 0
	}

	return time.Duration(seconds * float64(time.Second))
}
