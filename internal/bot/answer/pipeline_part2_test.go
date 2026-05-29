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

func TestRunPipeline_ComposeError_ValidationCause(t *testing.T) {
	t.Parallel()

	guardCause := errors.New("prompt injection detected")
	runtime := &stubRuntime{
		promptComposer: &stubComposer{
			err:      errors.New("compose failed"),
			causeErr: guardCause,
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
			t.Fatal("generate should not be called after compose error")
			return cliproxy.CompletionResult{}, nil
		},
	)

	require.Len(t, runtime.guardFailures, 1)
	assert.ErrorIs(t, runtime.guardFailures[0], guardCause)
}

func TestRunPipeline_ComposeError_NonValidation(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		promptComposer: &stubComposer{
			err: errors.New("template parse error"),
		},
	}

	sessions := &stubSessionStore{}
	memory := &stubMemoryClient{}
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: Deps{
		Runtime:   runtime,
		Sessions:  sessions,
		Memory:    memory,
		Generator: &stubGenerator{},
		Guard:     &stubGuard{},
		Messages:  testMessages(),
		Metrics:   metrics,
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
			t.Fatal("generate should not be called after compose error")
			return cliproxy.CompletionResult{}, nil
		},
	)

	assert.Equal(t, 1, metrics.templateFailures)
	assert.Empty(t, runtime.guardFailures)
}

func TestRunPipeline_StructuredOutputsComposer(t *testing.T) {
	t.Parallel()

	structuredComposer := &stubComposer{
		messages: []cliproxy.Message{
			{Role: "system", Content: "structured"},
			{Role: "user", Content: "test"},
		},
	}

	runtime := &stubRuntime{
		useStructured:  true,
		promptComposer: structuredComposer,
		prepareOutput: AnswerOutput{
			ReplyText:   "reply",
			StorageText: "storage",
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
	var receivedMessages []cliproxy.Message

	ctrl.runPipeline(
		context.Background(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, msgs []cliproxy.Message) (cliproxy.CompletionResult, error) {
			receivedMessages = msgs
			return cliproxy.CompletionResult{Text: "answer", Model: "gpt-test"}, nil
		},
	)

	require.Len(t, receivedMessages, 2)
	assert.Equal(t, "structured", receivedMessages[0].Content)
}

func TestResolveMemoryPreference(t *testing.T) {
	t.Parallel()

	t.Run("disabled_globally", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		memory := &stubMemoryClient{enabled: true}

		ctrl := Controller{Deps: Deps{
			Runtime:               runtime,
			Memory:                memory,
			LongTermMemoryEnabled: false,
			Logger:                testLogger(),
		}}

		meta := testMeta()
		meta.MemoryEnabled = true

		ctrl.resolveMemoryPreference(context.Background(), meta, parse.CommandAsk)

		assert.False(t, meta.MemoryEnabled)
		assert.Contains(t, runtime.logStages, "memory_globally_disabled")
	})

	t.Run("user_preference_enabled", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		memory := &stubMemoryClient{enabled: true}

		ctrl := Controller{Deps: Deps{
			Runtime:               runtime,
			Memory:                memory,
			LongTermMemoryEnabled: true,
			Logger:                testLogger(),
		}}

		meta := testMeta()

		ctrl.resolveMemoryPreference(context.Background(), meta, parse.CommandAsk)

		assert.True(t, meta.MemoryEnabled)
		assert.Contains(t, runtime.logStages, "memory_preference_loaded")
	})

	t.Run("user_preference_disabled", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		memory := &stubMemoryClient{enabled: false}

		ctrl := Controller{Deps: Deps{
			Runtime:               runtime,
			Memory:                memory,
			LongTermMemoryEnabled: true,
			Logger:                testLogger(),
		}}

		meta := testMeta()

		ctrl.resolveMemoryPreference(context.Background(), meta, parse.CommandAsk)

		assert.False(t, meta.MemoryEnabled)
	})

	t.Run("preference_check_error_disables_memory", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		memory := &stubMemoryClient{enableErr: errors.New("connection refused")}

		ctrl := Controller{Deps: Deps{
			Runtime:               runtime,
			Memory:                memory,
			LongTermMemoryEnabled: true,
			Logger:                testLogger(),
		}}

		meta := testMeta()

		ctrl.resolveMemoryPreference(context.Background(), meta, parse.CommandAsk)

		assert.False(t, meta.MemoryEnabled)
		assert.Contains(t, runtime.logStages, "memory_preference_failed")
	})
}

// -- sendFailStubRuntime: SendAnswer 실패를 시뮬레이션 --

type sendFailStubRuntime struct {
	*stubRuntime
}

func (s *sendFailStubRuntime) SendAnswer(_ context.Context, _ *messageContext, _ string) bool {
	return false
}
