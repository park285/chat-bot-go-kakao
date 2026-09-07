package webhookinbox

import (
	"context"
	"log/slog"
	"maps"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

const (
	backlogSnapshotRefreshInterval         = 5 * time.Second
	terminalBacklogSnapshotRefreshInterval = time.Minute
	terminalBacklogSnapshotRetryInterval   = backlogSnapshotRefreshInterval
)

type splitBacklogSnapshotStore interface {
	readActiveBacklogSnapshot(context.Context) (activeBacklogSnapshot, error)
	readTerminalBacklogSnapshot(context.Context) (terminalBacklogSnapshot, error)
}

func (r *Runtime) WorkerQueueSnapshot() workercontract.QueueSnapshot {
	if r == nil || r.workerSampler == nil {
		return (*workercontract.QueueSampler)(nil).Latest()
	}

	return r.workerSampler.Latest()
}

func (r *Runtime) WorkerExecutorSnapshot() workercontract.ExecutorSnapshot {
	if r == nil || r.pool == nil {
		return workercontract.ExecutorSnapshot{}
	}

	snapshot := r.pool.Snapshot()

	return workercontract.ExecutorSnapshot{
		RunningWorkers:      int64(snapshot.RunningWorkers),
		InFlight:            int64(snapshot.InFlight),
		OldestInFlightAgeMS: snapshot.OldestInFlightAge.Milliseconds(),
	}
}

func (r *Runtime) WorkerTotalsSnapshot() workercontract.WorkerTotals {
	if r == nil {
		return workercontract.WorkerTotals{}
	}

	return r.workerTotals.Snapshot()
}

// Diagnostics는 worker outcome이 아니라 저장소 전이 기준으로 집계한 inbox 관측치다.
type Diagnostics struct {
	Transitions map[TransitionKind]uint64
	DeadReasons map[DeadReason]uint64
	DeadRows    int
	// UnresolvedDeadRows는 종결 메타데이터가 없는 dead 잔량이며 DeadRows에서 제외하지 않는다.
	UnresolvedDeadRows int
	OldestRetryAge     time.Duration
	OldestDeadAge      time.Duration
}

func (r *Runtime) Snapshot() workerpool.ManagedSnapshot {
	if r == nil || r.pool == nil {
		return workerpool.ManagedSnapshot{Outcomes: map[workerpool.JobOutcome]uint64{}}
	}

	snapshot := r.pool.Snapshot()
	r.snapshotMu.RLock()

	backlog := r.backlog
	outcomes := maps.Clone(r.outcomes)

	r.snapshotMu.RUnlock()

	snapshot.QueueDepth += backlog.Pending

	snapshot.InFlight = max(snapshot.InFlight, backlog.Processing)

	snapshot.Outcomes = outcomes

	if backlog.OldestAge > snapshot.OldestQueueAge {
		snapshot.OldestQueueAge = backlog.OldestAge
	}

	return snapshot
}

func (r *Runtime) Diagnostics() Diagnostics {
	if r == nil {
		return Diagnostics{}
	}

	r.snapshotMu.RLock()
	defer r.snapshotMu.RUnlock()

	return Diagnostics{
		Transitions:        maps.Clone(r.transitions),
		DeadReasons:        maps.Clone(r.deadReasons),
		DeadRows:           r.backlog.Dead,
		UnresolvedDeadRows: r.backlog.UnresolvedDead,
		OldestRetryAge:     r.backlog.OldestRetryAge,
		OldestDeadAge:      r.backlog.OldestDeadAge,
	}
}

func (r *Runtime) recordFinalize(outcome workerpool.JobOutcome, transition Transition, err error) {
	kind := transition.Kind
	if kind == "" {
		kind = classifyTransitionFailure(err)
	}

	r.snapshotMu.Lock()

	if err == nil {
		r.outcomes[outcome]++
	}

	r.recordTransitionLocked(kind, transition.DeadReason)
	r.snapshotMu.Unlock()

	if err != nil {
		switch outcome {
		case workerpool.JobOutcomeSuccess, workerpool.JobOutcomeTimeout, workerpool.JobOutcomeCanceled, workerpool.JobOutcomePanic:
			r.workerTotals.RecordAttempt(workercontract.AttemptOutcomeUnknown)
		case workerpool.JobOutcomeRejected, workerpool.JobOutcomeStale, workerpool.JobOutcomeShutdown:
		}

		return
	}

	switch outcome {
	case workerpool.JobOutcomeSuccess:
		r.workerTotals.RecordAttempt(workercontract.AttemptSuccess)
	case workerpool.JobOutcomeTimeout:
		r.workerTotals.RecordAttempt(workercontract.AttemptTimeout)
	case workerpool.JobOutcomeCanceled:
		r.workerTotals.RecordAttempt(workercontract.AttemptCanceled)
	case workerpool.JobOutcomePanic:
		r.workerTotals.RecordAttempt(workercontract.AttemptPanic)
	case workerpool.JobOutcomeStale:
		r.workerTotals.RecordDiscard(workercontract.DiscardStale)
	case workerpool.JobOutcomeShutdown:
		r.workerTotals.RecordDiscard(workercontract.DiscardShutdown)
	case workerpool.JobOutcomeRejected:
	}
}

func (r *Runtime) recordTransition(transition Transition, err error) {
	kind := transition.Kind
	if kind == "" {
		kind = classifyTransitionFailure(err)
	}

	r.snapshotMu.Lock()
	defer r.snapshotMu.Unlock()

	r.recordTransitionLocked(kind, transition.DeadReason)
}

func (r *Runtime) recordTransitionLocked(kind TransitionKind, reason DeadReason) {
	if kind == "" {
		return
	}

	r.transitions[kind]++

	if kind == TransitionDead && reason != "" {
		r.deadReasons[reason]++
	}
}

func (r *Runtime) recordDecodeFailures(rowIDs []int64) {
	if len(rowIDs) == 0 {
		return
	}

	for _, rowID := range rowIDs {
		r.logger.Warn(
			"webhook_inbox_dead_letter",
			slog.Int64("inbox_id", rowID),
			slog.String("reason", string(DeadReasonDecodeFailure)),
		)
	}

	r.snapshotMu.Lock()
	defer r.snapshotMu.Unlock()

	r.transitions[TransitionDead] += uint64(len(rowIDs))
	r.deadReasons[DeadReasonDecodeFailure] += uint64(len(rowIDs))
}

func (r *Runtime) recordRecovery(recovery RecoveryResult) {
	if recovery.Dead > 0 {
		r.logger.Warn(
			"webhook_inbox_dead_letter",
			slog.String("reason", string(DeadReasonMaxAttempts)),
			slog.String("source", "lease_recovery"),
			slog.Int64("rows", recovery.Dead),
		)
	}

	if recovery.Retried <= 0 && recovery.Dead <= 0 {
		return
	}

	r.snapshotMu.Lock()
	defer r.snapshotMu.Unlock()

	if recovery.Retried > 0 {
		r.transitions[TransitionRetry] += uint64(recovery.Retried)
	}

	if recovery.Dead > 0 {
		r.transitions[TransitionDead] += uint64(recovery.Dead)
		r.deadReasons[DeadReasonMaxAttempts] += uint64(recovery.Dead)
	}
}

func (r *Runtime) recordStaleSweep(swept int64) {
	if swept <= 0 {
		return
	}

	r.snapshotMu.Lock()
	defer r.snapshotMu.Unlock()

	r.transitions[TransitionStale] += uint64(swept)
}

func classifyTransitionFailure(err error) TransitionKind {
	if err == nil {
		return ""
	}

	return failedTransition(err).Kind
}

func (r *Runtime) refreshBacklog(ctx context.Context) {
	snapshot, err := r.store.ReadBacklogSnapshot(ctx)
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_snapshot_failed", slog.Any("error", err))
		}

		return
	}

	r.snapshotMu.Lock()

	r.backlog = snapshot
	r.snapshotMu.Unlock()
}

func (r *Runtime) refreshBacklogIfDue(ctx context.Context, now time.Time) {
	if store, ok := r.store.(splitBacklogSnapshotStore); ok {
		r.refreshActiveBacklogIfDue(ctx, now, store)
		r.refreshTerminalBacklogIfDue(ctx, now, store)

		return
	}

	if !r.lastSnapshot.IsZero() && now.Sub(r.lastSnapshot) < backlogSnapshotRefreshInterval {
		return
	}

	r.lastSnapshot = now
	r.refreshBacklog(ctx)
}

func (r *Runtime) refreshActiveBacklogIfDue(
	ctx context.Context,
	now time.Time,
	store splitBacklogSnapshotStore,
) {
	if !r.lastSnapshot.IsZero() && now.Sub(r.lastSnapshot) < backlogSnapshotRefreshInterval {
		return
	}

	r.lastSnapshot = now

	snapshot, err := store.readActiveBacklogSnapshot(ctx)
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_active_snapshot_failed", slog.Any("error", err))
		}

		return
	}

	r.snapshotMu.Lock()

	r.backlog.Pending = snapshot.Pending
	r.backlog.Processing = snapshot.Processing
	r.backlog.OldestAge = snapshot.OldestAge
	r.backlog.OldestRetryAge = snapshot.OldestRetryAge
	r.snapshotMu.Unlock()
}

func (r *Runtime) refreshTerminalBacklogIfDue(
	ctx context.Context,
	now time.Time,
	store splitBacklogSnapshotStore,
) {
	if !r.lastTerminalSnapshot.IsZero() && now.Sub(r.lastTerminalSnapshot) < terminalBacklogSnapshotRefreshInterval {
		return
	}

	if !r.lastTerminalSnapshotAttempt.IsZero() && now.Sub(r.lastTerminalSnapshotAttempt) < terminalBacklogSnapshotRetryInterval {
		return
	}

	r.lastTerminalSnapshotAttempt = now

	snapshot, err := store.readTerminalBacklogSnapshot(ctx)
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_terminal_snapshot_failed", slog.Any("error", err))
		}

		return
	}

	r.lastTerminalSnapshot = now
	r.lastTerminalSnapshotAttempt = time.Time{}

	r.snapshotMu.Lock()

	r.backlog.Dead = snapshot.Dead
	r.backlog.UnresolvedDead = snapshot.UnresolvedDead
	r.backlog.OldestDeadAge = snapshot.OldestDeadAge
	r.snapshotMu.Unlock()
}
