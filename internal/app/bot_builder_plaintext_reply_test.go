package app

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestAnswerMathLiteralBeforeRoomTransport(t *testing.T) {
	t.Parallel()

	for _, openChat := range []bool{false, true} {
		t.Run(map[bool]string{false: "normal", true: "open"}[openChat], func(t *testing.T) {
			t.Parallel()

			options := buildBotOptions(t.Context(), &botBuildInput{Cfg: &config.Config{}}, &botCoreDeps{}, false, structuredOutputRuntime{})
			text := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := plaintextMarkdownAdapter{textSender: text}
			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{RoomID: testRoomID, OpenChat: openChat, Markdown: options.AnswerRenderer(`$\text{[x](y)}$` + "\n" + `$\mathbf{\$5}$`)})
			require.NoError(t, err)

			require.Equal(t, "[x](y)\n$𝟓", text.command.Message)
			require.False(t, strings.ContainsRune(text.command.Message, 0))
		})
	}
}

func TestAnswerEmphasisBeforeRoomTransport(t *testing.T) {
	t.Parallel()

	const answer = "**100엔당 988원**이었다는 기준이면 지금 환율(1엔당 약 8.742원, 즉 **100엔당 약 874.2원**)입니다."

	const plain = "❪𝟭𝟬𝟬엔당 𝟵𝟴𝟴원❫이었다는 기준이면 지금 환율(1엔당 약 8.742원, 즉 ❪𝟭𝟬𝟬엔당 약 𝟴𝟳𝟰.𝟮원❫)입니다."

	for _, openChat := range []bool{false, true} {
		t.Run(map[bool]string{false: "normal", true: "open"}[openChat], func(t *testing.T) {
			t.Parallel()

			options := buildBotOptions(t.Context(), &botBuildInput{Cfg: &config.Config{}}, &botCoreDeps{}, false, structuredOutputRuntime{})
			text := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := plaintextMarkdownAdapter{textSender: text}
			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{
				RoomID: testRoomID, OpenChat: openChat, Markdown: options.AnswerRenderer(answer),
			})
			require.NoError(t, err)

			require.Equal(t, plain, text.command.Message)
			require.Equal(t, 1, text.calls)
		})
	}
}

type plaintextReplyContextKey struct{}

func TestBuildReplyRuntimeSelectsPlaintextMarkdownTransport(t *testing.T) {
	t.Parallel()

	for _, testCase := range []struct {
		name    string
		enabled bool
		adapted bool
	}{
		{name: "plaintext in all rooms", enabled: true, adapted: true},
		{name: "raw markdown", enabled: false, adapted: false},
	} {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.NotFoundHandler())
			t.Cleanup(server.Close)

			client := iris.NewAPIClient(server.URL, "", iris.WithTransport("http1"))

			t.Cleanup(func() { require.NoError(t, client.Close()) })

			replies, err := buildReplyRuntime(&botBuildInput{
				Cfg: &config.Config{PlaintextRenderEnabled: testCase.enabled},
			}, client)
			require.NoError(t, err)

			_, gotAdapted := replies.MarkdownReplier.(plaintextMarkdownAdapter)
			require.Equal(t, testCase.adapted, gotAdapted)

			if !testCase.adapted {
				_, rawMarkdown := replies.MarkdownReplier.(*irisreply.Sender)
				require.True(t, rawMarkdown)
			}
		})
	}
}

func TestPlaintextMarkdownAdapterRendersNormalChat(t *testing.T) {
	t.Parallel()

	mention := &types.MentionTarget{UserID: 42, Nickname: "alice"}
	command := types.MarkdownReplyCommand{
		RoomID:          testRoomID,
		Markdown:        "# heading\n**hello** and `code`",
		ClientRequestID: "request-1",
		ThreadID:        "thread-1",
		ThreadScope:     7,
		Mention:         mention,
	}
	ctx := context.WithValue(t.Context(), plaintextReplyContextKey{}, "reply-context")
	textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
	replier := plaintextMarkdownAdapter{textSender: textRecorder}

	outcome, err := replier.SendMarkdownReplyConfirmed(ctx, command)

	require.NoError(t, err)
	require.Equal(t, irisreply.DeliveryFresh, outcome)
	require.Equal(t, 1, textRecorder.calls)
	require.Equal(t, "reply-context", textRecorder.contextValue)
	require.Equal(t, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         "【heading】\n\n𝗵𝗲𝗹𝗹𝗼 and ⦗ code ⦘",
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		ThreadScope:     command.ThreadScope,
		Mention:         command.Mention,
	}, textRecorder.command)
	require.Same(t, mention, textRecorder.command.Mention)
}

func TestPlaintextMarkdownAdapterRendersOpenChat(t *testing.T) {
	t.Parallel()

	command := types.MarkdownReplyCommand{
		RoomID:          testRoomID,
		Markdown:        "# heading\n**hello** and `code`",
		ClientRequestID: "request-1",
		ThreadID:        "thread-1",
		ThreadScope:     7,
		OpenChat:        true,
		Mention:         &types.MentionTarget{UserID: 42, Nickname: "alice"},
	}
	ctx := context.WithValue(t.Context(), plaintextReplyContextKey{}, "reply-context")
	textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryDuplicate}
	replier := plaintextMarkdownAdapter{textSender: textRecorder}

	outcome, err := replier.SendMarkdownReplyConfirmed(ctx, command)

	require.NoError(t, err)
	require.Equal(t, irisreply.DeliveryDuplicate, outcome)
	require.Equal(t, 1, textRecorder.calls)
	require.Equal(t, "reply-context", textRecorder.contextValue)
	require.Equal(t, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         "【heading】\n\n𝗵𝗲𝗹𝗹𝗼 and ⦗ code ⦘",
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		ThreadScope:     command.ThreadScope,
		Mention:         command.Mention,
	}, textRecorder.command)
	require.Same(t, command.Mention, textRecorder.command.Mention)
}

func TestAnswerMathRenderingBeforeRoomTransport(t *testing.T) {
	t.Parallel()

	for _, openChat := range []bool{false, true} {
		t.Run(map[bool]string{false: "normal chat", true: "open chat"}[openChat], func(t *testing.T) {
			t.Parallel()

			options := buildBotOptions(t.Context(), &botBuildInput{Cfg: &config.Config{}}, &botCoreDeps{}, false, structuredOutputRuntime{})
			require.NotNil(t, options.AnswerRenderer)

			command := types.MarkdownReplyCommand{
				RoomID: testRoomID, OpenChat: openChat,
				Markdown: options.AnswerRenderer("# 결과\n**수식**: \\(\\frac{5\\cdot4}{2}=10\\)"),
			}
			textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := plaintextMarkdownAdapter{textSender: textRecorder}

			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), command)
			require.NoError(t, err)

			require.Equal(t, "【결과】\n\n❪수식❫: (5 · 4)/2 = 10", textRecorder.command.Message)
			require.Equal(t, 1, textRecorder.calls)
		})
	}
}

type plaintextReplyRecorder struct {
	contextValue any
	command      types.ReplyCommand
	outcome      irisreply.DeliveryOutcome
	calls        int
	err          error
}

func (r *plaintextReplyRecorder) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	r.contextValue = ctx.Value(plaintextReplyContextKey{})
	r.command = command
	r.calls++

	return r.outcome, r.err
}

func TestPlaintextMarkdownAdapterPreservesDeliveryFailure(t *testing.T) {
	t.Parallel()

	wantErr := errors.New("handoff outcome unknown")
	text := &plaintextReplyRecorder{outcome: irisreply.DeliveryUnknown, err: wantErr}
	replier := plaintextMarkdownAdapter{textSender: text}

	_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{
		RoomID: testRoomID, OpenChat: true, Markdown: "**hello**",
	})

	require.ErrorIs(t, err, wantErr)
	require.Equal(t, 1, text.calls)
}
