package bot

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

type unavailableProfileImageReplier struct{}

func (*unavailableProfileImageReplier) SendImageReply(context.Context, draw.ImageReplyCommand) error {
	panic("typed-nil image replier must not be called")
}

func TestServiceProfileRuntimeRejectsUnavailableImageReplier(t *testing.T) {
	t.Parallel()

	var typedNil *unavailableProfileImageReplier

	for _, service := range []*Service{
		nil,
		{},
		{imageReplier: typedNil},
	} {
		runtime := serviceProfileRuntime{Service: service}
		if err := runtime.SendImageReply(t.Context(), draw.ImageReplyCommand{}); err == nil {
			t.Fatal("SendImageReply() error = nil with unavailable image replier")
		}
	}
}
