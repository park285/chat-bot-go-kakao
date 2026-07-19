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
		t.Context(),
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
		t.Context(),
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
			{Role: cliproxy.MessageRoleSystem, Content: "structured"},
			{Role: cliproxy.MessageRoleUser, Content: "test"},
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
		t.Context(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, msgs []cliproxy.Message) (cliproxy.CompletionResult, error) {
			receivedMessages = msgs
			return cliproxy.CompletionResult{Text: "answer", Model: testModel}, nil
		},
	)

	require.Len(t, receivedMessages, 2)
	assert.Equal(t, "structured", receivedMessages[0].Content)
}

func newMemoryPreferenceController(runtime *stubRuntime, memory *stubMemoryClient, globalEnabled bool) Controller {
	return Controller{Deps: Deps{
		Runtime:               runtime,
		Memory:                memory,
		LongTermMemoryEnabled: globalEnabled,
		Logger:                testLogger(),
	}}
}

func TestResolveMemoryPreference(t *testing.T) {
	t.Parallel()

	t.Run("disabled_globally", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		ctrl := newMemoryPreferenceController(runtime, &stubMemoryClient{enabled: true}, false)

		meta := testMeta()

		meta.MemoryEnabled = true

		ctrl.resolveMemoryPreference(t.Context(), meta, parse.CommandAsk)

		assert.False(t, meta.MemoryEnabled)
		assert.Contains(t, runtime.logStages, "memory_globally_disabled")
	})

	t.Run("user_preference_enabled", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		ctrl := newMemoryPreferenceController(runtime, &stubMemoryClient{enabled: true}, true)

		meta := testMeta()

		ctrl.resolveMemoryPreference(t.Context(), meta, parse.CommandAsk)

		assert.True(t, meta.MemoryEnabled)
		assert.Contains(t, runtime.logStages, "memory_preference_loaded")
	})

	t.Run("user_preference_disabled", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		ctrl := newMemoryPreferenceController(runtime, &stubMemoryClient{enabled: false}, true)

		meta := testMeta()

		ctrl.resolveMemoryPreference(t.Context(), meta, parse.CommandAsk)

		assert.False(t, meta.MemoryEnabled)
	})

	t.Run("preference_check_error_disables_memory", func(t *testing.T) {
		t.Parallel()

		runtime := &stubRuntime{}
		ctrl := newMemoryPreferenceController(runtime, &stubMemoryClient{enableErr: errors.New("connection refused")}, true)

		meta := testMeta()

		ctrl.resolveMemoryPreference(t.Context(), meta, parse.CommandAsk)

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

func (s *sendFailStubRuntime) SendAnswerConfirmed(context.Context, *messageContext, StagedReply) (DeliveryOutcome, bool) {
	return DeliveryUnknown, false
}
