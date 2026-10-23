package openaicompat

import (
	"testing"

	"github.com/openai/openai-go/v3/responses"
)

const billingWebSearchItem = "web_search_call"

func TestResponseBillingSeparatesSearchFromPageOperations(t *testing.T) {
	items := []responses.ResponseOutputItemUnion{
		{Type: billingWebSearchItem, Status: responseStatusCompleted, Action: responses.ResponseOutputItemUnionAction{Type: "search"}},
		{Type: billingWebSearchItem, Status: responseStatusCompleted, Action: responses.ResponseOutputItemUnionAction{Type: "open_page"}},
		{Type: billingWebSearchItem, Status: responseStatusCompleted, Action: responses.ResponseOutputItemUnionAction{Type: "find_in_page"}},
		{Type: billingWebSearchItem, Status: responseStatusCompleted, Action: responses.ResponseOutputItemUnionAction{Type: "search"}},
		{Type: "message"},
	}
	billing, unknown := responseBilling("priority", items)

	if unknown || billing.ServiceTier != "priority" || billing.BillableSearchRequests == nil || *billing.BillableSearchRequests != 2 || countCompletedWebSearchCalls(items) != 4 {
		t.Fatalf("billing = %+v, unknown=%v", billing, unknown)
	}
}

func TestResponseBillingPreservesUnrecognizedOrFailedActions(t *testing.T) {
	for _, item := range []responses.ResponseOutputItemUnion{
		{Type: billingWebSearchItem, Status: responseStatusCompleted},
		{Type: billingWebSearchItem, Status: "failed", Action: responses.ResponseOutputItemUnionAction{Type: "search"}},
		{Type: "image_generation_call", Status: responseStatusCompleted},
	} {
		_, unknown := responseBilling("default", []responses.ResponseOutputItemUnion{item})
		if !unknown {
			t.Fatalf("unrecognized billing accepted: %+v", item)
		}
	}
}
