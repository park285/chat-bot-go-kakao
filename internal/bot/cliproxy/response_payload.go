package cliproxy

import (
	"errors"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func (c *Client) buildResponseParams(req *CompletionRequest) responses.ResponseNewParams {
	model := c.defaultModel

	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	temperature := c.resolvedTemperature(model, req)

	params := responses.ResponseNewParams{
		Model:       model,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages)},
		Temperature: openai.Float(temperature),
	}

	if req.AllowWebSearch {
		params.ToolChoice = responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(responses.ToolChoiceOptionsAuto)}
		params.Tools = []responses.ToolUnionParam{{
			OfWebSearch: &responses.WebSearchToolParam{
				Type: responses.WebSearchToolTypeWebSearch,
			},
		}}
	}

	if req.ResponseFormat != nil {
		params.Text = responses.ResponseTextConfigParam{
			Format: responses.ResponseFormatTextConfigUnionParam{
				OfJSONSchema: &responses.ResponseFormatTextJSONSchemaConfigParam{
					Name:   strings.TrimSpace(req.ResponseFormat.Name),
					Schema: req.ResponseFormat.Schema,
					Strict: openai.Bool(req.ResponseFormat.Strict),
				},
			},
		}
	}

	// 요청별 오버라이드가 있으면 클라이언트 기본값 대신 사용한다.
	effort := c.reasoningEffort

	if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
		effort = override
	}

	if effort != "" {
		params.Reasoning = shared.ReasoningParam{Effort: effort}
	}

	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		params.PromptCacheKey = openai.String(cacheKey)
	}

	return params
}

func (c *Client) buildStreamRequestBody(req *CompletionRequest) ([]byte, error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	model := c.resolvedModel(req)
	temperature := c.resolvedTemperature(model, req)

	payload := map[string]any{
		"model":       model,
		"input":       convertRawMessages(nil),
		"temperature": temperature,
		"stream":      true,
	}

	if req != nil {
		payload["input"] = convertRawMessages(req.Messages)
	}

	c.applyStreamWebSearchPayload(payload, req)
	c.applyStreamResponseFormatPayload(payload, req)
	c.applyStreamReasoningPayload(payload, req)
	c.applyStreamCacheKeyPayload(payload, req)

	raw, err := jsonx.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal streaming payload: %w", err)
	}

	return raw, nil
}

func convertRawMessages(messages []Message) []map[string]any {
	out := make([]map[string]any, 0, len(messages))
	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		out = append(out, map[string]any{
			"role":    strings.ToLower(strings.TrimSpace(message.Role)),
			"content": content,
		})
	}

	return out
}

func (c *Client) applyStreamWebSearchPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || !req.AllowWebSearch {
		return
	}

	payload["tool_choice"] = "auto"
	payload["tools"] = []map[string]any{{"type": "web_search"}}
}

func (c *Client) applyStreamResponseFormatPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || req.ResponseFormat == nil {
		return
	}

	payload["text"] = map[string]any{
		"format": map[string]any{
			"type":   "json_schema",
			"name":   strings.TrimSpace(req.ResponseFormat.Name),
			"schema": req.ResponseFormat.Schema,
			"strict": req.ResponseFormat.Strict,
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

func convertMessages(messages []Message) responses.ResponseInputParam {
	result := make(responses.ResponseInputParam, 0, len(messages))
	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		result = append(result, responses.ResponseInputItemParamOfMessage(content, responseRole(message.Role)))
	}

	return result
}

func responseRole(role string) responses.EasyInputMessageRole {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case "assistant":
		return responses.EasyInputMessageRoleAssistant
	case "system":
		return responses.EasyInputMessageRoleSystem
	default:
		return responses.EasyInputMessageRoleUser
	}
}
