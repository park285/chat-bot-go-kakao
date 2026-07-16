package websearch

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type decisionTestMetrics struct {
	decisions []DecisionObservation
	research  []Observation
}

type decisionDeadlineGenerator struct{}

func (decisionDeadlineGenerator) Complete(ctx context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	<-ctx.Done()

	return cliproxy.CompletionResult{}, fmt.Errorf("decision deadline: %w", ctx.Err())
}

func (m *decisionTestMetrics) ObserveWebSearchDecision(observation DecisionObservation) {
	m.decisions = append(m.decisions, observation)
}

func (m *decisionTestMetrics) ObserveWebSearchResearch(observation Observation) {
	m.research = append(m.research, observation)
}

func TestDecisionRequestIsToolFreeStrictAndPinnedToLuna(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: `{"needs_search":false,"reason":"stable","query":""}`}}
	metrics := &decisionTestMetrics{}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, metrics, "")

	decision, err := pipeline.Decide(t.Context(), []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "2+2는?"}})
	if err != nil {
		t.Fatalf("Decide() error = %v", err)
	}

	if decision.NeedsSearch || decision.Reason != DecisionReasonStable || decision.Query != "" {
		t.Fatalf("decision = %#v", decision)
	}

	req := generator.request
	if req == nil || req.AllowWebSearch || req.Model != fixedWebSearchModel || !req.DisableRetries || !req.DisableCircuitBreaker {
		t.Fatalf("decision request boundary = %#v", req)
	}

	if req.ReasoningEffort != "low" || req.ResponseFormat == nil || !req.ResponseFormat.Strict || req.ResponseFormat.Name != decisionResponseFormatName {
		t.Fatalf("decision request format = %#v", req)
	}

	if len(metrics.decisions) != 1 || metrics.decisions[0].Status != DecisionStatusSuccess || metrics.decisions[0].Selected {
		t.Fatalf("decision observations = %#v", metrics.decisions)
	}
}

func TestDecisionSelectsOneNormalizedQuery(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: `{"needs_search":true,"reason":"current","query":"OpenAI latest model"}`}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, nil, "")

	decision, err := pipeline.Decide(t.Context(), []cliproxy.Message{{Role: cliproxy.MessageRoleSystem, Content: "invariant"}, {Role: cliproxy.MessageRoleUser, Content: "최신 모델 알려줘"}})
	if err != nil {
		t.Fatalf("Decide() error = %v", err)
	}

	if !decision.NeedsSearch || decision.Reason != DecisionReasonCurrent || decision.Query != "OpenAI latest model" {
		t.Fatalf("decision = %#v", decision)
	}

	joined := generator.request.Messages[2].Content

	for _, required := range []string{"최신 모델 알려줘", `"locale":"ko-KR"`, `"current_date":"2026-07-12"`} {
		if !strings.Contains(joined, required) {
			t.Fatalf("decision input missing %q: %s", required, joined)
		}
	}
}

func TestDecisionRejectsCrossFieldViolations(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{
		`{"needs_search":true,"reason":"current","query":""}`,
		`{"needs_search":false,"reason":"stable","query":"unexpected"}`,
		`{"needs_search":true,"reason":"explicit_no_search","query":"topic"}`,
		`{"needs_search":false,"reason":"unknown","query":""}`,
	} {
		t.Run(raw, func(t *testing.T) {
			t.Parallel()

			generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}
			pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, nil, "")
			decision, err := pipeline.Decide(t.Context(), []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})

			if !errors.Is(err, ErrInvalidDecision) || decision != (Decision{}) {
				t.Fatalf("Decide() = (%#v, %v)", decision, err)
			}
		})
	}
}

func TestDecisionFailureDoesNotExposeProviderPayload(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{err: errors.New("RAW_DECISION_PAYLOAD_SENTINEL")}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, nil, "")
	_, err := pipeline.Decide(t.Context(), []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})

	if !errors.Is(err, ErrDecisionCall) || strings.Contains(err.Error(), "RAW_DECISION_PAYLOAD_SENTINEL") {
		t.Fatalf("Decide() error = %v", err)
	}
}

func TestDecisionExpiredContextFailsClosedWithoutProviderCall(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: `{"needs_search":true,"reason":"current","query":"topic"}`}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, nil, "")

	pipeline.now = time.Now

	ctx, cancel := context.WithDeadline(t.Context(), time.Now().Add(-time.Second))

	defer cancel()

	decision, err := pipeline.Decide(ctx, []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})
	if !errors.Is(err, ErrDecisionTimeout) || decision != (Decision{}) || generator.calls != 0 {
		t.Fatalf("Decide() = (%#v, %v), calls=%d", decision, err, generator.calls)
	}
}

func TestDecisionCallDeadlineReportsTimeout(t *testing.T) {
	t.Parallel()

	metrics := &decisionTestMetrics{}
	pipeline := newResearchTestPipeline(t, decisionDeadlineGenerator{}, &researchTestGuard{}, metrics, "")

	pipeline.decisionTimeout = 10 * time.Millisecond
	pipeline.now = time.Now

	decision, err := pipeline.Decide(t.Context(), []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})
	if !errors.Is(err, ErrDecisionTimeout) || decision != (Decision{}) {
		t.Fatalf("Decide() = (%#v, %v)", decision, err)
	}

	if len(metrics.decisions) != 1 ||
		metrics.decisions[0].Status != DecisionStatusTimeout ||
		!metrics.decisions[0].Called {
		t.Fatalf("decision observations = %#v", metrics.decisions)
	}
}
