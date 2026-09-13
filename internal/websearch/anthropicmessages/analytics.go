package anthropicmessages

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func (c *Client) observeGround(ctx context.Context) func(messagesResponse, error) {
	observation := analytics.Start(c.provider, c.model, "", "grounding")

	return func(response messagesResponse, err error) {
		var usage analytics.Usage

		reported := response.Usage

		if reported.InputTokens != nil && reported.OutputTokens != nil {
			// Messages의 cache 읽기·쓰기는 input_tokens 바깥에 보고됩니다.
			usage = analytics.Usage{Reported: true, Input: *reported.InputTokens + reported.CachedInput + reported.CacheWrite, Output: *reported.OutputTokens, CachedInput: reported.CachedInput, CacheWrite: reported.CacheWrite}
		}

		if tools := reported.ServerToolUse; tools != nil && tools.WebSearchRequests != nil {
			observation.SearchRequests = int64(*tools.WebSearchRequests)
		}

		observation.AdditionalCostUnknown = true
		observation.Finish(ctx, c.recorder, usage, err)
	}
}
