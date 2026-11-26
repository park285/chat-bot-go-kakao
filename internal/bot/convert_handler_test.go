package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestConvertPreservesMarkdownForNativeRichText(t *testing.T) {
	t.Parallel()

	const input = "# 제목\n\n**'강조'**는 ~~취소선~~과 ||스포일러||\n\n$\\frac12$\n\n```tex\n$\\frac12$\n```"

	const want = "# 제목\n\n**'강조'**는 ~~취소선~~과 ||스포일러||\n\n1/2\n\n```tex\n$\\frac12$\n```"

	for _, test := range []struct {
		name          string
		roomType      string
		roomLinkID    string
		wantPlaintext bool
	}{
		{name: "open chat", roomType: "OM"},
		{name: "open chat link", roomLinkID: "7"},
		{name: "group chat", roomType: contextIDMultiChatRoomType, wantPlaintext: true},
		{name: "unknown room", wantPlaintext: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			markdown := &stubMarkdownReplier{}
			svc := &Service{markdownReplier: markdown}
			meta := &types.MessageContext{
				CanonicalMessageID: "message:convert", RoomID: "room-1",
				RoomType: test.roomType, RoomLinkID: test.roomLinkID,
			}

			svc.handleConvertCommand(t.Context(), meta, parse.ParsedCommand{Prompt: input})

			require.Len(t, markdown.commands, 1)
			require.Equal(t, want, markdown.commands[0].Markdown)
			require.Equal(t, test.wantPlaintext, markdown.commands[0].Plaintext)
			require.Equal(t, meta.RoomID, markdown.commands[0].RoomID)
			require.NotEmpty(t, markdown.commands[0].ClientRequestID)
		})
	}
}
