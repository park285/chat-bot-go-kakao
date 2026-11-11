package openaicompat

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/packages/ssestream"
	"github.com/openai/openai-go/v3/shared"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) completeChatCompletions(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	params, buildErr := c.buildChatCompletionParams(req)
	if buildErr != nil {
		return ai.CompletionResult{}, fmt.Errorf("build chat completion params: %w", buildErr)
	}

	resolvedModel := c.resolvedModel(req)

	breaker := c.currentBreaker()
	if breaker == nil {
		output, err := c.runChatCompletionStream(ctx, req, &params, resolvedModel)
		if err != nil {
			return ai.CompletionResult{}, fmt.Errorf("stream chat completion: %w", err)
		}

		return output, nil
	}

	output, err := breaker.execute(ctx, func() (ai.CompletionResult, error) {
		return c.runChatCompletionStream(ctx, req, &params, resolvedModel)
	})
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("execute chat completion stream breaker: %w", err)
	}

	return output, nil
}

func (c *Client) buildChatCompletionParams(req *ai.CompletionRequest) (openai.ChatCompletionNewParams, error) {
	if c == nil {
		return openai.ChatCompletionNewParams{}, errors.New("openaicompat client is nil")
	}

	model := c.resolvedModel(req)
	temperature := fixedCompletionTemperature

	var (
		messages    []ai.Message
		inputImages []ai.ImageGenerationInputImage
	)

	if req != nil {
		adaptedMessages, err := ai.AdaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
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
		jsonObject := shared.NewResponseFormatJSONObjectParam()

		params.ResponseFormat = openai.ChatCompletionNewParamsResponseFormatUnion{OfJSONObject: &jsonObject}
	}

	params.StreamOptions = openai.ChatCompletionStreamOptionsParam{
		IncludeUsage: openai.Bool(true),
	}

	c.logChatCompletionsUnsupportedFields(req)

	return params, nil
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

func (c *Client) runChatCompletionStream(ctx context.Context, req *ai.CompletionRequest, params *openai.ChatCompletionNewParams, requestedModel string) (ai.CompletionResult, error) {
	if c == nil || c.openai == nil {
		return ai.CompletionResult{}, errors.New("chat completion streaming client unavailable")
	}

	stream := c.openai.Chat.Completions.NewStreaming(ctx, *params)

	// SDK는 첫 요청 실패를 Next 전에 Err로 드러내므로 본문 수신 전에만 재전송한다.
	for retry := 0; stream.Err() != nil; retry++ {
		startErr := stream.Err()
		c.closeChatCompletionStream(stream)

		if err := c.awaitCompletionRetry(ctx, req, retry, startErr); err != nil {
			return ai.CompletionResult{}, fmt.Errorf("start chat completion stream: %w", sanitizeCompletionError("chat completion streaming", err))
		}

		stream = c.openai.Chat.Completions.NewStreaming(ctx, *params)
	}

	defer c.closeChatCompletionStream(stream)

	acc := openai.ChatCompletionAccumulator{}

	for stream.Next() {
		chunk := stream.Current()
		if !acc.AddChunk(chunk) {
			return ai.CompletionResult{}, errors.New("accumulate chat completion chunk")
		}
	}

	if err := stream.Err(); err != nil {
		return ai.CompletionResult{}, fmt.Errorf("stream chat completion: %w", sanitizeCompletionError("chat completion streaming", err))
	}

	completion := completionResultFromChatCompletion(&acc.ChatCompletion, requestedModel)

	output, err := validateCompletion(completion)
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("validate chat completion stream: %w", err)
	}

	return output, nil
}

func (c *Client) closeChatCompletionStream(stream *ssestream.Stream[openai.ChatCompletionChunk]) {
	if closeErr := stream.Close(); closeErr != nil && c.logger != nil {
		c.logger.Warn("chat_completion_stream_close_failed", slog.Any("error", closeErr))
	}
}

func (c *Client) resolveReasoningEffort(req *ai.CompletionRequest) shared.ReasoningEffort {
	effort := c.reasoningEffort

	if req != nil {
		override := strings.TrimSpace(req.ReasoningEffort)
		if override == ai.ReasoningEffortLowest {
			return lowestReasoningEffort(c.resolvedModel(req))
		}

		if override != "" {
			effort = shared.ReasoningEffort(override)
		}
	}

	return effort
}

func lowestReasoningEffort(model string) shared.ReasoningEffort {
	// gpt-6.1-sol은 none을 지원하지 않는다.
	if model == "gpt-6.1-sol" {
		return shared.ReasoningEffortLow
	}

	return shared.ReasoningEffortNone
}

func (c *Client) logChatCompletionsUnsupportedFields(req *ai.CompletionRequest) {
	if c == nil || c.logger == nil || req == nil {
		return
	}

	if req.AllowWebSearch {
		c.logger.Debug("openaicompat_chat_completions_web_search_ignored",
			slog.String("provider", string(c.provider)))
	}

	if strings.TrimSpace(req.CacheKey) != "" {
		c.logger.Debug("openaicompat_chat_completions_cache_key_ignored",
			slog.String("provider", string(c.provider)))
	}
}

func completionResultFromChatCompletion(completion *openai.ChatCompletion, requestedModel string) ai.CompletionResult {
	if completion == nil {
		return ai.CompletionResult{Model: strings.TrimSpace(requestedModel)}
	}

	model := strings.TrimSpace(completion.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return ai.CompletionResult{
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

func tokenUsageFromChatCompletion(usage *openai.CompletionUsage) ai.TokenUsage {
	if usage == nil {
		return ai.TokenUsage{}
	}

	out := ai.TokenUsage{
		InputTokens:     int(usage.PromptTokens),
		OutputTokens:    int(usage.CompletionTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.PromptTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.CompletionTokensDetails.ReasoningTokens),
	}

	return out
}
