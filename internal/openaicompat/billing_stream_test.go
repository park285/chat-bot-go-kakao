package openaicompat

import (
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestStreamingBillingPreservesReportedZeroUsageAndActualTier(t *testing.T) {
	body := `data: {"type":"response.completed","response":{"model":"gpt-6.1-sol","status":"completed","service_tier":"priority","usage":{"input_tokens":0,"output_tokens":0,"input_tokens_details":{"cached_tokens":0,"cache_write_tokens":0}},"output":[{"type":"message","role":"assistant","content":[{"type":"output_text","text":"answer"}]}]}}` + "\n\n"
	client := newTestClient(t, "https://api.openai.com/v1", "fixture", "gpt-6.1-sol", reasoningEffortLow, nil)
	result, err := client.consumeSSEStream(strings.NewReader(body), "gpt-6.1-sol")

	if err != nil || !result.UsageReported || result.Billing.ServiceTier != "priority" || result.Billing.BillableSearchRequests == nil || *result.Billing.BillableSearchRequests != 0 {
		t.Fatalf("zero usage billing = %+v, %v", result, err)
	}
}

func TestStreamingFailurePreservesBillingReceipt(t *testing.T) {
	for _, eventType := range []string{"response.failed", "response.incomplete"} {
		body := `data: {"type":"` + eventType + `","response":{"model":"gpt-6.1-sol","usage":{"input_tokens":1000,"output_tokens":100},"output":[{"type":"web_search_call","status":"completed","action":{"type":"search","query":"fixture"}}]}}` + "\n\n"
		client := newTestClient(t, "https://api.openai.com/v1", "fixture", "gpt-6-luna", reasoningEffortLow, nil)
		result, err := client.consumeSSEStream(strings.NewReader(body), "gpt-6-luna")

		if !errors.Is(err, ai.ErrStreamFailed) || !result.UsageReported || result.Usage.InputTokens != 1000 || result.Model != "gpt-6.1-sol" || result.Billing.BillableSearchRequests == nil || *result.Billing.BillableSearchRequests != 1 {
			t.Fatalf("failed billing receipt = %+v, %v", result, err)
		}
	}
}

func TestStreamingEmptyUsageIsUnreported(t *testing.T) {
	body := `data: {"type":"response.completed","response":{"status":"completed","usage":{},"output":[{"type":"message","role":"assistant","content":[{"type":"output_text","text":"answer"}]}]}}` + "\n\n"
	client := newTestClient(t, "https://api.openai.com/v1", "fixture", "gpt-6.1-sol", reasoningEffortLow, nil)
	result, err := client.consumeSSEStream(strings.NewReader(body), "gpt-6.1-sol")

	if err != nil || result.UsageReported {
		t.Fatalf("empty usage = %+v, %v", result, err)
	}
}
