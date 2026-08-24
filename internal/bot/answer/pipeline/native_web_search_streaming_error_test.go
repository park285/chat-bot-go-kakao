package pipeline

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestHandleAskNativeStreamingErrorStillObservesWebSearchCalls(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	generator := &stubGenerator{
		result: cliproxy.CompletionResult{Model: nativeWebSearchTestModel, WebSearchCalls: 2},
		err:    errors.New("stream ended without a canonical final answer"),
	}
	runtime := &stubRuntime{promptComposer: &stubComposer{messages: []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: nativeWebSearchTestInvariant},
		{Role: cliproxy.MessageRoleUser, Content: testCurrentQuestion},
	}}}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Generator: generator,
		StreamGen: generator, Guard: &stubGuard{}, Messages: testMessages(t), Metrics: metrics, WebSearchMetrics: metrics, Logger: testLogger(),
		ChatModel: nativeWebSearchTestModel, NativeWebSearchEnabled: true,
		StreamNotifyFirstDelay: time.Hour, StreamNotifySecondDelay: 2 * time.Hour,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	if generator.streamCalls != 1 || len(generator.inputs) != 1 {
		t.Fatalf("stream/completion requests = %d/%d, want 1/1", generator.streamCalls, len(generator.inputs))
	}

	if metrics.webSearchCalls != 2 {
		t.Fatalf("observed web search calls = %d, want 2", metrics.webSearchCalls)
	}

	if len(runtime.generationErrors) != 1 {
		t.Fatalf("generation errors = %v, want one", runtime.generationErrors)
	}
}
