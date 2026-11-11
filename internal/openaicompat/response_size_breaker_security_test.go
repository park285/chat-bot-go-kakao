package openaicompat

import (
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestResponseOutputTooLargeDoesNotOpenSharedBreaker(t *testing.T) {
	t.Parallel()

	breaker := newResponseBreaker("response-size", &ClientOptions{
		BreakerEnabled:      true,
		BreakerFailureCount: 2,
		BreakerOpenTimeout:  time.Minute,
	}, ai.ErrResponseOutputTooLarge)

	for attempt := range 5 {
		_, err := breaker.execute(t.Context(), func() (struct{}, error) {
			return struct{}{}, fmt.Errorf("request output rejected: %w", ai.ErrResponseOutputTooLarge)
		})
		if !errors.Is(err, ai.ErrResponseOutputTooLarge) {
			t.Fatalf("attempt %d error = %v, want ErrResponseOutputTooLarge", attempt+1, err)
		}
	}

	_, err := breaker.execute(t.Context(), func() (struct{}, error) {
		return struct{}{}, nil
	})
	if err != nil {
		t.Fatalf("unrelated request after oversized outputs = %v, breaker must remain closed", err)
	}
}

func TestResponseOutputTooLargeIsExcludedFromBreakerAccounting(t *testing.T) {
	t.Parallel()

	breaker := newResponseBreaker("response-size", &ClientOptions{BreakerEnabled: true}, ai.ErrResponseOutputTooLarge)
	if breaker == nil {
		t.Fatal("newResponseBreaker() = nil with BreakerEnabled")
	}

	err := fmt.Errorf("wrapped: %w", ai.ErrResponseOutputTooLarge)
	if got := breaker.classifyBreakerResult(t.Context(), err); got != breakerResultExcluded {
		t.Fatalf("classifyBreakerResult() = %v, want breakerResultExcluded", got)
	}
}
