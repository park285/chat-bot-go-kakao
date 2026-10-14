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
	videoObserved bool
}

func (c *Client) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (result cliproxy.CompletionResult, resultErr error) {
	if c == nil {
		return result, errors.New("vertex client is nil")
	}

	observation := analytics.Start(c.provider, c.model, c.region, analytics.Operation(ctx, "generation"))

	var usageReported bool

	defer func() {
		observation.SearchRequests = int64(result.WebSearchCalls)
		observation.AdditionalCostUnknown = result.AdditionalCostUnknown
		observation.Finish(ctx, c.recorder, observedUsage(result.Usage, usageReported), resultErr)
	}()

	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("build vertex ai completion request: %w", err)
	}

	observation.Model = built.model

	response, providerErr := c.models.GenerateContent(ctx, built.model, built.contents, built.config)
	if providerErr != nil {
		return result, fmt.Errorf("generate vertex ai content: %w", sanitizeProviderError(providerErr))
	}

	usageReported = response != nil && response.UsageMetadata != nil

	result, finishReason, grounding, completionErr := parseResponseChunk(response, built.model)
	if completionErr != nil {
		return result, fmt.Errorf("parse vertex ai response: %w", completionErr)
	}

	completionErr = validateCompletedResponse(result, finishReason)
	if completionErr == nil {
		completionErr = validateVideoInput(built.inputVideoURLs, hasVideoUsage(response))
	}

	if completionErr != nil {
		completionErr = fmt.Errorf("validate vertex ai response: %w", completionErr)
	}

	if err := applyNativeGrounding(req, &result, grounding, completionErr); err != nil {
		return result, err
	}

	result.InputVideoURLs = built.inputVideoURLs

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

	observation := analytics.Start(c.provider, c.model, c.region, analytics.Operation(ctx, "generation_stream"))

	var usageReported bool

	defer func() {
		observation.SearchRequests = int64(result.WebSearchCalls)
		observation.AdditionalCostUnknown = result.AdditionalCostUnknown
		observation.Finish(ctx, c.recorder, observedUsage(result.Usage, usageReported), resultErr)
	}()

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
	result = streamed.completion

	if err == nil {
		err = validateVideoInput(built.inputVideoURLs, streamed.videoObserved)
	}

	if err != nil {
		err = fmt.Errorf("consume vertex ai stream: %w", err)
	}

	if groundingErr := applyNativeGrounding(req, &result, streamed.grounding, err); groundingErr != nil {
		return result, groundingErr
	}

	result.InputVideoURLs = built.inputVideoURLs

	return result, nil
}

func (c *Client) CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error) {
	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return 0, fmt.Errorf("build vertex ai token count request: %w", err)
	}

	contents, config := built.contents, countTokensConfig(built.config)

	if c.countContentsOnly {
		contents, config = contentsOnlyCountRequest(built.config, built.contents)
	}

	response, err := c.models.CountTokens(ctx, built.model, contents, config)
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
		finishReason  genai.FinishReason
		firstObserved bool
	)

	streamed := streamedResponse{completion: cliproxy.CompletionResult{Model: fallbackModel}}

	for response, streamErr := range sequence {
		if response != nil && response.UsageMetadata != nil {
			streamed.usageReported = true
		}

		streamed.videoObserved = streamed.videoObserved || hasVideoUsage(response)

		chunk, chunkFinish, chunkGrounding, parseErr := parseResponseChunk(response, fallbackModel)

		if response != nil && response.ModelVersion != "" {
			streamed.completion.Model = chunk.Model
		}

		if chunk.Usage != (cliproxy.TokenUsage{}) {
			streamed.completion.Usage = chunk.Usage
		}

		if chunkFinish != genai.FinishReasonUnspecified && chunkFinish != "" {
			finishReason = chunkFinish
		}

		if chunkGrounding != nil {
			streamed.grounding = chunkGrounding
		}

		if streamErr != nil {
			streamed.completion.Text = strings.TrimSpace(textBuilder.String())

			return streamed, fmt.Errorf("stream vertex ai content: %w", sanitizeProviderError(streamErr))
		}

		if parseErr != nil {
			streamed.completion.Text = strings.TrimSpace(textBuilder.String())

			return streamed, fmt.Errorf("parse vertex ai stream chunk: %w", parseErr)
		}

		textBuilder.WriteString(chunk.Text)

		if chunk.Text != "" && !firstObserved {
			firstObserved = true

			if onFirstToken != nil {
				onFirstToken()
			}
		}
	}

	streamed.completion.Text = strings.TrimSpace(textBuilder.String())
	if err := validateCompletedResponse(streamed.completion, finishReason); err != nil {
		return streamed, fmt.Errorf("validate vertex ai stream: %w", err)
	}

	return streamed, nil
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

func hasVideoUsage(response *genai.GenerateContentResponse) bool {
	if response == nil || response.UsageMetadata == nil {
		return false
	}

	for _, detail := range response.UsageMetadata.PromptTokensDetails {
		if detail != nil && detail.Modality == genai.MediaModalityVideo && detail.TokenCount > 0 {
			return true
		}
	}

	return false
}

func validateVideoInput(videoURLs []string, observed bool) error {
	if len(videoURLs) > 0 && !observed {
		return fmt.Errorf("native video input has no positive VIDEO prompt usage: %w", ErrInvalidResponse)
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

	// SDK 프레임 오류에 응답 본문이 포함될 수 있으므로 작업명과 오류 식별자만 남긴다.
	return ErrProviderRequest
}
