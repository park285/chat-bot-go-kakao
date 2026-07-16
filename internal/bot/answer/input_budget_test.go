package answer

import (
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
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
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		count: 5000,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           &stubMetrics{},
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.completeCalls)
	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 1, sessions.compactCalls)
	require.Len(t, generator.countRequests, 1)
	assert.True(t, messagesContain(generator.countRequests[0], `"search_status":"disabled"`))
	assert.Equal(t, 1, countLogStage(runtime.logStages, "input_tokens_preflight_counted"))
}

func TestHandleAsk_PreflightCountsOnceForStatusOnlySearchResolution(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		researcher *answerTestResearcher
		status     string
	}{
		{
			name: "not used",
			researcher: &answerTestResearcher{
				decision: websearch.Decision{NeedsSearch: false, Reason: websearch.DecisionReasonStable},
			},
			status: `"search_status":"not_used"`,
		},
		{
			name:       "decision error",
			researcher: &answerTestResearcher{decisionErr: errors.New("decision failed")},
			status:     `"search_status":"decision_error"`,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			runtime := &stubRuntime{}
			sessions := &stubCompactingSessionStore{}
			generator := &stubCountingGenerator{
				result: cliproxy.CompletionResult{
					Text:  testAnswerText,
					Model: testModel,
					Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
				},
				count: 5000,
			}

			ctrl := Controller{Deps: Deps{
				Runtime:             runtime,
				Sessions:            sessions,
				Memory:              &stubMemoryClient{},
				Generator:           generator,
				Guard:               &stubGuard{},
				Metrics:             &stubMetrics{},
				Logger:              testLogger(),
				GenerationTimeout:   5 * time.Second,
				WebSearchResearcher: test.researcher,
			}}

			ctrl.HandleAsk(t.Context(), testMeta(), "test question")

			require.Equal(t, 1, test.researcher.decisionCalls)
			require.Equal(t, 0, test.researcher.researchCalls)
			require.Equal(t, 1, generator.completeCalls)
			require.Equal(t, 1, generator.countCalls)
			require.Equal(t, 1, sessions.compactCalls)
			require.Len(t, generator.countRequests, 1)
			assert.True(t, messagesContain(generator.countRequests[0], test.status))
			assert.Equal(t, 1, countLogStage(runtime.logStages, "input_tokens_preflight_counted"))
		})
	}
}

func TestHandleAsk_PreflightCountsOncePerRequestWithSearchUsed(t *testing.T) {
	t.Parallel()

	const researchContent = "SANITIZED_RESEARCH_JSON"

	researcher := &answerTestResearcher{
		decision: websearch.Decision{NeedsSearch: true, Reason: websearch.DecisionReasonCurrent, Query: testCurrentQuestion},
		evidence: websearch.Evidence{Message: cliproxy.Message{Role: cliproxy.MessageRoleUser, Content: researchContent}},
	}
	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		count: 5000,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:             runtime,
		Sessions:            sessions,
		Memory:              &stubMemoryClient{},
		Generator:           generator,
		Guard:               &stubGuard{},
		Metrics:             &stubMetrics{},
		Logger:              testLogger(),
		GenerationTimeout:   5 * time.Second,
		ChatModel:           testModel,
		WebSearchResearcher: researcher,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), testCurrentQuestion)

	require.Equal(t, 1, researcher.decisionCalls)
	require.Equal(t, 1, researcher.researchCalls)
	require.Equal(t, 1, generator.completeCalls)
	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 1, sessions.compactCalls)
	require.Len(t, generator.countRequests, 1)
	assert.True(t, hasSeparatedSearchStatusAndEvidence(generator.countRequests[0], researchContent))
	assert.Equal(t, 1, countLogStage(runtime.logStages, "input_tokens_preflight_counted"))
}

func TestHandleAsk_SkipsInputTokenFallbackWhenGenerationUsagePresent(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	metrics := &stubMetrics{}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{
				InputTokens:  77,
				OutputTokens: 5,
				CachedInput:  2,
			},
		},
		count: 1234,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           metrics,
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 0, generator.countCalls)
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 77, sessions.lastUsage.InputTokens)
	assert.Equal(t, 5, sessions.lastUsage.OutputTokens)
	assert.Equal(t, 2, sessions.lastUsage.CachedInput)
	assert.Equal(t, 77, metrics.llmInputTokens)
	assert.NotContains(t, runtime.logStages, "input_tokens_fallback_counted")
}

func TestHandleAsk_InputTokenFallbackFillsMissingGenerationUsage(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	metrics := &stubMetrics{}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{
				OutputTokens: 5,
				CachedInput:  2,
			},
		},
		count: 1234,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           metrics,
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 1234, sessions.lastUsage.InputTokens)
	assert.Equal(t, 5, sessions.lastUsage.OutputTokens)
	assert.Equal(t, 2, sessions.lastUsage.CachedInput)
	assert.Equal(t, 1234, metrics.llmInputTokens)
	assert.Contains(t, runtime.logStages, "input_tokens_fallback_counted")
}

func TestHandleAsk_InputTokenFallbackFailureKeepsGenerationResult(t *testing.T) {
	t.Parallel()

	countErr := errors.New("count failed")
	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{OutputTokens: 5},
		},
		countErr: countErr,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           &stubMetrics{},
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls)
	require.Len(t, runtime.answerSent, 1)
	require.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 0, sessions.lastUsage.InputTokens)
	assert.Contains(t, runtime.logStages, "input_tokens_fallback_count_failed")
}

func TestHandleAsk_PreGenerationCompactionRecomposesBeforeGeneration(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{results: []bool{true, false}}
	generator := &stubCountingGenerator{
		result: cliproxy.CompletionResult{
			Text:  testAnswerText,
			Model: testModel,
			Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
		},
		counts: []int{13000, 5000},
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           &stubMetrics{},
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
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

func TestHandleAsk_PreGenerationCountFailureStopsGeneration(t *testing.T) {
	t.Parallel()

	countErr := errors.New("count failed")
	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{}
	generator := &stubCountingGenerator{
		countErr: countErr,
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           &stubMetrics{},
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, 1, generator.countCalls)
	require.Equal(t, 0, generator.completeCalls)
	require.Len(t, runtime.generationErrors, 1)
	assert.Contains(t, runtime.logStages, "input_tokens_preflight_failed")
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestHandleAsk_PreGenerationCompactionNonConvergenceStopsGeneration(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubCompactingSessionStore{results: []bool{true, true, true}}
	generator := &stubCountingGenerator{
		counts: []int{13000, 12000, 11000},
	}

	ctrl := Controller{Deps: Deps{
		Runtime:           runtime,
		Sessions:          sessions,
		Memory:            &stubMemoryClient{},
		Generator:         generator,
		Guard:             &stubGuard{},
		Metrics:           &stubMetrics{},
		Logger:            testLogger(),
		GenerationTimeout: 5 * time.Second,
	}}

	ctrl.HandleAsk(t.Context(), testMeta(), "test question")

	require.Equal(t, maxAskPreGenerationCompactionPasses, generator.countCalls)
	require.Equal(t, 0, generator.completeCalls)
	require.Len(t, runtime.generationErrors, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}
