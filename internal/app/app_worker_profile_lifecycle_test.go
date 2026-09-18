package app

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type profileTestPools struct{}

func (profileTestPools) WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot {
	return map[string]workerpool.ManagedSnapshot{"command": {}, "draw": {}, "summary": {}}
}

func (profileTestPools) CompactionPoolSnapshot() (workerpool.ManagedSnapshot, bool) {
	return workerpool.ManagedSnapshot{}, true
}

func (profileTestPools) WorkerExecutorSnapshot() workercontract.ExecutorSnapshot {
	return workercontract.ExecutorSnapshot{}
}

func (profileTestPools) WorkerQueueSnapshot() workercontract.QueueSnapshot {
	return workercontract.CurrentQueueSnapshot(0, 0, time.Now())
}

func (profileTestPools) WorkerTotalsSnapshot() workercontract.WorkerTotals {
	return workercontract.WorkerTotals{}
}

func TestWorkerProfileCheckerCloseKeepsParentAlive(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}
	applyTestWorkerProfile(cfg)

	source := profileTestPools{}

	registry, checker, err := buildStackWorkerRegistry(cfg, source, source, source)
	if err != nil {
		t.Fatal(err)
	}

	app := &App{cfg: cfg, workerRegistry: registry}
	app.startWorkerProfileChecker(t.Context(), checker)

	if err := app.Close(t.Context()); err != nil {
		t.Fatal(err)
	}

	select {
	case <-app.workerProfileDone:
	default:
		t.Fatal("profile checker survived App.Close")
	}

	if t.Context().Err() != nil {
		t.Fatal("App.Close canceled the parent")
	}

	if err := app.Close(t.Context()); err != nil {
		t.Fatal(err)
	}
}

func TestWorkerProfileRegistryFailureReturnsNoRunnableChecker(t *testing.T) {
	t.Parallel()

	for _, stage := range []string{"register", "seal"} {
		t.Run(stage, func(t *testing.T) {
			t.Parallel()

			cfg := &config.Config{}
			applyTestWorkerProfile(cfg)

			workers := cfg.WorkerProfile.Loaded.Profile.Workers

			if stage == "register" {
				delete(workers, "command")
			} else {
				workers["unregistered"] = workers["summary"]
			}

			source := profileTestPools{}
			registry, checker, err := buildStackWorkerRegistry(cfg, source, source, source)

			if err == nil || registry != nil || checker != nil {
				t.Fatalf("failed %s returned registry=%v checker=%v error=%v", stage, registry, checker, err)
			}
		})
	}
}

func TestWorkerProfileCheckerWaitHonorsShutdownBudget(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	app := &App{workerProfileDone: make(chan struct{})}

	if err := app.stopWorkerProfileChecker(ctx); err == nil {
		t.Fatal("unfinished checker must report the expired shutdown budget")
	}
}
