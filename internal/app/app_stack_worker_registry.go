package app

import (
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type inboxWorkerSnapshotSource interface {
	WorkerExecutorSnapshot() workercontract.ExecutorSnapshot
	WorkerQueueSnapshot() workercontract.QueueSnapshot
	WorkerTotalsSnapshot() workercontract.WorkerTotals
}

type workerPoolSnapshotSource interface {
	WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot
}

type compactionPoolSnapshotSource interface {
	CompactionPoolSnapshot() (workerpool.ManagedSnapshot, bool)
}

func buildStackWorkerRegistry(
	cfg *config.Config,
	botSource workerPoolSnapshotSource,
	sessionSource compactionPoolSnapshotSource,
	inboxSource inboxWorkerSnapshotSource,
) (*workercontract.Registry, *workercontract.ProfileFileChecker, error) {
	if cfg == nil || cfg.WorkerProfile == nil {
		return nil, nil, errors.New("worker profile is required")
	}

	checker := workercontract.NewProfileFileChecker(cfg.WorkerProfile.Loaded, time.Now())
	registry := workercontract.NewRegistry(cfg.WorkerProfile.Loaded, checker)

	// 검증이 끝나기 전에는 goroutine을 시작하지 않는다. App이 성공 경로의 수명을 소유한다.

	for _, workerID := range []string{config.WorkerCommand, config.WorkerDraw, config.WorkerSummary} {
		_, present := botSource.WorkerPoolSnapshots()[workerID]
		if cfg.WorkerProfile.Loaded.Profile.Workers[workerID].Executor.Enabled && !present {
			return nil, nil, fmt.Errorf("worker %s has no managed pool", workerID)
		}

		if !cfg.WorkerProfile.Loaded.Profile.Workers[workerID].Executor.Enabled && present {
			return nil, nil, fmt.Errorf("disabled worker %s has a managed pool", workerID)
		}

		if err := registry.Register(memoryPoolRegistration(workerID, func() (workerpool.ManagedSnapshot, bool) {
			snapshot, found := botSource.WorkerPoolSnapshots()[workerID]
			return snapshot, found
		}, workerID == config.WorkerCommand)); err != nil {
			return nil, nil, fmt.Errorf("register %s worker: %w", workerID, err)
		}
	}

	if _, present := sessionSource.CompactionPoolSnapshot(); !present {
		return nil, nil, errors.New("worker compaction has no managed pool")
	}

	if err := registry.Register(memoryPoolRegistration(config.WorkerCompaction, sessionSource.CompactionPoolSnapshot, false)); err != nil {
		return nil, nil, fmt.Errorf("register compaction worker: %w", err)
	}

	if err := registry.Register(workercontract.Registration{
		WorkerID:          config.WorkerWebhookInbox,
		Runtime:           workercontract.RuntimeGo,
		QueueBackend:      workercontract.QueuePostgres,
		QueueScope:        workercontract.QueueScopeShared,
		SettingsValidated: true,
		ExecutorSnapshot:  inboxSource.WorkerExecutorSnapshot,
		QueueSnapshot:     inboxSource.WorkerQueueSnapshot,
		TotalsSnapshot:    inboxSource.WorkerTotalsSnapshot,
	}); err != nil {
		return nil, nil, fmt.Errorf("register webhook inbox worker: %w", err)
	}

	if err := registry.Seal(); err != nil {
		return nil, nil, fmt.Errorf("seal stack worker registry: %w", err)
	}

	return registry, checker, nil
}

func memoryPoolRegistration(workerID string, snapshot func() (workerpool.ManagedSnapshot, bool), perJobDeadline bool) workercontract.Registration {
	return workercontract.Registration{
		WorkerID:                workerID,
		Runtime:                 workercontract.RuntimeGo,
		QueueBackend:            workercontract.QueueMemory,
		QueueScope:              workercontract.QueueScopeProcess,
		SettingsValidated:       true,
		PerJobDeadlineValidated: perJobDeadline,
		ExecutorSnapshot: func() workercontract.ExecutorSnapshot {
			current, _ := snapshot()

			return workercontract.ExecutorSnapshot{
				RunningWorkers:      int64(current.RunningWorkers),
				InFlight:            int64(current.InFlight),
				OldestInFlightAgeMS: current.OldestInFlightAge.Milliseconds(),
			}
		},
		QueueSnapshot: func() workercontract.QueueSnapshot {
			current, _ := snapshot()
			return workercontract.CurrentQueueSnapshot(int64(current.QueueDepth), current.OldestQueueAge, time.Now())
		},
		TotalsSnapshot: func() workercontract.WorkerTotals {
			current, _ := snapshot()
			return managedWorkerTotals(current)
		},
	}
}

func managedWorkerTotals(snapshot workerpool.ManagedSnapshot) workercontract.WorkerTotals {
	totals := workercontract.WorkerTotals{
		Admissions: workercontract.AdmissionTotals{
			Accepted: snapshot.AdmissionsAccepted,
			Rejected: snapshot.AdmissionsRejected,
		},
	}
	for outcome, count := range snapshot.Attempts {
		switch outcome {
		case workerpool.JobOutcomeSuccess:
			totals.Attempts.Success += count
		case workerpool.JobOutcomeTimeout:
			totals.Attempts.Timeout += count
		case workerpool.JobOutcomeCanceled, workerpool.JobOutcomeShutdown:
			totals.Attempts.Canceled += count
		case workerpool.JobOutcomePanic:
			totals.Attempts.Panic += count
		case workerpool.JobOutcomeRejected, workerpool.JobOutcomeStale:
			totals.Attempts.Failed += count
		default:
			totals.Attempts.Failed += count
		}
	}

	totals.Discarded.Stale = snapshot.Discarded[workerpool.JobOutcomeStale]
	totals.Discarded.Shutdown = snapshot.Discarded[workerpool.JobOutcomeShutdown]

	return totals
}
