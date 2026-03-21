package gemini

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"math/rand/v2"
	"time"

	"google.golang.org/genai"
)

const (
	retryBaseDelay = 1 * time.Second
	retryMaxDelay  = 4 * time.Second
	maxRetries     = 2
)

// isRetryable는 Gemini API의 transient error 여부를 판별한다.
func isRetryable(err error) bool {
	var apiErr genai.APIError
	if !errors.As(err, &apiErr) {
		return false
	}

	switch apiErr.Code {
	case 429, 500, 502, 503, 504:
		return true
	default:
		return false
	}
}

// retryDelay는 attempt 기반 exponential backoff with jitter를 반환한다.
func retryDelay(attempt int) time.Duration {
	if attempt < 0 {
		attempt = 0
	}

	base := min(retryBaseDelay<<uint(attempt), retryMaxDelay)

	// 50-100% of base로 jitter 적용.
	jitter := time.Duration(rand.Int64N(int64(base / 2))) //nolint:gosec // jitter에 암호학적 난수 불필요.

	return base/2 + jitter
}

// retryingModelAPI는 modelAPI를 감싸 GenerateContent에 자동 재시도를 적용한다.
type retryingModelAPI struct {
	inner   modelAPI
	logger  *slog.Logger
	delayFn func(time.Duration) <-chan time.Time
}

func (r *retryingModelAPI) delay() func(time.Duration) <-chan time.Time {
	if r.delayFn != nil {
		return r.delayFn
	}

	return time.After
}

//nolint:wrapcheck,dupl // 투명 데코레이터이며 EmbedContent 재시도와 동일한 흐름을 GenerateContent에 유지한다.
func (r *retryingModelAPI) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	resp, err := r.inner.GenerateContent(ctx, model, contents, config)
	if err == nil {
		return resp, nil
	}

	if !isRetryable(err) {
		return nil, err
	}

	return r.retryGenerate(ctx, model, contents, config, err)
}

func (r *retryingModelAPI) retryGenerate(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig, lastErr error) (*genai.GenerateContentResponse, error) {
	afterFn := r.delay()

	for attempt := range maxRetries {
		wait := retryDelay(attempt)

		if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < wait {
			return nil, fmt.Errorf("gemini retry deadline insufficient: %w", lastErr)
		}

		r.logger.Warn("gemini_retry",
			slog.Int("attempt", attempt+1),
			slog.Any("error", lastErr),
			slog.String("model", model),
		)

		select {
		case <-ctx.Done():
			return nil, fmt.Errorf("gemini retry: %w", ctx.Err())
		case <-afterFn(wait):
		}

		resp, err := r.inner.GenerateContent(ctx, model, contents, config)
		if err == nil {
			return resp, nil
		}

		if !isRetryable(err) {
			return nil, fmt.Errorf("gemini retry non-retryable: %w", err)
		}

		lastErr = err
	}

	return nil, fmt.Errorf("gemini retry exhausted: %w", lastErr)
}

//nolint:wrapcheck,dupl // 투명 데코레이터이며 GenerateContent 재시도 흐름을 EmbedContent에 동일 적용한다.
func (r *retryingModelAPI) EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	resp, err := r.inner.EmbedContent(ctx, model, contents, config)
	if err == nil {
		return resp, nil
	}

	if !isRetryable(err) {
		return nil, err
	}

	return r.retryEmbed(ctx, model, contents, config, err)
}

func (r *retryingModelAPI) retryEmbed(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig, lastErr error) (*genai.EmbedContentResponse, error) {
	afterFn := r.delay()

	for attempt := range maxRetries {
		wait := retryDelay(attempt)

		if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < wait {
			return nil, fmt.Errorf("gemini retry deadline insufficient: %w", lastErr)
		}

		r.logger.Warn("gemini_embed_retry",
			slog.Int("attempt", attempt+1),
			slog.Any("error", lastErr),
			slog.String("model", model),
		)

		select {
		case <-ctx.Done():
			return nil, fmt.Errorf("gemini retry: %w", ctx.Err())
		case <-afterFn(wait):
		}

		resp, err := r.inner.EmbedContent(ctx, model, contents, config)
		if err == nil {
			return resp, nil
		}

		if !isRetryable(err) {
			return nil, fmt.Errorf("gemini retry non-retryable: %w", err)
		}

		lastErr = err
	}

	return nil, fmt.Errorf("gemini retry exhausted: %w", lastErr)
}
