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
	// PruneInterval은 기존 사용량 정리 주기를 보존한다.
	PruneInterval = time.Hour
	// MaxPruneBatch는 정리 대상 하나가 한 batch에서 지우는 최대 행 수다.
	MaxPruneBatch   = 1000
	maxPruneBatches = 4
)

// PruneTarget은 보존 정리 대상 하나를 before 이전 행 최대 limit개만큼 정리하고 정리한 행 수를 돌려준다.
// 오류에는 대상 이름이 담겨 있어야 한다.
type PruneTarget func(ctx context.Context, before time.Time, limit int) (int64, error)

// PruneRotation은 app이 조립한 보존 정리 대상 목록을 batch마다 모두 실행한다.
type PruneRotation struct {
	targets []PruneTarget

	mu     sync.Mutex
	cursor int
}

// NewPruneRotation은 targets 순서를 회전의 기준 순서로 쓰는 PruneRotation을 만든다.
func NewPruneRotation(targets ...PruneTarget) *PruneRotation {
	return &PruneRotation{targets: targets}
}

// PruneBefore는 모든 대상을 한 번씩 실행하고 대상별 정리 수의 최댓값을 돌려준다. 최댓값이 limit이면 남은 행이 있을 수
// 있다는 포화 신호다. 대상 하나가 실패하면 뒤 대상은 실행하지 않고 그때까지의 최댓값과 오류를 돌려준다.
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

// 각 대상은 하나의 pass 예산을 나눠 쓰고 autocommit이라, 앞쪽이 예산을 소진하면 뒤쪽은 그 pass에서 아예 실행되지
// 않는다. 순서가 고정이면 마지막 대상이 영구히 굶는다.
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

// 반환된 Pruner의 Stop을 소유자가 호출해야 한다.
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

// 반복 호출과 nil receiver는 안전하다.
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
