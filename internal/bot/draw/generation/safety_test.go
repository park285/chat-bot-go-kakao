package generation

import (
	"errors"
	"testing"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

func TestCB02ImageSafetyRefusalIsTerminal_563d298b(t *testing.T) {
	primary := &controllableImageCreator{err: draw.ErrImageGenerationRefused}

	chain := NewChainedImageCreatorWithReserves(primary, 0, 0)

	_, err := chain.GenerateImage(t.Context(), "prompt", "system")
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("error = %v, want ErrImageGenerationRefused", err)
	}

	if primary.calls != 1 {
		t.Fatalf("primary calls = %d, want 1", primary.calls)
	}
}
