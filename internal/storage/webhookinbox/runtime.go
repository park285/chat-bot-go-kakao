package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"maps"
	"sync"
	"time"

	"github.com/park285/iris-client-go/webhook"
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

// Runtime은 HTTP admission과 durable inbox consumer를 하나의 수명으로 묶는다.
type Runtime struct {
	store      Store
	downstream webhook.MessageHandler
	pool       *workerpool.ManagedPool
	config     RuntimeConfig
	logger     *slog.Logger

	cancel    context.CancelFunc
	done      chan struct{}
	wake      chan struct{}
	closeOnce sync.Once

	lastMaintenance time.Time
	lastSnapshot    time.Time
	lastPrune       time.Time

	snapshotMu sync.RWMutex
	backlog    BacklogSnapshot
	outcomes   map[workerpool.JobOutcome]uint64
}

// NewRuntime은 durable inbox consumer를 시작한다.
func NewRuntime(parent context.Context, store Store, downstream webhook.MessageHandler, config RuntimeConfig) (*Runtime, error) {
	if store == nil {
		return nil, errors.New("webhook inbox store is required")
	}

	if downstream == nil {
		return nil, errors.New("webhook inbox downstream handler is required")
	}

	config = withDefaultRuntimeConfig(config)
	if err := validateRuntimeConfig(config); err != nil {
		return nil, fmt.Errorf("validate webhook inbox runtime config: %w", err)
	}

	if parent == nil {
		parent = context.Background()
	}

	if config.Logger == nil {
		config.Logger = slog.Default()
	}

	runCtx, cancel := context.WithCancel(parent)
	runtime := &Runtime{
		store:      store,
		downstream: downstream,
		config:     config,
		logger:     config.Logger,
		cancel:     cancel,
		done:       make(chan struct{}),
		wake:       make(chan struct{}, 1),
		outcomes:   make(map[workerpool.JobOutcome]uint64),
		pool: workerpool.NewManaged(workerpool.ManagedConfig{
			Workers:         config.Workers,
			QueueSize:       config.QueueSize,
			FinalizeTimeout: config.CleanupTimeout,
			Logger:          config.Logger,
		}),
	}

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

	if err := r.store.Admit(ctx, message); err != nil {
		return fmt.Errorf("durable webhook admission: %w", err)
	}

	select {
	case r.wake <- struct{}{}:
	default:
	}

	return nil
}

// HandleMessage는 MessageHandler 호환 경계다. Durable admission 모드에서는 HTTP 경로가 호출하지 않는다.
func (r *Runtime) HandleMessage(ctx context.Context, message *webhook.Message) {
	if r == nil || r.downstream == nil {
		return
	}

	r.downstream.HandleMessage(ctx, message)
}

// Snapshot은 in-memory managed queue와 아직 claim되지 않은 durable backlog를 합산한다.
func (r *Runtime) Snapshot() workerpool.ManagedSnapshot {
	if r == nil || r.pool == nil {
		return workerpool.ManagedSnapshot{Outcomes: map[workerpool.JobOutcome]uint64{}}
	}

	snapshot := r.pool.Snapshot()
	r.snapshotMu.RLock()

	backlog := r.backlog
	outcomes := make(map[workerpool.JobOutcome]uint64, len(r.outcomes))

	maps.Copy(outcomes, r.outcomes)

	r.snapshotMu.RUnlock()

	snapshot.QueueDepth += backlog.Pending

	snapshot.InFlight = max(snapshot.InFlight, backlog.Processing)

	snapshot.Outcomes = outcomes

	if backlog.OldestAge > snapshot.OldestQueueAge {
		snapshot.OldestQueueAge = backlog.OldestAge
	}

	return snapshot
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
	maintenanceInterval := min(30*time.Second, r.config.ProcessingLease/3)

	if r.lastMaintenance.IsZero() || now.Sub(r.lastMaintenance) >= maintenanceInterval {
		r.lastMaintenance = now
		if _, err := r.store.RecoverExpiredClaims(ctx, now.Add(-r.config.ProcessingLease), r.config.MaxAttempts); err != nil && !isContextDone(err) {
			r.logger.Warn("webhook_inbox_lease_recovery_failed", slog.Any("error", err))
		}

		if _, err := r.store.MarkStaleBefore(ctx, now.Add(-r.config.MaxQueueAge)); err != nil && !isContextDone(err) {
			r.logger.Warn("webhook_inbox_stale_sweep_failed", slog.Any("error", err))
		}

		r.pruneTerminalRowsIfDue(ctx, now)
	}

	claimLimit := r.availableClaimSlots()
	if claimLimit == 0 {
		r.refreshBacklogIfDue(ctx, now)

		return
	}

	items, err := r.store.Claim(ctx, min(claimLimit, r.config.ClaimBatchSize))
	if err != nil {
		if !isContextDone(err) {
			r.logger.Warn("webhook_inbox_claim_failed", slog.Any("error", err))
		}

		r.refreshBacklogIfDue(ctx, now)

		return
	}

	for index := range items {
		r.submit(ctx, items[index], now)
	}

	r.refreshBacklogIfDue(ctx, now)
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
		if err := r.store.MarkStaleClaim(runCtx, item); err != nil && !isContextDone(err) {
			r.logger.Warn("webhook_inbox_mark_stale_failed", slog.Int64("inbox_id", item.ID), slog.Any("error", err))
		}

		return
	}

	message := item.Message

	var tracker *processingTracker

	result := r.pool.TrySubmitResult(workerpool.JobSpec{
		Context:     runCtx,
		Kind:        "webhook_inbox",
		Timeout:     r.config.JobTimeout,
		MaxQueueAge: remainingQueueAge,
		Run: func(jobCtx context.Context) {
			jobCtx = WithCanonicalMessageID(jobCtx, item.MessageID)

			trackedCtx, createdTracker := withProcessingTracker(jobCtx, func(outcome workerpool.JobOutcome) {
				r.finalizeTracked(runCtx, item, outcome)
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

			r.finalize(cleanupCtx, item, outcome)
		},
	})
	if !result.Accepted && !result.FinalizerClaimed {
		r.finalizeTracked(runCtx, item, workerpool.JobOutcomeRejected)
	}
}

func (r *Runtime) finalizeTracked(parent context.Context, item Item, outcome workerpool.JobOutcome) {
	ctx, cancel := context.WithTimeout(context.WithoutCancel(parent), r.config.CleanupTimeout)
	defer cancel()

	r.finalize(ctx, item, outcome)
}

func (r *Runtime) finalize(ctx context.Context, item Item, outcome workerpool.JobOutcome) {
	var err error

	switch outcome {
	case workerpool.JobOutcomeSuccess:
		err = r.store.MarkSucceeded(ctx, item)
	case workerpool.JobOutcomeStale:
		err = r.store.MarkStaleClaim(ctx, item)
	default:
		err = r.store.MarkRetry(ctx, item, string(outcome), time.Now().Add(r.retryDelay(item.Attempts)), r.config.MaxAttempts)
	}

	if err != nil && !isContextDone(err) {
		r.logger.Error(
			"webhook_inbox_finalize_failed",
			slog.Int64("inbox_id", item.ID),
			slog.String("outcome", string(outcome)),
			slog.Any("error", err),
		)
	}

	if err == nil {
		r.snapshotMu.Lock()

		r.outcomes[outcome]++
		r.snapshotMu.Unlock()
	}
}

func (r *Runtime) retryDelay(attempt int) time.Duration {
	if attempt <= 1 {
		return r.config.RetryBaseDelay
	}

	shift := min(attempt-1, 8)

	return r.config.RetryBaseDelay * time.Duration(1<<shift)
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
	if !r.lastSnapshot.IsZero() && now.Sub(r.lastSnapshot) < time.Second {
		return
	}

	r.lastSnapshot = now
	r.refreshBacklog(ctx)
}

func isContextDone(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
