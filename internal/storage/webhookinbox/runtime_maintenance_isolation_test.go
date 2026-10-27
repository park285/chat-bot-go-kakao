package webhookinbox

import (
	"context"
	"fmt"
	"testing"
	"time"
)

// blockingRecoveryStore는 lease 회수가 cleaner 예산이 끝날 때까지 돌아오지 않는 느린 DB를 흉내 낸다.
type blockingRecoveryStore struct {
	*fakeStore

	recoveryStarted chan struct{}
	claimed         chan struct{}
}

func (s *blockingRecoveryStore) RecoverExpiredClaims(ctx context.Context, _ time.Time, _, _ int) (RecoveryResult, error) {
	select {
	case s.recoveryStarted <- struct{}{}:
	default:
	}

	<-ctx.Done()

	return RecoveryResult{}, fmt.Errorf("recover expired claims: %w", context.Cause(ctx))
}

func (s *blockingRecoveryStore) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	select {
	case s.claimed <- struct{}{}:
	default:
	}

	return s.fakeStore.Claim(ctx, limit)
}

func TestRuntimeClaimsWhileMaintenanceCleanerBlocks(t *testing.T) {
	t.Parallel()

	store := &blockingRecoveryStore{
		fakeStore:       newFakeStore(),
		recoveryStarted: make(chan struct{}, 1),
		claimed:         make(chan struct{}, 1),
	}

	cfg := testRuntimeConfig()
	// cleaner 예산은 lease/9(약 3.3초)이므로 그 안에 claim이 일어나야 claim loop가 분리된 것이다.
	cfg.ProcessingLease = 30 * time.Second

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, cfg)
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	select {
	case <-store.recoveryStarted:
	case <-time.After(time.Second):
		t.Fatal("lease recovery did not start")
	}

	// recovery가 막혀 있는 동안 이전 claim 신호를 비우고 새 claim을 기다린다.
	select {
	case <-store.claimed:
	default:
	}

	select {
	case <-store.claimed:
	case <-time.After(500 * time.Millisecond):
		t.Fatal("claim loop stalled behind blocked maintenance cleaner")
	}

	closeCtx, cancel := context.WithTimeout(context.Background(), 2*time.Second)
	defer cancel()

	if err := runtime.CloseContext(closeCtx); err != nil {
		t.Fatalf("CloseContext() error = %v, want maintenance goroutine to stop on cancel", err)
	}
}
