package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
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

type fakeAttempt struct {
	resp *genai.GenerateContentResponse
	err  error
}

type fakeEmbedAttempt struct {
	resp *genai.EmbedContentResponse
	err  error
}

type sequentialModelAPI struct {
	attempts  []fakeAttempt
	callCount int
}

//nolint:dupl // Generate/Embed 순차 호출 더블은 응답 타입만 달라 동일 흐름을 유지한다.
func (s *sequentialModelAPI) GenerateContent(_ context.Context, _ string, _ []*genai.Content, _ *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	idx := s.callCount
	s.callCount++

	if idx >= len(s.attempts) {
		return nil, errors.New("unexpected call")
	}

	a := s.attempts[idx]
	if a.err != nil {
		return nil, a.err
	}

	return a.resp, nil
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

//nolint:dupl // Generate/Embed 순차 호출 더블은 응답 타입만 달라 동일 흐름을 유지한다.
func (s *sequentialEmbedModelAPI) EmbedContent(_ context.Context, _ string, _ []*genai.Content, _ *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	idx := s.callCount
	s.callCount++

	if idx >= len(s.attempts) {
		return nil, errors.New("unexpected call")
	}

	a := s.attempts[idx]
	if a.err != nil {
		return nil, a.err
	}

	return a.resp, nil
}

func (s *sequentialEmbedModelAPI) UploadFile(context.Context, io.Reader, *genai.UploadFileConfig) (*genai.File, error) {
	return nil, errors.New("not implemented")
}

func (s *sequentialEmbedModelAPI) Backend() genai.Backend {
	return genai.BackendVertexAI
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

func TestRetryingFirstAttemptSuccess(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeAttempt{{resp: retryOKResp}}}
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

	inner := &sequentialModelAPI{attempts: []fakeAttempt{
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

//nolint:dupl // EmbedContent 대응 테스트와 동일한 재시도 계약을 GenerateContent에도 검증한다.
func TestRetryingNonRetryableErrorNoRetry(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeAttempt{
		{err: genai.APIError{Code: 400, Message: "bad request"}},
	}}
	r := newTestRetrying(inner)

	_, err := r.GenerateContent(t.Context(), "model", nil, nil)
	if err == nil || !strings.Contains(err.Error(), "400") {
		t.Fatalf("error = %v, want containing 400", err)
	}

	if inner.callCount != 1 {
		t.Fatalf("call count = %d, want 1", inner.callCount)
	}
}

func TestRetryingMaxRetriesExceeded(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeAttempt{
		{err: genai.APIError{Code: 503}},
		{err: genai.APIError{Code: 503}},
		{err: genai.APIError{Code: 503}},
	}}
	r := newTestRetrying(inner)

	_, err := r.GenerateContent(t.Context(), "model", nil, nil)
	if err == nil || !strings.Contains(err.Error(), "503") {
		t.Fatalf("error = %v, want containing 503", err)
	}

	if inner.callCount != 3 {
		t.Fatalf("call count = %d, want 3", inner.callCount)
	}
}

func TestRetryingDeadlineInsufficientSkipsRetry(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeAttempt{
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

	inner := &sequentialModelAPI{attempts: []fakeAttempt{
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

func TestRetryingEmbedContentPassthrough(t *testing.T) {
	t.Parallel()

	wantResp := &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}
	inner := &fakeModelAPI{embedResp: wantResp}
	r := newTestRetrying(inner)

	got, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("EmbedContent() error = %v", err)
	}

	if got != wantResp {
		t.Fatal("EmbedContent() response mismatch")
	}
}

func TestRetryingEmbedContentRetryAfter429ThenSuccess(t *testing.T) {
	t.Parallel()

	wantResp := &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}
	inner := &sequentialEmbedModelAPI{attempts: []fakeEmbedAttempt{
		{err: genai.APIError{Code: 429, Message: "rate limit"}},
		{resp: wantResp},
	}}
	r := newTestRetrying(inner)

	resp, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if resp != wantResp || inner.callCount != 2 {
		t.Fatalf("resp=%v, calls=%d", resp, inner.callCount)
	}
}

//nolint:dupl // GenerateContent와 동일한 재시도 계약을 EmbedContent에도 검증한다.
func TestRetryingEmbedContentNonRetryableNoRetry(t *testing.T) {
	t.Parallel()

	inner := &sequentialEmbedModelAPI{attempts: []fakeEmbedAttempt{
		{err: genai.APIError{Code: 400, Message: "bad request"}},
	}}
	r := newTestRetrying(inner)

	_, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err == nil || !strings.Contains(err.Error(), "400") {
		t.Fatalf("error = %v, want containing 400", err)
	}

	if inner.callCount != 1 {
		t.Fatalf("call count = %d, want 1", inner.callCount)
	}
}

func TestRetryingEmbedContentMaxRetriesExhausted(t *testing.T) {
	t.Parallel()

	inner := &sequentialEmbedModelAPI{attempts: []fakeEmbedAttempt{
		{err: genai.APIError{Code: 503}},
		{err: genai.APIError{Code: 503}},
		{err: genai.APIError{Code: 503}},
	}}
	r := newTestRetrying(inner)

	_, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err == nil || !strings.Contains(err.Error(), "503") {
		t.Fatalf("error = %v, want containing 503", err)
	}

	if inner.callCount != 3 {
		t.Fatalf("call count = %d, want 3", inner.callCount)
	}
}
