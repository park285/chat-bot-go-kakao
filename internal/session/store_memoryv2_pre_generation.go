package session

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func (s *Store) CompactBeforeGeneration(ctx context.Context, sessionID, model string, inputTokens int, requireBudget bool) (bool, error) {
	client, err := s.clientOrError()
	if err != nil {
		return false, fmt.Errorf("compact before generation client: %w", err)
	}

	sid, err := storeSessionID(sessionID)
	if err != nil {
		return false, fmt.Errorf("compact before generation: %w", err)
	}

	if client == nil || !s.canScheduleMemoryV2Compaction() || inputTokens <= 0 {
		if requireBudget {
			return false, errors.New("counted-input budget is required but unavailable")
		}

		return false, nil
	}

	if requireBudget {
		window, _ := s.memoryV2.contextWindows.Lookup(firstNonEmptyString(model, s.memoryV2.defaultModel))
		if window <= 0 {
			return false, errors.New("native video model has no configured context window")
		}
	}

	compactCtx, cancel := context.WithTimeout(ctx, s.memoryV2.compactTimeout)
	defer cancel()

	if waitErr := s.memoryV2.waitStartCompaction(compactCtx, sid); waitErr != nil {
		return false, fmt.Errorf("start compact before generation: %w", waitErr)
	}

	compacted, err := s.runMemoryV2PreGenerationCompaction(compactCtx, sid, model, inputTokens)
	if err != nil {
		return false, fmt.Errorf("run memoryv2 pre-generation compaction: %w", err)
	}

	return compacted, nil
}

// InputAdmissionLimit는 CompactBeforeGeneration이 압축 후에도 거절하는 현재 입력 상한이다. 0은 상한을 모른다는 뜻이다.
func (s *Store) InputAdmissionLimit(model string) int {
	if s == nil || s.memoryV2 == nil {
		return 0
	}

	return memoryv2.InputAdmissionLimit(&s.memoryV2.budget, firstNonEmptyString(model, s.memoryV2.defaultModel), s.memoryV2.contextWindows)
}

func (r *MemoryV2Runtime) tryStartCompaction(sid string) bool {
	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactInFlight[sid]; ok {
		return false
	}

	r.compactInFlight[sid] = struct{}{}

	return true
}

func (r *MemoryV2Runtime) waitStartCompaction(ctx context.Context, sid string) error {
	for {
		if r.tryStartCompaction(sid) {
			return nil
		}

		timer := time.NewTimer(20 * time.Millisecond)

		select {
		case <-ctx.Done():
			timer.Stop()

			return fmt.Errorf("wait compaction start context: %w", ctx.Err())
		case <-timer.C:
		}
	}
}

func (r *MemoryV2Runtime) abortCompaction(sid string) {
	r.compactMu.Lock()
	delete(r.compactPending, sid)
	delete(r.compactInFlight, sid)
	r.compactMu.Unlock()
}

func (s *Store) runMemoryV2PreGenerationCompaction(ctx context.Context, sid, model string, inputTokens int) (bool, error) {
	compactedAny := false
	initialChecked := false

	for {
		compacted, err := s.runMemoryV2PreGenerationCompactionPass(ctx, sid, model, inputTokens, &initialChecked)
		if err != nil {
			s.memoryV2.abortCompaction(sid)

			return false, fmt.Errorf("run memoryv2 pre-generation compaction pass: %w", err)
		}

		if compacted {
			compactedAny = true
			continue
		}

		if !s.memoryV2.finishCompaction(sid) {
			return compactedAny, nil
		}
	}
}

func (s *Store) runMemoryV2PreGenerationCompactionPass(
	ctx context.Context,
	sid string,
	model string,
	inputTokens int,
	initialChecked *bool,
) (bool, error) {
	if !*initialChecked {
		*initialChecked = true

		compacted, err := s.maybeCompactMemoryV2ForCurrentInput(ctx, sid, model, inputTokens)
		if err != nil {
			return false, fmt.Errorf("compact memoryv2 for current input: %w", err)
		}

		return compacted, nil
	}

	if !s.memoryV2.claimPendingCompaction(sid) {
		return false, nil
	}

	compacted, err := s.maybeCompactMemoryV2(ctx, sid)
	if err != nil {
		return false, fmt.Errorf("compact pending memoryv2: %w", err)
	}

	return compacted, nil
}

func (s *Store) maybeCompactMemoryV2ForCurrentInput(ctx context.Context, sid, model string, inputTokens int) (bool, error) {
	recentMeta, err := s.memoryV2.repo.LoadRecentMeta(ctx, sid)
	if err != nil {
		return false, fmt.Errorf("load recent meta for pre-generation compaction: %w", err)
	}

	decision := memoryv2.ShouldCompactCurrentInput(&s.memoryV2.budget, &recentMeta, firstNonEmptyString(model, s.memoryV2.defaultModel), inputTokens, s.memoryV2.contextWindows)

	compacted, err := s.compactMemoryV2WithDecision(ctx, sid, decision)
	if err != nil {
		return false, fmt.Errorf("compact current input memoryv2: %w", err)
	}

	if !compacted && decision.AdmissionLimit > 0 && inputTokens >= decision.AdmissionLimit {
		return false, fmt.Errorf("pre-generation input budget exceeded: input_tokens=%d limit=%d", inputTokens, decision.AdmissionLimit)
	}

	return compacted, nil
}
