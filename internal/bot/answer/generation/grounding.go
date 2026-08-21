package generation

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contextmessages"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const (
	defaultWebSearchGroundingTimeout = 30 * time.Second
	webSearchGroundingContextTitle   = "웹 검색 근거"
)

type askGrounding struct {
	result  websearch.Result
	applied bool
}

func (e Engine) groundAskRequest(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	req *cliproxy.CompletionRequest,
) askGrounding {
	grounder := e.Deps.WebSearchGrounder
	if grounder == nil || req == nil {
		return askGrounding{}
	}

	timeout := e.Deps.WebSearchGroundingTimeout
	if timeout <= 0 {
		timeout = defaultWebSearchGroundingTimeout
	}

	groundCtx, cancel := context.WithTimeout(ctx, timeout)
	defer cancel()

	startedAt := time.Now()

	result, err := grounder.Ground(groundCtx, promptText)
	if err != nil {
		e.finishGrounding(meta, "web_search_grounding_failed", websearch.GroundingStatusFailed, []slog.Attr{
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Any("error", err),
		})

		return askGrounding{}
	}

	result = result.Normalized()

	var contextMessage cliproxy.Message

	if result.Searched() {
		contextMessage = prompt.BuildUntrustedContextMessage(webSearchGroundingContextTitle, result.Brief)
	}

	if contextMessage.Content == "" {
		e.finishGrounding(meta, "web_search_grounding_skipped", websearch.GroundingStatusNoSearch, []slog.Attr{
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Int("search_requests", result.SearchRequests),
		})

		return askGrounding{}
	}

	req.Messages = contextmessages.Insert(req.Messages, contextMessage)

	e.finishGrounding(meta, "web_search_grounding_succeeded", websearch.GroundingStatusSucceeded, []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("search_requests", result.SearchRequests),
		slog.Int("source_count", len(result.Sources)),
	})

	return askGrounding{result: result, applied: true}
}

func (e Engine) finishGrounding(meta *types.MessageContext, stage, status string, attrs []slog.Attr) {
	e.Deps.Runtime.LogAnswerPipelineStage(meta, parse.CommandAsk, stage, attrs)

	if metrics, ok := e.Deps.Metrics.(contracts.WebSearchGroundingMetrics); ok {
		metrics.ObserveWebSearchGrounding(status)
	}
}

func (g askGrounding) overlay(answer *cliproxy.CompletionResult) {
	if !g.applied || answer == nil {
		return
	}

	if answer.WebSearchCalls == 0 {
		answer.WebSearchCalls = g.result.SearchRequests
	}

	if len(answer.Citations) == 0 {
		answer.Citations = cliproxy.CitationMetadata(g.result.Sources)
	}
}
