package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) buildStreamRequestBody(req *ai.CompletionRequest) ([]byte, error) {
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

func (c *Client) buildInputTokenRequestBody(req *ai.CompletionRequest) ([]byte, error) {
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

func (c *Client) buildResponseRequestPayload(req *ai.CompletionRequest, mode responsePayloadMode) (map[string]any, error) {
	if c == nil {
		return nil, errors.New("openaicompat client is nil")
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

func lastUserMessageIndex(messages []ai.Message) int {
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
