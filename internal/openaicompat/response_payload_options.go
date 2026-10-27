package openaicompat

import (
	"strings"

	"github.com/openai/openai-go/v3/shared"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) applyStreamWebSearchPayload(payload map[string]any, req *ai.CompletionRequest, mode responsePayloadMode) {
	if req == nil || !req.AllowWebSearch {
		return
	}

	toolChoice := toolChoiceAuto

	if req.RequireWebSearch {
		toolChoice = toolChoiceRequired
	}

	payload[payloadFieldToolChoice] = toolChoice
	payload[payloadFieldTools] = []map[string]any{{payloadFieldType: responseToolTypeWebSearch}}
	payload[payloadFieldParallelToolCalls] = false

	// max_tool_calls는 /responses 전용이다. input_tokens 계약에는 없어 400 unknown_parameter로 거부된다.
	if mode == responsePayloadStream && req.MaxToolCalls > 0 {
		payload[payloadFieldMaxToolCalls] = req.MaxToolCalls
	}
}

func (c *Client) applyStreamResponseFormatPayload(payload map[string]any, req *ai.CompletionRequest) {
	if req == nil || req.ResponseFormat == nil {
		return
	}

	payload[payloadFieldText] = map[string]any{
		"format": map[string]any{
			payloadFieldType: "json_schema",
			"name":           strings.TrimSpace(req.ResponseFormat.Name),
			"schema":         req.ResponseFormat.Schema,
			"strict":         req.ResponseFormat.Strict,
		},
	}
}

func (c *Client) applyStreamReasoningPayload(payload map[string]any, req *ai.CompletionRequest) {
	effort := c.reasoningEffort

	if req != nil {
		if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
			effort = override
		}
	}

	if effort == "" {
		return
	}

	payload["reasoning"] = map[string]any{"effort": string(effort)}
}

func (c *Client) applyStreamCacheKeyPayload(payload map[string]any, req *ai.CompletionRequest) {
	if req == nil {
		return
	}

	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		payload["prompt_cache_key"] = cacheKey
	}
}

const (
	promptCacheModeExplicit      = "explicit"
	payloadFieldPromptCacheOpts  = "prompt_cache_options"
	payloadFieldPromptCacheBreak = "prompt_cache_breakpoint"
	payloadFieldMode             = "mode"
)

func (c *Client) applyStreamPromptCacheOptionsPayload(payload map[string]any, cacheable bool) {
	if !cacheable {
		return
	}

	// implicit mode는 GPT-5.6부터 최신 메시지(가변)에 breakpoint를 놓아
	// 매 호출 전체 입력을 1.25배 요금으로 재기록만 하고 적중은 없다.
	// explicit로 고정해 breakpoint 없는 요청은 캐시 미사용(무과금)으로 만든다.
	payload[payloadFieldPromptCacheOpts] = map[string]any{payloadFieldMode: promptCacheModeExplicit}
}

func promptCacheBreakpointBlock(content string) map[string]any {
	return map[string]any{
		payloadFieldType:             payloadTypeInputText,
		payloadFieldText:             content,
		payloadFieldPromptCacheBreak: map[string]any{payloadFieldMode: promptCacheModeExplicit},
	}
}

func markPromptCacheBreakpoint(items []map[string]any) {
	for _, item := range items {
		if item[payloadFieldType] == payloadTypeInputText {
			item[payloadFieldPromptCacheBreak] = map[string]any{payloadFieldMode: promptCacheModeExplicit}

			return
		}
	}
}
