package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	sharedllm "github.com/park285/shared-go/pkg/llm"
	"github.com/park285/shared-go/pkg/llm/openaipreset"
)

func newResponsesPreset(baseURL, apiKey, defaultModel string, httpClient *http.Client, p provider) *openaipreset.Client {
	if p != providerOpenAIResponses {
		return nil
	}

	client, err := openaipreset.New(baseURL, apiKey, defaultModel,
		openaipreset.WithHTTPClient(httpClient),
		openaipreset.WithAllowChatCompletionsFallback(false),
	)
	if err != nil {
		return nil
	}

	return client
}

func (c *Client) completeOpenAIResponsesWithPreset(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	if c == nil {
		return CompletionResult{}, errors.New("cliproxy client is nil")
	}

	if c.responsesPreset == nil {
		return CompletionResult{}, errors.New("cliproxy responses preset unavailable")
	}

	presetReq := c.presetCompletionRequest(req)
	run := func() (CompletionResult, error) {
		response, err := c.responsesPreset.Complete(ctx, presetReq)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		output, err := validateCompletion(completionResultFromPreset(response))
		if err != nil {
			return CompletionResult{}, fmt.Errorf("validate completion response: %w", err)
		}

		return output, nil
	}

	breaker := c.breakerForRequest(req)
	if breaker == nil {
		output, err := run()
		if err != nil {
			return CompletionResult{}, fmt.Errorf("run completion response: %w", err)
		}

		return output, nil
	}

	output, err := executeWithBreaker(ctx, breaker, run)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute completion breaker: %w", err)
	}

	return output, nil
}

func (c *Client) completeOpenAIResponsesDirect(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	resolvedModel := c.resolvedModel(req)

	params, buildErr := c.buildResponseParams(req)
	if buildErr != nil {
		return CompletionResult{}, fmt.Errorf("build local completion params: %w", buildErr)
	}

	run := func() (CompletionResult, error) {
		response, err := c.openai.Responses.New(ctx, params, completionRequestOptions(req)...)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		completion := completionResultFromPreset(openaipreset.CompletionFromResponse(response, resolvedModel))

		completion.WebSearchCalls = countCompletedWebSearchCalls(response.Output)
		completion.Citations = extractResponseCitations(response.Output, completion.Text)

		output, err := validateCompletion(completion)
		if err != nil {
			return completion, fmt.Errorf("validate local completion response: %w", err)
		}

		return output, nil
	}

	breaker := c.breakerForRequest(req)
	if breaker == nil {
		output, err := run()
		if err != nil {
			return output, fmt.Errorf("run local completion response: %w", err)
		}

		return output, nil
	}

	output, err := executeWithBreaker(ctx, breaker, run)
	if err != nil {
		return output, fmt.Errorf("execute completion breaker: %w", err)
	}

	return output, nil
}

func countCompletedWebSearchCalls(items []responses.ResponseOutputItemUnion) int {
	count := 0

	for i := range items {
		if items[i].Type == "web_search_call" && items[i].Status == responseStatusCompleted {
			count++
		}
	}

	return count
}

func (c *Client) presetCompletionRequest(req *CompletionRequest) openaipreset.CompletionRequest {
	temperature := fixedCompletionTemperature
	profile := c.resolvedInstructionProfile(req)
	out := openaipreset.CompletionRequest{
		Model:              c.resolvedModel(req),
		Temperature:        &temperature,
		ReasoningEffort:    string(c.reasoningEffort),
		InstructionProfile: &profile,
	}

	if req == nil {
		return out
	}

	out.Messages = presetMessages(req.Messages)
	out.CacheKey = strings.TrimSpace(req.CacheKey)
	out.WebSearch = req.AllowWebSearch

	if effort := strings.TrimSpace(req.ReasoningEffort); effort != "" {
		out.ReasoningEffort = effort
	}

	if req.ResponseFormat != nil {
		out.ResponseFormat = &openaipreset.ResponseFormat{
			Name:   req.ResponseFormat.Name,
			Schema: req.ResponseFormat.Schema,
			Strict: req.ResponseFormat.Strict,
		}
	}

	return out
}

func presetMessages(messages []Message) []openaipreset.Message {
	out := make([]openaipreset.Message, 0, len(messages))
	for _, message := range messages {
		out = append(out, openaipreset.Message{
			Role:    message.Role,
			Content: message.Content,
		})
	}

	return out
}

func completionResultFromPreset(response openaipreset.CompletionResponse) CompletionResult {
	return CompletionResult{
		Text:  response.Text,
		Usage: tokenUsageFromPreset(response.Usage),
		Model: response.Model,
	}
}

func tokenUsageFromPreset(usage sharedllm.Usage) TokenUsage {
	return TokenUsage{
		InputTokens:     usage.InputTokens,
		OutputTokens:    usage.OutputTokens,
		TotalTokens:     usage.TotalTokens,
		CachedInput:     usage.CachedInputTokens,
		ReasoningOutput: usage.ReasoningOutputTokens,
	}
}
