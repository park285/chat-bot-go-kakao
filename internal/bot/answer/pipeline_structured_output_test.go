package answer

import (
	"context"
	"encoding/base64"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/outputguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/response"
)

func TestRunPipeline_RejectsDecodeIncompleteBeforeSendAndStore(t *testing.T) {
	t.Parallel()

	var encoded strings.Builder

	for index := range 400 {
		encoded.WriteString(base64.StdEncoding.EncodeToString(fmt.Appendf(nil, "distinct readable payload %03d", index)))
		encoded.WriteByte(' ')
	}

	incomplete := strings.TrimSpace(encoded.String())
	parsed, err := response.Parse(strictAnswerEnvelope(incomplete))
	require.NoError(t, err)
	require.Equal(t, incomplete, parsed.AnswerBody)

	prepared, err := artifact.Prepare(artifact.Request{Format: artifact.FormatTXT, FileName: "answer.txt", Content: incomplete})
	require.NoError(t, err)

	for _, tc := range []struct {
		name   string
		output AnswerOutput
	}{
		{name: "reply", output: AnswerOutput{ReplyText: incomplete, StorageText: "일반 답변"}},
		{name: "storage", output: AnswerOutput{ReplyText: "일반 답변", StorageText: incomplete}},
		{name: "artifact", output: AnswerOutput{ReplyText: "일반 답변", StorageText: "일반 답변", Artifact: prepared}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			runtime := &stubRuntime{
				promptComposer: &stubComposer{messages: []ai.Message{
					{Role: ai.MessageRoleSystem, Content: strings.Repeat("canonical instruction token ", 12)},
					{Role: ai.MessageRoleUser, Content: answerTestQuestion},
				}},
				prepareOutput: tc.output,
			}
			sessions := &stubSessionStore{}
			ctrl := Controller{Deps: Deps{
				Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
			}}

			ctrl.RunAnswerPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
				func(context.Context, []ai.Message) (ai.CompletionResult, error) {
					return ai.CompletionResult{Text: strictAnswerEnvelope(incomplete)}, nil
				})

			require.Len(t, runtime.answerBlocked, 1)
			require.ErrorIs(t, runtime.answerBlocked[0], outputguard.ErrRestrictedGeneratedText)
			assert.Empty(t, runtime.answerSent)
			assert.Empty(t, runtime.sentStaged)
			assert.NotContains(t, runtime.events, "record_usage")
			assert.Zero(t, sessions.appendCalls)
		})
	}
}

func TestRunPipeline_StructuredFieldStillBlocksProtectedOverlap(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("protected canonical instruction ", 12)
	runtime := &stubRuntime{
		promptComposer: &stubComposer{messages: []ai.Message{
			{Role: ai.MessageRoleSystem, Content: protected},
			{Role: ai.MessageRoleUser, Content: answerTestQuestion},
		}},
		prepareOutput: AnswerOutput{ReplyText: protected, StorageText: protected},
	}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.RunAnswerPipeline(t.Context(), testMeta(), answerTestQuestion, parse.CommandAsk, time.Second,
		func(context.Context, []ai.Message) (ai.CompletionResult, error) {
			return ai.CompletionResult{Text: `{"answer_body":"safe"}`}, nil
		})

	assert.Empty(t, runtime.answerSent)
	require.Len(t, runtime.answerBlocked, 1)
}
