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
		ReplySender: textSender,
		// 이미지 답장은 항상 Iris 전송 확인을 거친다. IRIS_BASE_URL은 config 검증이 필수로 요구한다.
		ImageReplier:    irisreply.NewRetryingImageReplier(irisClient, in.Logger),
		MarkdownReplier: textSender,
	}, nil
}
