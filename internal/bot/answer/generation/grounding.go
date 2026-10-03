package generation

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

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
	result         websearch.Result
	contextMessage cliproxy.Message
	applied        bool
}

// startAskGrounding은 grounding을 별도 goroutine에서 시작하고 결과를 기다리는 함수를 돌려준다.
// 입력이 promptText뿐이고 결과 주입은 applyTo가 맡으므로 prompt 준비와 pre-generation compaction이
// 도는 동안 왕복을 겹쳐 숨길 수 있다. 반환된 함수는 실패 경로에서도 반드시 호출해 goroutine을 회수한다.
func (e Engine) startAskGrounding(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
) func() askGrounding {
	if e.Deps.WebSearchGrounder == nil {
		return func() askGrounding { return askGrounding{} }
	}

	var (
		done      = make(chan struct{})
		grounding askGrounding
	)

	go func() {
		defer close(done)

		panicguard.Run(e.Deps.Logger, panicguard.Goroutine, "ask_web_search_grounding", func() {
			grounding = e.runAskGrounding(ctx, meta, promptText)
		})
	}()

	return func() askGrounding {
		<-done

		return grounding
	}
}

func (e Engine) runAskGrounding(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
) askGrounding {
	grounder := e.Deps.WebSearchGrounder
	if grounder == nil {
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
		e.finishGrounding(ctx, meta, "web_search_grounding_failed", websearch.GroundingStatusFailed, []slog.Attr{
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
		e.finishGrounding(ctx, meta, "web_search_grounding_skipped", websearch.GroundingStatusNoSearch, []slog.Attr{
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Int("search_requests", result.SearchRequests),
		})

		return askGrounding{}
	}

	e.finishGrounding(ctx, meta, "web_search_grounding_succeeded", websearch.GroundingStatusSucceeded, []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("search_requests", result.SearchRequests),
		slog.Int("source_count", len(result.Sources)),
	})

	return askGrounding{result: result, contextMessage: contextMessage, applied: true}
}

// applyTo는 수집한 근거를 준비가 끝난 요청에 주입한다.
func (g askGrounding) applyTo(req *cliproxy.CompletionRequest) {
	if !g.applied || req == nil {
		return
	}

	req.Messages = contextmessages.Insert(req.Messages, g.contextMessage)
}

func (e Engine) finishGrounding(ctx context.Context, meta *types.MessageContext, stage, status string, attrs []slog.Attr) {
	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, parse.CommandAsk, stage, attrs)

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
