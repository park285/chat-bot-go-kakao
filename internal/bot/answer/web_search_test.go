package answer

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

type answerTestResearcher struct {
	message cliproxy.Message
	err     error
	calls   int
	query   string
}

type answerResearchGenerator struct {
	text string
}

func (g answerResearchGenerator) Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	return cliproxy.CompletionResult{Text: g.text}, nil
}

type answerResearchGuard struct {
	blocked string
}

func (g answerResearchGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if strings.Contains(req.Text, g.blocked) {
		return promptguard.Evaluation{Decision: promptguard.DecisionReview}, &promptguard.BlockedError{Decision: promptguard.DecisionReview}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func (r *answerTestResearcher) Research(_ context.Context, query string) (cliproxy.Message, error) {
	r.calls++

	r.query = query

	return r.message, r.err
}

func TestWithWebResearchContextInsertsDataBeforeLatestUserMessage(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: "SANITIZED_RESEARCH_JSON"}}
	messages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "MAIN_INVARIANT"},
		{Role: cliproxy.MessageRoleDeveloper, Content: "MAIN_DEVELOPER"},
		{Role: cliproxy.MessageRoleUser, Content: "LATEST_QUESTION"},
	}

	got := withWebResearchContext(t.Context(), researcher, testLogger(), "query", messages)
	if researcher.calls != 1 || researcher.query != "query" {
		t.Fatalf("research calls/query = %d/%q", researcher.calls, researcher.query)
	}

	if len(got) != 4 || got[2].Content != "SANITIZED_RESEARCH_JSON" || got[3].Content != "LATEST_QUESTION" {
		t.Fatalf("messages = %#v", got)
	}

	if len(messages) != 3 {
		t.Fatalf("input messages mutated: %#v", messages)
	}
}

func TestWithWebResearchContextDropsPartialResultOnFailure(t *testing.T) {
	t.Parallel()

	const partial = "RAW_PARTIAL_RESEARCH_SENTINEL"

	var logs bytes.Buffer

	logger := slog.New(slog.NewTextHandler(&logs, nil))
	researcher := &answerTestResearcher{
		message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: partial},
		err:     errors.New("RAW_TOOL_TRACE_SENTINEL"),
	}

	got := withWebResearchContext(t.Context(), researcher, logger, "query", []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "question"}})
	if len(got) != 2 || got[0] != websearch.FailureSynthesisMessage() {
		t.Fatalf("messages = %#v", got)
	}

	if strings.Contains(logs.String(), partial) || strings.Contains(logs.String(), "RAW_TOOL_TRACE_SENTINEL") || !strings.Contains(logs.String(), "web_search_error") {
		t.Fatalf("logs = %s", logs.String())
	}
}

func TestHandleAskKeepsPrivilegedSynthesisToolFreeWithResearcher(t *testing.T) {
	t.Parallel()

	researcher := &answerTestResearcher{message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: "SANITIZED_RESEARCH_JSON"}}
	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: "safe answer", Model: testModel}}
	runtime := &stubRuntime{}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
		WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "current question")

	if generator.input == nil || generator.input.AllowWebSearch {
		t.Fatalf("privileged request = %#v", generator.input)
	}

	if researcher.calls != 1 {
		t.Fatalf("research calls = %d, want 1", researcher.calls)
	}

	var joined strings.Builder

	for _, message := range generator.input.Messages {
		joined.WriteString(message.Content)
	}

	if !strings.Contains(joined.String(), "SANITIZED_RESEARCH_JSON") {
		t.Fatalf("synthesis messages missing research: %#v", generator.input.Messages)
	}
}

func TestHandleAskRechecksBudgetAfterResearchAndPinsContextAcrossCompaction(t *testing.T) {
	t.Parallel()

	const researchContent = "SANITIZED_PINNED_RESEARCH_JSON"

	researcher := &answerTestResearcher{message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: researchContent}}
	sessions := &stubCompactingSessionStore{results: []bool{false, true, false}}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  "safe answer",
			Model: testModel,
			Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		counts: []int{5000, 13000, 5000},
	}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: sessions, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
		WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "current question")

	if researcher.calls != 1 {
		t.Fatalf("research calls = %d, want exactly 1", researcher.calls)
	}

	if generator.countCalls != 3 || sessions.compactCalls != 3 {
		t.Fatalf("preflight counts/compactions = %d/%d, want 3/3", generator.countCalls, sessions.compactCalls)
	}

	if len(generator.countRequests) != 3 || messagesContain(generator.countRequests[0], researchContent) ||
		!messagesContain(generator.countRequests[1], researchContent) || !messagesContain(generator.countRequests[2], researchContent) {
		t.Fatalf("research context was not preserved across final preflight: %#v", generator.countRequests)
	}

	if generator.input == nil || !messagesContain(generator.input.Messages, researchContent) {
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

func TestHandleAskDisabledResearchMakesZeroResearchCalls(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: "safe answer", Model: testModel}}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: &stubSessionStore{}, Memory: &stubMemoryClient{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(), Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "current question")

	if generator.input == nil || generator.input.AllowWebSearch {
		t.Fatalf("disabled privileged request = %#v", generator.input)
	}
}

func TestHandleAskNeverPersistsOrLogsRawResearchContent(t *testing.T) {
	t.Parallel()

	const rawSentinel = "RAW_RESEARCH_CONTENT_SENTINEL"

	raw := `{"schema_version":1,"queries":["topic"],"sources":[` +
		`{"title":"Rejected","url":"https://example.com/bad","excerpt":"RAW_RESEARCH_CONTENT_SENTINEL"},` +
		`{"title":"Safe","url":"https://example.org/good","excerpt":"Useful evidence"}]}`

	researcher, err := websearch.NewPipeline(websearch.Config{
		Generator: answerResearchGenerator{text: raw},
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
		LongTermMemoryEnabled: true, WebSearchResearcher: researcher,
	}}
	meta := testMeta()

	meta.MemoryEnabled = true

	ctrl.HandleAsk(t.Context(), meta, "current question")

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
}
