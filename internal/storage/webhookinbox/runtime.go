package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/pkg/workercontract"
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

// Runtime은 HTTP admission과 durable inbox consumer를 하나의 수명으로 묶는다.
type Runtime struct {
	store         Store
	downstream    webhook.MessageHandler
	pool          *workerpool.ManagedPool
	workerSampler *workercontract.QueueSampler
	workerTotals  workercontract.Counters
	config        RuntimeConfig
	logger        *slog.Logger

	cancel    context.CancelFunc
	done      chan struct{}
	wake      chan struct{}
	closeOnce sync.Once

	lastMaintenance             time.Time
	lastSnapshot                time.Time
	lastTerminalSnapshot        time.Time
	lastTerminalSnapshotAttempt time.Time
	lastPrune                   time.Time

	snapshotMu  sync.RWMutex
	backlog     BacklogSnapshot
	outcomes    map[workerpool.JobOutcome]uint64
	transitions map[TransitionKind]uint64
	deadReasons map[DeadReason]uint64
}

var _ webhook.MessageAdmitter = (*Runtime)(nil)

// NewRuntime은 durable inbox consumer를 시작한다.
func NewRuntime(parent context.Context, store Store, downstream webhook.MessageHandler, config RuntimeConfig) (*Runtime, error) {
	if store == nil {
		return nil, errors.New("webhook inbox store is required")
	}

	if downstream == nil {
		return nil, errors.New("webhook inbox downstream handler is required")
	}

	if err := validateRuntimeConfig(config); err != nil {
		return nil, fmt.Errorf("validate webhook inbox runtime config: %w", err)
	}

	if parent == nil {
		parent = context.Background()
	}

	if config.Logger == nil {
		config.Logger = slog.Default()
	}

	managedPool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             config.Workers,
		QueueSize:           config.QueueSize,
		FinalizeTimeout:     config.CleanupTimeout,
		FinalizeConcurrency: config.FinalizeConcurrency,
		FinalizeQueueSize:   config.FinalizeCapacity,
		Logger:              config.Logger,
	})
	if err != nil {
		return nil, fmt.Errorf("create webhook inbox managed pool: %w", err)
	}

	runCtx, cancel := context.WithCancel(parent)
	runtime := &Runtime{
		store:       store,
		downstream:  downstream,
		config:      config,
		logger:      config.Logger,
		cancel:      cancel,
		done:        make(chan struct{}),
		wake:        make(chan struct{}, 1),
		outcomes:    make(map[workerpool.JobOutcome]uint64),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
		pool:        managedPool,
	}

	runtime.workerSampler = workercontract.NewQueueSampler(func(sampleCtx context.Context) (workercontract.QueueValues, error) {
		snapshot, snapshotErr := store.ReadReadySnapshot(sampleCtx)
		if snapshotErr != nil {
			return workercontract.QueueValues{}, fmt.Errorf("read ready webhook inbox snapshot: %w", snapshotErr)
		}

		return workercontract.QueueValues{Depth: int64(snapshot.Depth), OldestQueuedAge: snapshot.OldestAge}, nil
	})

	go runtime.workerSampler.Run(runCtx)

	go runtimekit.RecoverLogged(config.Logger, "webhook_inbox_consumer", func() {
		runtime.consume(runCtx)
	})

	return runtime, nil
}

// AdmitMessage는 inbox commit 성공 여부를 Iris HTTP 응답에 직접 연결한다.
func (r *Runtime) AdmitMessage(ctx context.Context, message *webhook.Message) error {
	if r == nil || r.store == nil {
		return errors.New("webhook inbox runtime unavailable")
	}

	result, err := r.store.AdmitResult(ctx, message)
	r.workerTotals.RecordAdmission(result)

	if err != nil {
		return fmt.Errorf("durable webhook admission: %w", err)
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

	if ctx == nil {
		ctx = context.Background()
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

	if err := r.pool.CloseContext(ctx); err != nil {
		closeErr = errors.Join(closeErr, fmt.Errorf("close webhook inbox managed pool: %w", err))
	}

	return closeErr
}

func (r *Runtime) consume(ctx context.Context) {
	defer close(r.done)

	ticker := time.NewTicker(r.config.PollInterval)

	defer ticker.Stop()

	for {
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

	r.runMaintenanceIfDue(ctx, now)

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

	// Claim이 오류를 반환해도 함께 돌아온 항목은 claim.sql의 UPDATE ... RETURNING으로
	// 이미 processing이 확정된 상태다. 여기서 버리면 lease 만료까지 정지한다.
	for index := range claim.Items {
		r.submit(ctx, claim.Items[index], now)
	}

	r.refreshBacklogIfDue(ctx, now)
}

func (r *Runtime) runMaintenanceIfDue(ctx context.Context, now time.Time) {
	maintenanceInterval := min(30*time.Second, r.config.ProcessingLease/3)
	if !r.lastMaintenance.IsZero() && now.Sub(r.lastMaintenance) < maintenanceInterval {
		return
	}

	r.lastMaintenance = now

	r.recoverExpiredClaims(ctx, now)
	r.sweepStaleRows(ctx, now)
	r.pruneTerminalRowsIfDue(ctx, now)
}

func (r *Runtime) recoverExpiredClaims(ctx context.Context, now time.Time) {
	recovery, err := r.store.RecoverExpiredClaims(ctx, now.Add(-r.config.ProcessingLease), r.config.MaxAttempts)
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_lease_recovery_failed", slog.Any("error", err))
		}

		return
	}

	r.recordRecovery(recovery)
}

func (r *Runtime) sweepStaleRows(ctx context.Context, now time.Time) {
	swept, err := r.store.MarkStaleBefore(ctx, now.Add(-r.config.MaxQueueAge))
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_stale_sweep_failed", slog.Any("error", err))
		}

		return
	}

	r.recordStaleSweep(swept)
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

func (r *Runtime) submit(runCtx context.Context, item Item, now time.Time) {
	remainingQueueAge := r.config.MaxQueueAge - now.Sub(item.CreatedAt)
	if remainingQueueAge <= 0 {
		transition, err := r.store.MarkStaleClaim(runCtx, item)
		if err != nil && !isContextDone(err) {
			r.logger.Warn("webhook_inbox_mark_stale_failed", slog.Int64("inbox_id", item.ID), slog.Any("error", err))
		}

		r.recordTransition(transition, err)

		return
	}

	message := item.Message

	var (
		tracker    *processingTracker
		handlerRan atomic.Bool
	)

	result := r.pool.TrySubmitResult(workerpool.JobSpec{
		Context:     runCtx,
		Kind:        "webhook_inbox",
		Timeout:     r.config.JobTimeout,
		MaxQueueAge: remainingQueueAge,
		Run: func(jobCtx context.Context) {
			handlerRan.Store(true)

			jobCtx = WithCanonicalMessageID(jobCtx, item.MessageID)

			jobCtx, processSpan := startProcessSpan(jobCtx, item)
			trackedCtx, createdTracker := withProcessingTracker(jobCtx, func(outcome workerpool.JobOutcome) {
				defer processSpan.End()

				r.finalizeTracked(runCtx, item, outcome, true)
			})

			tracker = createdTracker

			r.downstream.HandleMessage(trackedCtx, &message)
			createdTracker.seal()
		},
		Finalize: func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
			if tracker != nil {
				tracker.finishParent(outcome)

				return
			}

			r.finalize(cleanupCtx, item, outcome, handlerRan.Load())
		},
	})
	if !result.Accepted && !result.FinalizerClaimed {
		r.finalizeTracked(runCtx, item, workerpool.JobOutcomeRejected, false)
	}
}

func (r *Runtime) finalizeTracked(parent context.Context, item Item, outcome workerpool.JobOutcome, handlerRan bool) {
	ctx, cancel := context.WithTimeout(context.WithoutCancel(parent), r.config.CleanupTimeout)
	defer cancel()

	r.finalize(ctx, item, outcome, handlerRan)
}

func (r *Runtime) finalize(ctx context.Context, item Item, outcome workerpool.JobOutcome, handlerRan bool) {
	var (
		transition Transition
		err        error
	)

	switch {
	case outcome == workerpool.JobOutcomeSuccess:
		transition, err = r.store.MarkSucceeded(ctx, item)
	case outcome == workerpool.JobOutcomeStale:
		transition, err = r.store.MarkStaleClaim(ctx, item)
	case !handlerRan && (outcome == workerpool.JobOutcomeRejected || outcome == workerpool.JobOutcomeShutdown):
		transition, err = r.store.MarkUnattempted(ctx, item, time.Now().Add(r.retryDelay(item.Attempts)))
	default:
		transition, err = r.store.MarkRetry(ctx, item, string(outcome), time.Now().Add(r.retryDelay(item.Attempts)), r.config.MaxAttempts)
	}

	if err != nil && !isContextDone(err) {
		r.logger.Error(
			"webhook_inbox_finalize_failed",
			slog.Int64("inbox_id", item.ID),
			slog.String("outcome", string(outcome)),
			slog.String("transition", string(transition.Kind)),
			slog.Any("error", err),
		)
	}

	if transition.Kind == TransitionDead {
		r.logger.Warn(
			"webhook_inbox_dead_letter",
			slog.Int64("inbox_id", item.ID),
			slog.String("reason", string(transition.DeadReason)),
			slog.Int("attempts", item.Attempts),
		)
	}

	r.recordFinalize(outcome, transition, err)
}

func (r *Runtime) pruneTerminalRowsIfDue(ctx context.Context, now time.Time) {
	if !r.lastPrune.IsZero() && now.Sub(r.lastPrune) < r.config.PruneInterval {
		return
	}

	r.lastPrune = now

	before := now.UTC().Add(-r.config.TerminalRetention)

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
