package cliproxy

import (
	"net/http"
	"net/http/httptest"
	"testing"
)

func TestCompletionWithoutToolsPreservesActualTierAndZeroUsage(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestJSONResponse(t, w, `{"model":"gpt-6.1-sol","service_tier":"priority","usage":{"input_tokens":0,"output_tokens":0},"output":[{"type":"message","role":"assistant","content":[{"type":"output_text","text":"answer"}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL+"/v1", "fixture", "gpt-6.1-sol", reasoningEffortLow, 1, nil)
	result, err := client.Complete(t.Context(), &CompletionRequest{})

	if err != nil || !result.UsageReported || result.Billing.ServiceTier != "priority" || result.Billing.BillableSearchRequests == nil || *result.Billing.BillableSearchRequests != 0 {
		t.Fatalf("nonstream billing = %+v, %v", result, err)
	}
}
