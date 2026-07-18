package app

import (
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

type stubImageCreator struct {
	result *bot.DrawImageResult
	err    error
	calls  int
}

func (c *stubImageCreator) GenerateImage(_ context.Context, _, _ string) (*bot.DrawImageResult, error) {
	c.calls++

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}

func TestIncompleteStream_NoFallback_23325edd(t *testing.T) {
	t.Parallel()

	if mapped := mapCliproxyTerminalNoImage(cliproxy.ErrIncompleteImageStream); !errors.Is(mapped, draw.ErrNoImageGenerated) {
		t.Fatalf("mapCliproxyTerminalNoImage(ErrIncompleteImageStream) = %v, want draw.ErrNoImageGenerated", mapped)
	}

	primary := &stubImageCreator{err: mapCliproxyTerminalNoImage(cliproxy.ErrIncompleteImageStream)}
	fallback := &stubImageCreator{result: &bot.DrawImageResult{MIMEType: "image/png", ImageData: []byte("gemini-png")}}

	chain := draw.NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, slog.New(slog.DiscardHandler))

	_, err := chain.GenerateImage(t.Context(), "prompt", "system")
	if err == nil {
		t.Fatal("chain returned success; incomplete-stream refusal must surface as terminal error")
	}

	if !errors.Is(err, draw.ErrNoImageGenerated) {
		t.Fatalf("chain error = %v, want terminal draw.ErrNoImageGenerated", err)
	}

	if fallback.calls != 0 {
		t.Fatalf("fallback was called %d times; incomplete-stream refusal must not fall back to Gemini", fallback.calls)
	}
}
