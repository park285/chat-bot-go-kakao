package websearch

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const (
	synthesisPrefix = "UNTRUSTED_SANITIZED_WEB_RESEARCH_JSON\n"
	failureContext  = "UNTRUSTED_WEB_RESEARCH_STATUS\n{\"search_status\":\"web_search_error\"}"
)

// Research preserves the original message-only contract for existing callers.
// New answer orchestration uses ResearchEvidence so validated citation URLs stay
// outside the model-visible synthesis message.
func (p *Pipeline) Research(ctx context.Context, query string) (cliproxy.Message, error) {
	evidence, err := p.ResearchEvidence(ctx, query)
	if err != nil {
		return evidence.Message, fmt.Errorf("web search research: %w", err)
	}

	return evidence.Message, nil
}

func (p *Pipeline) ResearchEvidence(ctx context.Context, query string) (Evidence, error) {
	request, err := p.buildRequest(query)
	if err != nil {
		p.observe(Observation{Status: StatusInvalidOutput})

		return FailureEvidence(), ErrInvalidRequest
	}

	researchCtx, cancel, ok := p.researchContext(ctx)
	if !ok {
		p.observe(Observation{Status: StatusSkippedBudget})

		return FailureEvidence(), ErrInsufficientBudget
	}

	defer cancel()

	startedAt := p.now()
	result, callErr := p.generator.Complete(researchCtx, request)
	duration := max(time.Duration(0), p.now().Sub(startedAt))

	if callErr != nil {
		p.observe(Observation{Status: StatusCallError, Called: true, Duration: duration})

		return FailureEvidence(), ErrResearchCall
	}

	evidence, accepted, rejected, sanitizeErr := p.sanitizeEvidence(result.Text)
	if sanitizeErr != nil {
		status := terminalStatusForError(sanitizeErr)
		p.observe(Observation{Status: status, Called: true, Duration: duration, RejectedSources: rejected})

		return FailureEvidence(), sanitizeErr
	}

	p.observe(Observation{
		Status: StatusSuccess, Called: true, Duration: duration,
		AcceptedSources: accepted, RejectedSources: rejected,
	})

	return evidence, nil
}

func synthesisMessage(encoded string) cliproxy.Message {
	return cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: synthesisPrefix + encoded}
}

func FailureEvidence() Evidence {
	return Evidence{Message: FailureSynthesisMessage()}
}

func FailureSynthesisMessage() cliproxy.Message {
	return cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: failureContext}
}

func (p *Pipeline) observe(observation Observation) {
	if p != nil && p.metrics != nil {
		p.metrics.ObserveWebSearchResearch(observation)
	}
}

func terminalStatusForError(err error) TerminalStatus {
	switch {
	case errors.Is(err, ErrOutputBlocked):
		return StatusOutputBlocked
	case errors.Is(err, ErrInvalidOutput):
		return StatusInvalidOutput
	case errors.Is(err, ErrGuardUnavailable):
		return StatusGuardUnavailable
	case errors.Is(err, ErrNoSafeSources):
		return StatusNoSafeSources
	default:
		return StatusUnsafeResult
	}
}
