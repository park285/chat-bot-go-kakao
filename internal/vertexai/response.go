package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"net"
	"runtime"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const providerOperation = "vertex ai"

var (
	ErrProviderRequest = errors.New("vertex ai provider request failed")
	ErrInvalidResponse = errors.New("vertex ai response is invalid")
)

type streamedResponse struct {
	completion    ai.CompletionResult
	search        nativeSearch
	usageReported bool
	video         videoEvidence
}

// videoEvidence는 영상 처리 방식별 처리 근거다. 정적(static) 영상은 prompt의 VIDEO 사용량으로, 탐색형(agentic) 영상은
// 탐색으로 불러온 영상·오디오 도구 입력 사용량이나 MEDIA_PROCESSING 도구 결과 part로 확인한다. 탐색형 영상의 첫 prompt는
// 영상 참조뿐이라 prompt 사용량으로는 내용을 봤는지 알 수 없다.
type videoEvidence struct {
	prompt    bool
	navigated bool
}

func (c *Client) Complete(ctx context.Context, req *ai.CompletionRequest) (result ai.CompletionResult, resultErr error) {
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
		return ai.CompletionResult{}, fmt.Errorf("build vertex ai completion request: %w", err)
	}

	observation.Model = built.model

	// SDK 기본값은 CONTINUATION·checkpoint 응답에서 같은 요청(영상 포함)을 다시 보내 요청마다 과금된다.
	// 생성 호출은 한 번만 보내고 CONTINUATION 종료는 ErrInvalidResponse로 끝낸다.
	built.config.AutomaticContinuation = new(false)

	streamed, err := consumeStream(
		sdkStream(c.models.GenerateContentStream(ctx, built.model, built.contents, built.config)),
		built.model,
	)

	usageReported = streamed.usageReported
	result = streamed.completion

	if err == nil {
		err = validateVideoInput(built.videos, streamed.video)
	}

	if err != nil {
		err = fmt.Errorf("consume vertex ai stream: %w", err)
	}

	if groundingErr := applyNativeGrounding(req, &result, streamed.search, err); groundingErr != nil {
		return result, groundingErr
	}

	result.InputVideoURLs = built.videos.urls

	return result, nil
}

func (c *Client) CountInputTokens(ctx context.Context, req *ai.CompletionRequest) (int, error) {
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

// sdkStream은 SDK 반복자가 chunk를 받아 변환하다 일으킨 panic을 마지막 ErrInvalidResponse chunk로 바꾼다.
// 소비자는 기존 stream 오류 경로로 앞선 text·model·usage를 보존한다.
func sdkStream(sequence iter.Seq2[*genai.GenerateContentResponse, error]) iter.Seq2[*genai.GenerateContentResponse, error] {
	return func(yield func(*genai.GenerateContentResponse, error) bool) {
		if panicErr := iterateSDKStream(sequence, yield); panicErr != nil {
			yield(nil, panicErr)
		}
	}
}

// iterateSDKStream은 yield 안(호출자 loop 본문)의 panic을 호출자 결함으로 보고 그대로 전파한다.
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
) (streamedResponse, error) {
	var (
		textBuilder  strings.Builder
		finishReason genai.FinishReason
	)

	streamed := streamedResponse{completion: ai.CompletionResult{Model: fallbackModel}}

	for response, streamErr := range sequence {
		if response != nil && response.UsageMetadata != nil {
			streamed.usageReported = true
		}

		streamed.video.observe(response)

		chunk, chunkFinish, chunkSearch, parseErr := parseResponseChunk(response, fallbackModel)

		if response != nil && response.ModelVersion != "" {
			streamed.completion.Model = chunk.Model
		}

		if chunk.Usage != (ai.TokenUsage{}) {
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
) (ai.CompletionResult, genai.FinishReason, nativeSearch, error) {
	result := ai.CompletionResult{Model: fallbackModel}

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

func validateCompletedResponse(result ai.CompletionResult, finishReason genai.FinishReason) error {
	if finishReason != genai.FinishReasonStop {
		return fmt.Errorf("terminal finish reason %q: %w", finishReason, ErrInvalidResponse)
	}

	if strings.TrimSpace(result.Text) == "" {
		return fmt.Errorf("empty visible text: %w", ErrInvalidResponse)
	}

	return nil
}

func (e *videoEvidence) observe(response *genai.GenerateContentResponse) {
	if response == nil {
		return
	}

	if usage := response.UsageMetadata; usage != nil {
		e.prompt = e.prompt || hasModalityTokens(usage.PromptTokensDetails, genai.MediaModalityVideo)
		e.navigated = e.navigated ||
			hasModalityTokens(usage.ToolUsePromptTokensDetails, genai.MediaModalityVideo) ||
			hasModalityTokens(usage.ToolUsePromptTokensDetails, genai.MediaModalityAudio)
	}

	// Gemini API는 agentic 탐색의 도구 호출·결과를 응답 part로 보낸다. Vertex v1beta1 응답 part에는 이 필드가 없다.
	for _, candidate := range response.Candidates {
		if candidate == nil || candidate.Content == nil {
			continue
		}

		for _, part := range candidate.Content.Parts {
			if part != nil && part.ToolResponse != nil && part.ToolResponse.ToolType == genai.ToolTypeMediaProcessing {
				e.navigated = true
			}
		}
	}
}

func hasModalityTokens(details []*genai.ModalityTokenCount, modality genai.MediaModality) bool {
	for _, detail := range details {
		if detail != nil && detail.Modality == modality && detail.TokenCount > 0 {
			return true
		}
	}

	return false
}

func validateVideoInput(videos videoInputs, observed videoEvidence) error {
	if videos.static && !observed.prompt {
		return fmt.Errorf("native static video input has no positive VIDEO prompt usage: %w", ErrInvalidResponse)
	}

	if videos.agentic && !observed.navigated {
		return fmt.Errorf("native agentic video input has no media navigation evidence: %w", ErrInvalidResponse)
	}

	return nil
}

func tokenUsage(usage *genai.GenerateContentResponseUsageMetadata) ai.TokenUsage {
	if usage == nil {
		return ai.TokenUsage{}
	}

	return ai.TokenUsage{
		InputTokens:     int(usage.PromptTokenCount),
		OutputTokens:    int(usage.CandidatesTokenCount),
		TotalTokens:     int(usage.TotalTokenCount),
		CachedInput:     int(usage.CachedContentTokenCount),
		ReasoningOutput: int(usage.ThoughtsTokenCount),
		ToolUseInput:    int(usage.ToolUsePromptTokenCount),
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
		statusErr := &ai.ProviderStatusError{Operation: providerOperation, StatusCode: apiErr.Code, Type: canonicalStatus(apiErr.Status)}
		return fmt.Errorf("%w: %w", statusErr, ErrProviderRequest)
	}

	// SDK 프레임·전송 오류 문구에 응답 본문이 포함될 수 있으므로 전송 오류 여부와 오류 식별자만 남긴다.
	if netErr, ok := errors.AsType[net.Error](err); ok {
		return fmt.Errorf("%w: %w", ai.NewProviderTransportError(providerOperation, netErr), ErrProviderRequest)
	}

	return ErrProviderRequest
}

// canonicalStatus는 오류 본문의 status가 google.rpc.Code 이름(INTERNAL·RESOURCE_EXHAUSTED 등) 형식일 때만 돌려준다.
// 이 값도 응답 본문에서 오므로 형식이 다르면 본문 유출을 막기 위해 버린다.
func canonicalStatus(status string) string {
	if len(status) > 32 || strings.Trim(status, "ABCDEFGHIJKLMNOPQRSTUVWXYZ_") != "" {
		return ""
	}

	return status
}
