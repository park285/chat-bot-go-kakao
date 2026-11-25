package app

import (
	"context"
	"log/slog"
	"slices"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type inboxLoopFailureStore struct{ webhookinbox.Store }

func (inboxLoopFailureStore) Policy() webhookinbox.InboxPolicy {
	return webhookinbox.InboxPolicy{Lease: time.Second, TerminalRetention: time.Hour}
}

func (inboxLoopFailureStore) Claim(context.Context, int) (webhookinbox.ClaimResult, error) {
	panic("consumer stopped")
}

func (inboxLoopFailureStore) RecoverExpiredClaims(context.Context, time.Time, int, int) (webhookinbox.RecoveryResult, error) {
	return webhookinbox.RecoveryResult{}, nil
}

func (inboxLoopFailureStore) MarkStaleBefore(context.Context, time.Time, int) (webhookinbox.RecoveryResult, error) {
	return webhookinbox.RecoveryResult{}, nil
}

func (inboxLoopFailureStore) PruneTerminalBefore(context.Context, time.Time, int) (int64, error) {
	return 0, nil
}

func (inboxLoopFailureStore) ReadReadySnapshot(context.Context) (webhookinbox.ReadySnapshot, error) {
	return webhookinbox.ReadySnapshot{}, nil
}

type inboxNoopHandler struct{}

func (inboxNoopHandler) HandleMessage(context.Context, *webhook.Message) {}

func TestInboxLoopFailureReachesSupervisorAndCachedReadiness(t *testing.T) {
	t.Parallel()

	inbox, err := webhookinbox.NewRuntime(t.Context(), inboxLoopFailureStore{}, inboxNoopHandler{}, webhookinbox.RuntimeConfig{
		Workers: 1, QueueSize: 2, JobTimeout: 200 * time.Millisecond, MaxQueueAge: 500 * time.Millisecond,
		CleanupTimeout: 100 * time.Millisecond, FinalizeConcurrency: 1, FinalizeCapacity: 3,
		PollInterval: time.Millisecond, ClaimBatchSize: 2, RetryBaseDelay: time.Millisecond, MaxAttempts: 3,
		PruneInterval: time.Minute, PruneBatchSize: 100, PruneMaxBatches: 2, Logger: slog.New(slog.DiscardHandler),
	})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		closeCtx, closeCancel := context.WithTimeout(context.WithoutCancel(t.Context()), time.Second)
		defer closeCancel()

		if err := inbox.CloseContext(closeCtx); err != nil {
			t.Error(err)
		}
	})

	workCtx, cancel := context.WithCancel(t.Context())
	defer cancel()

	app := &App{webhookInbox: inbox, runtimeCancel: cancel, readyCache: runtimekit.NewReadyStatusCache(time.Minute)}
	app.readyCache.Store(time.Now(), runtimekit.DependencyStatus{}, nil)

	errors := make(chan error, 1)
	app.startInboxMonitor(t.Context(), errors)

	select {
	case err := <-errors:
		if err == nil || workCtx.Err() == nil {
			t.Fatal("inbox failure did not cancel runtime before supervision")
		}
	case <-time.After(time.Second):
		t.Fatal("inbox failure not supervised")
	}

	for name, snapshot := range map[string]runtimekit.DependencyStatusSnapshot{
		"cached": app.cachedDependencyStatus(t.Context()),
		"public": app.publicReadyStatus(t.Context()),
	} {
		if !slices.Contains(snapshot.Problems, "webhook-inbox") {
			t.Fatalf("%s readiness ignored failed inbox: %+v", name, snapshot)
		}
	}
}
