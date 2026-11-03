package session

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (r *MemoryV2Runtime) configureCompactionPool(opts MemoryV2Options) error {
	if r == nil {
		return nil
	}

	r.compactPoolMu.Lock()
	defer r.compactPoolMu.Unlock()

	if r.compactPool != nil {
		return nil
	}

	r.compactPoolConfig = workerpool.ManagedConfig{
		Workers:             opts.CompactionWorkers,
		QueueSize:           opts.CompactionQueueSize,
		FinalizeTimeout:     opts.CompactionCleanupTimeout,
		FinalizeConcurrency: opts.CompactionFinalizeConcurrency,
		FinalizeQueueSize:   opts.CompactionFinalizeCapacity,
		Logger:              r.logger,
	}
	if opts.CompactionMaxQueueAge <= 0 {
		return errors.New("compaction max queue age must be positive")
	}

	pool, err := workerpool.NewManagedPool(r.compactPoolConfig)
	if err != nil {
		return fmt.Errorf("create compaction managed pool: %w", err)
	}

	r.compactPool = pool
	r.compactMaxQueueAge = opts.CompactionMaxQueueAge

	return nil
}

func (r *MemoryV2Runtime) markPendingCompaction(sid string) {
	r.compactMu.Lock()

	r.compactPending[sid] = struct{}{}
	r.compactMu.Unlock()
}

func (r *MemoryV2Runtime) finishCompaction(sid string) bool {
	if r.beforeIdle != nil {
		r.beforeIdle(sid)
	}

	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactPending[sid]; ok {
		return true
	}

	delete(r.compactInFlight, sid)

	return false
}

func (r *MemoryV2Runtime) claimPendingCompaction(sid string) bool {
	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactPending[sid]; !ok {
		return false
	}

	delete(r.compactPending, sid)

	return true
}

func (s *Store) scheduleMemoryV2Compaction(parent context.Context, sid string) {
	if !s.canScheduleMemoryV2Compaction() {
		return
	}

	s.memoryV2.markPendingCompaction(sid)

	if !s.memoryV2.tryStartCompaction(sid) {
		return
	}

	pool := s.memoryV2.compactionPool()
	if pool == nil {
		s.memoryV2.abortCompaction(sid)

		return
	}

	job := workerpool.JobSpec{
		Context:     parent,
		Kind:        "memoryv2_compaction",
		Timeout:     s.memoryV2.compactTimeout,
		MaxQueueAge: s.memoryV2.compactMaxQueueAge,
		Run: func(jobCtx context.Context) {
			s.runMemoryV2CompactionLoop(jobCtx, sid)
		},
		Finalize: func(_ context.Context, outcome workerpool.JobOutcome) {
			if outcome != workerpool.JobOutcomeSuccess {
				s.memoryV2.abortCompaction(sid)
			}
		},
	}

	result := pool.TrySubmitResult(job)
	if result.Accepted {
		return
	}

	if !result.FinalizerClaimed {
		s.memoryV2.abortCompaction(sid)
	}

	if s.memoryV2.logger != nil {
		s.memoryV2.logger.Warn("session_memoryv2_compaction_queue_full", slog.String("sid_ref", privacylog.Ref(sid)))
	}
}

func (r *MemoryV2Runtime) compactionPool() *workerpool.ManagedPool {
	if r == nil {
		return nil
	}

	r.compactPoolMu.Lock()
	defer r.compactPoolMu.Unlock()

	if r.compactPoolClosed {
		return nil
	}

	return r.compactPool
}

func (s *Store) canScheduleMemoryV2Compaction() bool {
	return s != nil && s.memoryV2 != nil && s.memoryV2.generator != nil
}

func (s *Store) runMemoryV2CompactionLoop(parent context.Context, sid string) {
	for {
		if !s.memoryV2.claimPendingCompaction(sid) {
			if !s.memoryV2.finishCompaction(sid) {
				return
			}

			continue
		}

		if s.runMemoryV2CompactionOnce(parent, sid) {
			continue
		}

		if !s.memoryV2.finishCompaction(sid) {
			return
		}
	}
}

func (s *Store) runMemoryV2CompactionOnce(parent context.Context, sid string) bool {
	compactCtx, cancel := context.WithTimeout(parent, s.memoryV2.compactTimeout)
	compacted, err := s.maybeCompactMemoryV2(compactCtx, sid)

	cancel()

	if err != nil {
		if s.memoryV2.logger != nil {
			s.memoryV2.logger.Warn("session_memoryv2_compact_failed", slog.Any("error", err), slog.String("sid_ref", privacylog.Ref(sid)))
		}

		return false
	}

	// Debug가 꺼져 있으면 privacylog.Ref의 해시 계산까지 건너뛴다.
	if compacted && s.memoryV2.logger != nil && s.memoryV2.logger.Enabled(parent, slog.LevelDebug) {
		s.memoryV2.logger.Debug("session_memoryv2_compacted", slog.String("sid_ref", privacylog.Ref(sid)))
	}

	return true
}
