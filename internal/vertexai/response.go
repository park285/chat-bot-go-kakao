package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"runtime"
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
	search        nativeSearch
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

	response, providerErr := c.generateContent(ctx, built)
	if providerErr != nil {
		return result, fmt.Errorf("generate vertex ai content: %w", providerErr)
	}

	usageReported = response != nil && response.UsageMetadata != nil

	result, finishReason, search, completionErr := parseResponseChunk(response, built.model)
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

	if err := applyNativeGrounding(req, &result, search, completionErr); err != nil {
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
		sdkStream(c.models.GenerateContentStream(ctx, built.model, built.contents, built.config)),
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

	if groundingErr := applyNativeGrounding(req, &result, streamed.search, err); groundingErr != nil {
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

// generateContent는 단일 SDK 호출의 오류를 정제하고 SDK panic을 재요청 없는 ErrInvalidResponse로 끝낸다.
func (c *Client) generateContent(ctx context.Context, built generationRequest) (response *genai.GenerateContentResponse, err error) {
	defer func() {
		if recovered := recover(); recovered != nil {
			response, err = nil, sdkPanicError(recovered)
		}
	}()

	response, err = c.models.GenerateContent(ctx, built.model, built.contents, built.config)
	if err != nil {
		return nil, sanitizeProviderError(err)
	}

	return response, nil
}

// sdkStream은 SDK 반복자가 chunk를 받아 변환하다 일으킨 panic을 마지막 ErrInvalidResponse chunk로 바꾼다.
// 소비자는 기존 stream 오류 경로로 앞선 text·model·usage를 보존한다.
func sdkStream(sequence iter.Seq2[*genai.GenerateContentResponse, error]) iter.Seq2[*genai.GenerateContentResponse, error] {
	return func(yield func(*genai.GenerateContentResponse, error) bool) {
		if panicErr := iterateSDKStream(sequence, yield); panicErr != nil {
			yield(nil, panicErr)
		}
	}
}

// iterateSDKStream은 yield 안(호출자 loop 본문·onFirstToken callback)의 panic을 호출자 결함으로 보고 그대로 전파한다.
func iterateSDKStream(
	sequence iter.Seq2[*genai.GenerateContentResponse, error],
	yield func(*genai.GenerateContentResponse, error) bool,
) (panicErr error) {
	inYield := false

	defer func() {
		if inYield {
			return
		}

		if recovered := recover(); recovered != nil {
			panicErr = sdkPanicError(recovered)
		}
	}()

	for response, err := range sequence {
		inYield = true

		if !yield(response, err) {
			return nil
		}

		inYield = false
	}

	return nil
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

		chunk, chunkFinish, chunkSearch, parseErr := parseResponseChunk(response, fallbackModel)

		if response != nil && response.ModelVersion != "" {
			streamed.completion.Model = chunk.Model
		}

		if chunk.Usage != (cliproxy.TokenUsage{}) {
			streamed.completion.Usage = chunk.Usage
		}

		if chunkFinish != genai.FinishReasonUnspecified && chunkFinish != "" {
			finishReason = chunkFinish
		}

		streamed.search.merge(chunkSearch)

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
) (cliproxy.CompletionResult, genai.FinishReason, nativeSearch, error) {
	result := cliproxy.CompletionResult{Model: fallbackModel}

	if response == nil {
		return result, genai.FinishReasonUnspecified, nativeSearch{}, fmt.Errorf("nil response chunk: %w", ErrInvalidResponse)
	}

	if response.ModelVersion != "" {
		result.Model = response.ModelVersion
	}

	result.Usage = tokenUsage(response.UsageMetadata)

	if len(response.Candidates) == 0 || response.Candidates[0] == nil {
		if response.PromptFeedback != nil && response.PromptFeedback.BlockReason != "" {
			return result, genai.FinishReasonUnspecified, nativeSearch{}, fmt.Errorf(
				"prompt blocked (%s): %w",
				response.PromptFeedback.BlockReason,
				ErrInvalidResponse,
			)
		}

		// Usage-only chunk는 마지막 candidate 전에 올 수 있는 정상 chunk다.
		return result, genai.FinishReasonUnspecified, nativeSearch{}, nil
	}

	candidate := response.Candidates[0]

	result.Text = visibleCandidateText(candidate)

	return result, candidate.FinishReason, candidateSearch(candidate), nil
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

// sdkPanicError는 SDK panic을 ErrInvalidResponse로 끝낸다.
// Gemini API 응답의 candidates 원소를 google.golang.org/genai(v1.73.0~v1.75.0)가 무검사 type assertion으로 변환해
// candidates:[null]에서 오류 대신 panic한다. 고정한 SDK가 원소를 검사하면 이 경계를 제거한다.
// 응답 본문이 섞일 수 있는 임의 panic 값 대신 runtime 오류 문구나 타입만 남긴다.
func sdkPanicError(recovered any) error {
	if runtimeErr, ok := recovered.(runtime.Error); ok {
		return fmt.Errorf("genai sdk panic (%s): %w", runtimeErr.Error(), ErrInvalidResponse)
	}

	return fmt.Errorf("genai sdk panic (%T): %w", recovered, ErrInvalidResponse)
}

func sanitizeProviderError(err error) error {
	if err == nil {
		return nil
	}

	// SDK stream panic에서 만든 오류는 본문 없이 이미 정제됐으므로 분류를 유지한다.
	if errors.Is(err, ErrInvalidResponse) {
		return err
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
