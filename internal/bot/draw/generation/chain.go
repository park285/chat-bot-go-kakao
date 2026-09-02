package generation

import (
	"context"
	"fmt"
	"time"

	draw "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

const imageAttemptHandoffSlack = 10 * time.Millisecond

type chainedImageCreator struct {
	primary        draw.ImageCreator
	primaryTimeout time.Duration
	cleanupReserve time.Duration
}

// NewChainedImageCreatorWithReserves는 primary 시도와 cleanup 예산을 parent job deadline 안에서 분리한다.
//
//nolint:revive // 호출자는 ImageCreator 인터페이스를 쓰며, 구체 타입은 내부 배선을 위해 의도된 것이다.
func NewChainedImageCreatorWithReserves(
	primary draw.ImageCreator,
	primaryTimeout, cleanupReserve time.Duration,
) *chainedImageCreator {
	return &chainedImageCreator{
		primary:        primary,
		primaryTimeout: primaryTimeout,
		cleanupReserve: cleanupReserve,
	}
}

func (c *chainedImageCreator) GenerateImage(ctx context.Context, prompt, systemInstruction string) (*draw.DrawImageResult, error) {
	primaryCtx, cancel, ok := c.primaryContext(ctx)
	if !ok {
		return nil, imageBudgetError(ctx)
	}

	defer cancel()

	result, err := c.primary.GenerateImage(primaryCtx, prompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image with primary: %w", err)
	}

	return result, nil
}

func (c *chainedImageCreator) GenerateImageEdit(ctx context.Context, req *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	primaryEditor, ok := c.primary.(draw.ImageEditor)
	if !ok {
		return nil, draw.ErrImageEditUnsupported
	}

	result, err := c.generateImageEditWithPrimaryEditor(ctx, primaryEditor, req)
	if err != nil {
		return nil, fmt.Errorf("generate image edit with primary editor: %w", err)
	}

	return result, nil
}

func (c *chainedImageCreator) generateImageEditWithPrimaryEditor(ctx context.Context, primaryEditor draw.ImageEditor, req *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	primaryCtx, cancel, ok := c.primaryContext(ctx)
	if !ok {
		return nil, fmt.Errorf("create primary image edit context: %w", imageBudgetError(ctx))
	}

	defer cancel()

	result, err := primaryEditor.GenerateImageEdit(primaryCtx, req)
	if err != nil {
		return nil, fmt.Errorf("generate image edit with primary: %w", err)
	}

	return result, nil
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

func imageBudgetError(ctx context.Context) error {
	if cause := context.Cause(ctx); cause != nil {
		return fmt.Errorf("image budget context done: %w", cause)
	}

	return draw.ErrInsufficientImageBudget
}
