package cliproxy

import (
	"strings"

	"github.com/openai/openai-go/v3/shared"
)

func (c *Client) applyStreamWebSearchPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || !req.AllowWebSearch {
		return
	}

	toolChoice := toolChoiceAuto

	if req.RequireWebSearch {
		toolChoice = toolChoiceRequired
	}

	payload["tool_choice"] = toolChoice
	payload["tools"] = []map[string]any{{payloadFieldType: responseToolTypeWebSearch}}
	payload["parallel_tool_calls"] = false
}

func (c *Client) applyStreamResponseFormatPayload(payload map[string]any, req *CompletionRequest) {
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

func (c *Client) applyStreamReasoningPayload(payload map[string]any, req *CompletionRequest) {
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

func (c *Client) applyStreamCacheKeyPayload(payload map[string]any, req *CompletionRequest) {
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

	payload[payloadFieldPromptCacheOpts] = map[string]any{payloadFieldMode: promptCacheModeExplicit}
}

// Responses API는 assistant 입력 항목에 input_text를 거부한다(400 invalid_value) — output_text/refusal만 허용.
func promptCacheBreakpointBlock(entry messageIR) map[string]any {
	blockType := payloadTypeInputText

	if entry.rawRole == messageRoleAssistant {
		blockType = payloadTypeOutputText
	}

	return map[string]any{
		payloadFieldType:             blockType,
		payloadFieldText:             entry.content,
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
