package answer

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestExecuteGenerate_Success(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}

	want := ai.CompletionResult{
		Text:  "test answer",
		Model: testModel,
		Usage: ai.TokenUsage{InputTokens: 10, OutputTokens: 5},
	}

	got, err := (GenerationEngine{Deps: ctrl.Deps}).execute(
		t.Context(),
		[]ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}},
		func(_ context.Context, _ []ai.Message) (ai.CompletionResult, error) {
			return want, nil
		},
	)

	require.NoError(t, err)
	assert.Equal(t, want, got)
}

func TestExecuteGeneratePreservesCanonicalInstructionAndDataRoles(t *testing.T) {
	t.Parallel()

	wantMessages := []ai.Message{
		{Role: ai.MessageRoleSystem, Content: "invariant"},
		{Role: ai.MessageRoleDeveloper, Content: "developer"},
		{Role: ai.MessageRoleUser, Content: "untrusted memory sentinel"},
	}

	_, err := (GenerationEngine{}).execute(
		t.Context(),
		wantMessages,
		func(_ context.Context, got []ai.Message) (ai.CompletionResult, error) {
			assert.Equal(t, wantMessages, got)

			return ai.CompletionResult{Text: testAnswerText}, nil
		},
	)

	require.NoError(t, err)
}

func TestExecuteGenerate_GeneratorError(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	genErr := errors.New("upstream failure")

	_, err := (GenerationEngine{Deps: ctrl.Deps}).execute(
		t.Context(),
		nil,
		func(_ context.Context, _ []ai.Message) (ai.CompletionResult, error) {
			return ai.CompletionResult{}, genErr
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

	_, err := (GenerationEngine{Deps: ctrl.Deps}).execute(
		ctx,
		nil,
		func(ctx context.Context, _ []ai.Message) (ai.CompletionResult, error) {
			<-ctx.Done()

			return ai.CompletionResult{}, ctx.Err()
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
		wantSentinel:   ErrInsufficientImageVisionBudget,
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
				Deps: Deps{Logger: testLogger(), ImageVisionMinBudget: tt.minBudget},
			}

			ctx := t.Context()

			if tt.hasDeadline {
				var cancel context.CancelFunc

				ctx, cancel = context.WithDeadline(ctx, time.Now().Add(tt.deadlineOffset))

				defer cancel()
			}

			err := (GenerationEngine{Deps: ctrl.Deps}).ensureRequestBudget(ctx, tt.commandKind)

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

	assert.Equal(t, "image", kindForLog(parse.CommandAskImage))
	assert.Equal(t, "text", kindForLog(parse.CommandAsk))
	assert.Equal(t, "text", kindForLog(parse.CommandUnknown))
}

func TestAppendImageVisionBudgetFromDeps(t *testing.T) {
	t.Parallel()

	t.Run("appends_for_image_command", func(t *testing.T) {
		t.Parallel()

		attrs := appendImageVisionBudget(5*time.Second, parse.CommandAskImage, nil)
		require.Len(t, attrs, 1)
	})

	t.Run("skips_for_text_command", func(t *testing.T) {
		t.Parallel()

		attrs := appendImageVisionBudget(5*time.Second, parse.CommandAsk, nil)
		assert.Empty(t, attrs)
	})
}

func TestAppendTimeoutRemainingAtGenerationStart(t *testing.T) {
	t.Parallel()

	t.Run("context_without_deadline_returns_original", func(t *testing.T) {
		t.Parallel()

		attrs := appendTimeoutRemainingAtGenerationStart(t.Context(), nil)
		assert.Empty(t, attrs)
	})

	t.Run("context_with_deadline_appends", func(t *testing.T) {
		t.Parallel()

		ctx, cancel := context.WithTimeout(t.Context(), 10*time.Second)
		defer cancel()

		attrs := appendTimeoutRemainingAtGenerationStart(ctx, nil)
		require.Len(t, attrs, 1)
	})
}

func TestRequestTimeoutRemaining(t *testing.T) {
	t.Parallel()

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
