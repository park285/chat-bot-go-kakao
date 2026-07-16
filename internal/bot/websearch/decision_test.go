package websearch

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"testing"
	"time"
	"unicode/utf8"

	sharedjson "github.com/park285/shared-go/pkg/json"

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

func decodeDecisionInputJSON(t *testing.T, request *cliproxy.CompletionRequest) decisionInput {
	t.Helper()

	if request == nil || len(request.Messages) != 3 {
		t.Fatalf("decision request = %#v", request)
	}

	payload, ok := strings.CutPrefix(request.Messages[2].Content, "search_decision_input_json:\n")
	if !ok {
		t.Fatal("decision input prefix missing")
	}

	if len(payload) > MaxEncodedDecisionBytes {
		t.Fatalf("decision input bytes = %d, budget %d", len(payload), MaxEncodedDecisionBytes)
	}

	var input decisionInput

	if err := sharedjson.Unmarshal([]byte(payload), &input); err != nil {
		t.Fatalf("decode decision input: %v", err)
	}

	return input
}

func trimmedContents(messages []cliproxy.Message) []string {
	contents := make([]string, 0, len(messages))

	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		contents = append(contents, content)
	}

	return contents
}

func assertChronologicalTail(t *testing.T, input decisionInput, source []cliproxy.Message) {
	t.Helper()

	selected := make([]string, 0, len(input.Messages))

	for _, message := range input.Messages {
		selected = append(selected, message.Content)
	}

	contents := trimmedContents(source)
	if len(selected) == 0 || len(selected) >= len(contents) {
		t.Fatalf("selected %d of %d messages, want a strict tail", len(selected), len(contents))
	}

	if !slices.Equal(selected, contents[len(contents)-len(selected):]) {
		t.Fatalf("selected messages are not the chronological tail: %#v", selected)
	}
}

func totalInputRunes(input decisionInput) int {
	total := 0

	for _, message := range input.Messages {
		total += utf8.RuneCountInString(message.Content)
	}

	return total
}

func TestDecisionLongHistoryKeepsRecentTailWithinRuneBudget(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	filler := strings.Repeat("k", 1200)
	question := "CURRENT_QUESTION_SENTINEL 오늘 원달러 환율 알려줘"
	messages := make([]cliproxy.Message, 0, 62)

	messages = append(messages, cliproxy.Message{Role: cliproxy.MessageRoleSystem, Content: "SYSTEM_HEAD_SENTINEL " + filler})

	for turn := range 30 {
		messages = append(messages,
			cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: fmt.Sprintf("turn-%02d %s", turn, filler)},
			cliproxy.Message{Role: "assistant", Content: fmt.Sprintf("reply-%02d %s", turn, filler)},
		)
	}

	messages = append(messages, cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: question})

	request, err := pipeline.buildDecisionRequest(messages)
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)

	last := input.Messages[len(input.Messages)-1]
	if last.Role != cliproxy.MessageRoleUser || last.Content != question {
		t.Fatalf("last decision message = %#v", last)
	}

	if total := totalInputRunes(input); total > MaxDecisionInputRunes {
		t.Fatalf("decision input runes = %d, budget %d", total, MaxDecisionInputRunes)
	}

	if strings.Contains(request.Messages[2].Content, "SYSTEM_HEAD_SENTINEL") {
		t.Fatal("oldest message must be dropped first")
	}

	assertChronologicalTail(t, input, messages)
}

func TestDecisionKoreanHistoryFitsEncodedByteBudget(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	filler := strings.Repeat("나", 1000)
	question := "CURRENT_QUESTION_SENTINEL 다음 콘서트 일정 알려줘"
	messages := make([]cliproxy.Message, 0, 31)

	for turn := range 30 {
		messages = append(messages, cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: fmt.Sprintf("메시지-%02d %s", turn, filler)})
	}

	messages = append(messages, cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: question})

	request, err := pipeline.buildDecisionRequest(messages)
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)

	if last := input.Messages[len(input.Messages)-1]; last.Content != question {
		t.Fatalf("last decision message = %#v", last)
	}

	assertChronologicalTail(t, input, messages)
}

func TestDecisionSingleOversizedMessageTruncatedRuneSafe(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	question := "CURRENT_QUESTION_SENTINEL 오늘 환율은?"
	oversized := strings.Repeat("가", MaxDecisionInputRunes+500) + question

	request, err := pipeline.buildDecisionRequest([]cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: oversized}})
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)
	if len(input.Messages) != 1 {
		t.Fatalf("decision messages = %#v", input.Messages)
	}

	content := input.Messages[0].Content
	if !utf8.ValidString(content) {
		t.Fatal("truncated content is not valid utf8")
	}

	if runes := utf8.RuneCountInString(content); runes > MaxDecisionInputRunes || runes == 0 {
		t.Fatalf("truncated content runes = %d, budget %d", runes, MaxDecisionInputRunes)
	}

	if !strings.HasSuffix(content, question) {
		t.Fatalf("truncation must keep the message tail: %q", content[max(0, len(content)-120):])
	}
}

func selectedContents(input decisionInput) []string {
	contents := make([]string, 0, len(input.Messages))

	for _, message := range input.Messages {
		contents = append(contents, message.Content)
	}

	return contents
}

func TestDecisionExactRuneBudgetKeepsAllMessages(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	messages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "A"},
		{Role: cliproxy.MessageRoleUser, Content: strings.Repeat("b", 11999)},
		{Role: cliproxy.MessageRoleUser, Content: strings.Repeat("c", 12000)},
	}

	request, err := pipeline.buildDecisionRequest(messages)
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)
	if !slices.Equal(selectedContents(input), trimmedContents(messages)) {
		t.Fatalf("exact-budget input must keep every message untouched: selected %d of %d", len(input.Messages), len(messages))
	}

	if total := totalInputRunes(input); total != MaxDecisionInputRunes {
		t.Fatalf("decision input runes = %d, want %d", total, MaxDecisionInputRunes)
	}
}

func TestDecisionOneRuneOverBudgetDropsOnlyOldestMessage(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	messages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "A"},
		{Role: cliproxy.MessageRoleUser, Content: strings.Repeat("b", 12000)},
		{Role: cliproxy.MessageRoleUser, Content: strings.Repeat("c", 12000)},
	}

	request, err := pipeline.buildDecisionRequest(messages)
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)

	want := []string{strings.Repeat("b", 12000), strings.Repeat("c", 12000)}
	if !slices.Equal(selectedContents(input), want) {
		t.Fatalf("one-rune overflow must drop only the oldest message: selected %d messages, %d runes", len(input.Messages), totalInputRunes(input))
	}
}

func TestDecisionSingleMessageOneRuneOverBudgetTrimsExactlyOneRune(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	tail := strings.Repeat("y", MaxDecisionInputRunes)

	request, err := pipeline.buildDecisionRequest([]cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "Z" + tail}})
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)
	if len(input.Messages) != 1 || input.Messages[0].Content != tail {
		t.Fatalf("one-rune overflow must trim exactly the leading rune: %d messages, %d runes", len(input.Messages), totalInputRunes(input))
	}
}

func TestDecisionOversizedLatestMessageExcludesOlderHistory(t *testing.T) {
	t.Parallel()

	pipeline := newResearchTestPipeline(t, &researchTestGenerator{}, &researchTestGuard{}, nil, "")
	question := "CURRENT_QUESTION_SENTINEL 지금 서울 날씨 알려줘"
	messages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "OLD_MESSAGE_SENTINEL system"},
		{Role: cliproxy.MessageRoleUser, Content: "OLD_MESSAGE_SENTINEL turn"},
		{Role: "assistant", Content: "OLD_MESSAGE_SENTINEL reply"},
		{Role: cliproxy.MessageRoleUser, Content: strings.Repeat("g", MaxDecisionInputRunes+200) + question},
	}

	request, err := pipeline.buildDecisionRequest(messages)
	if err != nil {
		t.Fatalf("buildDecisionRequest() error = %v", err)
	}

	input := decodeDecisionInputJSON(t, request)
	if len(input.Messages) != 1 || input.Messages[0].Role != cliproxy.MessageRoleUser {
		t.Fatalf("truncated latest must be the only selected message: %d messages", len(input.Messages))
	}

	content := input.Messages[0].Content
	if !strings.HasSuffix(content, question) || utf8.RuneCountInString(content) > MaxDecisionInputRunes {
		t.Fatalf("latest message must keep its truncated tail: %d runes", utf8.RuneCountInString(content))
	}

	if strings.Contains(request.Messages[2].Content, "OLD_MESSAGE_SENTINEL") {
		t.Fatal("older messages must not be selected when the latest alone exceeds the budget")
	}
}

func TestDecisionBlankInputStaysInvalid(t *testing.T) {
	t.Parallel()

	for name, messages := range map[string][]cliproxy.Message{
		"empty":      {},
		"whitespace": {{Role: cliproxy.MessageRoleUser, Content: " \n\t "}},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: `{"needs_search":false,"reason":"stable","query":""}`}}
			metrics := &decisionTestMetrics{}
			pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, metrics, "")

			decision, err := pipeline.Decide(t.Context(), messages)
			if !errors.Is(err, ErrInvalidDecision) || decision != (Decision{}) || generator.calls != 0 {
				t.Fatalf("Decide() = (%#v, %v), calls=%d", decision, err, generator.calls)
			}

			if len(metrics.decisions) != 1 || metrics.decisions[0].Status != DecisionStatusInvalid || metrics.decisions[0].Called {
				t.Fatalf("decision observations = %#v", metrics.decisions)
			}
		})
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
