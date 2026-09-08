package app

import (
	"context"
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
			markdown := &markdownReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := roomAwareMarkdownAdapter{markdownSender: markdown, textSender: text}
			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{RoomID: "room-1", OpenChat: openChat, Markdown: options.AnswerRenderer(`$\text{[x](y)}$` + "\n" + `$\mathbf{\$5}$`)})
			require.NoError(t, err)

			if openChat {
				require.Equal(t, "\\[x\\](y)\n$𝟓", markdown.command.Markdown)
			} else {
				require.Equal(t, "[x](y)\n$𝟓", text.command.Message)
			}

			require.False(t, strings.ContainsRune(text.command.Message+markdown.command.Markdown, 0))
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
			markdown := &markdownReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := roomAwareMarkdownAdapter{markdownSender: markdown, textSender: text}
			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), types.MarkdownReplyCommand{
				RoomID: testRoomID, OpenChat: openChat, Markdown: options.AnswerRenderer(answer),
			})
			require.NoError(t, err)

			if openChat {
				require.Equal(t, answer, markdown.command.Markdown)
				require.Zero(t, text.calls)
			} else {
				require.Equal(t, plain, text.command.Message)
				require.Zero(t, markdown.calls)
			}
		})
	}
}

type plaintextReplyContextKey struct{}

func TestBuildReplyRuntimeSelectsRoomAwareMarkdownTransport(t *testing.T) {
	t.Parallel()

	for _, testCase := range []struct {
		name    string
		enabled bool
		adapted bool
	}{
		{name: "room aware", enabled: true, adapted: true},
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

			_, gotAdapted := replies.MarkdownReplier.(roomAwareMarkdownAdapter)
			require.Equal(t, testCase.adapted, gotAdapted)

			if !testCase.adapted {
				_, rawMarkdown := replies.MarkdownReplier.(*irisreply.Sender)
				require.True(t, rawMarkdown)
			}
		})
	}
}

func TestRoomAwareMarkdownAdapterRendersNormalChatAsPlaintext(t *testing.T) {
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
	textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
	markdownRecorder := &markdownReplyRecorder{outcome: irisreply.DeliveryFresh}
	replier := roomAwareMarkdownAdapter{markdownSender: markdownRecorder, textSender: textRecorder}

	outcome, err := replier.SendMarkdownReplyConfirmed(ctx, command)

	require.NoError(t, err)
	require.Equal(t, irisreply.DeliveryFresh, outcome)
	require.Equal(t, 1, textRecorder.calls)
	require.Zero(t, markdownRecorder.calls)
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

func TestRoomAwareMarkdownAdapterPreservesOpenChatMarkdown(t *testing.T) {
	t.Parallel()

	command := types.MarkdownReplyCommand{
		RoomID:          "room-1",
		Markdown:        "# heading\n**hello** and `code`",
		ClientRequestID: "request-1",
		ThreadID:        "thread-1",
		ThreadScope:     7,
		OpenChat:        true,
	}
	ctx := context.WithValue(t.Context(), plaintextReplyContextKey{}, "reply-context")
	textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
	markdownRecorder := &markdownReplyRecorder{outcome: irisreply.DeliveryDuplicate}
	replier := roomAwareMarkdownAdapter{markdownSender: markdownRecorder, textSender: textRecorder}

	outcome, err := replier.SendMarkdownReplyConfirmed(ctx, command)

	require.NoError(t, err)
	require.Equal(t, irisreply.DeliveryDuplicate, outcome)
	require.Zero(t, textRecorder.calls)
	require.Equal(t, 1, markdownRecorder.calls)
	require.Equal(t, "reply-context", markdownRecorder.contextValue)
	require.Equal(t, command, markdownRecorder.command)
}

func TestAnswerMathRenderingBeforeRoomTransport(t *testing.T) {
	t.Parallel()

	for _, openChat := range []bool{false, true} {
		t.Run(map[bool]string{false: "normal chat", true: "open chat"}[openChat], func(t *testing.T) {
			t.Parallel()

			options := buildBotOptions(t.Context(), &botBuildInput{Cfg: &config.Config{}}, &botCoreDeps{}, false, structuredOutputRuntime{})
			require.NotNil(t, options.AnswerRenderer)

			command := types.MarkdownReplyCommand{
				RoomID: "room-1", OpenChat: openChat,
				Markdown: options.AnswerRenderer("# 결과\n**수식**: \\(\\frac{5\\cdot4}{2}=10\\)"),
			}
			textRecorder := &plaintextReplyRecorder{outcome: irisreply.DeliveryFresh}
			markdownRecorder := &markdownReplyRecorder{outcome: irisreply.DeliveryFresh}
			replier := roomAwareMarkdownAdapter{markdownSender: markdownRecorder, textSender: textRecorder}

			_, err := replier.SendMarkdownReplyConfirmed(t.Context(), command)
			require.NoError(t, err)

			if openChat {
				require.Equal(t, "# 결과\n**수식**: (5 · 4)/2 = 10", markdownRecorder.command.Markdown)
				require.Zero(t, textRecorder.calls)
			} else {
				require.Equal(t, "【결과】\n\n❪수식❫: (5 · 4)/2 = 10", textRecorder.command.Message)
				require.Zero(t, markdownRecorder.calls)
			}
		})
	}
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

type markdownReplyRecorder struct {
	contextValue any
	command      types.MarkdownReplyCommand
	outcome      irisreply.DeliveryOutcome
	calls        int
}

func (r *markdownReplyRecorder) SendMarkdownReplyConfirmed(
	ctx context.Context,
	command types.MarkdownReplyCommand,
) (irisreply.DeliveryOutcome, error) {
	r.contextValue = ctx.Value(plaintextReplyContextKey{})
	r.command = command
	r.calls++

	return r.outcome, nil
}
