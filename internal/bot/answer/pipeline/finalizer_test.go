package pipeline

import (
	"errors"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/validation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestFinalizeAnswer_ThreadBased_AppendTurnPair(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMeta()

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 0, sessions.managedCalls)
}

func TestFinalizeAnswer_ManagedSession_AppendTurnPairManaged(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMetaManaged("session-123")

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, sessions.appendCalls)
	assert.Equal(t, 1, sessions.managedCalls)
	assert.Equal(t, "session-123", sessions.lastManagedID)
}

func TestFinalizeAnswer_AppendError_Logged(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store unavailable")}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMeta()

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, sessions.appendCalls)
}

func TestFinalizeAnswer_AppendError_IncrementsCounter(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store unavailable")}
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions: sessions,
		Metrics:  metrics,
		Logger:   testLogger(),
	}}

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), testMeta(), "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, metrics.sessionAppendFailed)
}

func TestFinalizeAnswer_AppendSuccess_NoCounter(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions: sessions,
		Metrics:  metrics,
		Logger:   testLogger(),
	}}

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), testMeta(), "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metrics.sessionAppendFailed)
}

func TestFinalizeAnswer_MetadataIncrement_OnManagedSuccess(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	metadataRepo := &stubMetadataRepo{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMetaManaged("session-456")

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, metadataRepo.calls)
}

func TestFinalizeAnswer_MetadataIncrement_SkippedOnAppendError(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store fail")}
	metadataRepo := &stubMetadataRepo{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMetaManaged("session-789")

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metadataRepo.calls)
}

func TestFinalizeAnswer_MetadataIncrement_SkippedForThreadBased(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	metadataRepo := &stubMetadataRepo{}

	ctrl := Controller{Deps: contracts.Deps{
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMeta()

	finalizationWriterForTest(ctrl.Deps).Finalize(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metadataRepo.calls)
}

func TestResolveStoredModel(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		values []string
		want   string
	}{
		{name: "first_non_empty", values: []string{"gpt-4", "gpt-3.5"}, want: "gpt-4"},
		{name: "skip_empty_to_second", values: []string{"", "gpt-3.5"}, want: "gpt-3.5"},
		{name: "skip_whitespace", values: []string{"  ", "gpt-4"}, want: "gpt-4"},
		{name: "all_empty", values: []string{"", "", ""}, want: ""},
		{name: "no_values", values: nil, want: ""},
		{name: "single_value", values: []string{"model-1"}, want: "model-1"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := bottypes.ResolveStoredModel(tt.values...)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestValidateAnswerOutputs(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("canonical instruction token ", 12)
	protection, err := bottypes.NewGenerationProtectionFromInstructions(protected)
	require.NoError(t, err)

	t.Run("passes_when_validation_succeeds", func(t *testing.T) {
		t.Parallel()

		err := validation.Outputs(protection, contracts.AnswerOutput{
			ReplyText:   "good answer",
			StorageText: "good answer",
		})

		require.NoError(t, err)
	})

	t.Run("fails_on_protected_reply_overlap", func(t *testing.T) {
		t.Parallel()

		err := validation.Outputs(protection, contracts.AnswerOutput{
			ReplyText:   protected,
			StorageText: "safe storage",
		})

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate reply text")
	})

	t.Run("fails_on_protected_storage_overlap", func(t *testing.T) {
		t.Parallel()

		err := validation.Outputs(protection, contracts.AnswerOutput{
			ReplyText:   "safe reply",
			StorageText: protected,
		})

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate storage text")
	})

	t.Run("decoded_structured_still_blocks_protected_overlap", func(t *testing.T) {
		t.Parallel()

		err := validation.Outputs(protection, contracts.AnswerOutput{
			ReplyText:   protected,
			StorageText: protected,
		})

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate reply text")
	})

	t.Run("skips_storage_validation_when_empty", func(t *testing.T) {
		t.Parallel()

		err := validation.Outputs(protection, contracts.AnswerOutput{
			ReplyText:   "reply",
			StorageText: "",
		})

		require.NoError(t, err)
	})
}

// outbox에 저장되지 않은 답변은 전송 뒤 durable receipt가 없어 inbox 재처리가 같은 답변을 다시 보낸다.
// 그래서 세션 기록 실패를 처리 실패로 보고하지 않되, 결과를 버리지 않고 answer pipeline stage로 남긴다.
func TestDeliverUnpersistedReplyRecordsSessionFinalizeFailureWithoutRetry(t *testing.T) {
	t.Parallel()

	for name, appendErr := range map[string]error{
		"append_ok":     nil,
		"append_failed": errors.New("store unavailable"),
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			runtime := &stubRuntime{}
			sessions := &stubSessionStore{appendErr: appendErr}
			metrics := &stubMetrics{}
			deps := contracts.Deps{Runtime: runtime, Sessions: sessions, Metrics: metrics, Logger: testLogger()}
			staged := contracts.StagedReply{ReplyText: testAnswerText, StorageText: testAnswerText, Model: testModel}

			delivery.Coordinator{Deps: deps}.Deliver(t.Context(), testMeta(), "prompt", parse.CommandAsk, staged)

			assert.Equal(t, []string{testAnswerText}, runtime.answerSent)
			assert.Equal(t, 1, sessions.appendCalls)
			assert.Zero(t, runtime.usageFailureReports)

			if appendErr == nil {
				assert.NotContains(t, runtime.logStages, "session_finalize_failed")
				assert.Zero(t, metrics.sessionAppendFailed)

				return
			}

			assert.Contains(t, runtime.logStages, "session_finalize_failed")
			assert.Equal(t, 1, metrics.sessionAppendFailed)
		})
	}
}

// pipeline 밖에서 답변을 보낸 호출자(draw)가 세션 기록 실패를 직접 처리할 수 있도록 결과를 돌려준다.
func TestControllerFinalizeAnswerReturnsSessionFinalizeResult(t *testing.T) {
	t.Parallel()

	for name, appendErr := range map[string]error{
		"append_ok":     nil,
		"append_failed": errors.New("store unavailable"),
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			sessions := &stubSessionStore{appendErr: appendErr}
			ctrl := Controller{Deps: contracts.Deps{Sessions: sessions, Logger: testLogger()}}

			finalized := ctrl.FinalizeAnswer(t.Context(), testMeta(), "prompt", "answer", cliproxy.TokenUsage{}, testModel)

			assert.Equal(t, appendErr == nil, finalized)
			assert.Equal(t, 1, sessions.appendCalls)
		})
	}
}

func finalizationWriterForTest(deps contracts.Deps) finalization.Writer {
	return finalization.New(deps.Sessions, deps.MetadataRepo, deps.Metrics, deps.Logger, deps.SessionAppendTimeout)
}
