package openaicompat

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestChatCompletionRejectsChoiceAfterFinishAndKeepsUsage(t *testing.T) {
	recorder := &observationRecorder{}

	var calls atomic.Int64

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)

		writeTestSSE(t, w, "data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"first\"},\"finish_reason\":\"stop\"}],\"usage\":{\"prompt_tokens\":12,\"completion_tokens\":5,\"total_tokens\":17}}\n\n"+
			"data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"after finish\"},\"finish_reason\":\"stop\"}]}\n\n"+
			"data: [DONE]\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
	result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || result.Text != "" || result.Usage.TotalTokens != 17 {
		t.Fatalf("Complete=(%+v,%v); want rejected post-finish choice with usage", result, err)
	}

	if got := calls.Load(); got != 1 {
		t.Fatalf("provider calls=%d; want one request without replay", got)
	}

	if len(recorder.observations) != 1 || recorder.observations[0].Outcome != receiptFailureOutcome || recorder.observations[0].Usage.Output != 5 {
		t.Fatalf("failed-stream usage receipt=%+v; want one failure with output tokens", recorder.observations)
	}
}

func TestChatCompletionAcceptsUsageOnlyAfterFinish(t *testing.T) {
	recorder := &observationRecorder{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w, "data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"first\"},\"finish_reason\":\"stop\"}]}\n\n"+
			"data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[],\"usage\":{\"prompt_tokens\":12,\"completion_tokens\":5,\"total_tokens\":17}}\n\n"+
			"data: [DONE]\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
	result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

	if err != nil || result.Text != "first" || result.Usage.TotalTokens != 17 || !result.UsageReported {
		t.Fatalf("Complete=(%+v,%v); want completed text and trailing usage", result, err)
	}
}
