package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"time"

	"github.com/park285/shared-go/pkg/backoff"
	"github.com/park285/shared-go/pkg/retry"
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

	return backoff.ComputeExponentialBackoffHalfJitter(attempt, retryBaseDelay, retryMaxDelay)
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

//nolint:wrapcheck // 투명 데코레이터에서 최초 호출 오류를 그대로 전달하고 공통 재시도 루프로 위임한다.
func (r *retryingModelAPI) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	return callGeminiWithRetry(ctx, r, model, "gemini_retry", func() (*genai.GenerateContentResponse, error) {
		return r.inner.GenerateContent(ctx, model, contents, config)
	})
}

func callGeminiWithRetry[T any](ctx context.Context, api *retryingModelAPI, model, logMessage string, call func() (T, error)) (T, error) {
	state := &geminiRetryState[T]{
		api:        api,
		model:      model,
		logMessage: logMessage,
		call:       call,
		afterFn:    api.delay(),
	}

	err := retry.WithRetry(ctx, retry.RetryOptions{
		MaxAttempts:   maxRetries + 1,
		DelayOverride: state.overrideDelay,
		Sleep:         state.waitBeforeRetry,
	}, state.attempt)

	return state.resolve(ctx, err) //nolint:wrapcheck // resolve가 확정한 최종 오류를 그대로 전달한다(투명 데코레이터).
}

type geminiRetryState[T any] struct {
	api        *retryingModelAPI
	model      string
	logMessage string
	call       func() (T, error)
	afterFn    func(time.Duration) <-chan time.Time

	result        T
	lastErr       error
	terminalErr   error
	calls         int
	sleepIndex    int
	deadlineShort bool
}

func (s *geminiRetryState[T]) attempt(context.Context) error {
	s.calls++

	resp, err := s.call()
	if err == nil {
		s.result = resp

		return nil
	}

	if !isRetryable(err) {
		s.terminalErr = s.terminalNonRetryable(err)

		return nil
	}

	s.lastErr = err

	return err //nolint:wrapcheck // 재시도 콜백은 원본 오류를 그대로 넘기고 resolve가 최종 래핑한다.
}

func (s *geminiRetryState[T]) terminalNonRetryable(err error) error {
	if s.calls == 1 {
		return err
	}

	return fmt.Errorf("gemini retry non-retryable: %w", err)
}

func (s *geminiRetryState[T]) overrideDelay(error, time.Duration) (time.Duration, bool) {
	delay := retryDelay(s.sleepIndex)
	s.sleepIndex++

	return delay, true
}

func (s *geminiRetryState[T]) waitBeforeRetry(ctx context.Context, delay time.Duration) bool {
	if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < delay {
		s.deadlineShort = true

		return false
	}

	s.api.logger.Warn(s.logMessage,
		slog.Int("attempt", s.calls),
		slog.Any("error", s.lastErr),
		slog.String("model", s.model),
	)

	select {
	case <-ctx.Done():
		return false
	case <-s.afterFn(delay):
		return true
	}
}

func (s *geminiRetryState[T]) resolve(ctx context.Context, err error) (T, error) {
	var zero T

	if s.terminalErr != nil {
		return zero, s.terminalErr
	}

	if err == nil {
		return s.result, nil
	}

	switch {
	case s.deadlineShort:
		return zero, fmt.Errorf("gemini retry deadline insufficient: %w", s.lastErr)
	case ctx.Err() != nil:
		return zero, fmt.Errorf("gemini retry: %w", ctx.Err())
	default:
		return zero, fmt.Errorf("gemini retry exhausted: %w", s.lastErr)
	}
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
