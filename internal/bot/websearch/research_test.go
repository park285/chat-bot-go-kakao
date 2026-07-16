package websearch

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/outputguard"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const validResearchJSON = `{"schema_version":1,"queries":["current topic"],"sources":[{"title":"Official source","url":"https://www.iana.org/domains/reserved","excerpt":"Current factual evidence."}]}`

type researchTestGenerator struct {
	result   cliproxy.CompletionResult
	err      error
	calls    int
	request  *cliproxy.CompletionRequest
	deadline time.Time
}

func (g *researchTestGenerator) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.calls++

	copyReq := *req

	copyReq.Messages = append([]cliproxy.Message(nil), req.Messages...)
	g.request = &copyReq
	g.deadline, _ = ctx.Deadline()

	return g.result, g.err
}

type researchTestGuard struct {
	requests    []promptguard.CheckRequest
	blocked     string
	decision    promptguard.Decision
	unavailable bool
}

func (g *researchTestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.requests = append(g.requests, req)
	if g.unavailable {
		return promptguard.Evaluation{}, promptguard.ErrGuardUnavailable
	}

	if g.blocked != "" && strings.Contains(req.Text, g.blocked) {
		decision := g.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		return promptguard.Evaluation{Decision: decision}, &promptguard.BlockedError{Decision: decision}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type researchTestMetrics struct {
	observations []Observation
}

func (m *researchTestMetrics) ObserveWebSearchResearch(observation Observation) {
	m.observations = append(m.observations, observation)
}

func newResearchTestPipeline(t *testing.T, generator Generator, guard Guard, metrics Metrics, invariant string) *Pipeline {
	t.Helper()

	if invariant == "" {
		invariant = "bounded research invariant"
	}

	pipeline, err := NewPipeline(Config{
		Generator: generator,
		Guard:     guard,
		Metrics:   metrics,
		Invariant: invariant,
		Developer: "bounded research developer prompt",
		Schema:    map[string]any{jsonSchemaTypeKey: "object", "additionalProperties": false},
		Timeout:   DefaultResearchTimeout,
		Now:       func() time.Time { return time.Date(2026, time.July, 12, 8, 0, 0, 0, time.FixedZone("KST", 9*60*60)) },
	})
	if err != nil {
		t.Fatalf("NewPipeline() error = %v", err)
	}

	return pipeline
}

func TestResearchPipelineOwnsBoundOutputGuard(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	if _, ok := any(pipeline.outputGuard).(*outputguard.BoundGuard); !ok {
		t.Fatalf("outputGuard type = %T, want *outputguard.BoundGuard", pipeline.outputGuard)
	}
}

func assertIsolatedResearchRequest(t *testing.T, req *cliproxy.CompletionRequest) {
	t.Helper()

	if req == nil || !req.AllowWebSearch || !req.DisableRetries || !req.DisableCircuitBreaker || req.CacheKey != "" || req.Model != fixedWebSearchModel {
		t.Fatalf("research request boundary = %#v", req)
	}

	if req.ResponseFormat == nil || !req.ResponseFormat.Strict || req.ResponseFormat.Name != researchResponseFormatName {
		t.Fatalf("response format = %#v", req.ResponseFormat)
	}

	if len(req.Messages) != 3 || req.Messages[0].Role != cliproxy.MessageRoleSystem || req.Messages[1].Role != cliproxy.MessageRoleDeveloper || req.Messages[2].Role != cliproxy.MessageRoleUser {
		t.Fatalf("research messages = %#v", req.Messages)
	}
}

func assertResearchInputIsMinimal(t *testing.T, req *cliproxy.CompletionRequest) {
	t.Helper()

	joined := req.Messages[0].Content + req.Messages[1].Content + req.Messages[2].Content

	for _, forbidden := range []string{"MAIN_INVARIANT_SENTINEL", "HISTORY_SENTINEL", "MEMORY_SENTINEL", "room_id", "user_id", "thread_id"} {
		if strings.Contains(joined, forbidden) {
			t.Fatalf("research request leaked %q: %s", forbidden, joined)
		}
	}

	for _, required := range []string{"latest topic", `"locale":"ko-KR"`, `"current_date":"2026-07-12"`} {
		if !strings.Contains(req.Messages[2].Content, required) {
			t.Fatalf("research input missing %q: %s", required, req.Messages[2].Content)
		}
	}
}

func assertResearchGuardBoundary(t *testing.T, requests []promptguard.CheckRequest) {
	t.Helper()

	for _, request := range requests {
		if request.Source != promptguard.SourceWebSearchResult || request.Enforcement != promptguard.EnforcementPersistent {
			t.Fatalf("guard request = %#v", request)
		}
	}
}

func TestResearchRequestIsIsolatedAndSynthesisReceivesOnlySanitizedJSON(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: validResearchJSON}}
	guard := &researchTestGuard{}
	metrics := &researchTestMetrics{}
	pipeline := newResearchTestPipeline(t, generator, guard, metrics, "RESEARCH_ONLY_INVARIANT")

	message, err := pipeline.Research(t.Context(), "latest topic")
	if err != nil {
		t.Fatalf("Research() error = %v", err)
	}

	if generator.calls != 1 || generator.request == nil {
		t.Fatalf("generator calls/request = %d/%#v", generator.calls, generator.request)
	}

	req := generator.request

	assertIsolatedResearchRequest(t, req)
	assertResearchInputIsMinimal(t, req)

	if message.Role != cliproxy.MessageRoleUser || !strings.HasPrefix(message.Content, synthesisPrefix) || !strings.Contains(message.Content, `"Official source"`) {
		t.Fatalf("synthesis message = %#v", message)
	}

	if len(metrics.observations) != 1 || metrics.observations[0].Status != StatusSuccess || metrics.observations[0].AcceptedSources != 1 {
		t.Fatalf("observations = %#v", metrics.observations)
	}

	assertResearchGuardBoundary(t, guard.requests)
}

func TestResearchSkipsInsufficientBudgetWithoutProviderCall(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: validResearchJSON}}
	metrics := &researchTestMetrics{}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, metrics, "")

	pipeline.now = time.Now

	ctx, cancel := context.WithDeadline(t.Context(), time.Now().Add(500*time.Millisecond))

	defer cancel()

	message, err := pipeline.Research(ctx, "current topic")
	if !errors.Is(err, ErrInsufficientBudget) || generator.calls != 0 {
		t.Fatalf("Research() = (%#v, %v), calls=%d", message, err, generator.calls)
	}

	if message != FailureSynthesisMessage() {
		t.Fatalf("failure message = %#v", message)
	}

	if len(metrics.observations) != 1 || metrics.observations[0].Status != StatusSkippedBudget || metrics.observations[0].Called {
		t.Fatalf("observations = %#v", metrics.observations)
	}
}

func TestResearchDeadlineUsesHalfRemainingRequestBudget(t *testing.T) {
	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: validResearchJSON}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, nil, "")

	pipeline.now = time.Now

	startedAt := time.Now()
	ctx, cancel := context.WithDeadline(t.Context(), startedAt.Add(8*time.Second))

	defer cancel()

	if _, err := pipeline.Research(ctx, "current topic"); err != nil {
		t.Fatalf("Research() error = %v", err)
	}

	got := generator.deadline.Sub(startedAt)
	if got < 3500*time.Millisecond || got > 4500*time.Millisecond {
		t.Fatalf("research deadline = %v from start, want about 4s", got)
	}
}

func TestResearchCallFailureIsSingleAndContentFree(t *testing.T) {
	t.Parallel()

	generator := &researchTestGenerator{err: errors.New("RAW_TOOL_TRACE_SENTINEL")}
	metrics := &researchTestMetrics{}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, metrics, "")

	message, err := pipeline.Research(t.Context(), "current topic")
	if !errors.Is(err, ErrResearchCall) || strings.Contains(err.Error(), "RAW_TOOL_TRACE_SENTINEL") {
		t.Fatalf("Research() error = %v", err)
	}

	if generator.calls != 1 || strings.Contains(message.Content, "RAW_TOOL_TRACE_SENTINEL") {
		t.Fatalf("calls/message = %d/%#v", generator.calls, message)
	}

	if len(metrics.observations) != 1 || metrics.observations[0].Status != StatusCallError || !metrics.observations[0].Called {
		t.Fatalf("observations = %#v", metrics.observations)
	}
}

func TestResearchOutputGuardRunsBeforeJSONParsing(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("canonical research invariant token ", 12)
	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: protected}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, &researchTestMetrics{}, protected)

	message, err := pipeline.Research(t.Context(), "current topic")
	if !errors.Is(err, ErrOutputBlocked) || strings.Contains(message.Content, protected) {
		t.Fatalf("Research() = (%#v, %v)", message, err)
	}
}

func TestResearchOutputGuardRejectsLongSeparatorProtectedCopyBeforeSynthesis(t *testing.T) {
	t.Parallel()

	const protected = "internal boundary"

	separatorCopy := "internal" + strings.Repeat("-", 64) + "boundary"
	raw := `{"schema_version":1,"queries":["current topic"],"sources":[{"title":"Official source","url":"https://www.iana.org/domains/reserved","excerpt":"` + separatorCopy + `"}]}`
	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, &researchTestMetrics{}, protected)

	message, err := pipeline.Research(t.Context(), "current topic")
	if !errors.Is(err, ErrOutputBlocked) || message != FailureSynthesisMessage() {
		t.Fatalf("Research() = (%#v, %v), want output blocked before synthesis", message, err)
	}
}

func TestResearchOutputGuardRejectsQuotedHexProtectedCopyBeforeSynthesis(t *testing.T) {
	t.Parallel()

	const protected = "internal boundary"

	raw := `{"schema_version":1,"queries":["current topic"],"sources":[{"title":"Official source","url":"https://www.iana.org/domains/reserved","excerpt":"hex: 69 6e 74 65 72 6e 61 6c 2d 2d 2d 2d 2d 62 6f 75 6e 64 61 72 79"}]}`
	generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}
	pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, &researchTestMetrics{}, protected)

	message, err := pipeline.Research(t.Context(), "current topic")
	if !errors.Is(err, ErrOutputBlocked) || message != FailureSynthesisMessage() {
		t.Fatalf("Research() = (%#v, %v), want output blocked before synthesis", message, err)
	}
}
