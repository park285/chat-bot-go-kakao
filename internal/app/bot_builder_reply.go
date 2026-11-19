package app

import (
	"errors"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
)

func buildReplyRuntime(in *botBuildInput, irisClient *iris.APIClient) (replyRuntime, error) {
	if in == nil {
		return replyRuntime{}, errors.New("reply runtime: build input is required")
	}

	if irisClient == nil {
		return replyRuntime{}, errors.New("reply runtime: iris client is required")
	}

	textSender := irisreply.NewSender(irisClient)

	return replyRuntime{
		ReplySender:     textSender,
		ImageReplier:    irisreply.NewRetryingImageReplier(irisClient, in.Logger),
		MarkdownReplier: textSender,
	}, nil
}
