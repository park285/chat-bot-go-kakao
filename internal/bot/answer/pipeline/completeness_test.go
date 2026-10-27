package pipeline

import (
	"context"
	"errors"
	"reflect"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

const promiseCorrectionText = "이전 출력은 미래 행동 약속뿐이어서 사용할 수 없습니다. 제공된 컨텍스트만 사용해 지금 이 응답 안에서 완결된 답변을 작성하세요. 검색 도구를 호출하거나 나중에 확인하겠다고 약속하지 마세요."

type completionSequenceGenerator struct {
	mu       sync.Mutex
	results  []ai.CompletionResult
	errs     []error
	requests []*ai.CompletionRequest
}

// countingSequenceGenerator는 usage에 입력 token이 없는 순차 응답에 사전 계산 값을 제공한다.
type countingSequenceGenerator struct {
	*completionSequenceGenerator

	count   int
	counted *[]*ai.CompletionRequest
}

func (g countingSequenceGenerator) CountInputTokens(_ context.Context, req *ai.CompletionRequest) (int, error) {
	if g.counted != nil {
		*g.counted = append(*g.counted, req)
	}

	return g.count, nil
}

func (g *completionSequenceGenerator) Complete(_ context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	copyReq := *req

	copyReq.Messages = append([]ai.Message(nil), req.Messages...)

	g.mu.Lock()
	defer g.mu.Unlock()

	g.requests = append(g.requests, &copyReq)

	index := len(g.requests) - 1

	var err error

	if index < len(g.errs) {
		err = g.errs[index]
	}

	if index >= len(g.results) {
		return ai.CompletionResult{}, err
	}

	return g.results[index], err
}

func TestPromiseOnlyAnswerDetectorIsNarrow(t *testing.T) {
	t.Parallel()

	positives := []string{
		"찾아볼게요.",
		"검색해보겠습니다",
		"관련 출처를 먼저 확인하겠습니다.",
		"I'll look it up.",
		`{"answer_body":"검색해볼게요.","sources":[]}`,
	}
	for _, value := range positives {
		if !generation.PromiseOnly(value) {
			t.Errorf("generation.PromiseOnly(%q) = false, want true", value)
		}
	}

	negatives := []string{
		"현재 확인 가능한 내용은 A입니다. 추가 검증이 필요합니다.",
		"답은 4입니다. 필요하면 관련 출처를 찾아볼게요.",
		"'찾아볼게요'는 영어로 'I'll look it up'입니다.",
		"관련 출처를 먼저 확인하겠습니다라는 문장을 더 자연스럽게 고쳐 주세요.",
		`{"answer_body":"현재 답은 A입니다.","sources":[]}`,
	}
	for _, value := range negatives {
		if generation.PromiseOnly(value) {
			t.Errorf("generation.PromiseOnly(%q) = true, want false", value)
		}
	}
}

func TestCorrectPromiseOnlyAnswerDisabledRunsOneCorrectiveCompletion(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{results: []ai.CompletionResult{{Text: "완결된 답변입니다.", Model: testModel}}}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: metrics}}
	req := &ai.CompletionRequest{
		Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "최신 정보를 알려줘"}},
		Model:    testModel,
	}

	answer, _, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, ai.CompletionResult{Text: "찾아볼게요."})
	if err != nil || answer.Text != "완결된 답변입니다." {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v)", answer, err)
	}

	if len(generator.requests) != 1 || generator.requests[0].AllowWebSearch {
		t.Fatalf("corrective requests = %#v", generator.requests)
	}

	if !messagesContain(generator.requests[0].Messages, "이전 출력은 미래 행동 약속뿐") {
		t.Fatalf("corrective instruction missing: %#v", generator.requests[0].Messages)
	}

	if len(metrics.promiseCorrections) != 1 ||
		metrics.promiseCorrections[0].Status != answermetrics.PromiseCorrectionStatusSuccess ||
		!metrics.promiseCorrections[0].Called {
		t.Fatalf("promise correction metrics = %#v", metrics.promiseCorrections)
	}
}

func TestCorrectPromiseOnlyAnswerStopsAfterOneRetry(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{results: []ai.CompletionResult{{Text: "확인해보겠습니다."}}}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: metrics}}
	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: answerTestQuestion}}}

	answer, _, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, ai.CompletionResult{Text: "검색해볼게요."})
	if !errors.Is(err, generation.ErrPromiseOnlyAnswer) || !reflect.DeepEqual(answer, ai.CompletionResult{}) || len(generator.requests) != 1 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}

	if len(metrics.promiseCorrections) != 1 || metrics.promiseCorrections[0].Status != answermetrics.PromiseCorrectionStatusStillPromise {
		t.Fatalf("promise correction metrics = %#v", metrics.promiseCorrections)
	}
}

func TestCorrectPromiseOnlyAnswerRejectsCorrectiveInstructionEcho(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{results: []ai.CompletionResult{{Text: promiseCorrectionText, Model: testModel}}}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: &stubMetrics{}}}
	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "current request"}}}

	answer, _, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, ai.CompletionResult{Text: "찾아볼게요."})
	if err == nil || !reflect.DeepEqual(answer, ai.CompletionResult{}) || len(generator.requests) != 1 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}
}

func TestCorrectPromiseOnlyAnswerDoesNotRetryCompleteAnswer(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator}}
	initial := ai.CompletionResult{Text: "현재 확인된 답은 A입니다.", Model: testModel}
	answer, _, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), &ai.CompletionRequest{}, initial)

	if err != nil || !reflect.DeepEqual(answer, initial) || len(generator.requests) != 0 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}
}

func TestHandleAskFillsUsageForCorrectedAnswer(t *testing.T) {
	t.Parallel()

	const inputTokens = 4321

	sessions := &stubSessionStore{}

	var counted []*ai.CompletionRequest

	generator := countingSequenceGenerator{completionSequenceGenerator: &completionSequenceGenerator{results: []ai.CompletionResult{
		{Text: "찾아볼게요.", Model: testModel, Usage: ai.TokenUsage{OutputTokens: 3, CachedInput: 2, ReasoningOutput: 1}},
		{Text: "완결된 답변입니다.", Model: testModel, Usage: ai.TokenUsage{OutputTokens: 7, CachedInput: 5, ReasoningOutput: 4}},
	}}, count: inputTokens, counted: &counted}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: &stubRuntime{}, Sessions: sessions,
		Generator: generator,
		Guard:     &stubGuard{}, Messages: testMessages(t), Metrics: &stubMetrics{}, Logger: testLogger(),
		ChatModel: testModel, StreamNotifyFirstDelay: time.Hour, StreamNotifySecondDelay: 2 * time.Hour,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "최신 정보를 알려줘")

	// 첫 호출도 과금됐으므로 두 호출의 사용량을 필드별로 합산해 기록한다.
	want := ai.TokenUsage{InputTokens: inputTokens, OutputTokens: 10, CachedInput: 7, ReasoningOutput: 5}
	if sessions.appendCalls != 1 || sessions.lastUsage != want {
		t.Fatalf("stored usage = %#v, want %#v, append calls=%d", sessions.lastUsage, want, sessions.appendCalls)
	}

	// 입력 토큰은 실제로 마지막에 보낸 교정 요청으로 센다.
	if len(counted) != 1 || !messagesContain(counted[0].Messages, "이전 출력은 미래 행동 약속뿐") {
		t.Fatalf("counted requests = %#v, want the corrective request", counted)
	}
}
