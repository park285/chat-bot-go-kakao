package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

var errMaintenanceDeadline = errors.New("webhook inbox maintenance deadline exceeded")

// Runtime은 HTTP admission과 durable inbox consumer를 하나의 수명으로 묶는다.
type Runtime struct {
	store         Store
	downstream    Dispatcher
	pool          *workerpool.ManagedPool
	workerSampler *workercontract.QueueSampler
	workerTotals  workercontract.Counters
	config        RuntimeConfig
	policy        InboxPolicy
	logger        *slog.Logger

	stopped         <-chan struct{}
	failureOnce     sync.Once
	failureMu       sync.RWMutex
	failure         error
	failed          chan struct{}
	cancel          context.CancelFunc
	done            chan struct{}
	maintenanceDone chan struct{}
	samplerDone     chan struct{}
	wake            chan struct{}
	closeOnce       sync.Once

	lastSnapshot                time.Time
	lastTerminalSnapshot        time.Time
	lastTerminalSnapshotAttempt time.Time
	lastPrune                   time.Time

	snapshotMu  sync.RWMutex
	backlog     BacklogSnapshot
	outcomes    map[workerpool.JobOutcome]uint64
	transitions map[TransitionKind]uint64
	deadReasons map[DeadReason]uint64
	// DB의 공유 eligible snapshot과 별개인, claim 후 handler 시작 전의 로컬 소유 항목이다.
	buffered map[int64]time.Time
}

var _ webhook.MessageAdmitter = (*Runtime)(nil)

// NewRuntime은 durable inbox consumer를 시작한다.
func NewRuntime(parent context.Context, store Store, downstream Dispatcher, cfg RuntimeConfig) (*Runtime, error) {
	if store == nil {
		return nil, errors.New("webhook inbox store is required")
	}

	if downstream == nil {
		return nil, errors.New("webhook inbox downstream handler is required")
	}

	policy := store.Policy()

	if err := validateRuntimeConfig(cfg, policy); err != nil {
		return nil, fmt.Errorf("validate webhook inbox runtime config: %w", err)
	}

	if cfg.Logger == nil {
		cfg.Logger = slog.Default()
	}

	managedPool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             cfg.Workers,
		QueueSize:           cfg.QueueSize,
		FinalizeTimeout:     cfg.CleanupTimeout,
		FinalizeConcurrency: cfg.FinalizeConcurrency,
		FinalizeQueueSize:   cfg.FinalizeCapacity,
		Logger:              cfg.Logger,
	})
	if err != nil {
		return nil, fmt.Errorf("create webhook inbox managed pool: %w", err)
	}

	runCtx, cancel := context.WithCancel(parent)
	runtime := &Runtime{
		store:      store,
		downstream: downstream,
		config:     cfg,
		policy:     policy,
		logger:     cfg.Logger,
		cancel:     cancel,
		stopped:    runCtx.Done(),
		failed:     make(chan struct{}),
		done:       make(chan struct{}),
		// maintenance는 claim loop와 별도 goroutine에서 돈다. 회수·sweep SQL은 SKIP LOCKED와 claim token
		// fencing으로 claim과 동시에 실행해도 같은 행을 두 번 소유하지 않는다.
		maintenanceDone: make(chan struct{}),
		samplerDone:     make(chan struct{}),
		wake:            make(chan struct{}, 1),
		outcomes:        make(map[workerpool.JobOutcome]uint64),
		transitions:     make(map[TransitionKind]uint64),
		deadReasons:     make(map[DeadReason]uint64),
		buffered:        make(map[int64]time.Time, cfg.QueueSize),
		pool:            managedPool,
	}

	runtime.workerSampler = workercontract.NewQueueSampler(func(sampleCtx context.Context) (workercontract.QueueValues, error) {
		snapshot, snapshotErr := store.ReadReadySnapshot(sampleCtx)
		if snapshotErr != nil {
			return workercontract.QueueValues{}, fmt.Errorf("read ready webhook inbox snapshot: %w", snapshotErr)
		}

		return workercontract.QueueValues{Depth: int64(snapshot.Depth), OldestQueuedAge: snapshot.OldestAge}, nil
	})

	go runtime.runQueueSampler(runCtx)
	go runtime.runRequiredLoop(runCtx, "webhook_inbox_consumer", runtime.done, runtime.consume)
	go runtime.runRequiredLoop(runCtx, "webhook_inbox_maintenance", runtime.maintenanceDone, runtime.maintain)

	return runtime, nil
}

func (r *Runtime) runQueueSampler(ctx context.Context) {
	defer close(r.samplerDone)

	panicguard.Run(r.logger, goroutinelog.Contract, "webhook_inbox_queue_sampler", func() {
		r.workerSampler.Run(ctx)
	})
}

func (r *Runtime) runRequiredLoop(ctx context.Context, name string, done chan struct{}, run func(context.Context)) {
	defer close(done)

	panicguard.Run(r.logger, goroutinelog.Contract, name, func() { run(ctx) })

	if ctx.Err() == nil {
		r.failureOnce.Do(func() {
			r.failureMu.Lock()

			r.failure = fmt.Errorf("required inbox loop exited: %s", name)
			r.failureMu.Unlock()
			r.cancel()
			close(r.failed)
		})
	}
}

func (r *Runtime) Failed() <-chan struct{} {
	if r == nil {
		return nil
	}

	return r.failed
}

func (r *Runtime) Err() error {
	if r == nil {
		return nil
	}

	r.failureMu.RLock()

	defer r.failureMu.RUnlock()

	return r.failure
}

// AdmitMessage는 inbox commit 성공 여부를 Iris HTTP 응답에 직접 연결한다.
func (r *Runtime) AdmitMessage(ctx context.Context, message *webhook.Message, body []byte) error {
	if r == nil || r.store == nil {
		return errors.New("webhook inbox runtime unavailable")
	}

	if err := r.Err(); err != nil {
		r.workerTotals.RecordAdmission(workercontract.AdmissionRejected)

		return fmt.Errorf("durable webhook admission unavailable: %w", err)
	}

	select {
	case <-r.stopped:
		r.workerTotals.RecordAdmission(workercontract.AdmissionRejected)

		return fmt.Errorf("durable webhook admission stopped: %w", context.Canceled)
	default:
	}

	result, err := r.store.AdmitResult(ctx, message, body)
	switch result {
	case workercontract.AdmissionAccepted, workercontract.AdmissionDuplicate:
		if err != nil {
			result = workercontract.AdmissionOutcomeUnknown
		}
	case workercontract.AdmissionRejected, workercontract.AdmissionFailed, workercontract.AdmissionOutcomeUnknown:
		if err == nil {
			result = workercontract.AdmissionOutcomeUnknown
			err = errors.New("webhook inbox admission failure has no cause")
		}
	default:
		result = workercontract.AdmissionOutcomeUnknown
		err = errors.Join(err, errors.New("webhook inbox admission result is invalid"))
	}

	r.workerTotals.RecordAdmission(result)

	if err != nil {
		return fmt.Errorf("durable webhook admission: %w", err)
	}

	if result == workercontract.AdmissionDuplicate {
		return webhook.ErrAlreadyAdmitted
	}

	select {
	case r.wake <- struct{}{}:
	default:
	}

	return nil
}

// CloseContext는 claim을 멈춘 뒤 queued drop/finalize와 in-flight cancellation을 완료한다.
func (r *Runtime) CloseContext(ctx context.Context) error {
	if r == nil {
		return nil
	}

	r.closeOnce.Do(func() {
		r.cancel()
	})

	var closeErr error

	select {
	case <-r.done:
	case <-ctx.Done():
		closeErr = fmt.Errorf("wait for webhook inbox consumer: %w", ctx.Err())
	}

	select {
	case <-r.maintenanceDone:
	case <-ctx.Done():
		closeErr = errors.Join(closeErr, fmt.Errorf("wait for webhook inbox maintenance: %w", ctx.Err()))
	}

	select {
	case <-r.samplerDone:
	case <-ctx.Done():
		closeErr = errors.Join(closeErr, fmt.Errorf("wait for webhook inbox queue sampler: %w", ctx.Err()))
	}

	if err := r.pool.CloseContext(ctx); err != nil {
		closeErr = errors.Join(closeErr, fmt.Errorf("close webhook inbox managed pool: %w", err))
	}

	return closeErr
}

func (r *Runtime) consume(ctx context.Context) {
	ticker := time.NewTicker(r.config.PollInterval)

	defer ticker.Stop()

	for {
		if ctx.Err() != nil {
			return
		}

		r.poll(ctx)

		select {
		case <-ctx.Done():
			return
		case <-r.wake:
		case <-ticker.C:
		}
	}
}

func (r *Runtime) poll(ctx context.Context) {
	now := time.Now()

	claimLimit := r.availableClaimSlots()
	if claimLimit == 0 {
		r.refreshBacklogIfDue(ctx, now)

		return
	}

	claim, err := r.store.Claim(ctx, min(claimLimit, r.config.ClaimBatchSize))

	r.recordDecodeFailures(claim.DecodeFailedRowIDs)

	if err != nil && !isContextDone(err) {
		r.logger.Warn("webhook_inbox_claim_failed", slog.Any("error", err))
	}

	r.snapshotMu.Lock()

	for i := range claim.Items {
		item := &claim.Items[i]

		r.buffered[item.ID] = item.EligibleAt
	}

	r.snapshotMu.Unlock()

	// Claim이 오류를 반환해도 함께 돌아온 항목은 claim.sql의 UPDATE ... RETURNING으로
	// 이미 processing이 확정된 상태다. 여기서 버리면 lease 만료까지 정지한다.
	for index := range claim.Items {
		r.submit(ctx, claim.Items[index])
	}

	r.refreshBacklogIfDue(ctx, now)
}

func (r *Runtime) maintenanceInterval() time.Duration {
	return min(30*time.Second, r.policy.Lease/3)
}

// DB가 느려 cleaner가 예산을 다 써도 claim과 wake 처리는 멈추지 않는다.
func (r *Runtime) maintain(ctx context.Context) {
	ticker := time.NewTicker(r.maintenanceInterval())

	defer ticker.Stop()

	for {
		if ctx.Err() != nil {
			return
		}

		r.runMaintenance(ctx, time.Now())

		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
		}
	}
}

func (r *Runtime) runMaintenance(ctx context.Context, now time.Time) {
	cleanerBudget := r.maintenanceInterval() / 3
	r.runMaintenanceCleaner(ctx, cleanerBudget, "lease_recovery", func(cleanerCtx context.Context) {
		r.recoverExpiredClaims(cleanerCtx, now)
	})
	r.runMaintenanceCleaner(ctx, cleanerBudget, "stale_sweep", func(cleanerCtx context.Context) {
		r.sweepStaleRows(cleanerCtx, now)
	})
	r.runMaintenanceCleaner(ctx, cleanerBudget, "terminal_prune", func(cleanerCtx context.Context) {
		r.pruneTerminalRowsIfDue(cleanerCtx, now)
	})
}

func (r *Runtime) runMaintenanceCleaner(
	parent context.Context,
	budget time.Duration,
	cleaner string,
	run func(context.Context),
) {
	cleanerCtx, cancel := context.WithTimeoutCause(parent, budget, errMaintenanceDeadline)
	defer cancel()

	run(cleanerCtx)

	cause := context.Cause(cleanerCtx)

	if parent.Err() == nil && errors.Is(cause, errMaintenanceDeadline) {
		r.logger.Warn("webhook_inbox_maintenance_cleaner_deadline_exceeded", slog.String("cleaner", cleaner))
	}
}

func (r *Runtime) recoverExpiredClaims(ctx context.Context, now time.Time) {
	var recovered int64

	for range r.config.PruneMaxBatches {
		recovery, err := r.store.RecoverExpiredClaims(ctx, now, r.config.MaxAttempts, r.config.PruneBatchSize)
		if err != nil {
			if !isContextDone(err) {
				r.logger.Warn("webhook_inbox_lease_recovery_failed", slog.Int64("recovered", recovered), slog.Any("error", err))
			}

			return
		}

		r.recordRecovery(recovery, "lease_recovery")

		batchCount := recovery.count()

		recovered += batchCount

		if batchCount < int64(r.config.PruneBatchSize) {
			return
		}
	}

	r.logger.Warn("webhook_inbox_lease_recovery_pass_capped", slog.Int64("recovered", recovered))
}

func (r *Runtime) sweepStaleRows(ctx context.Context, now time.Time) {
	var total int64

	for range r.config.PruneMaxBatches {
		swept, err := r.store.MarkStaleBefore(ctx, now.Add(-r.config.MaxQueueAge), r.config.PruneBatchSize)
		if err != nil {
			if !isContextDone(err) {
				r.logger.Warn("webhook_inbox_stale_sweep_failed", slog.Int64("swept", total), slog.Any("error", err))
			}

			return
		}

		r.recordRecovery(swept, "stale_sweep")

		total += swept.count()

		if swept.count() < int64(r.config.PruneBatchSize) {
			return
		}
	}

	r.logger.Warn("webhook_inbox_stale_sweep_pass_capped", slog.Int64("swept", total))
}

func (r *Runtime) availableClaimSlots() int {
	if r == nil || r.pool == nil {
		return 0
	}

	snapshot := r.pool.Snapshot()
	queueAvailable := r.config.QueueSize - snapshot.QueueDepth
	finalizerAvailable := snapshot.Finalizer.QueueSize - snapshot.Finalizer.Reservations

	return max(min(queueAvailable, finalizerAvailable), 0)
}

func (r *Runtime) submit(runCtx context.Context, item Item) {
	remainingQueueAge := r.config.MaxQueueAge - time.Since(item.CreatedAt)
	if remainingQueueAge <= 0 {
		r.removeBuffered(item.ID)

		transition, err := r.store.MarkStaleClaim(runCtx, item)
		if err != nil && !isContextDone(err) {
			r.logger.Warn("webhook_inbox_mark_stale_failed", slog.Int64("inbox_id", item.ID), slog.Any("error", err))
		}

		r.recordTransition(transition, err)

		return
	}

	runCtx = context.WithValue(runCtx, analyticsObservationKey{}, analytics.Start(analytics.ProviderChatbot, "webhook", "", "request"))

	message := item.Message

	var (
		tracker    *processingTracker
		handlerRan atomic.Bool
	)

	result := r.pool.TrySubmitResult(workerpool.JobSpec{
		Context:     runCtx,
		Kind:        r.config.WorkerKind,
		Timeout:     r.config.JobTimeout,
		MaxQueueAge: remainingQueueAge,
		Run: func(jobCtx context.Context) {
			r.removeBuffered(item.ID)
			handlerRan.Store(true)

			jobCtx = WithCanonicalMessageID(jobCtx, item.MessageID)
			jobCtx = withProcessingTiming(jobCtx, ProcessingTiming{
				AdmittedAt: item.CreatedAt,
				StartedAt:  time.Now(),
			})

			trackedCtx, createdTracker := withProcessingTracker(jobCtx, func(outcome workerpool.JobOutcome) {
				r.finalizeTracked(runCtx, item, outcome, true)
			})

			tracker = createdTracker

			r.downstream.HandleMessage(trackedCtx, &message)
			createdTracker.seal()
		},
		Finalize: func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
			r.removeBuffered(item.ID)

			if tracker != nil {
				tracker.finishParent(outcome)

				return
			}

			r.finalize(cleanupCtx, item, outcome, handlerRan.Load())
		},
	})
	if !result.Accepted {
		r.removeBuffered(item.ID)
	}

	if !result.Accepted && !result.FinalizerClaimed {
		r.finalizeTracked(runCtx, item, workerpool.JobOutcomeRejected, false)
	}
}

func (r *Runtime) pruneTerminalRowsIfDue(ctx context.Context, now time.Time) {
	if !r.lastPrune.IsZero() && now.Sub(r.lastPrune) < r.config.PruneInterval {
		return
	}

	r.lastPrune = now

	before := now.UTC().Add(-r.policy.TerminalRetention)

	var total int64

	for range r.config.PruneMaxBatches {
		deleted, err := r.store.PruneTerminalBefore(ctx, before, r.config.PruneBatchSize)
		if err != nil {
			if !isContextDone(err) {
				r.logger.Warn("webhook_inbox_terminal_prune_failed", slog.Int64("deleted", total), slog.Any("error", err))
			}

			return
		}

		total += deleted
		if deleted < int64(r.config.PruneBatchSize) {
			break
		}
	}

	if total > 0 {
		r.logger.Info("webhook_inbox_terminal_rows_pruned", slog.Int64("rows", total))
	}
}

func isContextDone(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
