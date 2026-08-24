package pipeline

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const (
	nativeWebSearchTestModel     = "gpt-5.6-terra"
	nativeWebSearchTestInvariant = "system invariant"
)

func nativeSearchTestController(t *testing.T, generator *stubGenerator, runtime *stubRuntime, metrics *stubMetrics) Controller {
	t.Helper()

	return Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(t), Metrics: metrics, WebSearchMetrics: metrics, Logger: testLogger(),
		ChatModel: nativeWebSearchTestModel, NativeWebSearchEnabled: true,
	}}
}

func nativeSearchTestRuntime() *stubRuntime {
	return &stubRuntime{promptComposer: &stubComposer{messages: []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: nativeWebSearchTestInvariant},
		{Role: cliproxy.MessageRoleUser, Content: testCurrentQuestion},
	}}}
}

func TestHandleAskNativeWebSearchUsesExactlyOneOrdinaryCompletion(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{
		Text: "safe answer", Model: nativeWebSearchTestModel, WebSearchCalls: 2,
	}}
	ctrl := nativeSearchTestController(t, generator, nativeSearchTestRuntime(), metrics)

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if len(generator.inputs) != 1 {
		t.Fatalf("completion requests = %d, want 1", len(generator.inputs))
	}

	req := generator.inputs[0]

	if !req.AllowWebSearch || req.RequireWebSearch || !req.DisableRetries || req.Model != nativeWebSearchTestModel {
		t.Fatalf("native request = %#v", req)
	}

	if metrics.webSearchCalls != 2 {
		t.Fatalf("observed web search calls = %d, want 2", metrics.webSearchCalls)
	}
}

func TestHandleAskDisabledUsesExactlyOneCompletionWithoutTool(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{result: cliproxy.CompletionResult{Text: "safe answer", Model: testModel}}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: &stubRuntime{}, Sessions: &stubSessionStore{}, Generator: generator,
		Guard: &stubGuard{}, Messages: testMessages(t), Metrics: &stubMetrics{}, Logger: testLogger(), ChatModel: testModel,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "stable question")

	if len(generator.inputs) != 1 {
		t.Fatalf("completion requests = %d, want 1", len(generator.inputs))
	}

	if req := generator.inputs[0]; req.AllowWebSearch || req.RequireWebSearch || req.DisableRetries {
		t.Fatalf("disabled request = %#v", req)
	}
}

func TestHandleAskNativeStreamingObservesWebSearchCalls(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{
		Text: "streamed answer", Model: nativeWebSearchTestModel, WebSearchCalls: 1,
	}}
	ctrl := nativeSearchTestController(t, generator, nativeSearchTestRuntime(), metrics)

	ctrl.Deps.StreamGen = generator
	ctrl.Deps.StreamNotifyFirstDelay = time.Hour
	ctrl.Deps.StreamNotifySecondDelay = 2 * time.Hour

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if generator.streamCalls != 1 || len(generator.inputs) != 1 {
		t.Fatalf("stream/completion requests = %d/%d, want 1/1", generator.streamCalls, len(generator.inputs))
	}

	if metrics.webSearchCalls != 1 {
		t.Fatalf("observed web search calls = %d, want 1", metrics.webSearchCalls)
	}
}

func TestHandleAskNativePromiseOnlyFailsClosedAfterOneCompletion(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{
		Text: "검색해볼게요.", Model: nativeWebSearchTestModel, WebSearchCalls: 2,
	}}
	runtime := nativeSearchTestRuntime()
	ctrl := nativeSearchTestController(t, generator, runtime, metrics)

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if len(generator.inputs) != 1 {
		t.Fatalf("completion requests = %d, want exactly 1", len(generator.inputs))
	}

	if len(runtime.generationErrors) != 1 || !errors.Is(runtime.generationErrors[0], generation.ErrPromiseOnlyAnswer) {
		t.Fatalf("generation errors = %v, want one generation.ErrPromiseOnlyAnswer", runtime.generationErrors)
	}

	if len(runtime.answerSent) != 0 || metrics.webSearchCalls != 2 {
		t.Fatalf("answers=%v web_search_calls=%d", runtime.answerSent, metrics.webSearchCalls)
	}
}

func TestHandleAskNativeBlockedOutputStillObservesWebSearchCalls(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	generator := &stubGenerator{result: cliproxy.CompletionResult{
		Text: nativeWebSearchTestInvariant, Model: nativeWebSearchTestModel, WebSearchCalls: 2,
	}}
	runtime := nativeSearchTestRuntime()
	ctrl := nativeSearchTestController(t, generator, runtime, metrics)

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if len(generator.inputs) != 1 || len(runtime.answerBlocked) != 1 || len(runtime.answerSent) != 0 {
		t.Fatalf("requests=%d blocked=%v answers=%v", len(generator.inputs), runtime.answerBlocked, runtime.answerSent)
	}

	if metrics.webSearchCalls != 2 {
		t.Fatalf("observed web search calls = %d, want 2", metrics.webSearchCalls)
	}
}
