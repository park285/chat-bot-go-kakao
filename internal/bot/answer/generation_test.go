package answer

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestExecuteGenerate_Success(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}

	want := cliproxy.CompletionResult{
		Text:  "test answer",
		Model: "gpt-test",
		Usage: cliproxy.TokenUsage{InputTokens: 10, OutputTokens: 5},
	}

	got, err := ctrl.executeGenerate(
		context.Background(),
		[]cliproxy.Message{{Role: "user", Content: "hi"}},
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return want, nil
		},
	)

	require.NoError(t, err)
	assert.Equal(t, want, got)
}

func TestExecuteGenerate_GeneratorError(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	genErr := errors.New("upstream failure")

	_, err := ctrl.executeGenerate(
		context.Background(),
		nil,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{}, genErr
		},
	)

	require.Error(t, err)
	assert.ErrorIs(t, err, genErr)
}

func TestExecuteGenerate_ContextCancelled(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	ctx, cancel := context.WithCancel(context.Background())
	cancel()

	_, err := ctrl.executeGenerate(
		ctx,
		nil,
		func(ctx context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			<-ctx.Done()
			return cliproxy.CompletionResult{}, ctx.Err()
		},
	)

	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func TestErrInsufficientImageVisionBudget_IsSentinel(t *testing.T) {
	t.Parallel()

	wrapped := fmt.Errorf("wrapped: %w", ErrInsufficientImageVisionBudget)
	assert.ErrorIs(t, wrapped, ErrInsufficientImageVisionBudget)
}

func TestEnsureGenerationRequestBudget(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		commandKind  parse.CommandKind
		minBudget    time.Duration
		deadline     time.Time
		hasDeadline  bool
		wantErr      bool
		wantSentinel error
	}{
		{
			name:        "text_command_always_passes",
			commandKind: parse.CommandAsk,
			minBudget:   5 * time.Second,
			hasDeadline: true,
			deadline:    time.Now().Add(1 * time.Second),
			wantErr:     false,
		},
		{
			name:        "image_command_zero_budget_passes",
			commandKind: parse.CommandAskImage,
			minBudget:   0,
			hasDeadline: true,
			deadline:    time.Now().Add(1 * time.Second),
			wantErr:     false,
		},
		{
			name:        "image_command_sufficient_budget",
			commandKind: parse.CommandAskImage,
			minBudget:   2 * time.Second,
			hasDeadline: true,
			deadline:    time.Now().Add(10 * time.Second),
			wantErr:     false,
		},
		{
			name:         "image_command_insufficient_budget",
			commandKind:  parse.CommandAskImage,
			minBudget:    10 * time.Second,
			hasDeadline:  true,
			deadline:     time.Now().Add(1 * time.Second),
			wantErr:      true,
			wantSentinel: ErrInsufficientImageVisionBudget,
		},
		{
			name:        "image_command_no_deadline_passes",
			commandKind: parse.CommandAskImage,
			minBudget:   5 * time.Second,
			hasDeadline: false,
			wantErr:     false,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			ctrl := Controller{
				Deps: Deps{ImageVisionMinBudget: tt.minBudget},
			}

			var ctx context.Context
			if tt.hasDeadline {
				var cancel context.CancelFunc
				ctx, cancel = context.WithDeadline(context.Background(), tt.deadline)
				defer cancel()
			} else {
				ctx = context.Background()
			}

			err := ctrl.ensureGenerationRequestBudget(ctx, tt.commandKind)

			if tt.wantErr {
				require.Error(t, err)
				if tt.wantSentinel != nil {
					assert.ErrorIs(t, err, tt.wantSentinel)
				}
			} else {
				assert.NoError(t, err)
			}
		})
	}
}

func TestGenerationKindForLog(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "image", generationKindForLog(parse.CommandAskImage))
	assert.Equal(t, "text", generationKindForLog(parse.CommandAsk))
	assert.Equal(t, "text", generationKindForLog(parse.CommandUnknown))
}

func TestAppendImageVisionBudgetFromDeps(t *testing.T) {
	t.Parallel()

	t.Run("appends_for_image_command", func(t *testing.T) {
		t.Parallel()

		attrs := appendImageVisionBudgetFromDeps(5*time.Second, parse.CommandAskImage, nil)
		require.Len(t, attrs, 1)
	})

	t.Run("skips_for_text_command", func(t *testing.T) {
		t.Parallel()

		attrs := appendImageVisionBudgetFromDeps(5*time.Second, parse.CommandAsk, nil)
		assert.Empty(t, attrs)
	})
}

func TestAppendRequestTimeoutRemainingAs(t *testing.T) {
	t.Parallel()

	t.Run("nil_context_returns_original", func(t *testing.T) {
		t.Parallel()

		//nolint:staticcheck // nil context 경계 테스트
		attrs := appendRequestTimeoutRemainingAs(nil, []any{"existing"}, "key")
		assert.Len(t, attrs, 1)
	})

	t.Run("context_without_deadline_returns_original", func(t *testing.T) {
		t.Parallel()

		attrs := appendRequestTimeoutRemainingAs(context.Background(), nil, "key")
		assert.Empty(t, attrs)
	})

	t.Run("context_with_deadline_appends", func(t *testing.T) {
		t.Parallel()

		ctx, cancel := context.WithTimeout(context.Background(), 10*time.Second)
		defer cancel()

		attrs := appendRequestTimeoutRemainingAs(ctx, nil, "remaining")
		require.Len(t, attrs, 1)
	})
}

func TestRequestTimeoutRemaining(t *testing.T) {
	t.Parallel()

	t.Run("nil_context", func(t *testing.T) {
		t.Parallel()

		//nolint:staticcheck // nil context 경계 테스트
		_, ok := requestTimeoutRemaining(nil)
		assert.False(t, ok)
	})

	t.Run("context_with_deadline", func(t *testing.T) {
		t.Parallel()

		ctx, cancel := context.WithTimeout(context.Background(), 30*time.Second)
		defer cancel()

		remaining, ok := requestTimeoutRemaining(ctx)
		require.True(t, ok)
		assert.Greater(t, remaining, 20*time.Second)
	})

	t.Run("context_without_deadline", func(t *testing.T) {
		t.Parallel()

		_, ok := requestTimeoutRemaining(context.Background())
		assert.False(t, ok)
	})
}
