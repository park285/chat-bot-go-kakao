package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"
	"sync/atomic"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

var ErrImageGenerationRefused = errors.New("image generation refused")

type chainedImageCreator struct {
	primary        imageCreator
	fallback       imageCreator
	primaryTimeout time.Duration
	minFallback    time.Duration
	logger         *slog.Logger
	primaryOff     atomic.Bool
}

//nolint:revive // Caller uses the imageCreator interface; concrete type is intentional for internal wiring.
func NewChainedImageCreator(primary, fallback imageCreator, primaryTimeout, minFallback time.Duration, logger *slog.Logger) *chainedImageCreator {
	return &chainedImageCreator{
		primary: primary, fallback: fallback,
		primaryTimeout: primaryTimeout, minFallback: minFallback, logger: logger,
	}
}

//nolint:wrapcheck // Pass-through errors preserve sentinel identity across the chain boundary.
func (c *chainedImageCreator) GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error) {
	if c.primaryOff.Load() && c.fallback != nil {
		return c.fallback.GenerateImage(ctx, prompt, systemInstruction)
	}

	primaryCtx := ctx
	cancel := func() {}

	if c.primaryTimeout > 0 {
		primaryCtx, cancel = context.WithTimeout(ctx, c.primaryTimeout)
	}

	result, err := c.primary.GenerateImage(primaryCtx, prompt, systemInstruction)

	cancel()

	if err == nil {
		return result, nil
	}

	if !c.shouldFallback(ctx, err) {
		return nil, err
	}

	if c.fallback == nil {
		return nil, err
	}

	if shouldDisablePrimaryAfterError(err) && c.primaryOff.CompareAndSwap(false, true) {
		c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_disabled",
			slog.String("reason", "invalid_api_key"))
	}

	if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < c.minFallback {
		c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
			slog.String("error", err.Error()),
			slog.Bool("fallback_attempted", false),
			slog.String("reason", "insufficient_budget"))

		return nil, err
	}

	c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
		slog.String("error", err.Error()),
		slog.Bool("fallback_attempted", true))

	result, fallbackErr := c.fallback.GenerateImage(ctx, prompt, systemInstruction)
	if fallbackErr != nil {
		c.logger.LogAttrs(ctx, slog.LevelError, "draw_fallback_used",
			slog.String("outcome", "failed"),
			slog.String("error", fallbackErr.Error()))

		return nil, fallbackErr
	}

	c.logger.LogAttrs(ctx, slog.LevelInfo, "draw_fallback_used",
		slog.String("outcome", "success"))

	return result, nil
}

func (c *chainedImageCreator) shouldFallback(ctx context.Context, err error) bool {
	if errors.Is(err, context.Canceled) {
		return false
	}

	if errors.Is(err, gemini.ErrNoImagePart) {
		return false
	}

	if errors.Is(err, ErrImageGenerationRefused) {
		return false
	}

	if ctx.Err() == context.Canceled {
		return false
	}

	return true
}

func shouldDisablePrimaryAfterError(err error) bool {
	if err == nil {
		return false
	}

	msg := err.Error()

	return strings.Contains(msg, "API_KEY_INVALID") || strings.Contains(msg, "API key not valid")
}
