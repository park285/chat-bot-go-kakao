package app

import (
	"errors"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
)

func buildReplyRuntime(in *botBuildInput, irisClient *iris.H2CClient) (replyRuntime, error) {
	if in == nil || in.Cfg == nil {
		return replyRuntime{}, errors.New("reply runtime: config is required")
	}

	if irisClient == nil {
		return replyRuntime{}, errors.New("reply runtime: iris client is required")
	}

	runtime := replyRuntime{
		ReplySender:     irisreply.NewSender(irisClient),
		ImageReplier:    irisreply.NewSender(irisClient),
		MarkdownReplier: irisreply.NewSender(irisClient),
	}

	if irisBaseURL := strings.TrimSpace(in.Cfg.IrisBaseURL); irisBaseURL != "" {
		runtime.ImageReplier = botimage.NewConfirmedIrisImageReplySender(irisClient, in.Logger)
	} else if in.Logger != nil {
		in.Logger.Warn("iris_image_delivery_confirmation_disabled", slog.String("reason", "missing_base_url"))
	}

	return runtime, nil
}
