package pipeline

import (
	"context"
	"errors"
	"reflect"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

const promiseCorrectionText = "이전 출력은 미래 행동 약속뿐이어서 사용할 수 없습니다. 제공된 컨텍스트만 사용해 지금 이 응답 안에서 완결된 답변을 작성하세요. 검색 도구를 호출하거나 나중에 확인하겠다고 약속하지 마세요."

type completionSequenceGenerator struct {
	mu       sync.Mutex
	results  []cliproxy.CompletionResult
	errs     []error
	requests []*cliproxy.CompletionRequest
}

type promiseStreamCounter struct {
	count int
}

func (s promiseStreamCounter) CompleteStream(context.Context, *cliproxy.CompletionRequest, cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	return cliproxy.CompletionResult{Text: "찾아볼게요.", Model: testModel, Usage: cliproxy.TokenUsage{OutputTokens: 3}}, nil
}

func (s promiseStreamCounter) CountInputTokens(context.Context, *cliproxy.CompletionRequest) (int, error) {
	return s.count, nil
}

func (g *completionSequenceGenerator) Complete(_ context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	copyReq := *req

	copyReq.Messages = append([]cliproxy.Message(nil), req.Messages...)

	g.mu.Lock()
	defer g.mu.Unlock()

	g.requests = append(g.requests, &copyReq)

	index := len(g.requests) - 1

	var err error

	if index < len(g.errs) {
		err = g.errs[index]
	}

	if index >= len(g.results) {
		return cliproxy.CompletionResult{}, err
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

	generator := &completionSequenceGenerator{results: []cliproxy.CompletionResult{{Text: "완결된 답변입니다.", Model: testModel}}}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: metrics}}
	req := &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "최신 정보를 알려줘"}},
		Model:    testModel,
	}

	answer, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, cliproxy.CompletionResult{Text: "찾아볼게요."})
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

	generator := &completionSequenceGenerator{results: []cliproxy.CompletionResult{{Text: "확인해보겠습니다."}}}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: metrics}}
	req := &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: answerTestQuestion}}}

	answer, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, cliproxy.CompletionResult{Text: "검색해볼게요."})
	if !errors.Is(err, generation.ErrPromiseOnlyAnswer) || !reflect.DeepEqual(answer, cliproxy.CompletionResult{}) || len(generator.requests) != 1 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}

	if len(metrics.promiseCorrections) != 1 || metrics.promiseCorrections[0].Status != answermetrics.PromiseCorrectionStatusStillPromise {
		t.Fatalf("promise correction metrics = %#v", metrics.promiseCorrections)
	}
}

func TestCorrectPromiseOnlyAnswerRejectsCorrectiveInstructionEcho(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{results: []cliproxy.CompletionResult{{Text: promiseCorrectionText, Model: testModel}}}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator, Metrics: &stubMetrics{}}}
	req := &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "current request"}}}

	answer, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), req, cliproxy.CompletionResult{Text: "찾아볼게요."})
	if err == nil || !reflect.DeepEqual(answer, cliproxy.CompletionResult{}) || len(generator.requests) != 1 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}
}

func TestCorrectPromiseOnlyAnswerDoesNotRetryCompleteAnswer(t *testing.T) {
	t.Parallel()

	generator := &completionSequenceGenerator{}
	ctrl := Controller{Deps: contracts.Deps{Generator: generator}}
	initial := cliproxy.CompletionResult{Text: "현재 확인된 답은 A입니다.", Model: testModel}
	answer, err := (generation.Engine{Deps: ctrl.Deps}).CorrectPromiseOnly(t.Context(), &cliproxy.CompletionRequest{}, initial)

	if err != nil || !reflect.DeepEqual(answer, initial) || len(generator.requests) != 0 {
		t.Fatalf("correctPromiseOnlyAnswer() = (%#v, %v), calls=%d", answer, err, len(generator.requests))
	}
}

func TestHandleAskFillsUsageForCorrectedStreamingAnswer(t *testing.T) {
	t.Parallel()

	const inputTokens = 4321

	sessions := &stubSessionStore{}
	correction := &completionSequenceGenerator{results: []cliproxy.CompletionResult{{
		Text: "완결된 답변입니다.", Model: testModel, Usage: cliproxy.TokenUsage{OutputTokens: 7},
	}}}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: &stubRuntime{}, Sessions: sessions,
		Generator: correction, StreamGen: promiseStreamCounter{count: inputTokens},
		Guard: &stubGuard{}, Messages: testMessages(t), Metrics: &stubMetrics{}, Logger: testLogger(),
		ChatModel: testModel, StreamNotifyFirstDelay: time.Hour, StreamNotifySecondDelay: 2 * time.Hour,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "최신 정보를 알려줘")

	if sessions.appendCalls != 1 || sessions.lastUsage.InputTokens != inputTokens || sessions.lastUsage.OutputTokens != 7 {
		t.Fatalf("stored usage = %#v, append calls=%d", sessions.lastUsage, sessions.appendCalls)
	}
}
