package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

const (
	usagePruneInterval   = time.Hour
	usagePruneMaxBatches = 4
)

type questionUsagePruneLifecycle struct {
	cancel   context.CancelFunc
	done     chan struct{}
	stopOnce sync.Once
}

type questionUsagePruneSaturationObserver interface {
	ObserveQuestionUsagePruneSaturation()
}

func startQuestionUsagePruner(s *Service, interval time.Duration) *questionUsagePruneLifecycle {
	if s == nil || s.questionStatus.usage == nil || s.questionStatus.retentionDays < 1 || interval <= 0 {
		return nil
	}

	ctx, cancel := context.WithCancel(context.Background()) //nolint:gosec // cancel은 lifecycle.stop이 소유한다.
	lifecycle := &questionUsagePruneLifecycle{cancel: cancel, done: make(chan struct{})}

	go panicguard.Run(s.logger, panicguard.Goroutine, "question_usage_pruner", func() {
		defer close(lifecycle.done)

		runQuestionUsagePruneLoop(ctx, s, interval)
	})

	return lifecycle
}

func runQuestionUsagePruneLoop(ctx context.Context, s *Service, interval time.Duration) {
	pruneQuestionUsagePass(ctx, s, time.Now())

	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case now := <-ticker.C:
			pruneQuestionUsagePass(ctx, s, now)
		}
	}
}

func pruneQuestionUsagePass(parent context.Context, s *Service, now time.Time) {
	if err := executeQuestionUsagePrunePass(parent, s, now); err != nil && !errors.Is(err, context.Canceled) {
		if logger := questionUsageLogger(s); logger != nil {
			logger.Warn("question_usage_prune_failed", slog.Any("error", err))
		}
	}
}

func executeQuestionUsagePrunePass(parent context.Context, s *Service, now time.Time) error {
	if s == nil || s.questionStatus.usage == nil || s.questionStatus.retentionDays < 1 {
		return nil
	}

	timeout := s.questionStatus.pruneTimeout
	if timeout <= 0 {
		timeout = s.questionStatus.lookupTimeout
	}

	passCtx, cancel := context.WithTimeout(parent, timeout)
	defer cancel()

	before := now.AddDate(0, 0, -s.questionStatus.retentionDays)

	for range usagePruneMaxBatches {
		deleted, err := s.questionStatus.usage.PruneBefore(passCtx, before, usage.MaxPruneBatch)
		if err != nil {
			return fmt.Errorf("prune question usage batch: %w", err)
		}

		if deleted < usage.MaxPruneBatch {
			return nil
		}
	}

	observeQuestionUsagePruneSaturation(s)

	if logger := questionUsageLogger(s); logger != nil {
		logger.Warn(
			"question_usage_prune_saturated",
			slog.Int("batches", usagePruneMaxBatches),
			slog.Int("batch_size", usage.MaxPruneBatch),
		)
	}

	return nil
}

func observeQuestionUsagePruneSaturation(s *Service) {
	if s == nil || s.serviceCoreDeps == nil {
		return
	}

	observer, ok := s.metrics.(questionUsagePruneSaturationObserver)
	if ok {
		observer.ObserveQuestionUsagePruneSaturation()
	}
}

func questionUsageLogger(s *Service) *slog.Logger {
	if s == nil || s.serviceCoreDeps == nil {
		return nil
	}

	return s.logger
}

func (l *questionUsagePruneLifecycle) stop(ctx context.Context) error {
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
