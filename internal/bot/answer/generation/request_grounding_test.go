package generation

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"testing"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type groundingRequestRuntime struct {
	stubGroundingRuntime
}

// 진행 알림 타이머가 즉시 실행되어도 nil인 내장 Runtime으로 전달하지 않는다.
func (*groundingRequestRuntime) SendReplyWithPolicy(context.Context, *types.MessageContext, string, types.ReplyPolicy) bool {
	return true
}

func (*groundingRequestRuntime) PromptCacheKey(*types.MessageContext) string {
	return "grounding-test"
}

func (*groundingRequestRuntime) StructuredResponseFormat(parse.CommandKind) *ai.ResponseFormat {
	return &ai.ResponseFormat{Name: "test-answer", Strict: true}
}

func (*groundingRequestRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (*groundingRequestRuntime) NewStructuredPromptComposer(*types.MessageContext, *prompt.Store, contracts.PromptGuard, *slog.Logger) contracts.PromptComposer {
	return groundingRequestComposer{}
}

type groundingRequestComposer struct {
	contracts.PromptComposer
}

func (groundingRequestComposer) Compose(_ session.Session, promptText string) ([]ai.Message, error) {
	return []ai.Message{
		{Role: ai.MessageRoleSystem, Content: "Compacted trusted instructions."},
		{Role: ai.MessageRoleUser, Content: promptText},
	}, nil
}

type groundingRequestSessions struct {
	contracts.SessionStore

	compact bool
	inputs  []int
}

func (*groundingRequestSessions) Load(context.Context, string, string, string) (session.Session, error) {
	return session.Session{}, nil
}

func (s *groundingRequestSessions) CompactBeforeGeneration(_ context.Context, _, _, _, _ string, tokens int, _ bool) (bool, error) {
	s.inputs = append(s.inputs, tokens)

	return s.compact && len(s.inputs) == 1, nil
}

func (*groundingRequestSessions) InputAdmissionLimit(string) int { return 0 }

type groundingRequestGenerator struct {
	counted       [][]ai.Message
	completed     ai.CompletionRequest
	completeCalls int
}

func (g *groundingRequestGenerator) CountInputTokens(_ context.Context, req *ai.CompletionRequest) (int, error) {
	g.counted = append(g.counted, slices.Clone(req.Messages))

	return groundingMessageRunes(req.Messages), nil
}

func (g *groundingRequestGenerator) Complete(_ context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	g.completeCalls++

	g.completed = *req
	g.completed.Messages = slices.Clone(req.Messages)

	return ai.CompletionResult{
		Text:  `{"response_mode":"answer","answer_body":"Grounding boundary answer.","sources":[]}`,
		Model: req.Model,
		Usage: ai.TokenUsage{InputTokens: 123},
	}, nil
}

func groundingMessageRunes(messages []ai.Message) int {
	count := 0

	for _, message := range messages {
		count += utf8.RuneCountInString(message.Content)
	}

	return count
}

const (
	groundingOriginalPrompt = "ABM 의 ヤラララ라는 노래에 대해 찾아서 가사를 알려줄래?"
	groundingVerifiedFact   = "ABM is AnythingBecomeMoe."
	groundingSourceURL      = "https://example.com/ABM?Token=AbC&other=XyZ"
)

type groundingRequestState struct {
	name       string
	result     websearch.Result
	err        error
	wantFailed bool
	wantSource bool
}

func TestGenerateAskCountsAndPinsActualGroundingContext(t *testing.T) {
	t.Parallel()

	for _, state := range []groundingRequestState{
		{
			name: "evidence",
			result: websearch.Result{
				Brief: groundingVerifiedFact, SearchRequests: 2,
				Sources: []ai.Citation{{Title: "ABM profile", URL: groundingSourceURL}},
			},
			wantSource: true,
		},
		{
			name: "failed partial evidence",
			result: websearch.Result{
				Brief: groundingVerifiedFact, SearchRequests: 2,
				Sources: []ai.Citation{{Title: "ABM profile", URL: groundingSourceURL}},
			},
			err: errGroundingStub, wantFailed: true,
		},
		{name: "search not performed", result: websearch.Result{Brief: "Unsearched claim"}},
		{name: "searched without evidence", result: websearch.Result{SearchRequests: 1}, wantFailed: true},
	} {
		for _, compact := range []bool{false, true} {
			t.Run(fmt.Sprintf("%s/compact=%t", state.name, compact), func(t *testing.T) {
				t.Parallel()
				checkGroundingRequest(t, state, compact)
			})
		}
	}
}

func checkGroundingRequest(t *testing.T, state groundingRequestState, compact bool) {
	t.Helper()

	groundCalls := 0
	grounder := stubGrounder{ground: func(_ context.Context, query string) (websearch.Result, error) {
		groundCalls++

		if query != groundingOriginalPrompt {
			t.Errorf("grounding query = %q, want unchanged original", query)
		}

		return state.result, state.err
	}}
	runtime := &groundingRequestRuntime{}
	sessions := &groundingRequestSessions{compact: compact}
	generator := &groundingRequestGenerator{}
	engine := Engine{Deps: contracts.Deps{
		Runtime: runtime, Sessions: sessions, Generator: generator, Metrics: noopMetrics{},
		WebSearchGrounder: grounder, ChatModel: "same-provider-model",
		NativeWebSearchEnabled: true,
		StreamNotifyFirstDelay: time.Hour, StreamNotifySecondDelay: 2 * time.Hour,
	}}

	messages := groundingTestMessages()

	messages[0].Content = "Trusted instructions for generation boundaries."
	messages[len(messages)-1].Content = groundingOriginalPrompt

	answer, err := engine.GenerateAsk(t.Context(), &types.MessageContext{}, groundingOriginalPrompt, messages)
	if err != nil {
		t.Fatal(err)
	}

	if groundCalls != 1 || generator.completeCalls != 1 {
		t.Fatalf("ground=%d complete=%d, want one grounding/final call", groundCalls, generator.completeCalls)
	}

	if !generator.completed.DisableRetries || generator.completed.Model != "same-provider-model" {
		t.Fatalf("completion = %+v, want original provider without retries", generator.completed)
	}

	if answer.WebSearchGroundingFailed != state.wantFailed || answer.WebSearchCalls != state.result.SearchRequests ||
		(len(answer.Citations) > 0) != state.wantSource {
		t.Fatalf("answer = %+v, want original grounding outcome and only usable citations", answer)
	}

	assertGroundingPreflights(t, generator, sessions, messages, state.wantSource, compact)
}

func assertGroundingPreflights(
	t *testing.T,
	generator *groundingRequestGenerator,
	sessions *groundingRequestSessions,
	original []ai.Message,
	wantSource, compact bool,
) {
	t.Helper()

	wantCounts := 1

	if compact {
		wantCounts++
	}

	if len(generator.counted) != wantCounts || len(sessions.inputs) != wantCounts {
		t.Fatalf("counts=%d compactions=%d, want %d meaningful preflights",
			len(generator.counted), len(sessions.inputs), wantCounts)
	}

	for i, counted := range generator.counted {
		if sessions.inputs[i] != groundingMessageRunes(counted) {
			t.Fatal("compaction did not receive the actual evidence-inclusive token count")
		}

		assertCountedGroundingEvidence(t, counted, original[len(original)-1], wantSource)
	}

	if !slices.Equal(generator.counted[len(generator.counted)-1], generator.completed.Messages) {
		t.Fatal("final generation messages differ from the final token preflight")
	}

	if sessions.inputs[0] <= groundingMessageRunes(original) {
		t.Fatal("preflight omitted grounding context from its budget")
	}

	if compact && slices.ContainsFunc(generator.completed.Messages, func(message ai.Message) bool {
		return message.Content == "earlier question" || message.Content == "earlier answer"
	}) {
		t.Fatal("compaction did not replace prior history")
	}
}

func assertCountedGroundingEvidence(t *testing.T, messages []ai.Message, user ai.Message, wantSource bool) {
	t.Helper()

	if messages[len(messages)-1] != user || messages[1].Role != ai.MessageRoleDeveloper {
		t.Fatalf("counted = %+v, want host status and original user kept last", messages)
	}

	var evidence strings.Builder

	for _, message := range messages {
		if message.Role == ai.MessageRoleUser && message.Content != groundingOriginalPrompt {
			evidence.WriteString(message.Content)
		}
	}

	if strings.Contains(evidence.String(), groundingVerifiedFact) != wantSource ||
		strings.Contains(evidence.String(), strings.ReplaceAll(groundingSourceURL, "&", "＆")) != wantSource {
		t.Fatalf("counted evidence = %q, want usable facts and sources retained across compaction, no partial evidence", evidence.String())
	}
}
