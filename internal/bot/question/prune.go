package question

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

const (
	// PruneInterval은 기존 사용량 정리 주기를 보존한다.
	PruneInterval   = time.Hour
	maxPruneBatches = 4
)

// Pruner는 사용량 보존 정리 goroutine의 취소와 종료를 소유한다.
type Pruner struct {
	cancel   context.CancelFunc
	done     chan struct{}
	stopOnce sync.Once
}

// PruneSaturationObserver는 bounded pass가 전부 찼을 때만 호출한다.
type PruneSaturationObserver interface {
	ObserveQuestionUsagePruneSaturation()
}

// StartPruner는 immediate pass와 주기적인 bounded prune을 시작한다. 반환된 Pruner의 Stop을 소유자가 호출해야 한다.
func (d *State) StartPruner(logger *slog.Logger, observer PruneSaturationObserver, interval time.Duration) *Pruner {
	if d == nil || d.Usage == nil || d.RetentionDays < 1 || interval <= 0 {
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

// ExecutePrunePass는 한 deadline 안에서 최대 네 batch를 정리하며 포화 시 관측값을 남긴다.
func (d *State) ExecutePrunePass(parent context.Context, now time.Time, logger *slog.Logger, observer PruneSaturationObserver) error {
	if d == nil || d.Usage == nil || d.RetentionDays < 1 {
		return nil
	}

	timeout := d.PruneTimeout
	if timeout <= 0 {
		timeout = d.LookupTimeout
	}

	passCtx, cancel := context.WithTimeout(parent, timeout)
	defer cancel()

	before := now.AddDate(0, 0, -d.RetentionDays)

	for range maxPruneBatches {
		deleted, err := d.Usage.PruneBefore(passCtx, before, usage.MaxPruneBatch)
		if err != nil {
			return fmt.Errorf("prune question usage batch: %w", err)
		}

		if deleted < usage.MaxPruneBatch {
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
			slog.Int("batch_size", usage.MaxPruneBatch),
		)
	}

	return nil
}

// Stop은 prune context를 취소하고 goroutine 종료를 기다린다. 반복 호출과 nil receiver는 안전하다.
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

// Done은 정리 goroutine이 종료되면 닫히는 관측 전용 채널을 반환한다.
func (l *Pruner) Done() <-chan struct{} { return l.done }
