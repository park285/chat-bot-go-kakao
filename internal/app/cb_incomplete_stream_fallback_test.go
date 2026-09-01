package app

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	drawgeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/draw/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw/imagecreator"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type stubImageCreator struct {
	result *draw.DrawImageResult
	err    error
	calls  int
}

func (c *stubImageCreator) GenerateImage(_ context.Context, _, _ string) (*draw.DrawImageResult, error) {
	c.calls++

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}

func TestIncompleteStream_NoFallback_23325edd(t *testing.T) {
	t.Parallel()

	if mapped := imagecreator.MapCliproxyImageError(cliproxy.ErrIncompleteImageStream); !errors.Is(mapped, draw.ErrNoImageGenerated) {
		t.Fatalf("mapCliproxyImageError(ErrIncompleteImageStream) = %v, want draw.ErrNoImageGenerated", mapped)
	}

	primary := &stubImageCreator{err: imagecreator.MapCliproxyImageError(cliproxy.ErrIncompleteImageStream)}
	chain := drawgeneration.NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	_, err := chain.GenerateImage(t.Context(), "prompt", "system")
	if err == nil {
		t.Fatal("chain returned success; incomplete-stream refusal must surface as terminal error")
	}

	if !errors.Is(err, draw.ErrNoImageGenerated) {
		t.Fatalf("chain error = %v, want terminal draw.ErrNoImageGenerated", err)
	}

	if primary.calls != 1 {
		t.Fatalf("primary was called %d times, want exactly 1 (no retry, no second creator)", primary.calls)
	}
}
