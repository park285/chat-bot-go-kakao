package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"
	"time"
)

const imageAttemptHandoffSlack = 10 * time.Millisecond

var ErrImageGenerationRefused = errors.New("image generation refused")

var ErrNoImageGenerated = errors.New("image generation returned no image")

var ErrImageEditUnsupported = errors.New("image edit unsupported")

var ErrInsufficientImageBudget = errors.New("insufficient image generation budget")

type chainedImageCreator struct {
	primary         ImageCreator
	fallback        ImageCreator
	primaryTimeout  time.Duration
	fallbackReserve time.Duration
	cleanupReserve  time.Duration
	logger          *slog.Logger
	primaryOff      atomic.Bool
}

//nolint:revive // 호출자는 ImageCreator 인터페이스를 쓰며, 구체 타입은 내부 배선을 위해 의도된 것이다.
func NewChainedImageCreator(primary, fallback ImageCreator, primaryTimeout, minFallback time.Duration, logger *slog.Logger) *chainedImageCreator {
	return NewChainedImageCreatorWithReserves(primary, fallback, primaryTimeout, minFallback, 0, logger)
}

// NewChainedImageCreatorWithReserves는 primary, fallback, cleanup 예산을 parent job deadline 안에서 분리한다.
//
//nolint:revive // 호출자는 ImageCreator 인터페이스를 쓰며, 구체 타입은 내부 배선을 위해 의도된 것이다.
func NewChainedImageCreatorWithReserves(
	primary, fallback ImageCreator,
	primaryTimeout, fallbackReserve, cleanupReserve time.Duration,
	logger *slog.Logger,
) *chainedImageCreator {
	return &chainedImageCreator{
		primary: primary, fallback: fallback,
		primaryTimeout: primaryTimeout, fallbackReserve: fallbackReserve, cleanupReserve: cleanupReserve, logger: logger,
	}
}

//nolint:wrapcheck // 그대로 통과시키는 에러는 chain 경계를 넘어 sentinel 정체성을 보존한다.
func (c *chainedImageCreator) GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error) {
	if c.primaryOff.Load() && c.fallback != nil {
		fallbackCtx, cancel, ok := c.fallbackContext(ctx)
		if !ok {
			return nil, fmt.Errorf("create fallback image edit context: %w", imageBudgetError(ctx))
		}

		defer cancel()

		return c.fallback.GenerateImage(fallbackCtx, prompt, systemInstruction)
	}

	primaryCtx, cancel, ok := c.primaryContext(ctx)
	if !ok {
		return nil, imageBudgetError(ctx)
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

	fallbackCtx, fallbackCancel, ok := c.fallbackContext(ctx)
	if !ok {
		c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
			slog.String("error", err.Error()),
			slog.Bool("fallback_attempted", false),
			slog.String("reason", "insufficient_budget"))

		return nil, err
	}

	defer fallbackCancel()

	c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
		slog.String("error", err.Error()),
		slog.Bool("fallback_attempted", true))

	result, fallbackErr := c.fallback.GenerateImage(fallbackCtx, prompt, systemInstruction)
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
		fallbackCtx, cancel, ok := c.fallbackContext(ctx)
		if !ok {
			return nil, fmt.Errorf("create fallback image edit context: %w", imageBudgetError(ctx))
		}

		defer cancel()

		result, err := generateImageEditWithCreator(fallbackCtx, c.fallback, req)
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
		fallbackCtx, cancel, ok := c.fallbackContext(ctx)
		if !ok {
			c.logEditFallback(ctx, nil, false)

			return nil, fmt.Errorf("create fallback image edit context: %w", imageBudgetError(ctx))
		}

		defer cancel()

		c.logEditFallback(ctx, nil, true)

		result, err := generateImageEditWithCreator(fallbackCtx, c.fallback, req)
		if err != nil {
			return nil, fmt.Errorf("generate image edit with fallback: %w", err)
		}

		return result, nil
	}

	return nil, ErrImageEditUnsupported
}

func (c *chainedImageCreator) generateImageEditWithPrimaryEditor(ctx context.Context, primaryEditor ImageEditor, req *DrawImageEditRequest) (*DrawImageResult, error) {
	primaryCtx, cancel, ok := c.primaryContext(ctx)
	if !ok {
		return nil, fmt.Errorf("create primary image edit context: %w", imageBudgetError(ctx))
	}

	result, err := primaryEditor.GenerateImageEdit(primaryCtx, req)

	cancel()

	if err == nil {
		return result, nil
	}

	if !c.shouldFallback(ctx, err) || c.fallback == nil {
		return nil, fmt.Errorf("generate image edit with primary: %w", err)
	}

	fallbackCtx, fallbackCancel, ok := c.fallbackContext(ctx)
	if !ok {
		c.logEditFallback(ctx, err, false)

		return nil, fmt.Errorf("generate image edit with primary: %w", err)
	}

	defer fallbackCancel()

	c.logEditFallback(ctx, err, true)

	fallbackResult, fallbackErr := generateImageEditWithCreator(fallbackCtx, c.fallback, req)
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

	if errors.Is(err, ErrNoImageGenerated) {
		return false
	}

	if errors.Is(err, ErrImageGenerationRefused) {
		return false
	}

	if context.Cause(ctx) != nil {
		return false
	}

	return true
}

func (c *chainedImageCreator) primaryContext(ctx context.Context) (context.Context, context.CancelFunc, bool) {
	budget, ok := c.primaryBudget(ctx)
	if !ok {
		return nil, func() {}, false
	}

	if budget <= 0 {
		return ctx, func() {}, true
	}

	primaryCtx, cancel := context.WithTimeout(ctx, budget)

	return primaryCtx, cancel, true
}

func (c *chainedImageCreator) primaryBudget(ctx context.Context) (time.Duration, bool) {
	budget := c.primaryTimeout
	deadline, ok := ctx.Deadline()

	if !ok {
		return budget, true
	}

	reserved := c.cleanupReserve
	if c.fallback != nil {
		reserved += c.fallbackReserve
	}

	remaining := time.Until(deadline)
	if reserved <= 0 && (budget <= 0 || remaining < budget) {
		return 0, true
	}

	available := remaining - reserved - imageAttemptHandoffSlack
	if available <= 0 {
		return 0, false
	}

	if budget <= 0 || available < budget {
		budget = available
	}

	return budget, true
}

func (c *chainedImageCreator) fallbackContext(ctx context.Context) (context.Context, context.CancelFunc, bool) {
	if context.Cause(ctx) != nil {
		return nil, func() {}, false
	}

	deadline, ok := ctx.Deadline()
	if !ok {
		return ctx, func() {}, true
	}

	remaining := time.Until(deadline)
	if remaining < c.fallbackReserve+c.cleanupReserve {
		return nil, func() {}, false
	}

	fallbackBudget := remaining - c.cleanupReserve
	if fallbackBudget <= 0 {
		return nil, func() {}, false
	}

	fallbackCtx, cancel := context.WithTimeout(ctx, fallbackBudget)

	return fallbackCtx, cancel, true
}

func imageBudgetError(ctx context.Context) error {
	if cause := context.Cause(ctx); cause != nil {
		return fmt.Errorf("image budget context done: %w", cause)
	}

	return ErrInsufficientImageBudget
}

func shouldDisablePrimaryAfterError(err error) bool {
	if err == nil {
		return false
	}

	msg := err.Error()

	return strings.Contains(msg, "API_KEY_INVALID") || strings.Contains(msg, "API key not valid")
}
