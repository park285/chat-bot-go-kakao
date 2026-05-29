package answer

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestRunPipeline_HappyPath(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		prepareOutput: AnswerOutput{
			ReplyText:   "formatted reply",
			StorageText: "storage text",
		},
	}

	sessions := &stubSessionStore{}
	memory := &stubMemoryClient{}
	capture := &stubMemoryCapture{}

	ctrl := Controller{Deps: Deps{
		Runtime:       runtime,
		Sessions:      sessions,
		Memory:        memory,
		Generator:     &stubGenerator{},
		Guard:         &stubGuard{},
		Metrics:       &stubMetrics{},
		Logger:        testLogger(),
		MemoryCapture: capture,
	}}

	meta := testMeta()
	generateCalled := false

	ctrl.runPipeline(
		context.Background(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			generateCalled = true
			return cliproxy.CompletionResult{
				Text:  "raw answer",
				Model: "gpt-test",
				Usage: cliproxy.TokenUsage{InputTokens: 100, OutputTokens: 50},
			}, nil
		},
	)

	assert.True(t, generateCalled, "generate function should be called")
	require.Len(t, runtime.answerSent, 1)
	assert.Equal(t, "formatted reply", runtime.answerSent[0])
	assert.Equal(t, 1, sessions.appendCalls)
	assert.True(t, runtime.mentionSent, "ask command should trigger mention")
	assert.Contains(t, runtime.logStages, "start")
}

func TestRunPipeline_GuardFailure_StopsPipeline(t *testing.T) {
	t.Parallel()

	guardErr := errors.New("unsafe prompt")
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime: runtime,
		Guard:   &stubGuard{err: guardErr},
		Metrics: &stubMetrics{},
		Logger:  testLogger(),
	}}

	meta := testMeta()

	ctrl.runPipeline(
		context.Background(),
		meta,
		"bad prompt",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generate should not be called after guard failure")
			return cliproxy.CompletionResult{}, nil
		},
	)

	require.Len(t, runtime.guardFailures, 1)
	assert.ErrorIs(t, runtime.guardFailures[0], guardErr)
	assert.Empty(t, runtime.answerSent)
}

func TestRunPipeline_GenerationError_StopsPipeline(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	memory := &stubMemoryClient{}

	ctrl := Controller{Deps: Deps{
		Runtime:   runtime,
		Sessions:  sessions,
		Memory:    memory,
		Generator: &stubGenerator{},
		Guard:     &stubGuard{},
		Metrics:   &stubMetrics{},
		Logger:    testLogger(),
	}}

	meta := testMeta()

	ctrl.runPipeline(
		context.Background(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{}, errors.New("generation failed")
		},
	)

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.generationErrors, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestRunPipeline_ValidationBlocked(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		validateErr: errors.New("blocked content"),
		prepareOutput: AnswerOutput{
			ReplyText:   "bad reply",
			StorageText: "bad reply",
		},
	}

	sessions := &stubSessionStore{}
	memory := &stubMemoryClient{}

	ctrl := Controller{Deps: Deps{
		Runtime:   runtime,
		Sessions:  sessions,
		Memory:    memory,
		Generator: &stubGenerator{},
		Guard:     &stubGuard{},
		Metrics:   &stubMetrics{},
		Logger:    testLogger(),
	}}

	meta := testMeta()

	ctrl.runPipeline(
		context.Background(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: "bad answer", Model: "gpt-test"}, nil
		},
	)

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.answerBlocked, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestRunPipeline_SendAnswerFailed_SkipsFinalize(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		prepareOutput: AnswerOutput{
			ReplyText:   "reply",
			StorageText: "storage",
		},
	}

	// SendAnswer 가 false를 반환하도록 override
	sendFailRuntime := &sendFailStubRuntime{stubRuntime: runtime}

	sessions := &stubSessionStore{}
	memory := &stubMemoryClient{}

	ctrl := Controller{Deps: Deps{
		Runtime:   sendFailRuntime,
		Sessions:  sessions,
		Memory:    memory,
		Generator: &stubGenerator{},
		Guard:     &stubGuard{},
		Metrics:   &stubMetrics{},
		Logger:    testLogger(),
	}}

	meta := testMeta()

	ctrl.runPipeline(
		context.Background(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: "answer", Model: "gpt-test"}, nil
		},
	)

	assert.Equal(t, 0, sessions.appendCalls)
}
