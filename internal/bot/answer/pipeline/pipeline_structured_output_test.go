package pipeline

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestRunPipeline_AllowsDecodeIncompleteOnlyAfterStructuredParsing(t *testing.T) {
	t.Parallel()

	output := nestedEncodedSafeText()
	runtime := &stubRuntime{
		promptComposer: &stubComposer{messages: []ai.Message{
			{Role: ai.MessageRoleSystem, Content: strings.Repeat("canonical instruction token ", 12)},
			{Role: ai.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: contracts.AnswerOutput{ReplyText: output, StorageText: output},
	}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []ai.Message) (ai.CompletionResult, error) {
			return ai.CompletionResult{Text: `{"answer_body":"` + output + `"}`}, nil
		})

	assert.Empty(t, runtime.answerBlocked)
	require.Len(t, runtime.answerSent, 1)
	assert.Equal(t, output, runtime.answerSent[0])
}

func TestRunPipeline_StructuredFieldStillBlocksProtectedOverlap(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("protected canonical instruction ", 12)
	runtime := &stubRuntime{
		promptComposer: &stubComposer{messages: []ai.Message{
			{Role: ai.MessageRoleSystem, Content: protected},
			{Role: ai.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: contracts.AnswerOutput{ReplyText: protected, StorageText: protected},
	}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []ai.Message) (ai.CompletionResult, error) {
			return ai.CompletionResult{Text: `{"answer_body":"safe"}`}, nil
		})

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.answerBlocked, 1)
}
