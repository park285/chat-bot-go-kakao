package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
)

type panickingLoopStore struct {
	*fakeStore

	loop string
}

func (s *panickingLoopStore) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if s.loop == "consumer" {
		panic("claim failure")
	}

	return s.fakeStore.Claim(ctx, limit)
}

func (s *panickingLoopStore) RecoverExpiredClaims(ctx context.Context, now time.Time, attempts, limit int) (RecoveryResult, error) {
	if s.loop == "maintenance" {
		panic("recovery failure")
	}

	return s.fakeStore.RecoverExpiredClaims(ctx, now, attempts, limit)
}

func TestRuntimeRequiredLoopExitRejectsAdmission(t *testing.T) {
	t.Parallel()

	for _, loop := range []string{"consumer", "maintenance"} {
		t.Run(loop, func(t *testing.T) {
			t.Parallel()

			store := &panickingLoopStore{fakeStore: newFakeStore(), loop: loop}

			runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
			if err != nil {
				t.Fatal(err)
			}

			t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

			done := runtime.done

			if loop == "maintenance" {
				done = runtime.maintenanceDone
			}

			select {
			case <-done:
			case <-time.After(time.Second):
				t.Fatal("required loop did not exit")
			}

			if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}, nil); err == nil {
				t.Fatal("runtime accepted a new message after its required loop exited")
			}
		})
	}
}

func TestRuntimeParentCancellationStopsWorkAndAdmission(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	store := newFakeStore()

	store.claims = [][]Item{{{ID: 1, MessageID: "message:cancel-runtime", CreatedAt: time.Now(), Attempts: 1}}}

	started := make(chan struct{})
	canceled := make(chan struct{})
	handler := processingFailureHandler(func(ctx context.Context) {
		close(started)
		<-ctx.Done()
		close(canceled)
	})

	runtime, err := NewRuntime(ctx, store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("handler did not start")
	}

	cancel()

	if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}, nil); err == nil {
		t.Fatal("canceled runtime admitted a new message")
	}

	for name, done := range map[string]<-chan struct{}{"handler": canceled, "consumer": runtime.done, "maintenance": runtime.maintenanceDone} {
		select {
		case <-done:
		case <-time.After(time.Second):
			t.Fatalf("%s ignored runtime cancellation", name)
		}
	}

	if err := runtime.Err(); err != nil {
		t.Fatalf("parent cancellation was misclassified as loop failure: %v", err)
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.admitted) != 0 {
		t.Fatal("canceled admission reached the store")
	}
}

type panickingSamplerStore struct {
	*fakeStore

	allowClaims chan struct{}
}

func (*panickingSamplerStore) ReadReadySnapshot(context.Context) (ReadySnapshot, error) {
	panic("queue sampler failure")
}

func (s *panickingSamplerStore) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	select {
	case <-s.allowClaims:
		return s.fakeStore.Claim(ctx, limit)
	case <-ctx.Done():
		return ClaimResult{}, ctx.Err()
	}
}

func TestRuntimeSamplerPanicPreservesAdmissionAndConsumer(t *testing.T) {
	t.Parallel()

	store := &panickingSamplerStore{fakeStore: newFakeStore(), allowClaims: make(chan struct{})}

	store.claims = [][]Item{{{ID: 1, MessageID: "message:sampler-failure", CreatedAt: time.Now(), Attempts: 1}}}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case <-runtime.samplerDone:
	case <-time.After(time.Second):
		t.Fatal("panicked sampler did not exit")
	}

	if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}, nil); err != nil {
		t.Fatalf("sampler failure blocked admission: %v", err)
	}

	close(store.allowClaims)

	select {
	case <-handler.called:
	case <-time.After(time.Second):
		t.Fatal("sampler failure stopped the consumer")
	}

	waitForStoreResult(t, store.fakeStore)

	if err := runtime.Err(); err != nil {
		t.Fatalf("sampler panic failed the runtime: %v", err)
	}
}
