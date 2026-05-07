package bot

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type controllableImageCreator struct {
	result *DrawImageResult
	err    error
	delay  time.Duration
	calls  int
}

//nolint:wrapcheck // Test stub passes through context errors to simulate real cancellation behavior.
func (c *controllableImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	c.calls++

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

	editResult *DrawImageResult
	editErr    error
	editCalls  int
}

func (c *controllableImageEditor) GenerateImageEdit(_ context.Context, _ *DrawImageEditRequest) (*DrawImageResult, error) {
	c.editCalls++

	if c.editErr != nil {
		return nil, c.editErr
	}

	if c.editResult != nil {
		return c.editResult, nil
	}

	return c.result, nil
}

func noopLogger() *slog.Logger {
	return slog.New(slog.NewTextHandler(io.Discard, nil))
}

func newTestResult() *DrawImageResult {
	return &DrawImageResult{MIMEType: "image/png", ImageData: []byte("fake-png")}
}

func TestChainedImageCreator(t *testing.T) {
	t.Run("primary success fallback not called", testChainedPrimarySuccess)
	t.Run("primary fails fallback success", testChainedFallbackSuccess)
	t.Run("primary invalid api key disables future primary attempts", testChainedInvalidAPIKeyDisablesPrimary)
	t.Run("both fail returns error", testChainedBothFail)
	t.Run("no fallback on context.Canceled", testChainedNoCanceledFallback)
	t.Run("no fallback on gemini.ErrNoImagePart", testChainedNoErrNoImagePartFallback)
	t.Run("fallback on image generation refusal", testChainedImageGenerationRefusalFallback)
	t.Run("timeout budget insufficient fallback skipped", testChainedInsufficientBudget)
	t.Run("zero primary timeout uses parent context budget", testChainedZeroPrimaryTimeoutUsesParentBudget)
	t.Run("nil fallback returns primary error", testChainedNilFallback)
	t.Run("edit unsupported primary uses fallback editor", testChainedEditUnsupportedPrimaryUsesFallbackEditor)
	t.Run("edit fallback unsupported preserves primary edit error", testChainedEditFallbackUnsupportedPreservesPrimaryError)
	t.Run("edit unsupported chain does not generate fallback", testChainedEditUnsupportedDoesNotGenerateFallback)
}

func testChainedPrimarySuccess(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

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

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0", fallback.calls)
	}
}

func testChainedFallbackSuccess(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: errors.New("primary error")}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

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

	if fallback.calls != 1 {
		t.Errorf("fallback.calls = %d, want 1", fallback.calls)
	}
}

func testChainedInvalidAPIKeyDisablesPrimary(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: errors.New("generate image: API_KEY_INVALID")}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	for range 2 {
		got, err := chain.GenerateImage(t.Context(), "p", "s")
		if err != nil {
			t.Fatalf("GenerateImage() error = %v", err)
		}

		if got == nil {
			t.Fatal("expected result, got nil")
		}
	}

	if primary.calls != 1 {
		t.Errorf("primary.calls = %d, want 1 after invalid-key disable", primary.calls)
	}

	if fallback.calls != 2 {
		t.Errorf("fallback.calls = %d, want 2", fallback.calls)
	}
}

func testChainedBothFail(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary error")
	fallbackErr := errors.New("fallback error")
	primary := &controllableImageCreator{err: primaryErr}
	fallback := &controllableImageCreator{err: fallbackErr}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, fallbackErr) {
		t.Errorf("expected fallback error %v, got %v", fallbackErr, err)
	}
}

func testChainedNoCanceledFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: context.Canceled}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0 (should not be called on context.Canceled)", fallback.calls)
	}
}

func testChainedNoErrNoImagePartFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: gemini.ErrNoImagePart}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, gemini.ErrNoImagePart) {
		t.Errorf("expected ErrNoImagePart, got %v", err)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0 (should not be called on ErrNoImagePart)", fallback.calls)
	}
}

func testChainedImageGenerationRefusalFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: fmt.Errorf("generate image: %w", ErrImageGenerationRefused)}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	got, err := chain.GenerateImage(t.Context(), "p", "s")
	if err != nil {
		t.Fatalf("expected fallback success, got %v", err)
	}

	if got == nil {
		t.Fatal("expected fallback result, got nil")
	}

	if fallback.calls != 1 {
		t.Errorf("fallback.calls = %d, want 1 (should be called on ErrImageGenerationRefused)", fallback.calls)
	}
}

func testChainedInsufficientBudget(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary timeout")
	primary := &controllableImageCreator{err: primaryErr}
	fallback := &controllableImageCreator{result: newTestResult()}

	// minFallback = 5s but context deadline is only 50ms away
	chain := NewChainedImageCreator(primary, fallback, time.Second, 5*time.Second, noopLogger())

	ctx, cancel := context.WithDeadline(t.Context(), time.Now().Add(50*time.Millisecond))
	defer cancel()

	_, err := chain.GenerateImage(ctx, "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0 (insufficient budget)", fallback.calls)
	}
}

func testChainedZeroPrimaryTimeoutUsesParentBudget(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{
		result: newTestResult(),
		delay:  150 * time.Millisecond,
	}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, 0, 50*time.Millisecond, noopLogger())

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

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0", fallback.calls)
	}
}

func testChainedNilFallback(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary error")
	primary := &controllableImageCreator{err: primaryErr}
	chain := NewChainedImageCreator(primary, nil, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, primaryErr) {
		t.Errorf("expected primary error %v, got %v", primaryErr, err)
	}
}

func testChainedEditUnsupportedPrimaryUsesFallbackEditor(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	fallback := &controllableImageEditor{editResult: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	got, err := chain.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    "edit",
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if got == nil {
		t.Fatal("expected result, got nil")
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}

	if fallback.editCalls != 1 {
		t.Errorf("fallback.editCalls = %d, want 1", fallback.editCalls)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0", fallback.calls)
	}
}

func testChainedEditFallbackUnsupportedPreservesPrimaryError(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary edit failed")
	primary := &controllableImageEditor{editErr: primaryErr}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    "edit",
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
	})
	if !errors.Is(err, primaryErr) {
		t.Fatalf("GenerateImageEdit() error = %v, want primary edit error", err)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0", fallback.calls)
	}
}

func testChainedEditUnsupportedDoesNotGenerateFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, nil, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    "edit",
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
	})
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageEditUnsupported", err)
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}
}

func TestDrawControllerGenerateDrawImage_EditRequestRequiresEditor(t *testing.T) {
	t.Parallel()

	creator := &controllableImageCreator{result: newTestResult()}
	svc := &Service{serviceFeatureDeps: &serviceFeatureDeps{imageCreator: creator}}

	_, err := (drawController{svc}).generateDrawImage(t.Context(), drawGenerationRequest{
		edit: &DrawImageEditRequest{
			Prompt:    "edit",
			BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
		},
	})
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("generateDrawImage() error = %v, want ErrImageEditUnsupported", err)
	}

	if creator.calls != 0 {
		t.Fatalf("creator.calls = %d, want 0", creator.calls)
	}
}
