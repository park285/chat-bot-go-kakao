package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"
)

type blockingReadySnapshotStore struct {
	*fakeStore

	started chan struct{}
	release chan struct{}
}

func (s *blockingReadySnapshotStore) ReadReadySnapshot(context.Context) (ReadySnapshot, error) {
	select {
	case s.started <- struct{}{}:
	default:
	}

	<-s.release

	return ReadySnapshot{}, nil
}

func TestCloseContextJoinsQueueSampler(t *testing.T) {
	store := &blockingReadySnapshotStore{fakeStore: newFakeStore(), started: make(chan struct{}, 1), release: make(chan struct{})}

	runtime, err := NewRuntime(t.Context(), store, permanentFailureHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatal(err)
	}

	select {
	case <-store.started:
	case <-time.After(time.Second):
		t.Fatal("queue sampler did not read the ready snapshot")
	}

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	if err := runtime.CloseContext(ctx); !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("CloseContext() error = %v, want queue sampler join deadline", err)
	}

	close(store.release)
	closeRuntimeForTest(t, runtime)
}
