package cliproxy

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/shared"
)

func (c *Client) completeChatCompletions(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	if hasCompletionInputImages(req) && !c.provider.supportsChatCompletionImages() {
		return CompletionResult{}, errors.New("cliproxy image completion requires responses or deepseek provider")
	}

	params, buildErr := c.buildChatCompletionParams(req, false)
	if buildErr != nil {
		return CompletionResult{}, fmt.Errorf("build chat completion params: %w", buildErr)
	}

	resolvedModel := c.resolvedModel(req)

	breaker := c.breakerForRequest(req)
	if breaker == nil {
		completion, err := c.openai.Chat.Completions.New(ctx, params, completionRequestOptions(req)...)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create chat completion: %w", err)
		}

		output, err := validateCompletion(completionResultFromChatCompletion(completion, resolvedModel))
		if err != nil {
			return CompletionResult{}, fmt.Errorf("validate chat completion: %w", err)
		}

		return output, nil
	}

	output, err := breaker.execute(ctx, func() (CompletionResult, error) {
		completion, err := c.openai.Chat.Completions.New(ctx, params, completionRequestOptions(req)...)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create chat completion: %w", err)
		}

		output, err := validateCompletion(completionResultFromChatCompletion(completion, resolvedModel))
		if err != nil {
			return CompletionResult{}, fmt.Errorf("validate chat completion: %w", err)
		}

		return output, nil
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute chat completion breaker: %w", err)
	}

	return output, nil
}

func (c *Client) completeStreamChatCompletions(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if hasCompletionInputImages(req) && !c.provider.supportsChatCompletionImages() {
		return CompletionResult{}, errors.New("cliproxy image completion requires responses or deepseek provider")
	}

	params, buildErr := c.buildChatCompletionParams(req, true)
	if buildErr != nil {
		return CompletionResult{}, fmt.Errorf("build chat completion params: %w", buildErr)
	}

	resolvedModel := c.resolvedModel(req)

	breaker := c.breakerForRequest(req)
	if breaker == nil {
		output, err := c.runChatCompletionStream(ctx, &params, resolvedModel, onFirstToken)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("stream chat completion: %w", err)
		}

		return output, nil
	}

	output, err := breaker.execute(ctx, func() (CompletionResult, error) {
		return c.runChatCompletionStream(ctx, &params, resolvedModel, onFirstToken)
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute chat completion stream breaker: %w", err)
	}

	return output, nil
}

func (c *Client) buildChatCompletionParams(req *CompletionRequest, stream bool) (openai.ChatCompletionNewParams, error) {
	if c == nil {
		return openai.ChatCompletionNewParams{}, errors.New("cliproxy client is nil")
	}

	model := c.resolvedModel(req)
	temperature := fixedCompletionTemperature

	var (
		messages    []Message
		inputImages []ImageGenerationInputImage
	)

	if req != nil {
		adaptedMessages, err := adaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
		if err != nil {
			return openai.ChatCompletionNewParams{}, fmt.Errorf("adapt instruction messages: %w", err)
		}

		schemaMessages, err := promptSchemaMessages(c.provider, adaptedMessages, req)
		if err != nil {
			return openai.ChatCompletionNewParams{}, fmt.Errorf("build prompt schema messages: %w", err)
		}

		messages = schemaMessages
		inputImages = req.InputImages
	}

	params := openai.ChatCompletionNewParams{
		Messages:    convertChatMessages(messages, inputImages),
		Model:       model,
		Temperature: openai.Float(temperature),
	}

	if effort := c.resolveReasoningEffort(req); effort != "" {
		params.ReasoningEffort = effort
	}

	if req != nil && req.ResponseFormat != nil {
		responseFormat, err := c.chatCompletionResponseFormat(req.ResponseFormat)
		if err != nil {
			return openai.ChatCompletionNewParams{}, fmt.Errorf("build chat completion response format: %w", err)
		}

		params.ResponseFormat = responseFormat
	}

	if stream {
		params.StreamOptions = openai.ChatCompletionStreamOptionsParam{
			IncludeUsage: openai.Bool(true),
		}
	}

	c.logChatCompletionsUnsupportedFields(req)

	return params, nil
}

// chatCompletionResponseFormat은 provider가 지원하는 구조화 출력 형식 하나로 응답 형식을 만든다. Strict provider는
// json_schema를 쓰고, prompt-schema provider(DeepSeek)는 promptSchemaMessages가 스키마를 프롬프트에 실은 뒤
// json_object를 쓴다. 둘 다 아니면 형식을 낮춰 보내지 않고 전송 전에 ErrStructuredOutputsUnsupported로 거절한다
// (DEC-20260926-chatbotgo-rollout-flags-retirement).
func (c *Client) chatCompletionResponseFormat(format *ResponseFormat) (openai.ChatCompletionNewParamsResponseFormatUnion, error) {
	switch {
	case c.provider.supportsStrictStructuredOutputs():
		return openai.ChatCompletionNewParamsResponseFormatUnion{
			OfJSONSchema: &shared.ResponseFormatJSONSchemaParam{
				JSONSchema: shared.ResponseFormatJSONSchemaJSONSchemaParam{
					Name:   strings.TrimSpace(format.Name),
					Strict: openai.Bool(format.Strict),
					Schema: format.Schema,
				},
			},
		}, nil
	case c.provider.supportsPromptSchemaStructuredOutputs():
		jsonObject := shared.NewResponseFormatJSONObjectParam()

		return openai.ChatCompletionNewParamsResponseFormatUnion{OfJSONObject: &jsonObject}, nil
	default:
		return openai.ChatCompletionNewParamsResponseFormatUnion{}, fmt.Errorf("%w: provider %s", ErrStructuredOutputsUnsupported, c.provider)
	}
}

func chatCompletionMessage(rawRole, content string) openai.ChatCompletionMessageParamUnion {
	switch rawRole {
	case messageRoleAssistant:
		return openai.ChatCompletionMessageParamUnion{
			OfAssistant: &openai.ChatCompletionAssistantMessageParam{
				Content: openai.ChatCompletionAssistantMessageParamContentUnion{
					OfString: openai.String(content),
				},
			},
		}
	case messageRoleSystem:
		return openai.ChatCompletionMessageParamUnion{
			OfSystem: &openai.ChatCompletionSystemMessageParam{
				Content: openai.ChatCompletionSystemMessageParamContentUnion{
					OfString: openai.String(content),
				},
			},
		}
	default:
		return openai.ChatCompletionMessageParamUnion{
			OfUser: &openai.ChatCompletionUserMessageParam{
				Content: openai.ChatCompletionUserMessageParamContentUnion{
					OfString: openai.String(content),
				},
			},
		}
	}
}

func hasCompletionInputImages(req *CompletionRequest) bool {
	return req != nil && len(req.InputImages) > 0
}

func (c *Client) runChatCompletionStream(ctx context.Context, params *openai.ChatCompletionNewParams, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if c == nil || c.streamOpenai == nil {
		return CompletionResult{}, errors.New("chat completion streaming client unavailable")
	}

	stream := c.streamOpenai.Chat.Completions.NewStreaming(ctx, *params)

	defer func() {
		if closeErr := stream.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("chat_completion_stream_close_failed", slog.Any("error", closeErr))
		}
	}()

	acc := openai.ChatCompletionAccumulator{}
	notified := false

	for stream.Next() {
		chunk := stream.Current()
		if !acc.AddChunk(chunk) {
			return CompletionResult{}, errors.New("accumulate chat completion chunk")
		}

		if !notified && chatCompletionChunkHasVisibleDelta(&chunk) && onFirstToken != nil {
			onFirstToken()

			notified = true
		}
	}

	if err := stream.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("stream chat completion: %w", err)
	}

	output, err := validateCompletion(completionResultFromChatCompletion(&acc.ChatCompletion, requestedModel))
	if err != nil {
		return CompletionResult{}, fmt.Errorf("validate chat completion stream: %w", err)
	}

	return output, nil
}

func chatCompletionChunkHasVisibleDelta(chunk *openai.ChatCompletionChunk) bool {
	if chunk == nil {
		return false
	}

	for i := range chunk.Choices {
		if chunk.Choices[i].Delta.Content != "" || chunk.Choices[i].Delta.Refusal != "" {
			return true
		}
	}

	return false
}

func (c *Client) resolveReasoningEffort(req *CompletionRequest) shared.ReasoningEffort {
	effort := c.reasoningEffort

	if req != nil {
		if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
			effort = override
		}
	}

	return effort
}

func (c *Client) logChatCompletionsUnsupportedFields(req *CompletionRequest) {
	if c == nil || c.logger == nil || req == nil {
		return
	}

	if req.AllowWebSearch {
		c.logger.Debug("cliproxy_chat_completions_web_search_ignored",
			slog.String("provider", string(c.provider)))
	}

	if strings.TrimSpace(req.CacheKey) != "" {
		c.logger.Debug("cliproxy_chat_completions_cache_key_ignored",
			slog.String("provider", string(c.provider)))
	}
}

func completionResultFromChatCompletion(completion *openai.ChatCompletion, requestedModel string) CompletionResult {
	if completion == nil {
		return CompletionResult{Model: strings.TrimSpace(requestedModel)}
	}

	model := strings.TrimSpace(completion.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return CompletionResult{
		Text:  extractChatCompletionText(completion.Choices),
		Usage: tokenUsageFromChatCompletion(&completion.Usage),
		Model: model,
	}
}

func extractChatCompletionText(choices []openai.ChatCompletionChoice) string {
	for i := range choices {
		if text := strings.TrimSpace(choices[i].Message.Content); text != "" {
			return text
		}
	}

	return ""
}

func tokenUsageFromChatCompletion(usage *openai.CompletionUsage) TokenUsage {
	if usage == nil {
		return TokenUsage{}
	}

	out := TokenUsage{
		InputTokens:     int(usage.PromptTokens),
		OutputTokens:    int(usage.CompletionTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.PromptTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.CompletionTokensDetails.ReasoningTokens),
	}

	applyCompatChatCompletionUsage(&out, usage)

	return out
}

func applyCompatChatCompletionUsage(out *TokenUsage, usage *openai.CompletionUsage) {
	if out == nil || usage == nil {
		return
	}

	raw := strings.TrimSpace(usage.RawJSON())
	if raw == "" {
		return
	}

	var compat struct {
		CachedTokens int `json:"cached_tokens"`
	}

	if err := jsonv2.Unmarshal([]byte(raw), &compat); err != nil {
		return
	}

	if out.CachedInput == 0 && compat.CachedTokens > 0 {
		out.CachedInput = compat.CachedTokens
	}
}
