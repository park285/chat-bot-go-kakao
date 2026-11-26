package bot

import (
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

func TestServiceRendersMathAndPreservesMarkdownAndStoredAnswer(t *testing.T) {
	t.Parallel()

	const answer = "# 결과\n**계산**: \\(\\frac{5\\cdot4}{2}=10\\)\n`\\frac{5}{2}`"

	sessions := &stubSessionStore{}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, &stubGenerator{reply: structuredAnswerPayload(t, answer)}, replier, allowGuard{}, nil, Options{AnswerRenderer: plaintext.RenderMathMarkdown})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskTestCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	require.Equal(t, answer, sessions.appendedAnswer)
	require.Equal(t, []string{"# 결과\n**계산**: (5 · 4)/2 = 10\n`\\frac{5}{2}`"}, replier.messages)
}

func TestServicePreservesStoredMathWithoutGeneratedNUL(t *testing.T) {
	t.Parallel()

	const answer = `$\mathbf{\$5}$`

	sessions := &stubSessionStore{}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, &stubGenerator{reply: structuredAnswerPayload(t, answer)}, replier, allowGuard{}, nil, Options{AnswerRenderer: plaintext.RenderMathMarkdown})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskTestCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})
	require.Equal(t, answer, sessions.appendedAnswer)
	require.Equal(t, []string{"$𝟓"}, replier.messages)

	for _, message := range replier.messages {
		require.False(t, strings.ContainsRune(message, 0))
	}
}
