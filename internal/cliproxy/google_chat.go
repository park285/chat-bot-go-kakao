package cliproxy

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/packages/ssestream"
	"github.com/openai/openai-go/v3/shared"
)

func (c *Client) completeChatCompletions(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	if hasCompletionInputImages(req) && !c.provider.supportsChatCompletionImages() {
		return CompletionResult{}, errors.New("cliproxy image completion requires responses or deepseek provider")
	}

	params, buildErr := c.buildChatCompletionParams(req)
	if buildErr != nil {
		return CompletionResult{}, fmt.Errorf("build chat completion params: %w", buildErr)
	}

	resolvedModel := c.resolvedModel(req)

	breaker := c.breakerForRequest(req)
	if breaker == nil {
		output, err := c.runChatCompletionStream(ctx, req, &params, resolvedModel)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("stream chat completion: %w", err)
		}

		return output, nil
	}

	output, err := breaker.execute(ctx, func() (CompletionResult, error) {
		return c.runChatCompletionStream(ctx, req, &params, resolvedModel)
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute chat completion stream breaker: %w", err)
	}

	return output, nil
}

func (c *Client) buildChatCompletionParams(req *CompletionRequest) (openai.ChatCompletionNewParams, error) {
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

	params.StreamOptions = openai.ChatCompletionStreamOptionsParam{
		IncludeUsage: openai.Bool(true),
	}

	c.logChatCompletionsUnsupportedFields(req)

	return params, nil
}

// chatCompletionResponseFormat은 strict provider에 json_schema를, prompt-schema provider에
// 스키마를 담은 메시지와 json_object를 사용한다. 둘 다 아니면 전송 전에 ErrStructuredOutputsUnsupported를 반환한다.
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

func (c *Client) runChatCompletionStream(ctx context.Context, req *CompletionRequest, params *openai.ChatCompletionNewParams, requestedModel string) (CompletionResult, error) {
	if c == nil || c.openai == nil {
		return CompletionResult{}, errors.New("chat completion streaming client unavailable")
	}

	stream := c.openai.Chat.Completions.NewStreaming(ctx, *params)

	// SDK는 첫 요청 실패를 Next 전에 Err로 드러내므로 본문 수신 전에만 재전송한다.
	for retry := 0; stream.Err() != nil; retry++ {
		startErr := stream.Err()
		c.closeChatCompletionStream(stream)

		if err := c.awaitCompletionRetry(ctx, req, retry, startErr); err != nil {
			return CompletionResult{}, fmt.Errorf("start chat completion stream: %w", sanitizeCompletionError("chat completion streaming", err))
		}

		stream = c.openai.Chat.Completions.NewStreaming(ctx, *params)
	}

	defer c.closeChatCompletionStream(stream)

	acc := openai.ChatCompletionAccumulator{}

	// accumulator는 표준 usage 필드만 합산하므로 Moonshot의 최상위 cached_tokens를 읽을 usage chunk 원문을 따로 둔다.
	var rawUsage openai.CompletionUsage

	for stream.Next() {
		chunk := stream.Current()
		if !acc.AddChunk(chunk) {
			return CompletionResult{}, errors.New("accumulate chat completion chunk")
		}

		if chunk.JSON.Usage.Valid() {
			rawUsage = chunk.Usage
		}
	}

	if err := stream.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("stream chat completion: %w", sanitizeCompletionError("chat completion streaming", err))
	}

	completion := completionResultFromChatCompletion(&acc.ChatCompletion, requestedModel)
	applyCompatChatCompletionUsage(&completion.Usage, &rawUsage)

	output, err := validateCompletion(completion)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("validate chat completion stream: %w", err)
	}

	return output, nil
}

func (c *Client) closeChatCompletionStream(stream *ssestream.Stream[openai.ChatCompletionChunk]) {
	if closeErr := stream.Close(); closeErr != nil && c.logger != nil {
		c.logger.Warn("chat_completion_stream_close_failed", slog.Any("error", closeErr))
	}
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
