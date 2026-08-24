package pipeline

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:   runtime,
		Sessions:  sessions,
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
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:   runtime,
		Sessions:  sessions,
		Generator: &stubGenerator{},
		Guard:     &stubGuard{},
		Messages:  testMessages(t),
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
		prepareOutput: contracts.AnswerOutput{
			ReplyText:   "reply",
			StorageText: "storage",
		},
	}

	sessions := &stubSessionStore{}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:   runtime,
		Sessions:  sessions,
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

// -- sendFailStubRuntime: SendAnswer 실패를 시뮬레이션 --

type sendFailStubRuntime struct {
	*stubRuntime
}

func (s *sendFailStubRuntime) SendAnswer(_ context.Context, _ *types.MessageContext, _ string, _ bool) bool {
	return false
}

func (s *sendFailStubRuntime) SendAnswerConfirmed(context.Context, *types.MessageContext, contracts.StagedReply, bool) (contracts.DeliveryOutcome, bool) {
	return contracts.DeliveryUnknown, false
}
