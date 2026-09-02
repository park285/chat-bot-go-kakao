package generation

import (
	"errors"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestChainedEditUnsupportedPrimaryReturnsSentinel(t *testing.T) {
	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	_, err := chain.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
	})
	if !errors.Is(err, draw.ErrImageEditUnsupported) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageEditUnsupported", err)
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}
}
