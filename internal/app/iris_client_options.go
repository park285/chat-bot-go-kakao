package app

import (
	"context"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func irisClientOptionsFromConfig(
	ctx context.Context,
	cfg *config.Config,
	logger *slog.Logger,
	botToken string,
	extra ...iris.ClientOption,
) []iris.ClientOption {
	if cfg == nil {
		return append([]iris.ClientOption(nil), extra...)
	}

	options := []iris.ClientOption{
		iris.WithLogger(logger),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithH3CACertFile(cfg.IrisH3CACertFile),
		iris.WithH3ServerName(cfg.IrisH3ServerName),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
	}

	if token := strings.TrimSpace(botToken); token != "" {
		options = append(options, iris.WithHMACSecret(token))
	}

	if guard := buildIrisH3DialGuard(ctx, cfg.IrisBaseURL, logger); guard != nil {
		options = append(options, iris.WithH3DialGuardContext(guard))
	}

	return append(options, extra...)
}
