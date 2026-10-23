package openaicompat

import (
	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func responseUsageReported(usage *responses.ResponseUsage) bool {
	return usage != nil && usage.JSON.InputTokens.Valid() && usage.JSON.OutputTokens.Valid()
}

// responseBilling은 검색어·URL·도구 ID 없이 과금 동작 수만 추출합니다.
func responseBilling(serviceTier string, items []responses.ResponseOutputItemUnion) (analytics.Billing, bool) {
	billing := analytics.Billing{ServiceTier: serviceTier}

	var searches int64

	unknown := false
	searchUnknown := false

	for i := range items {
		item := &items[i]

		switch item.Type {
		case "message", "reasoning":
		case "web_search_call":
			if item.Status != responseStatusCompleted {
				searchUnknown = true

				continue
			}

			switch item.Action.Type {
			case "search":
				searches++
			case "open_page", "find_in_page":
			default:
				searchUnknown = true
			}
		default:
			unknown = true
		}
	}

	if !searchUnknown {
		billing.BillableSearchRequests = new(searches)
	}

	return billing, unknown || searchUnknown
}
