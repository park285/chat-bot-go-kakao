package app

import (
	"context"
	"errors"
	"fmt"

	iris "github.com/park285/iris-client-go/v3/iris"

	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type retryingImageReplier struct {
	delegate interface {
		types.ReplySender
		types.OrderedImageReplySender
	}
}

var _ types.OrderedImageReplySender = retryingImageReplier{}

func (r retryingImageReplier) SendImageReply(ctx context.Context, command types.ImageReplyCommand) error {
	err := irisreply.RetryTransient(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReply(attemptCtx, command); err != nil {
			return fmt.Errorf("send confirmed image reply attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image reply with transient retry: %w", err)
	}

	return nil
}

func (r retryingImageReplier) SendImageReplies(ctx context.Context, commands []types.ImageReplyCommand) error {
	err := irisreply.RetryTransient(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReplies(attemptCtx, commands); err != nil {
			return fmt.Errorf("send confirmed image replies attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image replies with transient retry: %w", err)
	}

	return nil
}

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
		ImageReplier: retryingImageReplier{
			delegate: botimage.NewConfirmedIrisImageReplySender(irisClient, in.Logger),
		},
		MarkdownReplier: textSender,
	}, nil
}
