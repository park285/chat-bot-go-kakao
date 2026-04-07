package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/shared"
)

func (c *Client) completeGoogleChat(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	params := c.buildGoogleChatCompletionParams(req, false)
	resolvedModel := c.resolvedModel(req)

	if c.breaker == nil {
		completion, err := c.openai.Chat.Completions.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create google chat completion: %w", err)
		}

		return completionResultFromChatCompletion(completion, resolvedModel), nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		completion, err := c.openai.Chat.Completions.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create google chat completion: %w", err)
		}

		return completionResultFromChatCompletion(completion, resolvedModel), nil
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute google chat completion breaker: %w", err)
	}

	return output, nil
}

func (c *Client) completeStreamGoogleChat(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	params := c.buildGoogleChatCompletionParams(req, true)
	resolvedModel := c.resolvedModel(req)

	if c.breaker == nil {
		output, err := c.runGoogleChatStream(ctx, &params, resolvedModel, onFirstToken)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("stream google chat completion: %w", err)
		}

		return output, nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		return c.runGoogleChatStream(ctx, &params, resolvedModel, onFirstToken)
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute google chat stream breaker: %w", err)
	}

	return output, nil
}

func (c *Client) buildGoogleChatCompletionParams(req *CompletionRequest, stream bool) openai.ChatCompletionNewParams {
	model := c.resolvedModel(req)
	temperature := c.temperature

	if req != nil && req.Temperature != nil {
		temperature = *req.Temperature
	}

	params := openai.ChatCompletionNewParams{
		Messages:    convertChatMessages(req),
		Model:       model,
		Temperature: openai.Float(temperature),
	}

	if effort := c.resolveReasoningEffort(req); effort != "" {
		params.ReasoningEffort = effort
	}

	if req != nil && req.ResponseFormat != nil {
		params.ResponseFormat = openai.ChatCompletionNewParamsResponseFormatUnion{
			OfJSONSchema: &shared.ResponseFormatJSONSchemaParam{
				JSONSchema: shared.ResponseFormatJSONSchemaJSONSchemaParam{
					Name:   strings.TrimSpace(req.ResponseFormat.Name),
					Strict: openai.Bool(req.ResponseFormat.Strict),
					Schema: req.ResponseFormat.Schema,
				},
			},
		}
	}

	if stream {
		params.StreamOptions = openai.ChatCompletionStreamOptionsParam{
			IncludeUsage: openai.Bool(true),
		}
	}

	c.logGoogleUnsupportedFields(req)

	return params
}

func convertChatMessages(req *CompletionRequest) []openai.ChatCompletionMessageParamUnion {
	if req == nil {
		return nil
	}

	result := make([]openai.ChatCompletionMessageParamUnion, 0, len(req.Messages))

	for _, message := range req.Messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		switch strings.ToLower(strings.TrimSpace(message.Role)) {
		case "assistant":
			result = append(result, openai.ChatCompletionMessageParamUnion{
				OfAssistant: &openai.ChatCompletionAssistantMessageParam{
					Content: openai.ChatCompletionAssistantMessageParamContentUnion{
						OfString: openai.String(content),
					},
				},
			})
		case "system":
			result = append(result, openai.ChatCompletionMessageParamUnion{
				OfSystem: &openai.ChatCompletionSystemMessageParam{
					Content: openai.ChatCompletionSystemMessageParamContentUnion{
						OfString: openai.String(content),
					},
				},
			})
		default:
			result = append(result, openai.ChatCompletionMessageParamUnion{
				OfUser: &openai.ChatCompletionUserMessageParam{
					Content: openai.ChatCompletionUserMessageParamContentUnion{
						OfString: openai.String(content),
					},
				},
			})
		}
	}

	return result
}

func (c *Client) runGoogleChatStream(ctx context.Context, params *openai.ChatCompletionNewParams, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if c == nil || c.streamOpenai == nil {
		return CompletionResult{}, errors.New("google chat streaming client unavailable")
	}

	stream := c.streamOpenai.Chat.Completions.NewStreaming(ctx, *params)

	defer func() { _ = stream.Close() }() //nolint:errcheck // 스트림 종료 에러는 무시해도 안전하다.

	acc := openai.ChatCompletionAccumulator{}
	notified := false

	for stream.Next() {
		chunk := stream.Current()
		if !acc.AddChunk(chunk) {
			return CompletionResult{}, errors.New("accumulate google chat completion chunk")
		}

		if !notified && googleChunkHasVisibleDelta(&chunk) && onFirstToken != nil {
			onFirstToken()

			notified = true
		}
	}

	if err := stream.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("stream google chat completion: %w", err)
	}

	return completionResultFromChatCompletion(&acc.ChatCompletion, requestedModel), nil
}

func googleChunkHasVisibleDelta(chunk *openai.ChatCompletionChunk) bool {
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

func (c *Client) logGoogleUnsupportedFields(req *CompletionRequest) {
	if c == nil || c.logger == nil || req == nil {
		return
	}

	if req.AllowWebSearch {
		c.logger.Debug("cliproxy_google_chat_web_search_ignored")
	}

	if strings.TrimSpace(req.CacheKey) != "" {
		c.logger.Debug("cliproxy_google_chat_cache_key_ignored")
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

	return TokenUsage{
		InputTokens:     int(usage.PromptTokens),
		OutputTokens:    int(usage.CompletionTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.PromptTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.CompletionTokensDetails.ReasoningTokens),
	}
}
