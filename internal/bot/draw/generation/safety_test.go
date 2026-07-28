package generation

import (
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

type recordingImageCreator struct {
	calls  int
	result *draw.DrawImageResult
	err    error
}

func (r *recordingImageCreator) GenerateImage(context.Context, string, string) (*draw.DrawImageResult, error) {
	r.calls++

	if r.err != nil {
		return nil, r.err
	}

	return r.result, nil
}

func TestCB02ImageSafetyRefusalDoesNotFallback_563d298b(t *testing.T) {
	primary := &recordingImageCreator{err: draw.ErrImageGenerationRefused}
	fallback := &recordingImageCreator{result: &draw.DrawImageResult{ImageData: []byte("fallback")}}

	chain := NewChainedImageCreator(primary, fallback, 0, 0, slog.Default())

	_, err := chain.GenerateImage(t.Context(), "prompt", "system")
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("error = %v, want ErrImageGenerationRefused", err)
	}

	if primary.calls != 1 {
		t.Fatalf("primary calls = %d, want 1", primary.calls)
	}

	if fallback.calls != 0 {
		t.Fatalf("fallback calls = %d, want 0 (safety refusal must be terminal)", fallback.calls)
	}
}

func TestCB02NonRefusalErrorStillFallsBack_563d298b(t *testing.T) {
	primary := &recordingImageCreator{err: errors.New("transient backend error")}
	fallback := &recordingImageCreator{result: &draw.DrawImageResult{ImageData: []byte("fallback")}}

	chain := NewChainedImageCreator(primary, fallback, 0, 0, slog.Default())

	ctx, cancel := context.WithTimeout(t.Context(), time.Minute)
	defer cancel()

	result, err := chain.GenerateImage(ctx, "prompt", "system")
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if result == nil {
		t.Fatal("result = nil, want fallback result")
	}

	if fallback.calls != 1 || string(result.ImageData) != "fallback" {
		t.Fatalf("fallback calls = %d result = %q, want fallback used", fallback.calls, result.ImageData)
	}
}
