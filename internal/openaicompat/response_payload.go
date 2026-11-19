package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	"github.com/park285/shared-go/openai/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) buildStreamRequestBody(req *ai.CompletionRequest) ([]byte, error) {
	payload, err := c.buildResponseRequestPayload(req, responsePayloadStream)
	if err != nil {
		return nil, fmt.Errorf("build response request payload: %w", err)
	}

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
	cacheable := mode == responsePayloadStream && modelSupportsExplicitPromptCache(model)

	input := convertRawMessages(nil)

	if mode == responsePayloadInputTokens {
		input = convertRawInputTokenMessages(nil)
	}

	payload := map[string]any{
		"model": model,
		"input": input,
	}

	if mode == responsePayloadStream {
		payload["temperature"] = fixedCompletionTemperature
		payload["stream"] = true
	}

	if req != nil {
		adaptedMessages, err := ai.AdaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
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
