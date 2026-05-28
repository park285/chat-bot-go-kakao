package app

import (
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
)

func buildReplyRuntime(in *botBuildInput, irisClient *iris.H2CClient) (replyRuntime, error) {
	runtime := replyRuntime{
		ReplySender:     bot.NewIrisReplySender(irisClient),
		ImageReplier:    bot.NewIrisReplySender(irisClient),
		MarkdownReplier: bot.NewIrisReplySender(irisClient),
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

		runtime.ReplySender = bot.NewIrisReplySender(replyClient)
		runtime.ImageReplier = botimage.NewConfirmedIrisImageReplySender(replyClient, in.Logger)
		runtime.MarkdownReplier = bot.NewIrisReplySender(replyClient)
	} else {
		in.Logger.Warn("iris_image_delivery_confirmation_disabled", slog.String("reason", "missing_base_url"))
	}

	return runtime, nil
}
