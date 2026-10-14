package claude

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"strings"

	"github.com/anthropics/anthropic-sdk-go"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

var (
	ErrProviderRequest = errors.New("claude provider request failed")
	ErrInvalidResponse = errors.New("claude response is invalid")
	// ErrRefused는 Claude 안전 분류기가 답변을 거절한 결과다. 다른 모델로 자동 재요청하지 않는다.
	ErrRefused = errors.New("claude declined the request")
)

// Complete도 스트리밍으로 받는다. SDK는 비스트리밍 요청의 max_tokens를 10분 timeout 기준(약 21k)으로 막으므로,
// 하나의 스트림 경로로 긴 artifact 답변까지 같은 출력 상한과 호출자 context deadline을 적용한다.
func (c *Client) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	return c.generate(ctx, req, "generation", nil)
}

func (c *Client) CompleteStream(
	ctx context.Context,
	req *cliproxy.CompletionRequest,
	onFirstToken cliproxy.FirstTokenFunc,
) (cliproxy.CompletionResult, error) {
	return c.generate(ctx, req, "generation_stream", onFirstToken)
}

// maxPauseContinuations는 pause_turn 이어 받기 상한이다. 서버 측 검색 반복은 요청당 기본 10회에서 멈추고
// pause_turn을 반환하며, 같은 대화에 그 응답을 붙여 다시 보내면 서버가 이어서 진행한다(Messages API 계약).
// 상한을 넘으면 pause_turn이 종료 사유로 남아 요청 실패가 된다.
const maxPauseContinuations = 5

func (c *Client) generate(
	ctx context.Context,
	req *cliproxy.CompletionRequest,
	operation string,
	onFirstToken cliproxy.FirstTokenFunc,
) (result cliproxy.CompletionResult, resultErr error) {
	if c == nil {
		return result, errors.New("claude client is nil")
	}

	observation := analytics.Start(analyticsProvider, c.model, "", analytics.Operation(ctx, operation))

	defer func() {
		observation.SearchRequests = int64(result.WebSearchCalls)
		observation.AdditionalCostUnknown = result.AdditionalCostUnknown
		observation.Finish(ctx, c.recorder, observedUsage(result), resultErr)
	}()

	built, err := c.buildGenerationRequest(req)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("build claude request: %w", err)
	}

	observation.Model = built.params.Model

	params := built.params
	firstToken := onFirstToken

	var turn anthropic.Message

	for continuation := 0; ; continuation++ {
		message, streamErr := c.streamMessage(ctx, params, &firstToken)
		mergeTurn(&turn, &message, continuation == 0)

		if streamErr != nil {
			return partialResult(&turn, params.Model), streamErr
		}

		if message.StopReason != anthropic.StopReasonPauseTurn || continuation == maxPauseContinuations {
			break
		}

		// 멈춘 assistant 응답을 그대로 붙인다. 별도 "계속" user 메시지는 넣지 않는다.
		params.Messages = append(slices.Clone(params.Messages), message.ToParam())
	}

	result, err = completionResult(req, &turn, params.Model)
	if err != nil {
		return result, fmt.Errorf("validate claude response: %w", err)
	}

	return result, nil
}

// streamMessage는 요청 하나의 스트림을 끝까지 누적한다. 첫 text token 알림은 전체 turn에서 한 번만 보낸다.
func (c *Client) streamMessage(
	ctx context.Context,
	params anthropic.MessageNewParams,
	onFirstToken *cliproxy.FirstTokenFunc,
) (anthropic.Message, error) {
	stream := c.messages.NewStreaming(ctx, params)

	// 결과는 stream.Err와 종료 사유로 판정한다. 응답 body 정리 실패는 결과를 바꾸지 않고 기록만 한다.
	defer func() {
		if closeErr := stream.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("claude_stream_body_close_failed", slog.Any("error", sanitizeProviderError(closeErr)))
		}
	}()

	var message anthropic.Message

	for stream.Next() {
		event := stream.Current()
		if accumulateErr := message.Accumulate(event); accumulateErr != nil {
			return message, fmt.Errorf("accumulate claude stream: %w", ErrInvalidResponse)
		}

		if *onFirstToken != nil && event.Type == "content_block_delta" && event.Delta.Type == "text_delta" && event.Delta.Text != "" {
			(*onFirstToken)()

			*onFirstToken = nil
		}
	}

	if streamErr := stream.Err(); streamErr != nil {
		return message, fmt.Errorf("stream claude message: %w", sanitizeProviderError(streamErr))
	}

	return message, nil
}

// mergeTurn은 pause_turn으로 나뉜 응답을 하나의 turn으로 합친다. 본문·검색 block은 순서대로 잇고,
// 사용량은 요청별 과금 수치이므로 더하며, 종료 사유는 마지막 응답 것을 쓴다.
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

func (c *Client) CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error) {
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

// completionResult는 종료 사유·본문·필수 검색을 검증한다. 실패해도 관측용 사용량은 채워 반환한다.
func completionResult(req *cliproxy.CompletionRequest, message *anthropic.Message, fallbackModel string) (cliproxy.CompletionResult, error) {
	if message == nil {
		return cliproxy.CompletionResult{Model: fallbackModel}, fmt.Errorf("nil message: %w", ErrInvalidResponse)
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

func partialResult(message *anthropic.Message, fallbackModel string) cliproxy.CompletionResult {
	result := cliproxy.CompletionResult{Model: fallbackModel}

	if message.Model != "" {
		result.Model = message.Model
	}

	result.Text = strings.TrimSpace(visibleText(message.Content))
	result.Usage = tokenUsage(message.Usage)
	result.UsageReported = message.Usage.JSON.InputTokens.Valid()
	result.WebSearchCalls = int(message.Usage.ServerToolUse.WebSearchRequests)
	// 검색 요청당 추가 요금은 가격표에 반영하지 않으므로 비용 계산을 미완으로 표시한다.
	result.AdditionalCostUnknown = result.WebSearchCalls > 0

	return result
}

// visibleText는 최종 text block만 이어 붙인다. 생각·검색 호출·검색 결과 block은 버린다.
func visibleText(content []anthropic.ContentBlockUnion) string {
	var builder strings.Builder

	for i := range content {
		if text, ok := content[i].AsAny().(anthropic.TextBlock); ok {
			builder.WriteString(text.Text)
		}
	}

	return builder.String()
}

func searchCitations(content []anthropic.ContentBlockUnion) cliproxy.CitationMetadata {
	var sources []cliproxy.Citation

	for i := range content {
		searchResult, ok := content[i].AsAny().(anthropic.WebSearchToolResultBlock)
		if !ok {
			continue
		}

		items := searchResult.Content.OfWebSearchResultBlockArray
		for j := range items {
			sources = append(sources, cliproxy.Citation{Title: strings.TrimSpace(items[j].Title), URL: strings.TrimSpace(items[j].URL)})
		}
	}

	// 검색 결과 본문(encrypted_content)은 전달하지 않고 기존 HTTPS 출처 정규화 계약만 재사용한다.
	normalized := (websearch.Result{Sources: sources}).Normalized()

	return cliproxy.CitationMetadata(normalized.Sources)
}

// tokenUsage는 Claude의 분리된 캐시 수치를 합쳐 공통 계약(InputTokens가 캐시 포함 전체 입력)에 맞춘다.
func tokenUsage(usage anthropic.Usage) cliproxy.TokenUsage {
	input := int(usage.InputTokens + usage.CacheReadInputTokens + usage.CacheCreationInputTokens)
	output := int(usage.OutputTokens)

	return cliproxy.TokenUsage{
		InputTokens:  input,
		OutputTokens: output,
		TotalTokens:  input + output,
		CachedInput:  int(usage.CacheReadInputTokens),
		CacheWrite:   int(usage.CacheCreationInputTokens),
	}
}

func observedUsage(result cliproxy.CompletionResult) analytics.Usage {
	usage := result.Usage

	// Claude의 output_tokens는 thinking을 포함한 과금 출력이라 별도 reasoning 수치가 없다.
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
		// 오류 type은 공급자 고정 분류값이라 남기고, 입력을 되풀이할 수 있는 message 본문은 버린다.
		return fmt.Errorf("HTTP %d %s request_id %q: %w", apiErr.StatusCode, apiErr.Type(), apiErr.RequestID, ErrProviderRequest)
	}

	// SDK 오류 문자열에 요청·응답 본문이 포함될 수 있으므로 오류 식별자만 남긴다.
	return ErrProviderRequest
}
