package cliproxy

import (
	"encoding/base64"
	"errors"
	"fmt"
	"net/http"
	"slices"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"
	json "github.com/park285/shared-go/pkg/json"
)

func (c *Client) buildResponseParams(req *CompletionRequest) responses.ResponseNewParams {
	model := c.defaultModel

	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	temperature := c.resolvedTemperature(model, req)

	params := responses.ResponseNewParams{
		Model:       model,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages, req.InputImages...)},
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
		payload["input"] = convertRawMessages(req.Messages, req.InputImages...)
	}

	c.applyStreamWebSearchPayload(payload, req)
	c.applyStreamResponseFormatPayload(payload, req)
	c.applyStreamReasoningPayload(payload, req)
	c.applyStreamCacheKeyPayload(payload, req)

	raw, err := json.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal streaming payload: %w", err)
	}

	return raw, nil
}

func convertRawMessages(messages []Message, inputImages ...ImageGenerationInputImage) []map[string]any {
	out := make([]map[string]any, 0, len(messages))
	lastUserIndex := lastUserMessageIndex(messages)
	attachedImages := false

	for i, message := range messages {
		input := rawMessageInput(message, i == lastUserIndex, inputImages)
		if !input.ok {
			continue
		}

		attachedImages = attachedImages || input.imagesAttached

		out = append(out, input.item)
	}

	if len(inputImages) > 0 && !attachedImages {
		if item, ok := rawImageOnlyMessage(inputImages); ok {
			out = append(out, item)
		}
	}

	return out
}

type rawMessageInputResult struct {
	item           map[string]any
	imagesAttached bool
	ok             bool
}

func rawMessageInput(message Message, attachImages bool, inputImages []ImageGenerationInputImage) rawMessageInputResult {
	content := strings.TrimSpace(message.Content)
	if content == "" {
		return rawMessageInputResult{}
	}

	role := rawMessageRole(message.Role)

	if attachImages {
		items, attachedImages := rawInputContentWithImages(content, inputImages)
		if attachedImages {
			return rawMessageInputResult{
				item:           map[string]any{"role": role, "content": items},
				imagesAttached: true,
				ok:             true,
			}
		}
	}

	return rawMessageInputResult{
		item: map[string]any{"role": role, "content": content},
		ok:   true,
	}
}

func rawMessageRole(role string) string {
	normalized := strings.ToLower(strings.TrimSpace(role))
	if normalized == "" {
		return messageRoleUser
	}

	return normalized
}

func rawInputContentWithImages(content string, inputImages []ImageGenerationInputImage) ([]map[string]any, bool) {
	items := []map[string]any{{
		payloadFieldType: "input_text",
		"text":           content,
	}}
	attachedImages := false

	for _, inputImage := range inputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			items = append(items, item)
			attachedImages = true
		}
	}

	return items, attachedImages
}

func rawImageOnlyMessage(inputImages []ImageGenerationInputImage) (map[string]any, bool) {
	items := make([]map[string]any, 0, len(inputImages))

	for _, inputImage := range inputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			items = append(items, item)
		}
	}

	if len(items) == 0 {
		return nil, false
	}

	return map[string]any{"role": messageRoleUser, "content": items}, true
}

func (c *Client) applyStreamWebSearchPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || !req.AllowWebSearch {
		return
	}

	payload["tool_choice"] = "auto"
	payload["tools"] = []map[string]any{{payloadFieldType: "web_search"}}
}

func (c *Client) applyStreamResponseFormatPayload(payload map[string]any, req *CompletionRequest) {
	if req == nil || req.ResponseFormat == nil {
		return
	}

	payload["text"] = map[string]any{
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

func convertMessages(messages []Message, inputImages ...ImageGenerationInputImage) responses.ResponseInputParam {
	result := make(responses.ResponseInputParam, 0, len(messages))
	lastUserIndex := lastUserMessageIndex(messages)
	attachedImages := false

	for i, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		role := responseRole(message.Role)

		if i == lastUserIndex && len(inputImages) > 0 {
			item, ok := responseMessageWithImages(content, role, inputImages)
			if ok {
				result = append(result, item)
				attachedImages = true

				continue
			}
		}

		result = append(result, responses.ResponseInputItemParamOfMessage(content, role))
	}

	if len(inputImages) > 0 && !attachedImages {
		item, ok := responseMessageWithImages("", responses.EasyInputMessageRoleUser, inputImages)
		if ok {
			result = append(result, item)
		}
	}

	return result
}

func lastUserMessageIndex(messages []Message) int {
	for i, message := range slices.Backward(messages) {
		if strings.TrimSpace(message.Content) == "" {
			continue
		}

		if responseRole(message.Role) == responses.EasyInputMessageRoleUser {
			return i
		}
	}

	return -1
}

func responseMessageWithImages(content string, role responses.EasyInputMessageRole, inputImages []ImageGenerationInputImage) (responses.ResponseInputItemUnionParam, bool) {
	items := make(responses.ResponseInputMessageContentListParam, 0, len(inputImages)+1)

	if trimmed := strings.TrimSpace(content); trimmed != "" {
		items = append(items, responses.ResponseInputContentParamOfInputText(trimmed))
	}

	for _, inputImage := range inputImages {
		item, ok := responseInputImageContent(&inputImage)
		if ok {
			items = append(items, item)
		}
	}

	if len(items) == 0 {
		return responses.ResponseInputItemUnionParam{}, false
	}

	return responses.ResponseInputItemParamOfMessage(items, role), true
}

func responseInputImageContent(input *ImageGenerationInputImage) (responses.ResponseInputContentUnionParam, bool) {
	if input == nil {
		return responses.ResponseInputContentUnionParam{}, false
	}

	detail := responses.ResponseInputImageDetail(strings.TrimSpace(input.Detail))
	if detail == "" {
		detail = responses.ResponseInputImageDetailAuto
	}

	item := responses.ResponseInputContentParamOfInputImage(detail)

	if fileID := strings.TrimSpace(input.FileID); fileID != "" {
		item.OfInputImage.FileID = openai.String(fileID)

		return item, true
	}

	if imageURL := strings.TrimSpace(input.URL); imageURL != "" {
		item.OfInputImage.ImageURL = openai.String(imageURL)

		return item, true
	}

	if len(input.Data) == 0 {
		return responses.ResponseInputContentUnionParam{}, false
	}

	mimeType := strings.TrimSpace(input.MIMEType)
	if mimeType == "" {
		mimeType = http.DetectContentType(input.Data)
	}

	item.OfInputImage.ImageURL = openai.String("data:" + mimeType + ";base64," + base64.StdEncoding.EncodeToString(input.Data))

	return item, true
}

func responseRole(role string) responses.EasyInputMessageRole {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case "assistant":
		return responses.EasyInputMessageRoleAssistant
	case messageRoleSystem:
		return responses.EasyInputMessageRoleSystem
	default:
		return responses.EasyInputMessageRoleUser
	}
}
