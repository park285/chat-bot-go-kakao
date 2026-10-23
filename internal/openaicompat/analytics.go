package openaicompat

import (
	"context"
	"net/url"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

// 프로토콜 이름이나 내부 주소를 실제 청구 공급자로 표시하지 않습니다.
func (c *Client) analyticsProvider() string {
	u, err := url.Parse(c.baseURL)
	if err != nil {
		return "openai_compatible"
	}

	switch strings.ToLower(u.Hostname()) {
	case "api.openai.com":
		return "openai"
	case "api.deepseek.com":
		return "deepseek"
	default:
		return "openai_compatible"
	}
}

func observedUsage(usage ai.TokenUsage, reported bool) analytics.Usage {
	return analytics.Usage{Reported: reported || usage != (ai.TokenUsage{}), Input: int64(usage.InputTokens), Output: int64(usage.OutputTokens), CachedInput: int64(usage.CachedInput), CacheWrite: int64(usage.CacheWrite), ReasoningOutput: int64(usage.ReasoningOutput)}
}

func (c *Client) observeCompletion(ctx context.Context, req *ai.CompletionRequest, operation string) func(ai.CompletionResult, error) {
	if c == nil {
		return func(ai.CompletionResult, error) {}
	}

	if req != nil && req.RequireWebSearch {
		operation = "grounding"
	}

	observation := analytics.Start(c.analyticsProvider(), c.resolvedModel(req), "", analytics.Operation(ctx, operation))

	return func(result ai.CompletionResult, resultErr error) {
		if analyticsModel := strings.TrimSpace(result.Model); analyticsModel != "" {
			observation.Model = analyticsModel
		}

		observation.SearchRequests = int64(result.WebSearchCalls)
		observation.Billing = result.Billing
		observation.AdditionalCostUnknown = result.AdditionalCostUnknown
		observation.Finish(ctx, c.recorder, observedUsage(result.Usage, result.UsageReported), resultErr)
	}
}

func (c *Client) observeImage(ctx context.Context, req *ai.ImageGenerationRequest, operation string) func(*ai.ImageGenerationResult, error) {
	if c == nil || req == nil {
		return func(*ai.ImageGenerationResult, error) {}
	}

	observation := analytics.Start(c.analyticsProvider(), c.resolvedImageGenerationModel(req), "", operation)
	// 이미지 토큰 내역과 도구 요금을 확인하지 못한 호출은 비용 미확인을 유지합니다.
	observation.AdditionalCostUnknown = true

	return func(result *ai.ImageGenerationResult, resultErr error) {
		var usage analytics.Usage

		if result != nil {
			usage = observedUsage(result.Usage, result.UsageReported)
			observation.Billing = result.Billing
			observation.AdditionalCostUnknown = result.Billing.Image == nil

			if model := strings.TrimSpace(result.Model); model != "" {
				observation.Model = model
			}
		}

		observation.Finish(ctx, c.recorder, usage, resultErr)
	}
}
