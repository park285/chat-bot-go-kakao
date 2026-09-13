package analytics

import (
	"context"
	"errors"
	"fmt"
	"time"
	"uuid"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

// Start는 provider를 공개하기 전에 한 번 호출합니다. App이 CloseContext로 writer를 회수합니다.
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

// Record는 수치만 유한 queue에 넣고 즉시 반환하여 DB 지연을 원래 모델 호출에 전파하지 않습니다.
// Queue 초과·종료·잘못된 관측은 누락으로 집계하며 동기 쓰기나 자동 재시도로 바꾸지 않습니다.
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

// Flush는 테스트·종료 경계에서만 사용하며 이미 받은 기록과 finalizer가 끝날 때까지 기다립니다.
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

// CloseContext는 provider·inbox·문맥 작업이 끝난 뒤 호출하고 DB pool보다 먼저 writer를 종료합니다.
// 남은 기한 안에 기록을 비우지 못하면 미완료를 반환하고 pool의 취소·회수도 시작합니다.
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
