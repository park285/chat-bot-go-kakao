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
