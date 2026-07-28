package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
)

type retryingImageReplier struct {
	delegate interface {
		draw.ReplySender
		draw.OrderedImageReplySender
	}
}

var _ draw.OrderedImageReplySender = retryingImageReplier{}

func (r retryingImageReplier) SendImageReply(ctx context.Context, command draw.ImageReplyCommand) error {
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

func (r retryingImageReplier) SendImageReplies(ctx context.Context, commands []draw.ImageReplyCommand) error {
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
		runtime.ImageReplier = retryingImageReplier{
			delegate: botimage.NewConfirmedIrisImageReplySender(irisClient, in.Logger),
		}
	} else if in.Logger != nil {
		in.Logger.Warn("iris_image_delivery_confirmation_disabled", slog.String("reason", "missing_base_url"))
	}

	return runtime, nil
}
