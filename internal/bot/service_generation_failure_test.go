package bot

import (
	"context"
	"errors"
	"fmt"
	"net"
	"net/http"
	"testing"

	"github.com/openai/openai-go/v3"

	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

func TestClassifyGenerationError(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		err  error
		want llmmetrics.FailureReason
	}{
		{
			name: "insufficient generation budget",
			err:  fmt.Errorf("wrapped: %w", answergeneration.ErrInsufficientImageVisionBudget),
			want: llmmetrics.FailureReasonInsufficientGenerationBudget,
		},
		{
			name: "deadline exceeded",
			err:  fmt.Errorf("wrapped: %w", context.DeadlineExceeded),
			want: llmmetrics.FailureReasonDeadlineExceeded,
		},
		{
			name: "canceled",
			err:  fmt.Errorf("wrapped: %w", context.Canceled),
			want: llmmetrics.FailureReasonCanceled,
		},
		{
			name: "rate limited",
			err:  fmt.Errorf("wrapped: %w", &openai.Error{StatusCode: http.StatusTooManyRequests}),
			want: llmmetrics.FailureReasonRateLimited,
		},
		{
			name: "provider 4xx",
			err:  fmt.Errorf("wrapped: %w", &openai.Error{StatusCode: http.StatusBadRequest}),
			want: llmmetrics.FailureReasonProvider4xx,
		},
		{
			name: "provider 5xx",
			err:  fmt.Errorf("wrapped: %w", &openai.Error{StatusCode: http.StatusServiceUnavailable}),
			want: llmmetrics.FailureReasonProvider5xx,
		},
		{
			name: "transport error",
			err:  fmt.Errorf("wrapped: %w", &net.DNSError{Err: "temporary", Name: "provider", IsTemporary: true}),
			want: llmmetrics.FailureReasonTransportError,
		},
		{
			name: "generator error",
			err:  errors.New("boom"),
			want: llmmetrics.FailureReasonGeneratorError,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := classifyGenerationError(tt.err); got != tt.want {
				t.Fatalf("classifyGenerationError() = %q, want %q", got, tt.want)
			}
		})
	}
}
