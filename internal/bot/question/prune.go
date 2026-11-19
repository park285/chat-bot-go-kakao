package question

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

const (
	PruneInterval   = time.Hour
	MaxPruneBatch   = 1000
	maxPruneBatches = 4
)

type PruneTarget func(ctx context.Context, before time.Time, limit int) (int64, error)

type PruneRotation struct {
	targets []PruneTarget

	mu     sync.Mutex
	cursor int
}

func NewPruneRotation(targets ...PruneTarget) *PruneRotation {
	return &PruneRotation{targets: targets}
}

func (r *PruneRotation) PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if before.IsZero() {
		return 0, errors.New("prune boundary is required")
	}

	if limit < 1 || limit > MaxPruneBatch {
		return 0, fmt.Errorf("prune limit must be between 1 and %d", MaxPruneBatch)
	}

	start := r.nextStart()

	var deleted int64

	for offset := range r.targets {
		matched, err := r.targets[(start+offset)%len(r.targets)](ctx, before, limit)
		if err != nil {
			return deleted, err
		}

		deleted = max(deleted, matched)
	}

	return deleted, nil
}

func (r *PruneRotation) nextStart() int {
	if len(r.targets) == 0 {
		return 0
	}

	r.mu.Lock()
	defer r.mu.Unlock()

	start := r.cursor % len(r.targets)

	r.cursor = (start + 1) % len(r.targets)

	return start
}

type Pruner struct {
	cancel   context.CancelFunc
	done     chan struct{}
	stopOnce sync.Once
}

type PruneSaturationObserver interface {
	ObserveQuestionUsagePruneSaturation()
}

func (d *State) StartPruner(logger *slog.Logger, observer PruneSaturationObserver, interval time.Duration) *Pruner {
	if d == nil || d.Retention == nil || d.RetentionDays < 1 || interval <= 0 {
		return nil
	}

	ctx, cancel := context.WithCancel(context.Background()) //nolint:gosec // cancel은 lifecycle.Stop이 소유한다.
	lifecycle := &Pruner{cancel: cancel, done: make(chan struct{})}

	go panicguard.Run(logger, goroutinelog.Contract, "question_usage_pruner", func() {
		defer close(lifecycle.done)

		d.runPruneLoop(ctx, interval, logger, observer)
	})

	return lifecycle
}

func (d *State) runPruneLoop(ctx context.Context, interval time.Duration, logger *slog.Logger, observer PruneSaturationObserver) {
	d.prunePass(ctx, time.Now(), logger, observer)

	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case now := <-ticker.C:
			d.prunePass(ctx, now, logger, observer)
		}
	}
}

func (d *State) prunePass(parent context.Context, now time.Time, logger *slog.Logger, observer PruneSaturationObserver) {
	if err := d.ExecutePrunePass(parent, now, logger, observer); err != nil && !errors.Is(err, context.Canceled) {
		if logger != nil {
			logger.Warn("question_usage_prune_failed", slog.Any("error", err))
		}
	}
}

func (d *State) ExecutePrunePass(parent context.Context, now time.Time, logger *slog.Logger, observer PruneSaturationObserver) error {
	if d == nil || d.Retention == nil || d.RetentionDays < 1 {
		return nil
	}

	passCtx, cancel := context.WithTimeout(parent, d.PruneTimeout)
	defer cancel()

	before := now.AddDate(0, 0, -d.RetentionDays)

	for range maxPruneBatches {
		deleted, err := d.Retention.PruneBefore(passCtx, before, MaxPruneBatch)
		if err != nil {
			return fmt.Errorf("prune question usage batch: %w", err)
		}

		if deleted < MaxPruneBatch {
			return nil
		}
	}

	if observer != nil {
		observer.ObserveQuestionUsagePruneSaturation()
	}

	if logger != nil {
		logger.Warn(
			"question_usage_prune_saturated",
			slog.Int("batches", maxPruneBatches),
			slog.Int("batch_size", MaxPruneBatch),
		)
	}

	return nil
}

func (l *Pruner) Stop(ctx context.Context) error {
	if l == nil {
		return nil
	}

	l.stopOnce.Do(l.cancel)

	select {
	case <-l.done:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("wait for question usage pruner: %w", ctx.Err())
	}
}

func (l *Pruner) Done() <-chan struct{} { return l.done }
