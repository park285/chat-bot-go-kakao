package app

import (
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
)

func buildReplyRuntime(in *botBuildInput, irisClient *iris.H2CClient) (replyRuntime, error) {
	runtime := replyRuntime{
		ReplySender:     irisreply.NewSender(irisClient),
		ImageReplier:    irisreply.NewSender(irisClient),
		MarkdownReplier: irisreply.NewSender(irisClient),
	}

	if irisBaseURL := strings.TrimSpace(in.Cfg.IrisBaseURL); irisBaseURL != "" {
		botToken := strings.TrimSpace(in.Cfg.IrisBotToken)
		replyClient := iris.NewH2CClient(
			irisBaseURL,
			botToken,
			iris.WithLogger(in.Logger),
			iris.WithTransport(in.Cfg.IrisTransport),
			iris.WithH3CACertFile(in.Cfg.IrisH3CACertFile),
			iris.WithH3ServerName(in.Cfg.IrisH3ServerName),
			iris.WithTimeout(in.Cfg.IrisClientTimeout),
			iris.WithDialTimeout(in.Cfg.IrisDialTimeout),
			iris.WithResponseHeaderTimeout(in.Cfg.IrisResponseHeaderTimeout),
			iris.WithIdleConnTimeout(in.Cfg.IrisIdleConnTimeout),
			iris.WithMaxIdleConns(in.Cfg.IrisMaxIdleConns),
			iris.WithMaxIdleConnsPerHost(in.Cfg.IrisMaxIdleConnsPerHost),
			iris.WithHMACSecret(botToken),
			iris.WithReplyRetry(3),
		)

		runtime.ReplySender = irisreply.NewSender(replyClient)
		runtime.ImageReplier = botimage.NewConfirmedIrisImageReplySender(replyClient, in.Logger)
		runtime.MarkdownReplier = irisreply.NewSender(replyClient)
	} else {
		in.Logger.Warn("iris_image_delivery_confirmation_disabled", slog.String("reason", "missing_base_url"))
	}

	return runtime, nil
}
