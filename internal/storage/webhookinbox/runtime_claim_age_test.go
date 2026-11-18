package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/stretchr/testify/require"
)

type delayedClaimStore struct {
	*fakeStore

	item      Item
	available time.Time
}

func (s *delayedClaimStore) Claim(ctx context.Context, _ int) (ClaimResult, error) {
	if s.item.ID == 0 {
		return ClaimResult{}, nil
	}

	timer := time.NewTimer(time.Until(s.available))
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return ClaimResult{}, ctx.Err()
	case <-timer.C:
	}

	item := s.item

	s.item = Item{}

	return ClaimResult{Items: []Item{item}}, nil
}

func TestRuntimeClaimLatencyConsumesQueueAge(t *testing.T) {
	t.Parallel()

	createdAt := time.Now()
	store := &delayedClaimStore{
		fakeStore: newFakeStore(),
		item:      Item{ID: 91, MessageID: "delayed-claim", CreatedAt: createdAt, Attempts: 1},
		available: createdAt.Add(200 * time.Millisecond),
	}
	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}
	config := testRuntimeConfig()

	config.MaxQueueAge = 100 * time.Millisecond

	runtime, err := NewRuntime(t.Context(), store, handler, config)
	require.NoError(t, err)
	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	waitForStoreResult(t, store.fakeStore)

	select {
	case <-handler.called:
		t.Error("handler ran after the claim query consumed the remaining queue age")
	default:
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	require.Len(t, store.stale, 1)
	require.Empty(t, store.succeeded)
	require.Empty(t, store.retried)
}
