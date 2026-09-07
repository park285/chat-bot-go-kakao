package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

func TestServiceRendersMathAndPreservesMarkdownAndStoredAnswer(t *testing.T) {
	t.Parallel()

	const answer = "# 결과\n**계산**: \\(\\frac{5\\cdot4}{2}=10\\)\n`\\frac{5}{2}`"

	sessions := &stubSessionStore{}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, &stubGenerator{reply: answer}, replier, allowGuard{}, nil, Options{AnswerRenderer: plaintext.RenderMath})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskTestCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	require.Equal(t, answer, sessions.appendedAnswer)
	require.Equal(t, []string{"# 결과\n**계산**: (5 · 4)/2 = 10\n`\\frac{5}{2}`"}, replier.messages)
}
