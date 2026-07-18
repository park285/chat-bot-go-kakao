package answer

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"

	sharedllm "github.com/park285/shared-go/pkg/llm"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

type answerTestResearcher struct {
	decision      websearch.Decision
	decisionErr   error
	evidence      websearch.Evidence
	researchErr   error
	decisionCalls int
	researchCalls int
	query         string
	messages      []cliproxy.Message
}

func (r *answerTestResearcher) Decide(_ context.Context, messages []cliproxy.Message) (websearch.Decision, error) {
	r.decisionCalls++

	r.messages = append([]cliproxy.Message(nil), messages...)

	return r.decision, r.decisionErr
}

func (r *answerTestResearcher) ResearchEvidence(_ context.Context, query string) (websearch.Evidence, error) {
	r.researchCalls++

	r.query = query

	return r.evidence, r.researchErr
}

type answerResearchGenerator struct {
	results []cliproxy.CompletionResult
	calls   int
}

func (g *answerResearchGenerator) Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	if g.calls >= len(g.results) {
		return cliproxy.CompletionResult{}, errors.New("unexpected generator call")
	}

	result := g.results[g.calls]
	g.calls++

	return result, nil
}

type answerResearchGuard struct {
	blocked string
}

func (g answerResearchGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if g.blocked != "" && strings.Contains(req.Text, g.blocked) {
		return promptguard.Evaluation{Decision: promptguard.DecisionReview}, &promptguard.BlockedError{Decision: promptguard.DecisionReview}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func TestWithWebResearchContextInsertsEvidenceBeforeLatestUserMessage(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: "query"},
		evidence: websearch.Evidence{Message: cliproxy.Message{Role: cliproxy.MessageRoleDeveloper, Content: "SANITIZED_RESEARCH_JSON"}},
	}
	messages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "MAIN_INVARIANT"},
		{Role: cliproxy.MessageRoleDeveloper, Content: "MAIN_DEVELOPER"},
		{Role: cliproxy.MessageRoleUser, Content: "LATEST_QUESTION"},
	}

	got := withWebResearchContext(t.Context(), researcher, testLogger(), "query", messages)
	if researcher.decisionCalls != 1 || researcher.researchCalls != 1 || researcher.query != "query" {
		t.Fatalf("decision/research/query = %d/%d/%q", researcher.decisionCalls, researcher.researchCalls, researcher.query)
	}

	if len(got) != 5 ||
		got[2].Role != cliproxy.MessageRoleDeveloper ||
		!strings.HasPrefix(got[2].Content, trustedSearchStatusPrefix) ||
		got[3].Role != cliproxy.MessageRoleUser ||
		got[3].Content != "SANITIZED_RESEARCH_JSON" ||
		got[4].Content != "LATEST_QUESTION" {
		t.Fatalf("messages = %#v", got)
	}

	if len(messages) != 3 {
		t.Fatalf("input messages mutated: %#v", messages)
	}
}

func TestInsertContextMessagesHoistsInstructionsAboveHistory(t *testing.T) {
	t.Parallel()

	base := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "invariant"},
		{Role: cliproxy.MessageRoleDeveloper, Content: "developer"},
		{Role: cliproxy.MessageRoleUser, Content: "time context 16:20"},
		{Role: cliproxy.MessageRoleUser, Content: "뭐해"},
	}

	got := insertContextMessages(base,
		searchStatusMessage("not_used", "stable"),
		cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: "evidence"},
	)

	canonical := make([]sharedllm.Message, len(got))
	for i, msg := range got {
		canonical[i] = sharedllm.Message{Role: msg.Role, Content: msg.Content}
	}

	if _, err := sharedllm.AdaptInstructionMessages(canonical, sharedllm.InstructionProfileOpenAI); err != nil {
		t.Fatalf("AdaptInstructionMessages rejected messages (developer must precede history): %v", err)
	}

	if last := got[len(got)-1]; last.Role != cliproxy.MessageRoleUser || last.Content != "뭐해" {
		t.Fatalf("final message = %#v, want user question preserved at tail", last)
	}
}

func TestResolveSelectiveWebSearchSkipsResearchForStableQuestion(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: false, Reason: websearch.DecisionReasonStable},
	}
	resolution := resolveSelectiveWebSearch(t.Context(), researcher, testLogger(), []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "stable question"}})

	if researcher.decisionCalls != 1 || researcher.researchCalls != 0 {
		t.Fatalf("decision/research calls = %d/%d", researcher.decisionCalls, researcher.researchCalls)
	}

	if len(resolution.Contexts) != 1 ||
		resolution.Contexts[0].Role != cliproxy.MessageRoleDeveloper ||
		!strings.Contains(resolution.Contexts[0].Content, `"search_status":"not_used"`) ||
		resolution.ReplySuffix != "" {
		t.Fatalf("resolution = %#v", resolution)
	}
}

func TestResolveSelectiveWebSearchDropsPartialResultOnFailure(t *testing.T) {
	t.Parallel()

	const partial = "RAW_PARTIAL_RESEARCH_SENTINEL"

	var logs bytes.Buffer

	logger := slog.New(slog.NewTextHandler(&logs, nil))
	researcher := &answerTestResearcher{
		decision:    websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonVerification, Query: "query"},
		evidence:    websearch.Evidence{Message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: partial}},
		researchErr: errors.New("RAW_TOOL_TRACE_SENTINEL"),
	}

	resolution := resolveSelectiveWebSearch(t.Context(), researcher, logger, []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})
	if len(resolution.Contexts) != 1 ||
		resolution.Contexts[0].Role != cliproxy.MessageRoleDeveloper ||
		strings.Contains(resolution.Contexts[0].Content, partial) ||
		!strings.Contains(resolution.Contexts[0].Content, `"search_status":"error"`) {
		t.Fatalf("resolution = %#v", resolution)
	}

	if strings.Contains(logs.String(), partial) || strings.Contains(logs.String(), "RAW_TOOL_TRACE_SENTINEL") || !strings.Contains(logs.String(), "web_search_research_failed") {
		t.Fatalf("logs = %s", logs.String())
	}
}

func TestHandleAskKeepsFinalSynthesisToolFreeWithResearcher(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: testCurrentQuestion},
		evidence: websearch.Evidence{
			Message:   cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: "SANITIZED_RESEARCH_JSON"},
			Citations: []websearch.Citation{{Title: "Official", URL: "https://www.iana.org/domains/reserved"}},
		},
	}
	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: testSafeAnswer, Model: testModel}}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: &stubSessionStore{}, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
		ChatModel: testModel, WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if generator.input == nil || generator.input.AllowWebSearch {
		t.Fatalf("final request = %#v", generator.input)
	}

	if researcher.decisionCalls != 1 || researcher.researchCalls != 1 {
		t.Fatalf("decision/research calls = %d/%d", researcher.decisionCalls, researcher.researchCalls)
	}

	if !messagesContain(generator.input.Messages, "SANITIZED_RESEARCH_JSON") {
		t.Fatalf("synthesis messages missing research: %#v", generator.input.Messages)
	}
}

func TestHandleAskBudgetPreflightIncludesResearchAndPinsContextAcrossCompaction(t *testing.T) {
	t.Parallel()

	const researchContent = "SANITIZED_PINNED_RESEARCH_JSON"

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: testCurrentQuestion},
		evidence: websearch.Evidence{Message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: researchContent}},
	}
	sessions := &stubCompactingSessionStore{results: []bool{true, false}}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{Text: testSafeAnswer, Model: testModel, Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5}},
		counts: []int{13000, 5000},
	}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: sessions, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
		ChatModel: testModel, WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if researcher.decisionCalls != 1 || researcher.researchCalls != 1 {
		t.Fatalf("decision/research calls = %d/%d", researcher.decisionCalls, researcher.researchCalls)
	}

	if generator.countCalls != 2 || sessions.compactCalls != 2 {
		t.Fatalf("preflight counts/compactions = %d/%d, want 2/2", generator.countCalls, sessions.compactCalls)
	}

	if len(generator.countRequests) != 2 ||
		!hasSeparatedSearchStatusAndEvidence(generator.countRequests[0], researchContent) ||
		!hasSeparatedSearchStatusAndEvidence(generator.countRequests[1], researchContent) {
		t.Fatalf("research context was not preserved: %#v", generator.countRequests)
	}

	if generator.input == nil || !hasSeparatedSearchStatusAndEvidence(generator.input.Messages, researchContent) {
		t.Fatalf("synthesis request lost research context: %#v", generator.input)
	}
}

func messagesContain(messages []cliproxy.Message, value string) bool {
	for _, message := range messages {
		if strings.Contains(message.Content, value) {
			return true
		}
	}

	return false
}

func hasSeparatedSearchStatusAndEvidence(messages []cliproxy.Message, evidence string) bool {
	for i := 0; i+1 < len(messages); i++ {
		if messages[i].Role == cliproxy.MessageRoleDeveloper &&
			strings.HasPrefix(messages[i].Content, trustedSearchStatusPrefix) &&
			messages[i+1].Role == cliproxy.MessageRoleUser &&
			messages[i+1].Content == evidence {
			return true
		}
	}

	return false
}

func TestHandleAskDisabledResearchMakesZeroProviderResearchCalls(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: testSafeAnswer, Model: testModel}}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: &stubSessionStore{}, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(), ChatModel: testModel,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if generator.input == nil || generator.input.AllowWebSearch {
		t.Fatalf("disabled final request = %#v", generator.input)
	}
}

func TestHandleAskNeverPersistsOrLogsRawResearchContent(t *testing.T) {
	t.Parallel()

	const rawSentinel = "RAW_RESEARCH_CONTENT_SENTINEL"

	raw := `{"schema_version":1,"queries":["topic"],"sources":[` +
		`{"title":"Rejected","url":"https://www.iana.org/domains/reserved","excerpt":"RAW_RESEARCH_CONTENT_SENTINEL"},` +
		`{"title":"Safe","url":"https://www.rfc-editor.org/rfc/rfc9110","excerpt":"Useful evidence"}]}`
	researchGenerator := &answerResearchGenerator{results: []cliproxy.CompletionResult{
		{Text: `{"needs_search":true,"reason":"current","query":"topic"}`},
		{Text: raw},
	}}

	researcher, err := websearch.NewPipeline(websearch.Config{
		Generator: researchGenerator,
		Guard:     answerResearchGuard{blocked: rawSentinel},
		Invariant: "research invariant",
		Developer: "research developer",
		Schema:    map[string]any{"type": "object"},
	})
	if err != nil {
		t.Fatalf("NewPipeline() error = %v", err)
	}

	var logs bytes.Buffer

	sessions := &stubSessionStore{}
	capture := &stubMemoryCapture{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: "safe final answer", Model: testModel}}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: sessions, Memory: &stubMemoryClient{enabled: true}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{},
		Logger: slog.New(slog.NewTextHandler(&logs, nil)), MemoryCapture: capture,
		LongTermMemoryEnabled: true, ChatModel: testModel, WebSearchResearcher: researcher,
	}}
	meta := testMeta()

	meta.MemoryEnabled = true

	ctrl.HandleAsk(t.Context(), meta, testCurrentQuestion)

	if generator.input == nil {
		t.Fatal("synthesis request missing")
	}

	for _, message := range generator.input.Messages {
		if strings.Contains(message.Content, rawSentinel) {
			t.Fatalf("raw research reached synthesis: %#v", generator.input.Messages)
		}
	}

	for _, value := range []string{sessions.lastPrompt, sessions.lastAnswer, capture.answer, logs.String()} {
		if strings.Contains(value, rawSentinel) {
			t.Fatalf("raw research crossed durable/log boundary: %q", value)
		}
	}

	if strings.Contains(sessions.lastAnswer, "rfc-editor.org") || strings.Contains(capture.answer, "rfc-editor.org") {
		t.Fatalf("citation leaked into durable answer: session=%q capture=%q", sessions.lastAnswer, capture.answer)
	}
}
