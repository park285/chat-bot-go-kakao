package pipeline

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const (
	exactStagedReplyText   = "exact reply"
	exactStagedStorageText = "exact storage"
)

func TestRunPipeline_HappyPath(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		prepareOutput: contracts.AnswerOutput{
			ReplyText:   "formatted reply",
			StorageText: "storage text",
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
	generateCalled := false

	ctrl.runPipeline(
		t.Context(),
		meta,
		"test question",
		parse.CommandAsk,
		5*time.Second,
		func(_ context.Context, _ []cliproxy.Message) (cliproxy.CompletionResult, error) {
			generateCalled = true

			return cliproxy.CompletionResult{
				Text:           "raw answer",
				Model:          testModel,
				Usage:          cliproxy.TokenUsage{InputTokens: 100, OutputTokens: 50},
				WebSearchCalls: 1,
				Citations:      cliproxy.CitationMetadata{{Title: "Source", URL: "https://example.com/source"}},
			}, nil
		},
	)

	assert.True(t, generateCalled, "generate function should be called")
	require.Len(t, runtime.answerSent, 1)
	assert.Equal(t, "formatted reply", runtime.answerSent[0])
	assert.Equal(t, 1, sessions.appendCalls)
	assert.True(t, runtime.mentionSent, "ask command should trigger mention")
	assert.False(t, runtime.responseMentionSent, "markdown answer should not send a separate mention reply")
	assert.Contains(t, runtime.logStages, "start")
	assert.Equal(t, []string{"record_usage", "send_answer", "finalize_usage"}, runtime.events)
	assert.Equal(t, 1, runtime.preparedCompletion.WebSearchCalls)
	assert.Equal(t, "https://example.com/source", runtime.preparedCompletion.Citations[0].URL)
}

//nolint:wsl_v5 // staged target의 모든 필드를 한 fixture에서 비교한다.
func TestRunPipeline_ReusesExactStagedReplyBeforeGeneration(t *testing.T) {
	t.Parallel()

	staged := contracts.StagedReply{
		CanonicalMessageID: "message:reused",
		ReplyText:          exactStagedReplyText, StorageText: exactStagedStorageText, RoomID: "room-original",
		ThreadID: "thread-original", ThreadScope: 2, ClientRequestID: "request-original",
		Usage: cliproxy.TokenUsage{InputTokens: 7, OutputTokens: 3, TotalTokens: 10},
		Model: "model-original", Persisted: true,
	}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &stubSessionStore{}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}
	meta := testMeta()
	meta.RoomID = "room-changed"
	meta.ThreadID = "thread-changed"
	meta.ThreadScope = 0

	ctrl.runPipeline(t.Context(), meta, "original prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped when an exact staged reply exists")
			return cliproxy.CompletionResult{}, nil
		})

	require.Equal(t, []contracts.StagedReply{staged}, runtime.sentStaged)
	assert.Equal(t, "exact storage", sessions.lastAnswer)
	assert.Equal(t, staged.Usage, sessions.lastUsage)
	assert.Equal(t, 1, runtime.clearCalls)
}

//nolint:wsl_v5 // restart 후 delivered branch를 직접 구성한다.
func TestRunPipeline_DeliveredStageSkipsNetworkAndCompletesSession(t *testing.T) {
	t.Parallel()
	staged := contracts.StagedReply{CanonicalMessageID: "message:delivered", ReplyText: exactStagedReplyText, StorageText: exactStagedStorageText, Model: "model-a", Persisted: true, Delivered: true}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &stubSessionStore{}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}
	ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped")
			return cliproxy.CompletionResult{}, nil
		})
	assert.Empty(t, runtime.sentStaged)
	assert.Equal(t, "exact storage", sessions.lastAnswer)
	assert.Equal(t, 1, runtime.clearCalls)
}

//nolint:wsl_v5 // session failure와 outbox retention의 인접 상태를 검증한다.
func TestRunPipeline_SessionFailureRetainsDeliveredStageForRetry(t *testing.T) {
	t.Parallel()
	staged := contracts.StagedReply{CanonicalMessageID: "message:retry", ReplyText: "retry answer", StorageText: "retry storage", Persisted: true, Delivered: true}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &stubSessionStore{appendErr: errors.New("session unavailable")}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}
	ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{}, nil
		})
	assert.Equal(t, 0, runtime.clearCalls)
	assert.Equal(t, 1, runtime.usageFailureReports)
}

func TestRunPipeline_UsageFailureDoesNotSuppressConfirmedAnswer(t *testing.T) {
	t.Parallel()

	recordUsageOK := false
	runtime := &stubRuntime{recordUsageOK: &recordUsageOK}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime:  runtime,
		Sessions: &stubSessionStore{},
		Guard:    &stubGuard{},
		Metrics:  &stubMetrics{},
		Logger:   testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: "must not be sent", Usage: cliproxy.TokenUsage{TotalTokens: 9}}, nil
		})

	assert.Equal(t, []string{"record_usage"}, runtime.events)
	assert.Empty(t, runtime.answerSent)
	assert.Equal(t, 1, runtime.usageFailureReports, "reserve failure must reopen durable processing for retry")
}

func TestRunPipeline_PreparationNoticeUsesDurableDeliveryWithoutGenerationEffects(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
	sessions := &stubSessionStore{}
	ctrl := Controller{
		Deps: contracts.Deps{
			Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
		},
		PrepareGeneration: func(context.Context) contracts.GenerationPreparation {
			return contracts.GenerationPreparation{ReplyText: "durable preparation notice"}
		},
	}
	generationCalls := 0

	ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAskImage, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			generationCalls++

			return cliproxy.CompletionResult{}, nil
		})

	assert.Zero(t, generationCalls)
	require.Len(t, runtime.sentStaged, 1)
	assert.Equal(t, contracts.StagedReplyNotice, runtime.sentStaged[0].Kind)
	assert.Equal(t, "durable preparation notice", runtime.sentStaged[0].ReplyText)
	assert.False(t, runtime.mentionSent)
	assert.False(t, runtime.responseMentionSent)
	assert.Zero(t, sessions.appendCalls)
	assert.Zero(t, sessions.managedCalls)
	assert.Zero(t, sessions.cleanupCalls)
	assert.Equal(t, 1, runtime.clearCalls)
}

func TestRunPipeline_StoredNoticeBypassesChangedPromptGuard(t *testing.T) {
	t.Parallel()

	staged := contracts.StagedReply{
		CanonicalMessageID: "message:stored-notice", Kind: contracts.StagedReplyNotice,
		ReplyText: "stored preparation notice", ClientRequestID: "stored-request", Persisted: true,
	}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	ctrl := Controller{
		Deps: contracts.Deps{
			Runtime: runtime, Sessions: &stubSessionStore{},
			Guard: &stubGuard{err: errors.New("changed policy blocks original prompt")}, Metrics: &stubMetrics{}, Logger: testLogger(),
		},
		PrepareGeneration: func(context.Context) contracts.GenerationPreparation {
			t.Fatal("stored notice must not prepare generation inputs")

			return contracts.GenerationPreparation{}
		},
	}

	ctrl.runPipeline(t.Context(), testMeta(), "now blocked prompt", parse.CommandAskImage, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("stored notice must not generate")

			return cliproxy.CompletionResult{}, nil
		})

	require.Equal(t, []contracts.StagedReply{staged}, runtime.sentStaged)
	assert.Empty(t, runtime.guardFailures)
	assert.Equal(t, 1, runtime.clearCalls)
}

func TestRunPipeline_InvalidPreparationFailsClosed(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name     string
		prepared contracts.GenerationPreparation
	}{
		{name: "ready with notice", prepared: contracts.GenerationPreparation{Ready: true, ReplyText: "ambiguous"}},
		{name: "failure without notice", prepared: contracts.GenerationPreparation{}},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			runtime := &stubRuntime{}
			ctrl := Controller{
				Deps: contracts.Deps{Runtime: runtime, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()},
				PrepareGeneration: func(context.Context) contracts.GenerationPreparation {
					return test.prepared
				},
			}
			generationCalls := 0

			ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAskImage, time.Second,
				func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
					generationCalls++

					return cliproxy.CompletionResult{}, nil
				})

			assert.Zero(t, generationCalls)
			assert.Empty(t, runtime.sentStaged)
			require.Len(t, runtime.questionReplyErrors, 1)
			require.ErrorIs(t, runtime.questionReplyErrors[0], errInvalidGenerationPreparation)
		})
	}
}

func TestShouldRecordQuestionUsageAllowlist(t *testing.T) {
	for _, kind := range []parse.CommandKind{parse.CommandAsk, parse.CommandAskImage} {
		if !shouldRecordQuestionUsage(kind) {
			t.Fatalf("shouldRecordQuestionUsage(%q) = false", kind)
		}
	}

	for _, kind := range []parse.CommandKind{parse.CommandAskUsage, parse.CommandDrawImage, parse.CommandProfile} {
		if shouldRecordQuestionUsage(kind) {
			t.Fatalf("shouldRecordQuestionUsage(%q) = true", kind)
		}
	}
}

func TestRunPipelineConflictDoesNotFinalize(t *testing.T) {
	runtime := &stubRuntime{deliveryOutcome: contracts.DeliveryConflict}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}
	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second, func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
		return cliproxy.CompletionResult{Text: "answer", Usage: cliproxy.TokenUsage{TotalTokens: 3}}, nil
	})
	assert.NotContains(t, runtime.events, "finalize_usage")
	assert.Equal(t, 1, runtime.usageFailureReports)
	assert.Equal(t, 1, runtime.deliveryConflicts)
}

func TestRunPipeline_GuardFailure_StopsPipeline(t *testing.T) {
	t.Parallel()

	guardErr := errors.New("unsafe prompt")
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime,
		Guard:   &stubGuard{err: guardErr},
		Metrics: &stubMetrics{},
		Logger:  testLogger(),
	}}

	meta := testMeta()

	ctrl.runPipeline(
		t.Context(),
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
	require.ErrorIs(t, runtime.guardFailures[0], guardErr)
	assert.Empty(t, runtime.answerSent)
}

func TestRunPipeline_GenerationError_StopsPipeline(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{}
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
			return cliproxy.CompletionResult{}, errors.New("generation failed")
		},
	)

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.generationErrors, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestRunPipeline_ValidationBlocked(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("protected canonical instruction ", 12)

	runtime := &stubRuntime{
		promptComposer: &stubComposer{messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: protected},
			{Role: cliproxy.MessageRoleDeveloper, Content: "developer instruction"},
			{Role: cliproxy.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: contracts.AnswerOutput{
			ReplyText:   protected,
			StorageText: protected,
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
			return cliproxy.CompletionResult{Text: protected, Model: testModel}, nil
		},
	)

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.answerBlocked, 1)
	assert.Equal(t, 0, sessions.appendCalls)
}

func TestRunPipelineRejectsMissingCanonicalProtectionBeforeGeneration(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{promptComposer: &stubComposer{messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: answerTestQuestion}}}}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, 5*time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation ran without canonical protected text")

			return cliproxy.CompletionResult{}, nil
		})

	require.Len(t, runtime.answerBlocked, 1)
	assert.Empty(t, runtime.answerSent)
}

func TestRunPipeline_SendAnswerFailed_SkipsFinalize(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		prepareOutput: contracts.AnswerOutput{
			ReplyText:   "reply",
			StorageText: "storage",
		},
	}

	// SendAnswer 가 false를 반환하도록 override
	sendFailRuntime := &sendFailStubRuntime{stubRuntime: runtime}

	sessions := &stubSessionStore{}

	ctrl := Controller{Deps: contracts.Deps{
		Runtime:   sendFailRuntime,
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
			return cliproxy.CompletionResult{Text: "answer", Model: testModel}, nil
		},
	)

	assert.Equal(t, 0, sessions.appendCalls)
}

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
