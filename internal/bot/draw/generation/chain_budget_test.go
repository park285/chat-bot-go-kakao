package generation

import (
	"context"
	"errors"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

func assertAttemptReserve(t *testing.T, parentDeadline, attemptDeadline time.Time, cleanupReserve time.Duration) {
	t.Helper()

	if attemptDeadline.IsZero() {
		t.Fatal("attempt context has no deadline")
	}

	const (
		clockSkewTolerance = 5 * time.Millisecond
		overReserveLimit   = 20 * time.Millisecond
	)

	if imageAttemptHandoffSlack <= clockSkewTolerance {
		t.Fatalf("imageAttemptHandoffSlack = %s, must exceed clock skew tolerance %s", imageAttemptHandoffSlack, clockSkewTolerance)
	}

	want := cleanupReserve + imageAttemptHandoffSlack

	if gap := parentDeadline.Sub(attemptDeadline); gap < want-clockSkewTolerance || gap > want+overReserveLimit {
		t.Fatalf("attempt context reserve = %s, want %s (-%s/+%s)", gap, want, clockSkewTolerance, overReserveLimit)
	}
}

func testChainedPrimaryAttemptPreservesReserve(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, 2*time.Second, 40*time.Millisecond)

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

	if got == nil || primary.calls != 1 {
		t.Fatalf("result = %#v, primary.calls = %d, want primary success", got, primary.calls)
	}

	assertAttemptReserve(t, parentDeadline, primary.deadline, 40*time.Millisecond)
}

func testChainedParentDeadlinePropagatesToGenerate(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{delay: 200 * time.Millisecond, result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	ctx, cancel := context.WithTimeout(t.Context(), 30*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImage(ctx, "p", "s")
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("GenerateImage() error = %v, want parent deadline", err)
	}
}

func testChainedInsufficientReserveSkipsAttempt(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 90*time.Millisecond)

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImage(ctx, "p", "s")
	if !errors.Is(err, draw.ErrInsufficientImageBudget) {
		t.Fatalf("GenerateImage() error = %v, want ErrInsufficientImageBudget", err)
	}

	if primary.calls != 0 {
		t.Fatalf("primary.calls = %d, want no attempt", primary.calls)
	}
}

func testChainedEditPrimaryAttemptPreservesReserve(t *testing.T) {
	t.Helper()

	primary := &controllableImageEditor{editResult: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, 2*time.Second, 40*time.Millisecond)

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

	if got == nil || primary.editCalls != 1 {
		t.Fatalf("result = %#v, primary.editCalls = %d, want primary edit success", got, primary.editCalls)
	}

	assertAttemptReserve(t, parentDeadline, primary.editDeadline, 40*time.Millisecond)
}

func testChainedParentDeadlinePropagatesToEdit(t *testing.T) {
	t.Helper()

	primary := &controllableImageEditor{editDelay: 200 * time.Millisecond, editResult: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 0)

	ctx, cancel := context.WithTimeout(t.Context(), 30*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImageEdit(ctx, &draw.DrawImageEditRequest{Prompt: testActionEdit})
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("GenerateImageEdit() error = %v, want parent deadline", err)
	}
}

func testChainedInsufficientReserveSkipsEdit(t *testing.T) {
	t.Helper()

	primary := &controllableImageEditor{editResult: newTestResult()}
	chain := NewChainedImageCreatorWithReserves(primary, time.Second, 90*time.Millisecond)

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	_, err := chain.GenerateImageEdit(ctx, &draw.DrawImageEditRequest{Prompt: testActionEdit})
	if !errors.Is(err, draw.ErrInsufficientImageBudget) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrInsufficientImageBudget", err)
	}

	const wantMsg = "generate image edit with primary editor: create primary image edit context: insufficient image generation budget"

	if err.Error() != wantMsg {
		t.Fatalf("GenerateImageEdit() error = %q, want %q", err.Error(), wantMsg)
	}

	if primary.editCalls != 0 {
		t.Fatalf("primary.editCalls = %d, want no attempt", primary.editCalls)
	}
}
