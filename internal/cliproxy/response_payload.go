package cliproxy

import (
	"encoding/base64"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"net/http"
	"slices"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"
	"github.com/openai/openai-go/v3/shared/constant"
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"
)

func applyWebSearchParams(params *responses.ResponseNewParams, req *CompletionRequest) {
	if !req.AllowWebSearch {
		return
	}

	toolChoice := responses.ToolChoiceOptionsAuto

	if req.RequireWebSearch {
		toolChoice = responses.ToolChoiceOptionsRequired
	}

	params.ToolChoice = responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(toolChoice)}
	params.Tools = []responses.ToolUnionParam{{
		OfWebSearch: &responses.WebSearchToolParam{
			Type: responses.WebSearchToolTypeWebSearch,
		},
	}}
	params.ParallelToolCalls = openai.Bool(false)
}

func (c *Client) buildResponseParams(req *CompletionRequest) (responses.ResponseNewParams, error) {
	if c == nil {
		return responses.ResponseNewParams{}, errors.New("cliproxy client is nil")
	}

	if req == nil {
		req = &CompletionRequest{}
	}

	model := c.defaultModel

	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	temperature := fixedCompletionTemperature

	adaptedMessages, err := adaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
	if err != nil {
		return responses.ResponseNewParams{}, fmt.Errorf("adapt instruction messages: %w", err)
	}

	cacheable := modelSupportsExplicitPromptCache(model)
	params := responses.ResponseNewParams{
		Model:       model,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertCacheAwareMessages(adaptedMessages, cacheable, req.InputImages...)},
		Temperature: openai.Float(temperature),
	}

	if cacheable {
		params.PromptCacheOptions = responses.ResponseNewParamsPromptCacheOptions{Mode: "explicit"}
	}

	applyWebSearchParams(&params, req)

	if req.MaxToolCalls > 0 {
		params.MaxToolCalls = openai.Int(int64(req.MaxToolCalls))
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

	return params, nil
}

func (c *Client) buildStreamRequestBody(req *CompletionRequest) ([]byte, error) {
	payload, err := c.buildResponseRequestPayload(req, responsePayloadStream)
	if err != nil {
		return nil, fmt.Errorf("build response request payload: %w", err)
	}

	// 2026-09-07 API 실측: json/v2의 비결정적 map 순서가 text.format 스키마를 바꿔 연속 요청도 캐시 미스가 났다.
	// 스키마를 포함한 캐시 prefix가 매번 같도록 반드시 결정적으로 직렬화한다.
	raw, err := jsonv2.Marshal(payload, jsonv2.Deterministic(true))
	if err != nil {
		return nil, fmt.Errorf("marshal streaming payload: %w", err)
	}

	return raw, nil
}

func (c *Client) buildInputTokenRequestBody(req *CompletionRequest) ([]byte, error) {
	payload, err := c.buildResponseRequestPayload(req, responsePayloadInputTokens)
	if err != nil {
		return nil, fmt.Errorf("build response input token request payload: %w", err)
	}

	// 생성과 같은 결정적 직렬화를 유지해야 사전 계산도 동일한 스키마 순서의 입력을 계산한다.
	raw, err := jsonv2.Marshal(payload, jsonv2.Deterministic(true))
	if err != nil {
		return nil, fmt.Errorf("marshal input token payload: %w", err)
	}

	return raw, nil
}

type responsePayloadMode uint8

const (
	responsePayloadStream responsePayloadMode = iota
	responsePayloadInputTokens
)

func (c *Client) buildResponseRequestPayload(req *CompletionRequest, mode responsePayloadMode) (map[string]any, error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	model := c.resolvedModel(req)
	// input_tokens 엔드포인트는 캐시 필드를 계약에 두지 않고 토큰 수도 캐시와 무관하므로 stream만 켠다.
	cacheable := mode == responsePayloadStream && modelSupportsExplicitPromptCache(model)

	input := convertRawMessages(nil)

	if mode == responsePayloadInputTokens {
		input = convertRawInputTokenMessages(nil)
	}

	payload := map[string]any{
		"model": model,
		"input": input,
	}

	// temperature와 stream은 /responses 전용이다. input_tokens 계약에는 없어 400 unknown_parameter로 거부된다.
	if mode == responsePayloadStream {
		payload["temperature"] = fixedCompletionTemperature
		payload["stream"] = true
	}

	if req != nil {
		adaptedMessages, err := adaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
		if err != nil {
			return nil, fmt.Errorf("adapt instruction messages: %w", err)
		}

		if mode == responsePayloadInputTokens {
			payload["input"] = convertRawInputTokenMessages(adaptedMessages, req.InputImages...)
		} else {
			payload["input"] = convertRawCacheAwareMessages(adaptedMessages, cacheable, req.InputImages)
		}
	}

	c.applyStreamWebSearchPayload(payload, req, mode)
	c.applyStreamResponseFormatPayload(payload, req)
	c.applyStreamReasoningPayload(payload, req)

	// prompt_cache_key도 input_tokens 계약 밖이다.
	if mode == responsePayloadStream {
		c.applyStreamCacheKeyPayload(payload, req)
	}

	c.applyStreamPromptCacheOptionsPayload(payload, cacheable)

	return payload, nil
}

func convertMessages(messages []Message, inputImages ...ImageGenerationInputImage) responses.ResponseInputParam {
	return convertCacheAwareMessages(messages, false, inputImages...)
}

func convertCacheAwareMessages(messages []Message, cacheable bool, inputImages ...ImageGenerationInputImage) responses.ResponseInputParam {
	ir := buildCacheAwareMessageIR(messages, cacheable, inputImages)
	result := make(responses.ResponseInputParam, 0, len(ir))
	attachedImages := false

	for _, entry := range ir {
		role := openaipreset.CompletionRole(entry.rawRole)

		if entry.attachImages {
			item, ok := responseMessageWithImages(entry.content, role, entry.cacheBreakpoint, inputImages)
			if ok {
				result = append(result, item)
				attachedImages = true

				continue
			}
		}

		if entry.cacheBreakpoint {
			result = append(result, responseCacheBreakpointMessage(entry.content, role))

			continue
		}

		result = append(result, responses.ResponseInputItemParamOfMessage(entry.content, role))
	}

	if len(inputImages) > 0 && !attachedImages {
		item, ok := responseMessageWithImages("", responses.EasyInputMessageRoleUser, false, inputImages)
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

		if openaipreset.CompletionRole(message.Role) == responses.EasyInputMessageRoleUser {
			return i
		}
	}

	return -1
}

func responseCacheBreakpointMessage(content string, role responses.EasyInputMessageRole) responses.ResponseInputItemUnionParam {
	return responses.ResponseInputItemUnionParam{
		OfMessage: &responses.EasyInputMessageParam{
			Role: role,
			Content: responses.EasyInputMessageContentUnionParam{
				OfInputItemContentList: responses.ResponseInputMessageContentListParam{
					responses.ResponseInputContentUnionParam{
						OfInputText: &responses.ResponseInputTextParam{
							Text:                  content,
							PromptCacheBreakpoint: responses.ResponseInputTextPromptCacheBreakpointParam{Mode: constant.ValueOf[constant.Explicit]()},
						},
					},
				},
			},
		},
	}
}

func responseMessageWithImages(content string, role responses.EasyInputMessageRole, cacheBreakpoint bool, inputImages []ImageGenerationInputImage) (responses.ResponseInputItemUnionParam, bool) {
	items := make(responses.ResponseInputMessageContentListParam, 0, len(inputImages)+1)

	if trimmed := strings.TrimSpace(content); trimmed != "" {
		textItem := responses.ResponseInputContentParamOfInputText(trimmed)

		if cacheBreakpoint {
			textItem.OfInputText.PromptCacheBreakpoint = responses.ResponseInputTextPromptCacheBreakpointParam{Mode: constant.ValueOf[constant.Explicit]()}
		}

		items = append(items, textItem)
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
