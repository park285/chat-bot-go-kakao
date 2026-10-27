package openaicompat

import (
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestCompletionWithoutToolsPreservesActualTierAndZeroUsage(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		testutil.WriteResponsesCompleted(t, w, `{"model":"gpt-6.1-sol","service_tier":"priority","usage":{"input_tokens":0,"output_tokens":0},"output":[{"type":"message","role":"assistant","content":[{"type":"output_text","text":"answer"}]}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "fixture", "gpt-6.1-sol", reasoningEffortLow, nil)
	result, err := client.Complete(t.Context(), &ai.CompletionRequest{})

	if err != nil || !result.UsageReported || result.Billing.ServiceTier != "priority" || result.Billing.BillableSearchRequests == nil || *result.Billing.BillableSearchRequests != 0 {
		t.Fatalf("completion billing = %+v, %v", result, err)
	}
}
