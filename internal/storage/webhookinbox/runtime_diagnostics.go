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
	UnresolvedDeadRows     int
	OldestRetryAge         time.Duration
	OldestDeadAge          time.Duration
	LocalBufferedDepth     int
	OldestLocalBufferedAge time.Duration
}

// Snapshot의 queue와 in-flight는 로컬 executor만 표현한다. 공유 DB 표본과 합산하지 않는다.
func (r *Runtime) Snapshot() workerpool.ManagedSnapshot {
	if r == nil || r.pool == nil {
		return workerpool.ManagedSnapshot{Outcomes: map[workerpool.JobOutcome]uint64{}}
	}

	snapshot := r.pool.Snapshot()
	r.snapshotMu.RLock()

	outcomes := maps.Clone(r.outcomes)

	r.snapshotMu.RUnlock()

	snapshot.Outcomes = outcomes

	return snapshot
}

// LabelCount는 닫힌 label 집합의 한 값과 그 누적 횟수다.
type LabelCount struct {
	Label string
	Count uint64
}

// exposedTransitionKinds와 exposedDeadReasons는 Prometheus label로 노출하는 닫힌 집합과 그 순서다.
var (
	exposedTransitionKinds = []TransitionKind{
		TransitionSucceeded, TransitionRetry, TransitionDead, TransitionStale, TransitionClaimLost, TransitionFailed, TransitionReleased,
	}
	exposedDeadReasons = []DeadReason{DeadReasonPermanent, DeadReasonMaxAttempts, DeadReasonDecodeFailure, DeadReasonUnknown}
)

// TransitionCounts는 모든 전이 종류를 고정 순서로 돌려주며 집계되지 않은 종류는 0이다.
func (d Diagnostics) TransitionCounts() []LabelCount {
	return labelCounts(exposedTransitionKinds, d.Transitions)
}

// DeadReasonCounts는 모든 dead 사유를 고정 순서로 돌려주며 집합 밖의 키는 버린다.
func (d Diagnostics) DeadReasonCounts() []LabelCount {
	return labelCounts(exposedDeadReasons, d.DeadReasons)
}

func labelCounts[K ~string](labels []K, counts map[K]uint64) []LabelCount {
	result := make([]LabelCount, 0, len(labels))
	for _, label := range labels {
		result = append(result, LabelCount{Label: string(label), Count: counts[label]})
	}

	return result
}

func (r *Runtime) Diagnostics() Diagnostics {
	if r == nil {
		return Diagnostics{}
	}

	r.snapshotMu.RLock()
	defer r.snapshotMu.RUnlock()

	var oldest time.Time

	for _, eligibleAt := range r.buffered {
		if oldest.IsZero() || eligibleAt.Before(oldest) {
			oldest = eligibleAt
		}
	}

	var age time.Duration

	if !oldest.IsZero() {
		age = max(time.Since(oldest), 0)
	}

	return Diagnostics{
		Transitions:            maps.Clone(r.transitions),
		DeadReasons:            maps.Clone(r.deadReasons),
		DeadRows:               r.backlog.Dead,
		UnresolvedDeadRows:     r.backlog.UnresolvedDead,
		OldestRetryAge:         r.backlog.OldestRetryAge,
		OldestDeadAge:          r.backlog.OldestDeadAge,
		LocalBufferedDepth:     len(r.buffered),
		OldestLocalBufferedAge: age,
	}
}

func (r *Runtime) removeBuffered(id int64) {
	r.snapshotMu.Lock()
	delete(r.buffered, id)
	r.snapshotMu.Unlock()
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
		case workerpool.JobOutcomeSuccess, workerpool.JobOutcomeTimeout, workerpool.JobOutcomeCanceled, workerpool.JobOutcomePanic, JobOutcomeFailed, JobOutcomePermanentFailure, JobOutcomeUnknown:
			r.workerTotals.RecordAttempt(workercontract.AttemptOutcomeUnknown)
		case workerpool.JobOutcomeRejected, workerpool.JobOutcomeStale, workerpool.JobOutcomeShutdown:
		}

		return
	}

	switch outcome {
	case workerpool.JobOutcomeSuccess:
		r.workerTotals.RecordAttempt(workercontract.AttemptSuccess)
	case JobOutcomeFailed, JobOutcomePermanentFailure:
		r.workerTotals.RecordAttempt(workercontract.AttemptFailed)
	case workerpool.JobOutcomeTimeout:
		r.workerTotals.RecordAttempt(workercontract.AttemptTimeout)
	case workerpool.JobOutcomeCanceled:
		r.workerTotals.RecordAttempt(workercontract.AttemptCanceled)
	case workerpool.JobOutcomePanic:
		r.workerTotals.RecordAttempt(workercontract.AttemptPanic)
	case JobOutcomeUnknown:
		r.workerTotals.RecordAttempt(workercontract.AttemptOutcomeUnknown)
	case workerpool.JobOutcomeStale:
		if transition.Kind == TransitionStale {
			r.workerTotals.RecordDiscard(workercontract.DiscardStale)
		}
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

	if err == nil && transition.Kind == TransitionStale {
		r.workerTotals.RecordDiscard(workercontract.DiscardStale)
	}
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

func (r *Runtime) recordRecovery(recovery RecoveryResult, source string) {
	maxAttempts := recovery.Dead - recovery.Unknown

	for _, entry := range [...]struct {
		reason DeadReason
		count  int64
	}{
		{DeadReasonMaxAttempts, maxAttempts},
		{DeadReasonUnknown, recovery.Unknown},
	} {
		if entry.count > 0 {
			r.logger.Warn(
				"webhook_inbox_dead_letter",
				slog.String("reason", string(entry.reason)),
				slog.String("source", source),
				slog.Int64("rows", entry.count),
			)
		}
	}

	if recovery.count() <= 0 {
		return
	}

	r.snapshotMu.Lock()
	defer r.snapshotMu.Unlock()

	if recovery.Retried > 0 {
		r.transitions[TransitionRetry] += uint64(recovery.Retried)
	}

	if recovery.Dead > 0 {
		r.transitions[TransitionDead] += uint64(recovery.Dead)

		if maxAttempts > 0 {
			r.deadReasons[DeadReasonMaxAttempts] += uint64(maxAttempts)
		}

		if recovery.Unknown > 0 {
			r.deadReasons[DeadReasonUnknown] += uint64(recovery.Unknown)
		}
	}

	if recovery.Completed > 0 {
		r.transitions[TransitionSucceeded] += uint64(recovery.Completed)
	}

	if recovery.Stale > 0 {
		r.transitions[TransitionStale] += uint64(recovery.Stale)
		for range recovery.Stale {
			r.workerTotals.RecordDiscard(workercontract.DiscardStale)
		}
	}
}

func classifyTransitionFailure(err error) TransitionKind {
	if err == nil {
		return ""
	}

	return failedTransition(err).Kind
}

// refreshBacklogIfDue는 active(5초)와 terminal(1분) backlog를 독립 주기로 갱신한다.
// 두 조회를 합친 단일 스냅샷 경로는 두지 않는다. 합치면 5초마다 manual_review 행까지
// 다시 집계하게 된다.
func (r *Runtime) refreshBacklogIfDue(ctx context.Context, now time.Time) {
	r.refreshActiveBacklogIfDue(ctx, now)
	r.refreshTerminalBacklogIfDue(ctx, now)
}

func (r *Runtime) refreshActiveBacklogIfDue(ctx context.Context, now time.Time) {
	if !r.lastSnapshot.IsZero() && now.Sub(r.lastSnapshot) < backlogSnapshotRefreshInterval {
		return
	}

	r.lastSnapshot = now

	snapshot, err := r.store.ReadActiveBacklogSnapshot(ctx)
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_active_snapshot_failed", slog.Any("error", err))
		}

		return
	}

	r.snapshotMu.Lock()

	r.backlog.OldestRetryAge = snapshot.OldestRetryAge
	r.snapshotMu.Unlock()
}

func (r *Runtime) refreshTerminalBacklogIfDue(ctx context.Context, now time.Time) {
	if !r.lastTerminalSnapshot.IsZero() && now.Sub(r.lastTerminalSnapshot) < terminalBacklogSnapshotRefreshInterval {
		return
	}

	if !r.lastTerminalSnapshotAttempt.IsZero() && now.Sub(r.lastTerminalSnapshotAttempt) < terminalBacklogSnapshotRetryInterval {
		return
	}

	r.lastTerminalSnapshotAttempt = now

	snapshot, err := r.store.ReadTerminalBacklogSnapshot(ctx)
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
