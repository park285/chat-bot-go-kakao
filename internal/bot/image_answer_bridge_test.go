package bot

import (
	"context"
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
	}, func(context.Context) image.AnswerImagesPreparation {
		return image.AnswerImagesPreparation{Images: []types.ImageDownloadResult{{Data: []byte("image-bytes"), MIMEType: "image/jpeg"}}, Ready: true}
	})

	require.NotNil(t, generator.input.ResponseFormat)
	require.Equal(t, structuredBotResponseFormatName, generator.input.ResponseFormat.Name)
	require.True(t, generator.input.ResponseFormat.Strict)
	require.Len(t, generator.input.InputImages, 1)
}

func TestRunImageAnswerPrefersImageVisionModel(t *testing.T) {
	t.Parallel()

	opts := Options{
		ImageVisionModel: "deepseek-v4-flash-vision-exp",
		DefaultChatModel: "deepseek-v4-pro",
	}

	generator := &stubGenerator{reply: "빨간 사각형입니다."}

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, opts)
	svc.runImageAnswer(t.Context(), &imageAnswerRequest{
		prompt: "이 이미지의 색은?",
		meta:   types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
	}, func(context.Context) image.AnswerImagesPreparation {
		return image.AnswerImagesPreparation{Images: []types.ImageDownloadResult{{Data: []byte("image-bytes"), MIMEType: "image/png"}}, Ready: true}
	})

	require.Equal(t, 1, generator.calls)
	require.Equal(t, "deepseek-v4-flash-vision-exp", generator.input.Model)
}

func TestRunImageAnswerFallsBackToDefaultChatModel(t *testing.T) {
	t.Parallel()

	opts := Options{DefaultChatModel: "deepseek-v4-flash-vision-exp"}

	generator := &stubGenerator{reply: "빨간 사각형입니다."}

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, opts)
	svc.runImageAnswer(t.Context(), &imageAnswerRequest{
		prompt: "이 이미지의 색은?",
		meta:   types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
	}, func(context.Context) image.AnswerImagesPreparation {
		return image.AnswerImagesPreparation{Images: []types.ImageDownloadResult{{Data: []byte("image-bytes"), MIMEType: "image/png"}}, Ready: true}
	})

	require.Equal(t, 1, generator.calls)
	require.Equal(t, "deepseek-v4-flash-vision-exp", generator.input.Model)
}
