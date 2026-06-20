package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

var ErrImageGenerationRefused = errors.New("image generation refused")

var ErrImageEditUnsupported = errors.New("image edit unsupported")

type chainedImageCreator struct {
	primary        ImageCreator
	fallback       ImageCreator
	primaryTimeout time.Duration
	minFallback    time.Duration
	logger         *slog.Logger
	primaryOff     atomic.Bool
}

//nolint:revive // Caller uses the ImageCreator interface; concrete type is intentional for internal wiring.
func NewChainedImageCreator(primary, fallback ImageCreator, primaryTimeout, minFallback time.Duration, logger *slog.Logger) *chainedImageCreator {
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

func (c *chainedImageCreator) GenerateImageEdit(ctx context.Context, req *DrawImageEditRequest) (*DrawImageResult, error) {
	if c.primaryOff.Load() && c.fallback != nil {
		result, err := generateImageEditWithCreator(ctx, c.fallback, req)
		if err != nil {
			return nil, fmt.Errorf("generate image edit with fallback: %w", err)
		}

		return result, nil
	}

	if primaryEditor, ok := c.primary.(ImageEditor); ok {
		result, err := c.generateImageEditWithPrimaryEditor(ctx, primaryEditor, req)
		if err != nil {
			return nil, fmt.Errorf("generate image edit with primary editor: %w", err)
		}

		return result, nil
	}

	if c.fallback != nil {
		c.logEditFallback(ctx, nil, true)

		result, err := generateImageEditWithCreator(ctx, c.fallback, req)
		if err != nil {
			return nil, fmt.Errorf("generate image edit with fallback: %w", err)
		}

		return result, nil
	}

	return nil, ErrImageEditUnsupported
}

func (c *chainedImageCreator) generateImageEditWithPrimaryEditor(ctx context.Context, primaryEditor ImageEditor, req *DrawImageEditRequest) (*DrawImageResult, error) {
	result, err := primaryEditor.GenerateImageEdit(ctx, req)
	if err == nil {
		return result, nil
	}

	if !c.shouldFallback(ctx, err) || c.fallback == nil {
		return nil, fmt.Errorf("generate image edit with primary: %w", err)
	}

	c.logEditFallback(ctx, err, true)

	fallbackResult, fallbackErr := generateImageEditWithCreator(ctx, c.fallback, req)
	if fallbackErr != nil {
		if errors.Is(fallbackErr, ErrImageEditUnsupported) {
			return nil, fmt.Errorf("generate image edit with primary: %w", err)
		}

		return nil, fmt.Errorf("generate image edit with fallback: %w", fallbackErr)
	}

	return fallbackResult, nil
}

func generateImageEditWithCreator(ctx context.Context, creator ImageCreator, req *DrawImageEditRequest) (*DrawImageResult, error) {
	if editor, ok := creator.(ImageEditor); ok {
		result, err := editor.GenerateImageEdit(ctx, req)
		if err != nil {
			return nil, fmt.Errorf("generate image edit: %w", err)
		}

		return result, nil
	}

	return nil, ErrImageEditUnsupported
}

func (c *chainedImageCreator) logEditFallback(ctx context.Context, err error, attempted bool) {
	if c == nil || c.logger == nil {
		return
	}

	attrs := []slog.Attr{slog.Bool("fallback_attempted", attempted)}

	if err != nil {
		attrs = append(attrs, slog.String("error", err.Error()))
	} else {
		attrs = append(attrs, slog.String("reason", "primary_edit_unsupported"))
	}

	c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_edit_primary_skipped", attrs...)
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
