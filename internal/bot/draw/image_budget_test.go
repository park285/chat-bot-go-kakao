package draw

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestBudgetedImageCreator(t *testing.T) {
	t.Run("primary success", testBudgetedPrimarySuccess)
	t.Run("primary error returned unwrapped", testBudgetedPrimaryErrorPassthrough)
	t.Run("ErrNoImageGenerated preserved", testBudgetedNoImageGeneratedPassthrough)
	t.Run("zero primary timeout uses parent context budget", testBudgetedZeroPrimaryTimeoutUsesParentBudget)
	t.Run("edit primary error preserved", testBudgetedEditPrimaryErrorPreserved)
	t.Run("primary attempt preserves cleanup reserve", testBudgetedPrimaryAttemptPreservesReserve)
	t.Run("parent deadline propagates to generate", testBudgetedParentDeadlinePropagatesToGenerate)
	t.Run("insufficient reserve skips primary", testBudgetedInsufficientReserveSkipsAttempt)
	t.Run("edit primary attempt preserves cleanup reserve", testBudgetedEditPrimaryAttemptPreservesReserve)
	t.Run("parent deadline propagates to edit", testBudgetedParentDeadlinePropagatesToEdit)
	t.Run("insufficient reserve skips edit", testBudgetedInsufficientReserveSkipsEdit)
}

func testBudgetedPrimarySuccess(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	creator := NewBudgetedImageCreator(primary, time.Second, 0)

	got, err := creator.GenerateImage(t.Context(), "p", "s")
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

func testBudgetedPrimaryErrorPassthrough(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary error")
	primary := &controllableImageCreator{err: primaryErr}
	creator := NewBudgetedImageCreator(primary, time.Second, 0)

	_, err := creator.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, primaryErr) {
		t.Errorf("expected primary error %v, got %v", primaryErr, err)
	}
}

func testBudgetedNoImageGeneratedPassthrough(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: ErrNoImageGenerated}
	creator := NewBudgetedImageCreator(primary, time.Second, 0)

	_, err := creator.GenerateImage(t.Context(), "p", "s")
	if !errors.Is(err, ErrNoImageGenerated) {
		t.Errorf("expected ErrNoImageGenerated, got %v", err)
	}
}

func testBudgetedZeroPrimaryTimeoutUsesParentBudget(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{
		result: newTestResult(),
		delay:  150 * time.Millisecond,
	}
	creator := NewBudgetedImageCreator(primary, 0, 0)

	ctx, cancel := context.WithTimeout(t.Context(), 250*time.Millisecond)
	defer cancel()

	got, err := creator.GenerateImage(ctx, "p", "s")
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

func testBudgetedEditPrimaryErrorPreserved(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary edit failed")
	primary := &controllableImageEditor{editErr: primaryErr}
	creator := NewBudgetedImageCreator(primary, time.Second, 0)

	_, err := creator.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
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

func TestBudgetedEditUnsupportedPrimaryReturnsSentinel(t *testing.T) {
	primary := &controllableImageCreator{result: newTestResult()}
	creator := NewBudgetedImageCreator(primary, time.Second, 0)

	_, err := creator.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
	})
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageEditUnsupported", err)
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}
}
