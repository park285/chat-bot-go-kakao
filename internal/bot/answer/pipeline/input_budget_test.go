package pipeline

import (
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

const testAnswerText = "answer"

func countLogStage(stages []string, stage string) int {
	total := 0

	for _, candidate := range stages {
		if candidate == stage {
			total++
		}
	}

	return total
}

func TestHandleAsk_PreflightCountsOncePerRequestWithoutSearch(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	metrics := &stubMetrics{}
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		count: 5000,
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.completeCalls)
	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 1, sessions.compactCalls)
	require.Len(t, generator.countRequests, 1)
	assert.False(t, messagesContain(generator.countRequests[0], `"search_status"`))
	assert.Equal(t, 1, countLogStage(runtime.logStages, "input_tokens_preflight_counted"))
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightCounted}, metrics.inputTokenPreflights)
}

func TestHandleAsk_SkipsInputTokenFallbackWhenGenerationUsagePresent(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	metrics := &stubMetrics{}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{
				InputTokens:  77,
				OutputTokens: 5,
				CachedInput:  2,
			},
		},
		count: 1234,
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls, "only the pre-generation preflight may count")
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 77, sessions.lastUsage.InputTokens)
	assert.Equal(t, 5, sessions.lastUsage.OutputTokens)
	assert.Equal(t, 2, sessions.lastUsage.CachedInput)
	assert.Equal(t, 77, metrics.llmInputTokens)
	assert.NotContains(t, runtime.logStages, "input_tokens_fallback_counted")
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightCounted}, metrics.inputTokenPreflights)
}

func TestHandleAsk_InputTokenFallbackFillsMissingGenerationUsage(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	metrics := &stubMetrics{}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{
				OutputTokens: 5,
				CachedInput:  2,
			},
		},
		count: 1234,
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 2, generator.countCalls, "preflight and fallback each count once")
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 1234, sessions.lastUsage.InputTokens)
	assert.Equal(t, 5, sessions.lastUsage.OutputTokens)
	assert.Equal(t, 2, sessions.lastUsage.CachedInput)
	assert.Equal(t, 1234, metrics.llmInputTokens)
	assert.Contains(t, runtime.logStages, "input_tokens_fallback_counted")
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightCounted}, metrics.inputTokenPreflights)
}

func TestHandleAsk_InputTokenFallbackFailureKeepsGenerationResult(t *testing.T) {
	t.Parallel()

	countErr := errors.New("count failed")
	runtime := &stubRuntime{}
	metrics := &stubMetrics{}
	sessions := &stubSessionStore{}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{OutputTokens: 5},
		},
		countErrs: []error{nil, countErr},
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 2, generator.countCalls, "the preflight succeeds and the fallback fails")
	require.Len(t, runtime.answerSent, 1)
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 0, sessions.lastUsage.InputTokens)
	assert.Contains(t, runtime.logStages, "input_tokens_fallback_count_failed")
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightCounted}, metrics.inputTokenPreflights)
}

func TestHandleAsk_PreGenerationCompactionRecomposesBeforeGeneration(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{results: []bool{true, false}}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		counts: []int{13000, 5000},
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 &stubMetrics{},
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 2, generator.countCalls)
	require.Equal(t, 1, generator.completeCalls)
	require.Equal(t, 2, sessions.compactCalls)
	assert.Equal(t, []int{13000, 5000}, sessions.compactInput)
	assert.Contains(t, runtime.logStages, "pre_generation_compacted")
	assert.Contains(t, runtime.logStages, "input_tokens_preflight_counted")
	require.Equal(t, 1, sessions.appendCalls)
}

func TestHandleAsk_PreGenerationUnsupportedCountSkipsCompactionAndGenerates(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	metrics := &stubMetrics{}
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		result: ai.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: ai.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		countErr: ai.ErrInputTokenCountUnsupported,
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 1, generator.completeCalls)
	require.Equal(t, 0, sessions.compactCalls)
	require.Empty(t, runtime.generationErrors)
	assert.Contains(t, runtime.logStages, "input_tokens_preflight_skipped")
	assert.NotContains(t, runtime.logStages, "input_tokens_preflight_failed")
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightSkipped}, metrics.inputTokenPreflights)
	require.Equal(t, 1, sessions.appendCalls)
}

func TestHandleAsk_PreGenerationCountFailureStopsGeneration(t *testing.T) {
	t.Parallel()

	countErr := errors.New("count failed")
	runtime := &stubRuntime{}
	metrics := &stubMetrics{}
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		countErr: countErr,
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 metrics,
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 0, generator.completeCalls)
	require.Len(t, runtime.generationErrors, 1)
	assert.Contains(t, runtime.logStages, "input_tokens_preflight_failed")
	assert.Equal(t, []llmmetrics.InputTokenPreflightOutcome{llmmetrics.InputTokenPreflightFailed}, metrics.inputTokenPreflights)
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestHandleAsk_PreGenerationCompactionNonConvergenceStopsGeneration(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{results: []bool{true, true, true}}
	generator := &stubCountingGenerator{
		counts: []int{13000, 12000, 11000},
	}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:                 runtime,
		Sessions:                sessions,
		Generator:               generator,
		Guard:                   &stubGuard{},
		Metrics:                 &stubMetrics{},
		Logger:                  testLogger(),
		StreamGenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, generation.MaxPreGenerationCompactionPasses, generator.countCalls)
	require.Equal(t, 0, generator.completeCalls)
	require.Len(t, runtime.generationErrors, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}
