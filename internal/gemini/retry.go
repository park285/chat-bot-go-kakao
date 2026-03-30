package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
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

//nolint:wrapcheck // 투명 데코레이터이며 EmbedContent 재시도와 동일한 흐름을 GenerateContent에 유지한다.
func (r *retryingModelAPI) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	return callGeminiWithRetry(ctx, r, model, "gemini_retry", func() (*genai.GenerateContentResponse, error) {
		return r.inner.GenerateContent(ctx, model, contents, config)
	})
}

//nolint:wrapcheck // 투명 데코레이터이며 GenerateContent 재시도 흐름을 EmbedContent에 동일 적용한다.
func (r *retryingModelAPI) EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	return callGeminiWithRetry(ctx, r, model, "gemini_embed_retry", func() (*genai.EmbedContentResponse, error) {
		return r.inner.EmbedContent(ctx, model, contents, config)
	})
}

// callGeminiWithRetry는 첫 호출과 재시도 판단을 공통화한다.
//
//nolint:wrapcheck // 투명 데코레이터에서 최초 호출 오류를 그대로 전달하고 공통 재시도 루프로 위임한다.
func callGeminiWithRetry[T any](ctx context.Context, api *retryingModelAPI, model, logMessage string, call func() (T, error)) (T, error) {
	resp, err := call()
	if err == nil {
		return resp, nil
	}

	if !isRetryable(err) {
		var zero T

		return zero, err
	}

	return retryGeminiCall(ctx, api, model, logMessage, err, call)
}

// retryGeminiCall은 Gemini API 호출에 공통 재시도 루프를 적용한다.
func retryGeminiCall[T any](ctx context.Context, api *retryingModelAPI, model, logMessage string, lastErr error, call func() (T, error)) (T, error) {
	afterFn := api.delay()

	var zero T

	for attempt := range maxRetries {
		wait := retryDelay(attempt)

		if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < wait {
			return zero, fmt.Errorf("gemini retry deadline insufficient: %w", lastErr)
		}

		api.logger.Warn(logMessage,
			slog.Int("attempt", attempt+1),
			slog.Any("error", lastErr),
			slog.String("model", model),
		)

		select {
		case <-ctx.Done():
			return zero, fmt.Errorf("gemini retry: %w", ctx.Err())
		case <-afterFn(wait):
		}

		resp, err := call()
		if err == nil {
			return resp, nil
		}

		if !isRetryable(err) {
			return zero, fmt.Errorf("gemini retry non-retryable: %w", err)
		}

		lastErr = err
	}

	return zero, fmt.Errorf("gemini retry exhausted: %w", lastErr)
}

func (r *retryingModelAPI) UploadFile(ctx context.Context, file io.Reader, config *genai.UploadFileConfig) (*genai.File, error) {
	uploadedFile, err := r.inner.UploadFile(ctx, file, config)
	if err != nil {
		return nil, fmt.Errorf("gemini upload file: %w", err)
	}

	return uploadedFile, nil
}

func (r *retryingModelAPI) Backend() genai.Backend {
	return r.inner.Backend()
}
