package generation

import (
	"context"
	"errors"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

func testChainedPrimaryAttemptPreservesReserves(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary failed")
	primary := &controllableImageCreator{err: primaryErr}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, fallback, 2*time.Second, 80*time.Millisecond, 40*time.Millisecond, noopLogger())

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	parentDeadline, ok := ctx.Deadline()
	if !ok {
		t.Fatal("parent context has no deadline")
	}

	got, err := chain.GenerateImage(ctx, "p", "s")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if got == nil || fallback.calls != 1 {
		t.Fatalf("result = %#v, fallback.calls = %d, want fallback success", got, fallback.calls)
	}

	if primary.deadline.IsZero() {
		t.Fatal("primary context has no deadline")
	}

	if reserved := parentDeadline.Sub(primary.deadline); reserved < 120*time.Millisecond {
		t.Fatalf("primary context reserve = %s, want at least %s", reserved, 120*time.Millisecond)
	}
}

func testChainedParentDeadlinePreventsGenerateFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{delay: 200 * time.Millisecond, result: newTestResult()}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, fallback, time.Second, 0, 0, noopLogger())

	ctx, cancel := context.WithTimeout(t.Context(), 30*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImage(ctx, "p", "s")
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("GenerateImage() error = %v, want parent deadline", err)
	}

	if fallback.calls != 0 {
		t.Fatalf("fallback.calls = %d, want 0 after parent expiry", fallback.calls)
	}
}

func testChainedInsufficientReservesSkipAttempts(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, fallback, time.Second, 50*time.Millisecond, 40*time.Millisecond, noopLogger())

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImage(ctx, "p", "s")
	if !errors.Is(err, draw.ErrInsufficientImageBudget) {
		t.Fatalf("GenerateImage() error = %v, want ErrInsufficientImageBudget", err)
	}

	if primary.calls != 0 || fallback.calls != 0 {
		t.Fatalf("calls = primary:%d fallback:%d, want no attempt", primary.calls, fallback.calls)
	}
}

func testChainedEditPrimaryAttemptPreservesReserves(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary edit failed")
	primary := &controllableImageEditor{editErr: primaryErr}
	fallback := &controllableImageEditor{editResult: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, fallback, 2*time.Second, 80*time.Millisecond, 40*time.Millisecond, noopLogger())

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	parentDeadline, ok := ctx.Deadline()
	if !ok {
		t.Fatal("parent context has no deadline")
	}

	got, err := chain.GenerateImageEdit(ctx, &draw.DrawImageEditRequest{Prompt: testActionEdit})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if got == nil || fallback.editCalls != 1 {
		t.Fatalf("result = %#v, fallback.editCalls = %d, want fallback edit success", got, fallback.editCalls)
	}

	if primary.editDeadline.IsZero() {
		t.Fatal("primary edit context has no deadline")
	}

	if reserved := parentDeadline.Sub(primary.editDeadline); reserved < 120*time.Millisecond {
		t.Fatalf("primary edit context reserve = %s, want at least %s", reserved, 120*time.Millisecond)
	}
}

func testChainedParentDeadlinePreventsEditFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageEditor{editDelay: 200 * time.Millisecond, editResult: newTestResult()}
	fallback := &controllableImageEditor{editResult: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, fallback, time.Second, 0, 0, noopLogger())

	ctx, cancel := context.WithTimeout(t.Context(), 30*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImageEdit(ctx, &draw.DrawImageEditRequest{Prompt: testActionEdit})
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("GenerateImageEdit() error = %v, want parent deadline", err)
	}

	if fallback.editCalls != 0 {
		t.Fatalf("fallback.editCalls = %d, want 0 after parent expiry", fallback.editCalls)
	}
}
