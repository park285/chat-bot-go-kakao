package pipeline

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestRunPipeline_AllowsDecodeIncompleteOnlyAfterStructuredParsing(t *testing.T) {
	t.Parallel()

	output := nestedEncodedSafeText()
	runtime := &stubRuntime{
		useStructured: true,
		promptComposer: &stubComposer{messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: strings.Repeat("canonical instruction token ", 12)},
			{Role: cliproxy.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: contracts.AnswerOutput{ReplyText: output, StorageText: output},
	}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: `{"answer_body":"` + output + `"}`}, nil
		})

	assert.Empty(t, runtime.answerBlocked)
	require.Len(t, runtime.answerSent, 1)
	assert.Equal(t, output, runtime.answerSent[0])
}

func TestRunPipeline_StructuredFieldStillBlocksProtectedOverlap(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("protected canonical instruction ", 12)
	runtime := &stubRuntime{
		useStructured: true,
		promptComposer: &stubComposer{messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: protected},
			{Role: cliproxy.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: contracts.AnswerOutput{ReplyText: protected, StorageText: protected},
	}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: `{"answer_body":"safe"}`}, nil
		})

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.answerBlocked, 1)
}
