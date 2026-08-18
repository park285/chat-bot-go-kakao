package app

import (
	"context"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type plaintextReplyContextKey struct{}

func TestBuildReplyRuntimeSelectsPlaintextMarkdownTransport(t *testing.T) {
	t.Parallel()

	for _, testCase := range []struct {
		name    string
		enabled bool
		adapted bool
	}{
		{name: "plaintext", enabled: true, adapted: true},
		{name: "legacy markdown", enabled: false, adapted: false},
	} {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.NotFoundHandler())
			t.Cleanup(server.Close)

			client := iris.NewH2CClient(server.URL, "", iris.WithTransport("http1"))

			t.Cleanup(func() { require.NoError(t, client.Close()) })

			replies, err := buildReplyRuntime(&botBuildInput{
				Cfg: &config.Config{PlaintextRenderEnabled: testCase.enabled},
			}, client)
			require.NoError(t, err)

			_, gotAdapted := replies.MarkdownReplier.(confirmedTextMarkdownAdapter)
			require.Equal(t, testCase.adapted, gotAdapted)

			if !testCase.adapted {
				_, legacyMarkdown := replies.MarkdownReplier.(*irisreply.Sender)
				require.True(t, legacyMarkdown)
			}
		})
	}
}

func TestConfirmedTextMarkdownAdapterDelegatesAndPreservesReplyFields(t *testing.T) {
	t.Parallel()

	mention := &types.MentionTarget{UserID: 42, Nickname: "alice"}
	command := types.MarkdownReplyCommand{
		RoomID:          "room-1",
		Markdown:        "# heading\n**hello** and `code`",
		ClientRequestID: "request-1",
		ThreadID:        "thread-1",
		ThreadScope:     7,
		Mention:         mention,
	}
	ctx := context.WithValue(t.Context(), plaintextReplyContextKey{}, "reply-context")
	recorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
	replier := confirmedTextMarkdownAdapter{textSender: recorder}

	outcome, err := replier.SendMarkdownReplyConfirmed(ctx, command)

	require.NoError(t, err)
	require.Equal(t, irisreply.DeliveryFresh, outcome)
	require.Equal(t, 1, recorder.calls)
	require.Equal(t, "reply-context", recorder.contextValue)
	require.Equal(t, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         "【heading】\n\n𝗵𝗲𝗹𝗹𝗼 and ⦗ code ⦘",
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		ThreadScope:     command.ThreadScope,
		Mention:         command.Mention,
	}, recorder.command)
	require.Same(t, mention, recorder.command.Mention)
}

func TestConfirmedTextMarkdownAdapterKeepsPlaintextStable(t *testing.T) {
	t.Parallel()

	recorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
	replier := confirmedTextMarkdownAdapter{textSender: recorder}
	preRendered := buildAnswerRenderer(&config.Config{PlaintextRenderEnabled: true})("# heading\n**hello** and `code`")

	_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{
		RoomID:   "room-1",
		Markdown: preRendered,
	})

	require.NoError(t, err)
	require.Equal(t, preRendered, recorder.command.Message)
}

type plaintextReplyRecorder struct {
	contextValue any
	command      types.ReplyCommand
	outcome      irisreply.DeliveryOutcome
	calls        int
}

func (r *plaintextReplyRecorder) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	r.contextValue = ctx.Value(plaintextReplyContextKey{})
	r.command = command
	r.calls++

	return r.outcome, nil
}
