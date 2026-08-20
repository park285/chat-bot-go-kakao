package cliproxy

import (
	"errors"
	"fmt"
	"testing"
	"time"
)

func TestResponseOutputTooLargeDoesNotOpenSharedBreaker(t *testing.T) {
	t.Parallel()

	breaker := newResponseBreaker("response-size", &ClientOptions{
		BreakerEnabled:      true,
		BreakerFailureCount: 2,
		BreakerOpenTimeout:  time.Minute,
	}, ErrResponseOutputTooLarge)

	for attempt := range 5 {
		_, err := executeWithBreaker(t.Context(), breaker, func() (struct{}, error) {
			return struct{}{}, fmt.Errorf("request output rejected: %w", ErrResponseOutputTooLarge)
		})
		if !errors.Is(err, ErrResponseOutputTooLarge) {
			t.Fatalf("attempt %d error = %v, want ErrResponseOutputTooLarge", attempt+1, err)
		}
	}

	_, err := executeWithBreaker(t.Context(), breaker, func() (struct{}, error) {
		return struct{}{}, nil
	})
	if err != nil {
		t.Fatalf("unrelated request after oversized outputs = %v, breaker must remain closed", err)
	}
}

func TestResponseOutputTooLargeIsExcludedFromBreakerAccounting(t *testing.T) {
	t.Parallel()

	breaker := newResponseBreaker("response-size", &ClientOptions{BreakerEnabled: true}, ErrResponseOutputTooLarge)

	err := fmt.Errorf("wrapped: %w", ErrResponseOutputTooLarge)
	if got := breaker.classifyBreakerResult(t.Context(), err); got != breakerResultExcluded {
		t.Fatalf("classifyBreakerResult() = %v, want breakerResultExcluded", got)
	}
}
