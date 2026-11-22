package claude

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"slices"
	"strings"

	"github.com/anthropics/anthropic-sdk-go/v2"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const providerOperation = "claude"

var (
	ErrProviderRequest = errors.New("claude provider request failed")
	ErrInvalidResponse = errors.New("claude response is invalid")
	ErrRefused         = errors.New("claude declined the request")
)

const maxPauseContinuations = 5

func (c *Client) Complete(ctx context.Context, req *ai.CompletionRequest) (result ai.CompletionResult, resultErr error) {
	if c == nil {
		return result, errors.New("claude client is nil")
	}

	observation := analytics.Start(analyticsProvider, c.model, "", analytics.Operation(ctx, "generation"))

	defer func() {
		observation.SearchRequests = int64(result.WebSearchCalls)
		observation.AdditionalCostUnknown = result.AdditionalCostUnknown
		observation.Finish(ctx, c.recorder, observedUsage(result), resultErr)
	}()

	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("build claude request: %w", err)
	}

	observation.Model = built.params.Model

	params := built.params

	var turn anthropic.Message

	for continuation := 0; ; continuation++ {
		message, streamErr := c.streamMessage(ctx, params)
		mergeTurn(&turn, &message, continuation == 0)

		if streamErr != nil {
			return partialResult(&turn, params.Model), streamErr
		}

		if message.StopReason != anthropic.StopReasonPauseTurn || continuation == maxPauseContinuations {
			break
		}

		params.Messages = append(slices.Clone(params.Messages), message.ToParam())
	}

	result, err = completionResult(req, &turn, params.Model)
	if err != nil {
		return result, fmt.Errorf("validate claude response: %w", err)
	}

	return result, nil
}

func (c *Client) streamMessage(ctx context.Context, params anthropic.MessageNewParams) (anthropic.Message, error) {
	stream := c.messages.NewStreaming(ctx, params)

	defer func() {
		if closeErr := stream.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("claude_stream_body_close_failed", slog.Any("error", sanitizeProviderError(closeErr)))
		}
	}()

	var message anthropic.Message

	for stream.Next() {
		if accumulateErr := message.Accumulate(stream.Current()); accumulateErr != nil {
			return message, fmt.Errorf("accumulate claude stream: %w", ErrInvalidResponse)
		}
	}

	if streamErr := stream.Err(); streamErr != nil {
		return message, fmt.Errorf("stream claude message: %w", sanitizeProviderError(streamErr))
	}

	return message, nil
}

func mergeTurn(turn, message *anthropic.Message, first bool) {
	if first {
		*turn = *message

		return
	}

	turn.Content = append(turn.Content, message.Content...)
	turn.StopReason = message.StopReason
	turn.StopDetails = message.StopDetails

	turn.Usage.InputTokens += message.Usage.InputTokens
	turn.Usage.OutputTokens += message.Usage.OutputTokens
	turn.Usage.CacheReadInputTokens += message.Usage.CacheReadInputTokens
	turn.Usage.CacheCreationInputTokens += message.Usage.CacheCreationInputTokens
	turn.Usage.ServerToolUse.WebSearchRequests += message.Usage.ServerToolUse.WebSearchRequests

	if message.Model != "" {
		turn.Model = message.Model
	}
}

func (c *Client) CountInputTokens(ctx context.Context, req *ai.CompletionRequest) (int, error) {
	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return 0, fmt.Errorf("build claude token count request: %w", err)
	}

	response, err := c.messages.CountTokens(ctx, countTokensParams(&built.params))
	if err != nil {
		return 0, fmt.Errorf("count claude input tokens: %w", sanitizeProviderError(err))
	}

	if response == nil || response.InputTokens < 0 {
		return 0, fmt.Errorf("count tokens: %w", ErrInvalidResponse)
	}

	return int(response.InputTokens), nil
}

func completionResult(req *ai.CompletionRequest, message *anthropic.Message, fallbackModel string) (ai.CompletionResult, error) {
	if message == nil {
		return ai.CompletionResult{Model: fallbackModel}, fmt.Errorf("nil message: %w", ErrInvalidResponse)
	}

	result := partialResult(message, fallbackModel)

	if message.StopReason == anthropic.StopReasonRefusal {
		return result, fmt.Errorf("refusal category %q: %w", message.StopDetails.Category, ErrRefused)
	}

	if message.StopReason != anthropic.StopReasonEndTurn {
		return result, fmt.Errorf("terminal stop reason %q: %w", message.StopReason, ErrInvalidResponse)
	}

	if strings.TrimSpace(result.Text) == "" {
		return result, fmt.Errorf("empty visible text: %w", ErrInvalidResponse)
	}

	if !req.AllowWebSearch && !req.RequireWebSearch {
		return result, nil
	}

	if req.RequireWebSearch && result.WebSearchCalls == 0 {
		return result, fmt.Errorf("required web search was not observed: %w", ErrInvalidResponse)
	}

	if result.WebSearchCalls > 0 {
		result.Citations = searchCitations(message.Content)
	}

	return result, nil
}

func partialResult(message *anthropic.Message, fallbackModel string) ai.CompletionResult {
	result := ai.CompletionResult{Model: fallbackModel}

	if message.Model != "" {
		result.Model = message.Model
	}

	result.Text = strings.TrimSpace(visibleText(message.Content))
	result.Usage = tokenUsage(message.Usage)
	result.UsageReported = message.Usage.JSON.InputTokens.Valid()
	result.WebSearchCalls = int(message.Usage.ServerToolUse.WebSearchRequests)
	result.AdditionalCostUnknown = result.WebSearchCalls > 0

	return result
}

func visibleText(content []anthropic.ContentBlockUnion) string {
	var builder strings.Builder

	for i := range content {
		if text, ok := content[i].AsAny().(anthropic.TextBlock); ok {
			builder.WriteString(text.Text)
		}
	}

	return builder.String()
}

func searchCitations(content []anthropic.ContentBlockUnion) ai.CitationMetadata {
	var sources []ai.Citation

	for i := range content {
		searchResult, ok := content[i].AsAny().(anthropic.WebSearchToolResultBlock)
		if !ok {
			continue
		}

		items := searchResult.Content.OfWebSearchResultBlockArray
		for j := range items {
			sources = append(sources, ai.Citation{Title: strings.TrimSpace(items[j].Title), URL: strings.TrimSpace(items[j].URL)})
		}
	}

	normalized := (websearch.Result{Sources: sources}).Normalized()

	return ai.CitationMetadata(normalized.Sources)
}

func tokenUsage(usage anthropic.Usage) ai.TokenUsage {
	input := int(usage.InputTokens + usage.CacheReadInputTokens + usage.CacheCreationInputTokens)
	output := int(usage.OutputTokens)

	return ai.TokenUsage{
		InputTokens:  input,
		OutputTokens: output,
		TotalTokens:  input + output,
		CachedInput:  int(usage.CacheReadInputTokens),
		CacheWrite:   int(usage.CacheCreationInputTokens),
	}
}

func observedUsage(result ai.CompletionResult) analytics.Usage {
	usage := result.Usage

	return analytics.Usage{
		Reported: result.UsageReported, Input: int64(usage.InputTokens), Output: int64(usage.OutputTokens),
		CachedInput: int64(usage.CachedInput), CacheWrite: int64(usage.CacheWrite),
	}
}

func sanitizeProviderError(err error) error {
	if err == nil {
		return nil
	}

	if errors.Is(err, context.Canceled) {
		return context.Canceled
	}

	if errors.Is(err, context.DeadlineExceeded) {
		return context.DeadlineExceeded
	}

	if apiErr, ok := errors.AsType[*anthropic.Error](err); ok {
		statusErr := &ai.ProviderStatusError{
			Operation: providerOperation, StatusCode: apiErr.StatusCode, Type: string(apiErr.Type()), RequestID: apiErr.RequestID,
		}

		return fmt.Errorf("%w: %w", statusErr, ErrProviderRequest)
	}

	if netErr, ok := errors.AsType[net.Error](err); ok {
		return fmt.Errorf("%w: %w", ai.NewProviderTransportError(providerOperation, netErr), ErrProviderRequest)
	}

	return ErrProviderRequest
}
