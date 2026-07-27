package pipeline

import (
	"context"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestRunPipeline_StagesGeneratedArtifact(t *testing.T) {
	t.Parallel()

	prepared := &artifact.Prepared{
		Format: artifact.FormatTXT, FileName: "answer.txt", ContentType: "text/plain", Content: []byte("artifact body"),
	}
	runtime := &stubRuntime{prepareOutput: contracts.AnswerOutput{
		ReplyText: "파일입니다.", StorageText: "파일입니다.", Artifact: prepared,
	}}
	ctrl := Controller{Deps: contracts.Deps{
		Runtime: runtime, Sessions: &stubSessionStore{},
		Generator: &stubGenerator{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), "파일로 만들어줘", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{Text: "raw", Model: testModel}, nil
		})

	require.Len(t, runtime.sentStaged, 1)
	require.NotNil(t, runtime.sentStaged[0].Artifact)
	assert.Equal(t, "answer.txt", runtime.sentStaged[0].Artifact.FileName)
	assert.Equal(t, "artifact body", string(runtime.sentStaged[0].Artifact.Content))
	assert.True(t, runtime.responseMentionSent, "artifact transport needs a separate mention reply")
}

func TestRunPipeline_RefusesNonDurableArtifactDelivery(t *testing.T) {
	t.Parallel()

	runtime := &stubRuntime{
		stagedReplyFound: true,
		stagedReply: contracts.StagedReply{
			ReplyText: "파일입니다.", StorageText: "파일입니다.",
			Artifact: &artifact.Prepared{Format: artifact.FormatTXT, FileName: "answer.txt", ContentType: "text/plain", Content: []byte("artifact")},
		},
	}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Logger: testLogger()}}

	ctrl.runPipeline(t.Context(), testMeta(), "파일", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must not run when a staged artifact exists")

			return cliproxy.CompletionResult{}, nil
		})

	require.Len(t, runtime.questionReplyErrors, 1)
	require.ErrorIs(t, runtime.questionReplyErrors[0], delivery.ErrArtifactPersistenceRequired)
	assert.Empty(t, runtime.answerSent)
	assert.Empty(t, runtime.sentStaged)
}
