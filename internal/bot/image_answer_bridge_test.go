package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestRunImageAnswerUsesStrictBotResponseFormat(t *testing.T) {
	t.Parallel()

	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	generator := &stubGenerator{reply: structuredAnswerPayload(t, "이미지 설명입니다.")}

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, opts)
	svc.runImageAnswer(t.Context(), &imageAnswerRequest{
		prompt: "이 이미지가 무엇인지 설명해줘",
		meta:   types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
	}, []image.ImageDownloadResult{{Data: []byte("image-bytes"), MIMEType: "image/jpeg"}})

	require.NotNil(t, generator.input.ResponseFormat)
	require.Equal(t, structuredBotResponseFormatName, generator.input.ResponseFormat.Name)
	require.True(t, generator.input.ResponseFormat.Strict)
	require.Len(t, generator.input.InputImages, 1)
}
