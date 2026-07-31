package pipeline

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestExecuteGenerate_Success(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}

	want := cliproxy.CompletionResult{
		Text:  "test answer",
		Model: testModel,
		Usage: cliproxy.TokenUsage{InputTokens: 10, OutputTokens: 5},
	}

	got, err := (generation.Engine{Deps: ctrl.Deps}).Execute(
		t.Context(),
		[]cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "hi"}},
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return want, nil
		},
	)

	require.NoError(t, err)
	assert.Equal(t, want, got)
}

func TestExecuteGeneratePreservesCanonicalInstructionAndDataRoles(t *testing.T) {
	t.Parallel()

	wantMessages := []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "invariant"},
		{Role: cliproxy.MessageRoleDeveloper, Content: "developer"},
		{Role: cliproxy.MessageRoleUser, Content: "untrusted memory sentinel"},
	}

	_, err := (generation.Engine{}).Execute(
		t.Context(),
		wantMessages,
		func(_ context.Context, got []cliproxy.Message) (cliproxy.CompletionResult, error) {
			assert.Equal(t, wantMessages, got)

			return cliproxy.CompletionResult{Text: "answer"}, nil
		},
	)

	require.NoError(t, err)
}

func TestExecuteGenerate_GeneratorError(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	genErr := errors.New("upstream failure")

	_, err := (generation.Engine{Deps: ctrl.Deps}).Execute(
		t.Context(),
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
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := (generation.Engine{Deps: ctrl.Deps}).Execute(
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

	wrapped := fmt.Errorf("wrapped: %w", generation.ErrInsufficientImageVisionBudget)
	assert.ErrorIs(t, wrapped, generation.ErrInsufficientImageVisionBudget)
}

type generationBudgetCase struct {
	name           string
	commandKind    parse.CommandKind
	minBudget      time.Duration
	deadlineOffset time.Duration
	hasDeadline    bool
	wantErr        bool
	wantSentinel   error
}

var generationBudgetCases = []generationBudgetCase{
	{
		name:           "text_command_always_passes",
		commandKind:    parse.CommandAsk,
		minBudget:      5 * time.Second,
		hasDeadline:    true,
		deadlineOffset: 1 * time.Second,
		wantErr:        false,
	},
	{
		name:           "image_command_zero_budget_passes",
		commandKind:    parse.CommandAskImage,
		minBudget:      0,
		hasDeadline:    true,
		deadlineOffset: 1 * time.Second,
		wantErr:        false,
	},
	{
		name:           "image_command_sufficient_budget",
		commandKind:    parse.CommandAskImage,
		minBudget:      2 * time.Second,
		hasDeadline:    true,
		deadlineOffset: 10 * time.Second,
		wantErr:        false,
	},
	{
		name:           "image_command_insufficient_budget",
		commandKind:    parse.CommandAskImage,
		minBudget:      10 * time.Second,
		hasDeadline:    true,
		deadlineOffset: 1 * time.Second,
		wantErr:        true,
		wantSentinel:   generation.ErrInsufficientImageVisionBudget,
	},
	{
		name:        "image_command_no_deadline_passes",
		commandKind: parse.CommandAskImage,
		minBudget:   5 * time.Second,
		hasDeadline: false,
		wantErr:     false,
	},
}

func TestEnsureGenerationRequestBudget(t *testing.T) {
	t.Parallel()

	for _, tt := range generationBudgetCases {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			ctrl := Controller{
				Deps: contracts.Deps{ImageVisionMinBudget: tt.minBudget},
			}

			ctx := t.Context()

			if tt.hasDeadline {
				var cancel context.CancelFunc

				ctx, cancel = context.WithDeadline(ctx, time.Now().Add(tt.deadlineOffset))

				defer cancel()
			}

			err := (generation.Engine{Deps: ctrl.Deps}).EnsureRequestBudget(ctx, tt.commandKind)

			if tt.wantErr {
				require.Error(t, err)

				if tt.wantSentinel != nil {
					require.ErrorIs(t, err, tt.wantSentinel)
				}
			} else {
				assert.NoError(t, err)
			}
		})
	}
}

func TestGenerationKindForLog(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "image", generation.KindForLog(parse.CommandAskImage))
	assert.Equal(t, "text", generation.KindForLog(parse.CommandAsk))
	assert.Equal(t, "text", generation.KindForLog(parse.CommandUnknown))
}

func TestAppendImageVisionBudgetFromDeps(t *testing.T) {
	t.Parallel()

	t.Run("appends_for_image_command", func(t *testing.T) {
		t.Parallel()

		attrs := generation.AppendImageVisionBudget(5*time.Second, parse.CommandAskImage, nil)
		require.Len(t, attrs, 1)
	})

	t.Run("skips_for_text_command", func(t *testing.T) {
		t.Parallel()

		attrs := generation.AppendImageVisionBudget(5*time.Second, parse.CommandAsk, nil)
		assert.Empty(t, attrs)
	})
}

func TestAppendTimeoutRemainingAtGenerationStart(t *testing.T) {
	t.Parallel()

	t.Run("nil_context_returns_original", func(t *testing.T) {
		t.Parallel()

		//nolint:staticcheck // nil context 경계 테스트
		attrs := generation.AppendTimeoutRemainingAtGenerationStart(nil, []slog.Attr{slog.String("existing", "value")})
		assert.Len(t, attrs, 1)
	})

	t.Run("context_without_deadline_returns_original", func(t *testing.T) {
		t.Parallel()

		attrs := generation.AppendTimeoutRemainingAtGenerationStart(t.Context(), nil)
		assert.Empty(t, attrs)
	})

	t.Run("context_with_deadline_appends", func(t *testing.T) {
		t.Parallel()

		ctx, cancel := context.WithTimeout(t.Context(), 10*time.Second)
		defer cancel()

		attrs := generation.AppendTimeoutRemainingAtGenerationStart(ctx, nil)
		require.Len(t, attrs, 1)
	})
}

func TestRequestTimeoutRemaining(t *testing.T) {
	t.Parallel()

	t.Run("nil_context", func(t *testing.T) {
		t.Parallel()

		var ctx context.Context

		_, ok := bottypes.RequestTimeoutRemaining(ctx)
		assert.False(t, ok)
	})

	t.Run("context_with_deadline", func(t *testing.T) {
		t.Parallel()

		ctx, cancel := context.WithTimeout(t.Context(), 30*time.Second)
		defer cancel()

		remaining, ok := bottypes.RequestTimeoutRemaining(ctx)
		require.True(t, ok)
		assert.Greater(t, remaining, 20*time.Second)
	})

	t.Run("context_without_deadline", func(t *testing.T) {
		t.Parallel()

		_, ok := bottypes.RequestTimeoutRemaining(t.Context())
		assert.False(t, ok)
	})
}
