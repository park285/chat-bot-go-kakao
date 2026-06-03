package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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

func (g *fallbackChatGenerator) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	out, err := g.primary.Complete(ctx, req)
	if err == nil {
		return out, nil
	}

	if ctx.Err() != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion: %w", err)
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
		return cliproxy.CompletionResult{}, fmt.Errorf("primary chat completion stream: %w", err)
	}

	g.warnFallback("complete_stream", err)

	out, fallbackErr := g.fallback.CompleteStream(ctx, fallbackCompletionRequest(req), guardedFirstToken)
	if fallbackErr != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("fallback chat completion stream: %w", errors.Join(err, fallbackErr))
	}

	return out, nil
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

// 세션이 고른 모델·reasoning effort는 primary 제공자 전용이라 폴백 요청에서는 비워
// 폴백 클라이언트의 기본 모델로 강제한다.
func fallbackCompletionRequest(req *cliproxy.CompletionRequest) *cliproxy.CompletionRequest {
	if req == nil {
		return nil
	}

	clone := *req

	clone.Model = ""
	clone.ReasoningEffort = ""

	return &clone
}
