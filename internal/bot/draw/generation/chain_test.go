package generation

import (
	"context"
	"errors"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	testImageMimePng = "image/png"
	testActionEdit   = "edit"
)

type controllableImageCreator struct {
	result   *draw.DrawImageResult
	err      error
	delay    time.Duration
	calls    int
	deadline time.Time
}

func (c *controllableImageCreator) GenerateImage(ctx context.Context, _, _ string) (*draw.DrawImageResult, error) {
	c.calls++

	c.deadline, _ = ctx.Deadline()

	if c.delay > 0 {
		select {
		case <-time.After(c.delay):
		case <-ctx.Done():
			return nil, ctx.Err()
		}
	}

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}

type controllableImageEditor struct {
	controllableImageCreator

	editResult   *draw.DrawImageResult
	editErr      error
	editDelay    time.Duration
	editCalls    int
	editDeadline time.Time
}

func (c *controllableImageEditor) GenerateImageEdit(ctx context.Context, _ *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	c.editCalls++

	c.editDeadline, _ = ctx.Deadline()

	if c.editDelay > 0 {
		select {
		case <-time.After(c.editDelay):
		case <-ctx.Done():
			return nil, ctx.Err()
		}
	}

	if c.editErr != nil {
		return nil, c.editErr
	}

	if c.editResult != nil {
		return c.editResult, nil
	}

	return c.result, nil
}

func newTestResult() *draw.DrawImageResult {
	return &draw.DrawImageResult{MIMEType: testImageMimePng, ImageData: []byte("fake-png")}
}

func TestChainedImageCreator(t *testing.T) {
	t.Run("primary success", testChainedPrimarySuccess)
	t.Run("primary error returned unwrapped", testChainedPrimaryErrorPassthrough)
	t.Run("ErrNoImageGenerated preserved", testChainedNoImageGeneratedPassthrough)
	t.Run("zero primary timeout uses parent context budget", testChainedZeroPrimaryTimeoutUsesParentBudget)
	t.Run("edit primary error preserved", testChainedEditPrimaryErrorPreserved)
	t.Run("primary attempt preserves cleanup reserve", testChainedPrimaryAttemptPreservesReserve)
	t.Run("parent deadline propagates to generate", testChainedParentDeadlinePropagatesToGenerate)
	t.Run("insufficient reserve skips primary", testChainedInsufficientReserveSkipsAttempt)
	t.Run("edit primary attempt preserves cleanup reserve", testChainedEditPrimaryAttemptPreservesReserve)
	t.Run("parent deadline propagates to edit", testChainedParentDeadlinePropagatesToEdit)
	t.Run("insufficient reserve skips edit", testChainedInsufficientReserveSkipsEdit)
}

func testChainedPrimarySuccess(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	got, err := chain.GenerateImage(t.Context(), "p", "s")
	if err != nil {
		t.Fatalf("expected no error, got %v", err)
	}

	if got == nil {
		t.Fatal("expected result, got nil")
	}

	if primary.calls != 1 {
		t.Errorf("primary.calls = %d, want 1", primary.calls)
	}
}

func testChainedPrimaryErrorPassthrough(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary error")
	primary := &controllableImageCreator{err: primaryErr}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, primaryErr) {
		t.Errorf("expected primary error %v, got %v", primaryErr, err)
	}
}

func testChainedNoImageGeneratedPassthrough(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: draw.ErrNoImageGenerated}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if !errors.Is(err, draw.ErrNoImageGenerated) {
		t.Errorf("expected ErrNoImageGenerated, got %v", err)
	}
}

func testChainedZeroPrimaryTimeoutUsesParentBudget(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{
		result: newTestResult(),
		delay:  150 * time.Millisecond,
	}
	chain := NewChainedImageCreatorWithReserves(primary, 0, 0)

	ctx, cancel := context.WithTimeout(t.Context(), 250*time.Millisecond)
	defer cancel()

	got, err := chain.GenerateImage(ctx, "p", "s")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if got == nil {
		t.Fatal("expected result, got nil")
	}

	if primary.calls != 1 {
		t.Errorf("primary.calls = %d, want 1", primary.calls)
	}
}

func testChainedEditPrimaryErrorPreserved(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary edit failed")
	primary := &controllableImageEditor{editErr: primaryErr}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	_, err := chain.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
	})
	if !errors.Is(err, primaryErr) {
		t.Fatalf("GenerateImageEdit() error = %v, want primary edit error", err)
	}

	const wantMsg = "generate image edit with primary editor: generate image edit with primary: primary edit failed"

	if err.Error() != wantMsg {
		t.Errorf("GenerateImageEdit() error = %q, want %q", err.Error(), wantMsg)
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}
}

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
