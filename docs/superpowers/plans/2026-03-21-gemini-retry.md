# Gemini GenerateContent Retry Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** `modelAPI.GenerateContent` 호출에 transient error 재시도를 추가하여 일시적인 Gemini API 장애(429, 5xx)를 자동 복구한다.

**Architecture:** `modelAPI` 인터페이스를 감싸는 `retryingModelAPI` 데코레이터 패턴. `GenerateContent`에만 재시도 적용, `EmbedContent`는 패스스루. `newModelAPI` 팩토리에서 데코레이터를 적용하여 모든 호출자에 투명하게 동작한다.

**Tech Stack:** Go 1.26, `google.golang.org/genai` v1.50.0, `log/slog`, testify 미사용(기존 패턴 따라 stdlib testing)

---

## File Structure

| File | Role |
|------|------|
| `internal/gemini/retry.go` | 신규: `isRetryable`, `retryDelay`, `retryingModelAPI` |
| `internal/gemini/retry_test.go` | 신규: 재시도 로직 테스트 |
| `internal/gemini/client.go` | 수정: `newModelAPI` 시그니처에 `logger` 추가, 데코레이터 적용 |
| `internal/gemini/client_test.go` | 수정: `newModelAPI` 시그니처 변경에 따른 기존 테스트 업데이트 |

---

### Task 1: `isRetryable` 헬퍼 함수

**Files:**
- Create: `internal/gemini/retry.go`
- Test: `internal/gemini/retry_test.go`

- [ ] **Step 1: 테스트 작성**

```go
// retry_test.go
package gemini

import (
	"errors"
	"fmt"
	"testing"

	"google.golang.org/genai"
)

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
```

- [ ] **Step 2: 테스트 실패 확인**

Run: `go test ./internal/gemini/ -run TestIsRetryable -v`
Expected: FAIL - `isRetryable` 미정의

- [ ] **Step 3: 구현**

```go
// retry.go
package gemini

import (
	"errors"

	"google.golang.org/genai"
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
```

- [ ] **Step 4: 테스트 통과 확인**

Run: `go test ./internal/gemini/ -run TestIsRetryable -v`
Expected: PASS

---

### Task 2: `retryDelay` 헬퍼 함수

**Files:**
- Modify: `internal/gemini/retry.go`
- Modify: `internal/gemini/retry_test.go`

- [ ] **Step 1: 테스트 작성**

```go
// retry_test.go에 추가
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
```

- [ ] **Step 2: 테스트 실패 확인**

Run: `go test ./internal/gemini/ -run TestRetryDelay -v`
Expected: FAIL - `retryDelay` 미정의

- [ ] **Step 3: 구현**

```go
// retry.go에 추가 (import에 "math/rand/v2", "time" 추가)

const (
	retryBaseDelay = 1 * time.Second
	retryMaxDelay  = 4 * time.Second
)

// retryDelay는 attempt 기반 exponential backoff with jitter를 반환한다.
func retryDelay(attempt int) time.Duration {
	base := retryBaseDelay << uint(attempt)
	if base > retryMaxDelay {
		base = retryMaxDelay
	}

	// 50-100% of base로 jitter 적용.
	jitter := time.Duration(rand.Int64N(int64(base / 2)))

	return base/2 + jitter
}
```

- [ ] **Step 4: 테스트 통과 확인**

Run: `go test ./internal/gemini/ -run TestRetryDelay -v`
Expected: PASS

---

### Task 3: `retryingModelAPI` 데코레이터

**Files:**
- Modify: `internal/gemini/retry.go`
- Modify: `internal/gemini/retry_test.go`

- [ ] **Step 1: 테스트 작성**

6개 독립 테스트로 분리하여 funlen 제한을 준수한다.
각 테스트는 하나의 시나리오만 검증한다.

```go
// retry_test.go에 추가

// instantDelay는 테스트에서 실제 대기를 건너뛰는 delayFn이다.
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

var retryOKResp = &genai.GenerateContentResponse{
	Candidates: []*genai.Candidate{{
		Content: &genai.Content{Parts: []*genai.Part{{Text: "ok"}}},
	}},
}

func TestRetryingFirstAttemptSuccess(t *testing.T) {
	t.Parallel()

	inner := &sequentialModelAPI{attempts: []fakeAttempt{{resp: retryOKResp}}}
	r := newTestRetrying(inner)

	resp, err := r.GenerateContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if resp != retryOKResp {
		t.Fatal("response mismatch")
	}

	if inner.callCount != 1 {
		t.Fatalf("call count = %d, want 1", inner.callCount)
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

// TestRetryingDeadlineInsufficientSkipsRetry는
// context deadline 잔여시간이 backoff보다 짧으면 재시도를 스킵하는지 검증한다.
// retryDelay 최솟값(500ms)보다 짧은 deadline을 설정하여 guard가 즉시 반환하게 한다.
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

// TestRetryingContextCancelledDuringWait는
// delay 대기 중 context가 취소되면 재시도를 중단하는지 검증한다.
// deadline guard(time.Until 비교)와 분리하기 위해 delayFn 진입 시 즉시 cancel한다.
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
	if err == nil || !strings.Contains(err.Error(), "503") {
		t.Fatalf("error = %v, want containing 503", err)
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

// sequentialModelAPI는 호출마다 다른 결과를 반환하는 테스트 헬퍼이다.
type fakeAttempt struct {
	resp *genai.GenerateContentResponse
	err  error
}

type sequentialModelAPI struct {
	attempts  []fakeAttempt
	callCount int
}

func (s *sequentialModelAPI) GenerateContent(_ context.Context, _ string, _ []*genai.Content, _ *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	idx := s.callCount
	s.callCount++

	if idx >= len(s.attempts) {
		return nil, errors.New("unexpected call")
	}

	a := s.attempts[idx]

	return a.resp, a.err
}

func (s *sequentialModelAPI) EmbedContent(context.Context, string, []*genai.Content, *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	return nil, errors.New("not implemented")
}
```

- [ ] **Step 2: 테스트 실패 확인**

Run: `go test ./internal/gemini/ -run "TestRetrying" -v`
Expected: FAIL - `retryingModelAPI` 미정의

- [ ] **Step 3: 구현**

```go
// retry.go에 추가 (import에 "context", "log/slog" 추가)

const maxRetries = 2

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

func (r *retryingModelAPI) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	resp, err := r.inner.GenerateContent(ctx, model, contents, config)
	if err == nil || !isRetryable(err) {
		return resp, err
	}

	afterFn := r.delay()

	for attempt := range maxRetries {
		wait := retryDelay(attempt)

		if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < wait {
			return nil, err
		}

		r.logger.Warn("gemini_retry",
			slog.Int("attempt", attempt+1),
			slog.Any("error", err),
			slog.String("model", model),
		)

		select {
		case <-ctx.Done():
			return nil, err
		case <-afterFn(wait):
		}

		resp, err = r.inner.GenerateContent(ctx, model, contents, config)
		if err == nil || !isRetryable(err) {
			return resp, err
		}
	}

	return nil, err
}

func (r *retryingModelAPI) EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	return r.inner.EmbedContent(ctx, model, contents, config)
}
```

- [ ] **Step 4: 테스트 통과 확인**

Run: `go test ./internal/gemini/ -run "TestRetrying" -v`
Expected: PASS

- [ ] **Step 5: 커밋**

```bash
git add internal/gemini/retry.go internal/gemini/retry_test.go
git commit -m "feat(gemini): add retryingModelAPI decorator for GenerateContent

Retries transient errors (429, 500, 502, 503, 504) with exponential
backoff and jitter. Max 2 retries (3 total attempts). Respects context
deadline to avoid unnecessary retry when timeout is insufficient.

EmbedContent passes through without retry (DLQ handles it).

Co-Authored-By: Claude Opus 4.6 (1M context) <noreply@anthropic.com>"
```

---

### Task 4: `newModelAPI`에 데코레이터 적용 및 기존 테스트 업데이트

**Files:**
- Modify: `internal/gemini/client.go:49-66` (newModelAPI)
- Modify: `internal/gemini/client.go:79` (NewClient 호출부)
- Modify: `internal/gemini/client_test.go:158` (newModelAPI stub 시그니처)
- Modify: `internal/gemini/client_test.go:198` (newModelAPI stub 시그니처)

- [ ] **Step 1: `client.go` 수정 - `newModelAPI` 시그니처에 logger 추가, 데코레이터 적용**

`newModelAPI` 변수의 시그니처를 변경하고 반환 시 `retryingModelAPI`로 감싼다:

```go
// client.go:49 변경
var newModelAPI = func(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	if timeout < httpSafetyTimeout {
		timeout = httpSafetyTimeout
	}

	client, err := genai.NewClient(ctx, &genai.ClientConfig{
		APIKey:  apiKey,
		Backend: genai.BackendGeminiAPI,
		HTTPOptions: genai.HTTPOptions{
			Timeout: &timeout,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return &retryingModelAPI{
		inner:  genaiModelAdapter{client: client},
		logger: logger,
	}, nil
}
```

`NewClient`에서 호출부 수정:

```go
// client.go:88 변경
	models, err := newModelAPI(ctx, apiKey, timeout, logger)
```

- [ ] **Step 2: `client_test.go` 기존 테스트 업데이트**

`TestNewClientUsesDefaultTimeoutAndTrimsModels`의 stub 시그니처 변경:

```go
// client_test.go:158 변경
	newModelAPI = func(_ context.Context, apiKey string, timeout time.Duration, _ *slog.Logger) (modelAPI, error) {
```

`TestNewClientPropagatesFactoryError`의 stub 시그니처 변경:

```go
// client_test.go:198 변경
	newModelAPI = func(context.Context, string, time.Duration, *slog.Logger) (modelAPI, error) {
```

import에 `"log/slog"` 추가.

- [ ] **Step 3: 전체 gemini 패키지 테스트 통과 확인**

Run: `go test ./internal/gemini/ -v -count=1`
Expected: ALL PASS

- [ ] **Step 4: lint 통과 확인**

Run: `golangci-lint run ./internal/gemini/`
Expected: no issues

- [ ] **Step 5: 커밋**

```bash
git add internal/gemini/client.go internal/gemini/client_test.go
git commit -m "feat(gemini): integrate retryingModelAPI into newModelAPI factory

Wire retrying decorator in newModelAPI so all GenerateContent callers
(vision, memory extraction) automatically get transient error retry.

Co-Authored-By: Claude Opus 4.6 (1M context) <noreply@anthropic.com>"
```

---

### Task 5: 전체 검증

**Files:** 없음 (검증만)

- [ ] **Step 1: 전체 테스트 수행**

Run: `go test ./... -count=1`
Expected: ALL PASS

- [ ] **Step 2: 빌드 확인**

Run: `./scripts/build-go-binaries.sh`
Expected: 빌드 성공

- [ ] **Step 3: pre-commit gate**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: ALL PASS
