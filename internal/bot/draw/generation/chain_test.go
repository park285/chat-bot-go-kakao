package generation

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"testing"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

const (
	testImageMimePng = "image/png"
	testRoomID       = "room"
	testUserID       = "user"
	testActionEdit   = "edit"
)

type controllableImageCreator struct {
	result   *draw.DrawImageResult
	err      error
	delay    time.Duration
	calls    int
	deadline time.Time
}

//nolint:wrapcheck // 테스트 stub은 실제 취소 동작을 재현하려고 context 에러를 그대로 통과시킨다.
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

//nolint:wrapcheck // 테스트 stub은 실제 취소 동작과 주입된 sentinel을 그대로 재현한다.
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

func noopLogger() *slog.Logger {
	return slog.New(slog.DiscardHandler)
}

func newTestResult() *draw.DrawImageResult {
	return &draw.DrawImageResult{MIMEType: testImageMimePng, ImageData: []byte("fake-png")}
}

func TestChainedImageCreator(t *testing.T) {
	t.Run("primary success fallback not called", testChainedPrimarySuccess)
	t.Run("primary fails fallback success", testChainedFallbackSuccess)
	t.Run("primary invalid api key disables future primary attempts", testChainedInvalidAPIKeyDisablesPrimary)
	t.Run("both fail returns error", testChainedBothFail)
	t.Run("no fallback on context.Canceled", testChainedNoCanceledFallback)
	t.Run("no fallback on ErrNoImageGenerated", testChainedNoImageGeneratedFallback)
	t.Run("fallback on image generation refusal", testChainedImageGenerationRefusalFallback)
	t.Run("timeout budget insufficient fallback skipped", testChainedInsufficientBudget)
	t.Run("zero primary timeout uses parent context budget", testChainedZeroPrimaryTimeoutUsesParentBudget)
	t.Run("nil fallback returns primary error", testChainedNilFallback)
	t.Run("edit unsupported primary uses fallback editor", testChainedEditUnsupportedPrimaryUsesFallbackEditor)
	t.Run("edit fallback unsupported preserves primary edit error", testChainedEditFallbackUnsupportedPreservesPrimaryError)
	t.Run("primary attempt preserves fallback and cleanup reserve", testChainedPrimaryAttemptPreservesReserves)
	t.Run("parent deadline prevents generate fallback", testChainedParentDeadlinePreventsGenerateFallback)
	t.Run("insufficient reserves skip primary and fallback", testChainedInsufficientReservesSkipAttempts)
	t.Run("edit primary attempt preserves fallback and cleanup reserve", testChainedEditPrimaryAttemptPreservesReserves)
	t.Run("parent deadline prevents edit fallback", testChainedParentDeadlinePreventsEditFallback)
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

func testChainedNoImageGeneratedFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: draw.ErrNoImageGenerated}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if err == nil {
		t.Fatal("expected error, got nil")
	}

	if !errors.Is(err, draw.ErrNoImageGenerated) {
		t.Errorf("expected ErrNoImageGenerated, got %v", err)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0 (should not be called on ErrNoImageGenerated)", fallback.calls)
	}
}

func testChainedImageGenerationRefusalFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{err: fmt.Errorf("generate image: %w", draw.ErrImageGenerationRefused)}
	fallback := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, fallback, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImage(t.Context(), "p", "s")
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("expected ErrImageGenerationRefused (terminal, no fallback), got %v", err)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0 (safety refusal must be terminal, CB-02 563d298b)", fallback.calls)
	}
}

func testChainedInsufficientBudget(t *testing.T) {
	t.Helper()

	primaryErr := errors.New("primary timeout")
	primary := &controllableImageCreator{err: primaryErr}
	fallback := &controllableImageCreator{result: newTestResult()}

	// minFallback은 5s이지만 context deadline은 50ms밖에 남지 않음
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

	got, err := chain.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: draw.DrawImageBlob{Data: []byte("base"), MIMEType: testImageMimePng},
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

	_, err := chain.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: draw.DrawImageBlob{Data: []byte("base"), MIMEType: testImageMimePng},
	})
	if !errors.Is(err, primaryErr) {
		t.Fatalf("GenerateImageEdit() error = %v, want primary edit error", err)
	}

	if fallback.calls != 0 {
		t.Errorf("fallback.calls = %d, want 0", fallback.calls)
	}
}
