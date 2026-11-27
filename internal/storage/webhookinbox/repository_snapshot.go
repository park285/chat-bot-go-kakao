package webhookinbox

import (
	"context"
	"fmt"
	"time"
)

func (r *Repository) ReadReadySnapshot(ctx context.Context) (ReadySnapshot, error) {
	if !r.available() {
		return ReadySnapshot{}, errRepositoryUnavailable
	}

	snapshot, err := r.store.InboxReadySnapshot(ctx)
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
