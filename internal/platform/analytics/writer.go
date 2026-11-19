package analytics

import (
	"context"
	"errors"
	"fmt"
	"time"
	"uuid"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func (r *Repository) Start() error {
	if r == nil || r.pool == nil || r.writer != nil {
		return errors.New("analytics writer cannot start")
	}

	writer, err := workerpool.NewManagedPool(workerpool.ManagedConfig{Workers: 1, QueueSize: 256, FinalizeConcurrency: 1, FinalizeQueueSize: 257, FinalizeTimeout: time.Second, Logger: r.logger})
	if err != nil {
		return fmt.Errorf("start analytics writer: %w", err)
	}

	r.writer = writer

	return nil
}

func (r *Repository) Record(ctx context.Context, observation Observation) {
	if r == nil {
		return
	}

	if _, err := uuid.Parse(observation.ID); err != nil || !valid(observation) || r.writer == nil || r.closed.Load() {
		r.recordingErrors.Add(1)

		return
	}

	result := r.writer.TrySubmitResult(workerpool.JobSpec{
		Context: context.WithoutCancel(ctx), Kind: "admin_analytics", Timeout: 500 * time.Millisecond,
		Run: func(jobCtx context.Context) { r.persist(jobCtx, observation) },
		Finalize: func(_ context.Context, outcome workerpool.JobOutcome) {
			if outcome != workerpool.JobOutcomeSuccess {
				r.recordingErrors.Add(1)
			}
		},
	})
	if !result.Accepted && !result.FinalizerClaimed {
		r.recordingErrors.Add(1)
	}
}

func (r *Repository) Flush(ctx context.Context) error {
	if r == nil || r.writer == nil {
		return nil
	}

	ticker := time.NewTicker(5 * time.Millisecond)

	defer ticker.Stop()

	for {
		state := r.writer.Snapshot()
		if state.QueueDepth == 0 && state.InFlight == 0 && state.Finalizer.Reservations == 0 {
			return nil
		}

		select {
		case <-ctx.Done():
			return fmt.Errorf("flush analytics writer: %w", ctx.Err())
		case <-ticker.C:
		}
	}
}

func (r *Repository) CloseContext(ctx context.Context) error {
	if r == nil || r.writer == nil {
		return nil
	}

	r.closed.Store(true)

	flushErr := r.Flush(ctx)
	closeErr := r.writer.CloseContext(ctx)

	if err := errors.Join(flushErr, closeErr); err != nil {
		return fmt.Errorf("close analytics writer: %w", err)
	}

	return nil
}
