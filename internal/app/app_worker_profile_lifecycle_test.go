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

	app.workerProfileLoop = startBackgroundLoop(t.Context(), nil, "worker_profile_checker", checker.Run)

	if err := app.Close(t.Context()); err != nil {
		t.Fatal(err)
	}

	select {
	case <-app.workerProfileLoop.done:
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

	loop := &backgroundLoop{name: "worker_profile_checker", cancel: func() {}, done: make(chan struct{})}

	if err := loop.stop(ctx); err == nil {
		t.Fatal("unfinished checker must report the expired shutdown budget")
	}
}

type disabledDrawProfilePools struct{ profileTestPools }

func (disabledDrawProfilePools) WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot {
	snapshots := (profileTestPools{}).WorkerPoolSnapshots()
	delete(snapshots, "draw")

	return snapshots
}

func TestDisabledDrawRegistryReportsKnownEmptyQueue(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}
	applyTestWorkerProfile(cfg)

	draw := cfg.WorkerProfile.Loaded.Profile.Workers["draw"]

	draw.Executor.Enabled = false
	cfg.WorkerProfile.Loaded.Profile.Workers["draw"] = draw
	cfg.DrawEnabled = false

	source := disabledDrawProfilePools{}

	registry, _, err := buildStackWorkerRegistry(cfg, source, source, source)
	if err != nil {
		t.Fatal(err)
	}

	envelope, err := registry.Diagnostics(time.Now())
	if err != nil {
		t.Fatal(err)
	}

	diagnostic := envelope.Workers["draw"]
	if !envelope.Complete || diagnostic.Executor.Enabled ||
		diagnostic.Executor.RunningWorkers == nil || *diagnostic.Executor.RunningWorkers != 0 ||
		diagnostic.Executor.InFlight == nil || *diagnostic.Executor.InFlight != 0 {
		t.Fatalf("disabled draw diagnostics=%+v complete=%v", diagnostic, envelope.Complete)
	}

	if diagnostic.Queue.Depth == nil || *diagnostic.Queue.Depth != 0 || diagnostic.Queue.OldestQueuedAgeMS == nil || *diagnostic.Queue.OldestQueuedAgeMS != 0 {
		t.Fatalf("disabled draw queue is not known empty: %+v", diagnostic.Queue)
	}

	if diagnostic.Totals != (workercontract.WorkerTotals{}) {
		t.Fatalf("disabled draw totals=%+v", diagnostic.Totals)
	}

	if _, _, err := buildStackWorkerRegistry(cfg, profileTestPools{}, source, source); err == nil {
		t.Fatal("disabled profile accepted a running draw pool")
	}
}
