package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type chatGenerator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
	CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
}

type fallbackChatGenerator struct {
	primary  chatGenerator
	fallback chatGenerator
	logger   *slog.Logger
}

type strictStructuredOutputCapable interface {
	SupportsStrictStructuredOutputs() bool
}

type nativeWebSearchCapable interface {
	SupportsNativeWebSearch() bool
}

type inputTokenCounter interface {
	CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error)
}

func (g *fallbackChatGenerator) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	out, err := g.primary.Complete(ctx, req)
	if err == nil {
		return out, nil
	}

	if ctx.Err() != nil {
		return out, fmt.Errorf("primary chat completion: %w", err)
	}

	if req != nil && req.DisableRetries {
		return out, fmt.Errorf("primary chat completion; retries disabled: %w", err)
	}

	if !nativeWebSearchFallbackCompatible(req, g.fallback) {
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion; native web search fallback unavailable: %w", err)
	}

	if !strictFallbackCompatible(req, g.fallback) {
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion; strict fallback unavailable: %w", err)
	}

	g.warnFallback("complete", err)

	out, fallbackErr := g.fallback.Complete(ctx, fallbackCompletionRequest(req))
	if fallbackErr != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("fallback chat completion: %w", errors.Join(err, fallbackErr))
	}

	return out, nil
}

func (g *fallbackChatGenerator) CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	guardedFirstToken := onceFirstToken(onFirstToken)

	out, err := g.primary.CompleteStream(ctx, req, guardedFirstToken)
	if err == nil {
		return out, nil
	}

	if ctx.Err() != nil {
		return out, fmt.Errorf("primary chat completion stream: %w", err)
	}

	if req != nil && req.DisableRetries {
		return out, fmt.Errorf("primary chat completion stream; retries disabled: %w", err)
	}

	if !nativeWebSearchFallbackCompatible(req, g.fallback) {
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion stream; native web search fallback unavailable: %w", err)
	}

	if !strictFallbackCompatible(req, g.fallback) {
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion stream; strict fallback unavailable: %w", err)
	}

	g.warnFallback("complete_stream", err)

	out, fallbackErr := g.fallback.CompleteStream(ctx, fallbackCompletionRequest(req), guardedFirstToken)
	if fallbackErr != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("fallback chat completion stream: %w", errors.Join(err, fallbackErr))
	}

	return out, nil
}

func (g *fallbackChatGenerator) CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error) {
	counter, ok := g.primary.(inputTokenCounter)
	if !ok {
		return 0, cliproxy.ErrInputTokenCountUnsupported
	}

	tokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		return 0, fmt.Errorf("count primary input tokens: %w", err)
	}

	return tokens, nil
}

func nativeWebSearchFallbackCompatible(req *cliproxy.CompletionRequest, fallback chatGenerator) bool {
	if req != nil && req.AllowWebSearch {
		capable, ok := fallback.(nativeWebSearchCapable)

		return ok && capable.SupportsNativeWebSearch()
	}

	return true
}

func strictFallbackCompatible(req *cliproxy.CompletionRequest, fallback chatGenerator) bool {
	if req == nil || req.ResponseFormat == nil || !req.ResponseFormat.Strict {
		return true
	}

	capable, ok := fallback.(strictStructuredOutputCapable)

	return ok && capable.SupportsStrictStructuredOutputs()
}

func (g *fallbackChatGenerator) warnFallback(op string, err error) {
	if g.logger == nil {
		return
	}

	g.logger.Warn("chat_generator_primary_failed_falling_back",
		slog.String("op", op),
		slog.Any("error", err))
}

func onceFirstToken(onFirstToken cliproxy.FirstTokenFunc) cliproxy.FirstTokenFunc {
	if onFirstToken == nil {
		return nil
	}

	var once sync.Once

	return func() {
		once.Do(onFirstToken)
	}
}

// CompletionRequest의 model·reasoning effort override는 primary 제공자 전용이므로
// 폴백 요청에서는 비워 폴백 클라이언트의 기본 설정을 사용한다.
func fallbackCompletionRequest(req *cliproxy.CompletionRequest) *cliproxy.CompletionRequest {
	if req == nil {
		return nil
	}

	clone := *req

	clone.Model = ""
	clone.ReasoningEffort = ""

	return &clone
}
