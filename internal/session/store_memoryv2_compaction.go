package session

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (r *MemoryV2Runtime) configureCompactionPool(opts MemoryV2Options) {
	if r == nil {
		return
	}

	r.compactPoolMu.Lock()
	defer r.compactPoolMu.Unlock()

	if r.compactPool != nil {
		return
	}

	r.compactPoolConfig = workerpool.ManagedConfig{
		Workers:         positiveMemoryV2Int(opts.CompactionWorkers, defaultMemoryV2CompactionWorkers),
		QueueSize:       positiveMemoryV2Int(opts.CompactionQueueSize, defaultMemoryV2CompactionQueueSize),
		FinalizeTimeout: positiveMemoryV2Duration(opts.CompactionCleanupTimeout, defaultMemoryV2CompactionCleanupTimeout),
		Logger:          r.logger,
	}
	r.compactMaxQueueAge = positiveMemoryV2Duration(opts.CompactionMaxQueueAge, defaultMemoryV2CompactionMaxQueueAge)
}

func positiveMemoryV2Int(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func positiveMemoryV2Duration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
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

	if r.compactPool == nil {
		r.compactPool = workerpool.NewManaged(r.compactPoolConfig)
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

	if compacted && s.memoryV2.logger != nil {
		s.memoryV2.logger.Debug("session_memoryv2_compacted", slog.String("sid_ref", privacylog.Ref(sid)))
	}

	return true
}
