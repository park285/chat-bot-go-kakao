package answer

import (
	"errors"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
)

func TestFinalizeAnswer_ThreadBased_AppendTurnPair(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:  runtime,
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMeta()

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 0, sessions.managedCalls)
}

func TestFinalizeAnswer_ManagedSession_AppendTurnPairManaged(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:  runtime,
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMetaManaged("session-123")

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, sessions.appendCalls)
	assert.Equal(t, 1, sessions.managedCalls)
	assert.Equal(t, "session-123", sessions.lastManagedID)
}

func TestFinalizeAnswer_AppendError_Logged(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store unavailable")}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:  runtime,
		Sessions: sessions,
		Logger:   testLogger(),
	}}

	meta := testMeta()

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, sessions.appendCalls)
}

func TestFinalizeAnswer_AppendError_IncrementsCounter(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store unavailable")}
	runtime := &stubRuntime{}
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: Deps{
		Runtime:  runtime,
		Sessions: sessions,
		Metrics:  metrics,
		Logger:   testLogger(),
	}}

	ctrl.finalizeAnswer(t.Context(), testMeta(), "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, metrics.sessionAppendFailed)
}

func TestFinalizeAnswer_AppendSuccess_NoCounter(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}
	metrics := &stubMetrics{}

	ctrl := Controller{Deps: Deps{
		Runtime:  runtime,
		Sessions: sessions,
		Metrics:  metrics,
		Logger:   testLogger(),
	}}

	ctrl.finalizeAnswer(t.Context(), testMeta(), "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metrics.sessionAppendFailed)
}

func TestFinalizeAnswer_MetadataIncrement_OnManagedSuccess(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	metadataRepo := &stubMetadataRepo{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:      runtime,
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMetaManaged("session-456")

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, metadataRepo.calls)
}

func TestFinalizeAnswer_MetadataIncrement_SkippedOnAppendError(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{appendErr: errors.New("store fail")}
	metadataRepo := &stubMetadataRepo{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:      runtime,
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMetaManaged("session-789")

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metadataRepo.calls)
}

func TestFinalizeAnswer_MetadataIncrement_SkippedForThreadBased(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	metadataRepo := &stubMetadataRepo{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:      runtime,
		Sessions:     sessions,
		MetadataRepo: metadataRepo,
		Logger:       testLogger(),
	}}

	meta := testMeta()

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, metadataRepo.calls)
}

func TestFinalizeAnswer_MemoryCapture_WhenEnabled(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}
	capture := &stubMemoryCapture{}

	ctrl := Controller{Deps: Deps{
		Runtime:       runtime,
		Sessions:      sessions,
		MemoryCapture: capture,
		Logger:        testLogger(),
	}}

	meta := testMeta()

	meta.MemoryEnabled = true

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 1, capture.calls)
	assert.Equal(t, "answer", capture.answer)
}

func TestFinalizeAnswer_MemoryCapture_SkippedWhenDisabled(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}
	capture := &stubMemoryCapture{}

	ctrl := Controller{Deps: Deps{
		Runtime:       runtime,
		Sessions:      sessions,
		MemoryCapture: capture,
		Logger:        testLogger(),
	}}

	meta := testMeta()

	meta.MemoryEnabled = false

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)

	assert.Equal(t, 0, capture.calls)
}

func TestFinalizeAnswer_MemoryCapture_SkippedWhenNilCoordinator(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	runtime := &stubRuntime{}

	ctrl := Controller{Deps: Deps{
		Runtime:       runtime,
		Sessions:      sessions,
		MemoryCapture: nil,
		Logger:        testLogger(),
	}}

	meta := testMeta()

	meta.MemoryEnabled = true

	ctrl.finalizeAnswer(t.Context(), meta, "prompt", "answer", cliproxy.TokenUsage{}, testModel)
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

			got := resolveStoredModel(tt.values...)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestValidateAnswerOutputs(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("canonical instruction token ", 12)
	protection, err := generationprotect.NewFromInstructionTexts(protected)
	require.NoError(t, err)

	t.Run("passes_when_validation_succeeds", func(t *testing.T) {
		t.Parallel()

		err := validateAnswerOutputs(protection, AnswerOutput{
			ReplyText:   "good answer",
			StorageText: "good answer",
		}, false)

		require.NoError(t, err)
	})

	t.Run("fails_on_protected_reply_overlap", func(t *testing.T) {
		t.Parallel()

		err := validateAnswerOutputs(protection, AnswerOutput{
			ReplyText:   protected,
			StorageText: "safe storage",
		}, false)

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate reply text")
	})

	t.Run("fails_on_protected_storage_overlap", func(t *testing.T) {
		t.Parallel()

		err := validateAnswerOutputs(protection, AnswerOutput{
			ReplyText:   "safe reply",
			StorageText: protected,
		}, false)

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate storage text")
	})

	t.Run("decoded_structured_still_blocks_protected_overlap", func(t *testing.T) {
		t.Parallel()

		err := validateAnswerOutputs(protection, AnswerOutput{
			ReplyText:   protected,
			StorageText: protected,
		}, true)

		require.Error(t, err)
		assert.Contains(t, err.Error(), "validate reply text")
	})

	t.Run("skips_storage_validation_when_empty", func(t *testing.T) {
		t.Parallel()

		err := validateAnswerOutputs(protection, AnswerOutput{
			ReplyText:   "reply",
			StorageText: "",
		}, false)

		require.NoError(t, err)
	})
}
