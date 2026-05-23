package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"math/rand/v2"
	"sort"
	"strings"
	"testing"
	"time"

	"google.golang.org/genai"
)

var retryOKResp = &genai.GenerateContentResponse{
	Candidates: []*genai.Candidate{{
		Content: &genai.Content{Parts: []*genai.Part{{Text: "ok"}}},
	}},
}

type (
	fakeGenerateAttempt = fakeAttempt[*genai.GenerateContentResponse]
	fakeEmbedAttempt    = fakeAttempt[*genai.EmbedContentResponse]
)

type fakeAttempt[T any] struct {
	resp T
	err  error
}

type sequentialModelAPI struct {
	attempts  []fakeGenerateAttempt
	callCount int
}

func (s *sequentialModelAPI) GenerateContent(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	resp, err := nextSequentialAttempt(&s.callCount, s.attempts)
	if err != nil {
		return nil, fmt.Errorf("next generate attempt: %w", err)
	}

	return resp, nil
}

func (s *sequentialModelAPI) EmbedContent(context.Context, string, []*genai.Content, *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	return nil, errors.New("not implemented")
}

func (s *sequentialModelAPI) UploadFile(context.Context, io.Reader, *genai.UploadFileConfig) (*genai.File, error) {
	return nil, errors.New("not implemented")
}

func (s *sequentialModelAPI) Backend() genai.Backend {
	return genai.BackendVertexAI
}

type sequentialEmbedModelAPI struct {
	attempts  []fakeEmbedAttempt
	callCount int
}

func (s *sequentialEmbedModelAPI) GenerateContent(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	return nil, errors.New("not implemented")
}

func (s *sequentialEmbedModelAPI) EmbedContent(context.Context, string, []*genai.Content, *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	resp, err := nextSequentialAttempt(&s.callCount, s.attempts)
	if err != nil {
		return nil, fmt.Errorf("next embed attempt: %w", err)
	}

	return resp, nil
}

func (s *sequentialEmbedModelAPI) UploadFile(context.Context, io.Reader, *genai.UploadFileConfig) (*genai.File, error) {
	return nil, errors.New("not implemented")
}

func (s *sequentialEmbedModelAPI) Backend() genai.Backend {
	return genai.BackendVertexAI
}

func nextSequentialAttempt[T any](callCount *int, attempts []fakeAttempt[T]) (T, error) {
	idx := *callCount
	(*callCount)++

	var zero T

	if idx >= len(attempts) {
		return zero, errors.New("unexpected call")
	}

	attempt := attempts[idx]
	if attempt.err != nil {
		return zero, attempt.err
	}

	return attempt.resp, nil
}

func instantDelay(_ time.Duration) <-chan time.Time {
	ch := make(chan time.Time, 1)
	ch <- time.Now()

	return ch
}

func newTestRetrying(inner modelAPI) *retryingModelAPI {
	return &retryingModelAPI{
		inner:   inner,
		logger:  slog.New(slog.NewTextHandler(io.Discard, nil)),
		delayFn: instantDelay,
	}
}

func TestIsRetryable(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		err  error
		want bool
	}{
		{name: "nil", err: nil, want: false},
		{name: "non_api_error", err: errors.New("random"), want: false},
		{name: "429_rate_limit", err: genai.APIError{Code: 429}, want: true},
		{name: "500_internal", err: genai.APIError{Code: 500}, want: true},
		{name: "502_bad_gateway", err: genai.APIError{Code: 502}, want: true},
		{name: "503_unavailable", err: genai.APIError{Code: 503}, want: true},
		{name: "504_timeout", err: genai.APIError{Code: 504}, want: true},
		{name: "400_bad_request", err: genai.APIError{Code: 400}, want: false},
		{name: "403_forbidden", err: genai.APIError{Code: 403}, want: false},
		{name: "wrapped_504", err: fmt.Errorf("outer: %w", genai.APIError{Code: 504}), want: true},
		{name: "double_wrapped_504", err: fmt.Errorf("a: %w", fmt.Errorf("b: %w", genai.APIError{Code: 504})), want: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := isRetryable(tt.err); got != tt.want {
				t.Fatalf("isRetryable(%v) = %v, want %v", tt.err, got, tt.want)
			}
		})
	}
}

func TestRetryDelay(t *testing.T) {
	t.Parallel()

	tests := []struct {
		attempt int
		wantMin time.Duration
		wantMax time.Duration
	}{
		{attempt: 0, wantMin: 500 * time.Millisecond, wantMax: retryBaseDelay},
		{attempt: 1, wantMin: retryBaseDelay, wantMax: 2 * retryBaseDelay},
		{attempt: 10, wantMin: retryMaxDelay / 2, wantMax: retryMaxDelay},
	}

	for _, tt := range tests {
		t.Run(fmt.Sprintf("attempt_%d", tt.attempt), func(t *testing.T) {
			t.Parallel()

			got := retryDelay(tt.attempt)
			if got < tt.wantMin || got > tt.wantMax {
				t.Fatalf("retryDelay(%d) = %v, want [%v, %v]", tt.attempt, got, tt.wantMin, tt.wantMax)
			}
		})
	}
}

func TestRetryDelay_StatisticalParityWithLegacy(t *testing.T) {
	t.Parallel()

	const samples = 5000

	for attempt := range 4 {
		legacy := sampleDurations(samples, func() time.Duration { return legacyRetryDelay(attempt) })
		actual := sampleDurations(samples, func() time.Duration { return retryDelay(attempt) })

		sort.Slice(legacy, func(i, j int) bool { return legacy[i] < legacy[j] })
		sort.Slice(actual, func(i, j int) bool { return actual[i] < actual[j] })

		for _, p := range []struct {
			name string
			idx  int
		}{
			{"min", 0},
			{"p50", samples / 2},
			{"p99", samples - samples/100},
			{"max", samples - 1},
		} {
			assertWithinTolerance(t, legacy[p.idx], actual[p.idx], 0.05,
				fmt.Sprintf("attempt=%d %s", attempt, p.name))
		}
	}
}

func sampleDurations(n int, f func() time.Duration) []time.Duration {
	out := make([]time.Duration, n)
	for i := range n {
		out[i] = f()
	}

	return out
}

// legacyRetryDelay는 shared-go backoff 마이그레이션 이전의 retryDelay 알고리즘을
// 동결(frozen) 사본으로 보존한다. parity 검정의 baseline 역할이며 production code가
// 아니므로 향후 retryDelay 동작이 바뀌어도 함수 본문은 그대로 유지해야 한다.
func legacyRetryDelay(attempt int) time.Duration {
	if attempt < 0 {
		attempt = 0
	}

	base := min(retryBaseDelay<<uint(attempt), retryMaxDelay)
	jitter := time.Duration(randIntn64(int64(base / 2)))

	return base/2 + jitter
}

func randIntn64(n int64) int64 {
	return rand.Int64N(n)
}

func assertWithinTolerance(t *testing.T, want, got time.Duration, tol float64, label string) {
	t.Helper()

	if want == 0 {
		if got != 0 {
			t.Fatalf("%s: want 0, got %v", label, got)
		}

		return
	}

	delta := got - want
	if delta < 0 {
		delta = -delta
	}
	if float64(delta)/float64(want) > tol {
		t.Fatalf("%s: want %v ±%.0f%%, got %v", label, want, tol*100, got)
	}
}

func TestRetryingFirstAttemptSuccess(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeGenerateAttempt{{resp: retryOKResp}}}
	r := newTestRetrying(inner)

	resp, err := r.GenerateContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if resp != retryOKResp || inner.callCount != 1 {
		t.Fatalf("resp=%v, calls=%d", resp, inner.callCount)
	}
}

func TestRetryingRetryAfter504ThenSuccess(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeGenerateAttempt{
		{err: genai.APIError{Code: 504, Message: "timeout"}},
		{resp: retryOKResp},
	}}
	r := newTestRetrying(inner)

	resp, err := r.GenerateContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if resp != retryOKResp || inner.callCount != 2 {
		t.Fatalf("resp=%v, calls=%d", resp, inner.callCount)
	}
}

func TestRetryingCallErrors(t *testing.T) {
	t.Parallel()

	for _, op := range []struct {
		name           string
		maxRetriesName string
		run            retryErrorRunner
	}{
		{
			name:           "generate_content",
			maxRetriesName: "max_retries_exceeded",
			run:            makeRetryErrorRunner(newSequentialGenerateRetryInner, invokeGenerateContent),
		},
		{
			name:           "embed_content",
			maxRetriesName: "max_retries_exhausted",
			run:            makeRetryErrorRunner(newSequentialEmbedRetryInner, invokeEmbedContent),
		},
	} {
		t.Run(op.name, func(t *testing.T) {
			t.Parallel()
			assertRetryErrorScenarios(t, op.maxRetriesName, op.run)
		})
	}
}

type retryErrorRunner func(*testing.T, []error) (int, error)

type retryErrorScenario struct {
	name      string
	errs      []error
	wantText  string
	wantCalls int
}

func retryErrorScenarios(maxRetriesName string) []retryErrorScenario {
	return []retryErrorScenario{
		{
			name:      "non_retryable_error_no_retry",
			errs:      []error{genai.APIError{Code: 400, Message: "bad request"}},
			wantText:  "400",
			wantCalls: 1,
		},
		{
			name:      maxRetriesName,
			errs:      []error{genai.APIError{Code: 503}, genai.APIError{Code: 503}, genai.APIError{Code: 503}},
			wantText:  "503",
			wantCalls: 3,
		},
	}
}

func assertRetryErrorScenarios(t *testing.T, maxRetriesName string, run retryErrorRunner) {
	t.Helper()

	for _, tt := range retryErrorScenarios(maxRetriesName) {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			gotCalls, err := run(t, tt.errs)
			assertRetryErrorResult(t, err, gotCalls, tt.wantText, tt.wantCalls)
		})
	}
}

func assertRetryErrorResult(t *testing.T, err error, gotCalls int, wantText string, wantCalls int) {
	t.Helper()

	if err == nil || !strings.Contains(err.Error(), wantText) {
		t.Fatalf("error = %v, want containing %s", err, wantText)
	}

	if gotCalls != wantCalls {
		t.Fatalf("call count = %d, want %d", gotCalls, wantCalls)
	}
}

type retryCallCount func() int

type retryInnerFactory[T any] func([]fakeAttempt[T]) (modelAPI, retryCallCount)

type retryInvoker func(context.Context, *retryingModelAPI) error

func makeRetryErrorRunner[T any](factory retryInnerFactory[T], invoke retryInvoker) retryErrorRunner {
	return func(t *testing.T, errs []error) (int, error) {
		t.Helper()

		inner, calls := factory(attemptsFromErrors[T](errs))
		r := newTestRetrying(inner)

		if err := invoke(t.Context(), r); err != nil {
			return calls(), fmt.Errorf("retry operation: %w", err)
		}

		return calls(), nil
	}
}

func newSequentialGenerateRetryInner(attempts []fakeGenerateAttempt) (modelAPI, retryCallCount) {
	inner := &sequentialModelAPI{attempts: attempts}
	return inner, func() int { return inner.callCount }
}

func newSequentialEmbedRetryInner(attempts []fakeEmbedAttempt) (modelAPI, retryCallCount) {
	inner := &sequentialEmbedModelAPI{attempts: attempts}
	return inner, func() int { return inner.callCount }
}

func invokeGenerateContent(ctx context.Context, r *retryingModelAPI) error {
	_, err := r.GenerateContent(ctx, "model", nil, nil)
	if err != nil {
		return fmt.Errorf("generate content: %w", err)
	}

	return nil
}

func invokeEmbedContent(ctx context.Context, r *retryingModelAPI) error {
	_, err := r.EmbedContent(ctx, "model", nil, nil)
	if err != nil {
		return fmt.Errorf("embed content: %w", err)
	}

	return nil
}

func attemptsFromErrors[T any](errs []error) []fakeAttempt[T] {
	attempts := make([]fakeAttempt[T], 0, len(errs))
	for _, err := range errs {
		attempts = append(attempts, fakeAttempt[T]{err: err})
	}

	return attempts
}

func TestRetryingDeadlineInsufficientSkipsRetry(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeGenerateAttempt{
		{err: genai.APIError{Code: 504}},
		{resp: retryOKResp},
	}}
	r := newTestRetrying(inner)

	// retryDelay(0) 최솟값은 500ms이므로 100ms deadline은 guard에 걸린다.
	ctx, cancel := context.WithTimeout(t.Context(), 100*time.Millisecond)
	defer cancel()

	_, err := r.GenerateContent(ctx, "model", nil, nil)
	if err == nil || !strings.Contains(err.Error(), "504") {
		t.Fatalf("error = %v, want containing 504", err)
	}

	if inner.callCount != 1 {
		t.Fatalf("call count = %d, want 1", inner.callCount)
	}
}

func TestRetryingContextCancelledDuringWait(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeGenerateAttempt{
		{err: genai.APIError{Code: 503}},
		{resp: retryOKResp},
	}}

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	r := &retryingModelAPI{
		inner:  inner,
		logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
		delayFn: func(_ time.Duration) <-chan time.Time {
			cancel() // delay 진입 시 context를 즉시 취소.

			return make(chan time.Time) // 블로킹하여 ctx.Done()이 먼저 선택되게 함.
		},
	}

	_, err := r.GenerateContent(ctx, "model", nil, nil)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("error = %v, want errors.Is context.Canceled", err)
	}

	if inner.callCount != 1 {
		t.Fatalf("call count = %d, want 1", inner.callCount)
	}
}
