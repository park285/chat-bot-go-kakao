package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

var (
	ErrProviderRequest = errors.New("vertex ai provider request failed")
	ErrInvalidResponse = errors.New("vertex ai response is invalid")
)

type streamedResponse struct {
	completion    cliproxy.CompletionResult
	grounding     *genai.GroundingMetadata
	usageReported bool
}

func (c *Client) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (result cliproxy.CompletionResult, resultErr error) {
	if c == nil {
		return result, errors.New("vertex client is nil")
	}

	observation := analytics.Start("vertex", c.model, c.region, analytics.Operation(ctx, "generation"))

	var usageReported bool

	defer func() { observation.Finish(ctx, c.recorder, observedUsage(result.Usage, usageReported), resultErr) }()

	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("build vertex ai completion request: %w", err)
	}

	observation.Model = built.model

	response, err := c.models.GenerateContent(ctx, built.model, built.contents, built.config)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("generate vertex ai content: %w", sanitizeProviderError(err))
	}

	usageReported = response != nil && response.UsageMetadata != nil

	result, finishReason, _, parseErr := parseResponseChunk(response, built.model)
	if parseErr != nil {
		return result, fmt.Errorf("parse vertex ai response: %w", parseErr)
	}

	if err := validateCompletedResponse(result, finishReason); err != nil {
		return result, fmt.Errorf("validate vertex ai response: %w", err)
	}

	return result, nil
}

func (c *Client) CompleteStream(
	ctx context.Context,
	req *cliproxy.CompletionRequest,
	onFirstToken cliproxy.FirstTokenFunc,
) (result cliproxy.CompletionResult, resultErr error) {
	if c == nil {
		return result, errors.New("vertex client is nil")
	}

	observation := analytics.Start("vertex", c.model, c.region, analytics.Operation(ctx, "generation_stream"))

	var usageReported bool

	defer func() { observation.Finish(ctx, c.recorder, observedUsage(result.Usage, usageReported), resultErr) }()

	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("build vertex ai streaming request: %w", err)
	}

	observation.Model = built.model

	streamed, err := consumeStream(
		c.models.GenerateContentStream(ctx, built.model, built.contents, built.config),
		built.model,
		onFirstToken,
	)

	usageReported = streamed.usageReported

	if err != nil {
		return streamed.completion, fmt.Errorf("consume vertex ai stream: %w", err)
	}

	return streamed.completion, nil
}

func (c *Client) CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error) {
	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return 0, fmt.Errorf("build vertex ai token count request: %w", err)
	}

	response, err := c.models.CountTokens(ctx, built.model, built.contents, countTokensConfig(built.config))
	if err != nil {
		return 0, fmt.Errorf("count vertex ai input tokens: %w", sanitizeProviderError(err))
	}

	if response == nil || response.TotalTokens < 0 {
		return 0, fmt.Errorf("count tokens: %w", ErrInvalidResponse)
	}

	return int(response.TotalTokens), nil
}

func consumeStream(
	sequence iter.Seq2[*genai.GenerateContentResponse, error],
	fallbackModel string,
	onFirstToken cliproxy.FirstTokenFunc,
) (streamedResponse, error) {
	var (
		textBuilder   strings.Builder
		result        cliproxy.CompletionResult
		finishReason  genai.FinishReason
		grounding     *genai.GroundingMetadata
		firstObserved bool
		usageReported bool
	)

	result.Model = fallbackModel

	for response, streamErr := range sequence {
		if response != nil && response.UsageMetadata != nil {
			usageReported = true
		}

		if streamErr != nil {
			result.Text = strings.TrimSpace(textBuilder.String())

			return streamedResponse{completion: result, grounding: grounding, usageReported: usageReported}, fmt.Errorf(
				"stream vertex ai content: %w",
				sanitizeProviderError(streamErr),
			)
		}

		chunk, chunkFinish, chunkGrounding, err := parseResponseChunk(response, fallbackModel)
		if err != nil {
			result.Text = strings.TrimSpace(textBuilder.String())

			return streamedResponse{completion: result, grounding: grounding, usageReported: usageReported}, fmt.Errorf("parse vertex ai stream chunk: %w", err)
		}

		if chunk.Text != "" {
			textBuilder.WriteString(chunk.Text)

			if !firstObserved {
				firstObserved = true

				if onFirstToken != nil {
					onFirstToken()
				}
			}
		}

		if response.ModelVersion != "" {
			result.Model = chunk.Model
		}

		if chunk.Usage != (cliproxy.TokenUsage{}) {
			result.Usage = chunk.Usage
		}

		if chunkFinish != genai.FinishReasonUnspecified && chunkFinish != "" {
			finishReason = chunkFinish
		}

		if chunkGrounding != nil {
			grounding = chunkGrounding
		}
	}

	result.Text = strings.TrimSpace(textBuilder.String())
	if err := validateCompletedResponse(result, finishReason); err != nil {
		return streamedResponse{completion: result, grounding: grounding, usageReported: usageReported}, fmt.Errorf("validate vertex ai stream: %w", err)
	}

	return streamedResponse{completion: result, grounding: grounding, usageReported: usageReported}, nil
}

func parseResponseChunk(
	response *genai.GenerateContentResponse,
	fallbackModel string,
) (cliproxy.CompletionResult, genai.FinishReason, *genai.GroundingMetadata, error) {
	result := cliproxy.CompletionResult{Model: fallbackModel}

	if response == nil {
		return result, genai.FinishReasonUnspecified, nil, fmt.Errorf("nil response chunk: %w", ErrInvalidResponse)
	}

	if response.ModelVersion != "" {
		result.Model = response.ModelVersion
	}

	result.Usage = tokenUsage(response.UsageMetadata)

	if len(response.Candidates) == 0 || response.Candidates[0] == nil {
		if response.PromptFeedback != nil && response.PromptFeedback.BlockReason != "" {
			return result, genai.FinishReasonUnspecified, nil, fmt.Errorf(
				"prompt blocked (%s): %w",
				response.PromptFeedback.BlockReason,
				ErrInvalidResponse,
			)
		}

		return result, genai.FinishReasonUnspecified, nil, nil //nolint:nilnil // Usage-only chunks are valid before the terminal candidate.
	}

	candidate := response.Candidates[0]

	result.Text = visibleCandidateText(candidate)

	return result, candidate.FinishReason, candidate.GroundingMetadata, nil
}

func visibleCandidateText(candidate *genai.Candidate) string {
	if candidate == nil || candidate.Content == nil {
		return ""
	}

	var builder strings.Builder

	for _, part := range candidate.Content.Parts {
		if part == nil || part.Thought || part.Text == "" {
			continue
		}

		builder.WriteString(part.Text)
	}

	return builder.String()
}

func validateCompletedResponse(result cliproxy.CompletionResult, finishReason genai.FinishReason) error {
	if finishReason != genai.FinishReasonStop {
		return fmt.Errorf("terminal finish reason %q: %w", finishReason, ErrInvalidResponse)
	}

	if strings.TrimSpace(result.Text) == "" {
		return fmt.Errorf("empty visible text: %w", ErrInvalidResponse)
	}

	return nil
}

func tokenUsage(usage *genai.GenerateContentResponseUsageMetadata) cliproxy.TokenUsage {
	if usage == nil {
		return cliproxy.TokenUsage{}
	}

	return cliproxy.TokenUsage{
		InputTokens:     int(usage.PromptTokenCount),
		OutputTokens:    int(usage.CandidatesTokenCount),
		TotalTokens:     int(usage.TotalTokenCount),
		CachedInput:     int(usage.CachedContentTokenCount),
		ReasoningOutput: int(usage.ThoughtsTokenCount),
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

	if apiErr, ok := errors.AsType[genai.APIError](err); ok {
		return fmt.Errorf("HTTP %d: %w", apiErr.Code, ErrProviderRequest)
	}

	// SDK stream framing errors can include a provider-controlled response chunk.
	// Preserve only the operation and stable sentinel so response bodies cannot reach logs.
	return ErrProviderRequest
}
