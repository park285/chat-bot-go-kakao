package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func (a *App) irisDependencyReady(ctx context.Context) bool {
	if a == nil {
		return false
	}

	return irisDependencyReady(ctx, a.cfg, a.irisClient, a.logger)
}

func irisDependencyReady(ctx context.Context, cfg *config.Config, fallback appIrisClient, logger *slog.Logger) bool {
	if cfg == nil || strings.TrimSpace(cfg.IrisBaseURL) == "" {
		return fallback != nil && fallback.Ping(ctx)
	}

	client, err := newIrisDependencyClient(cfg)
	if err != nil {
		if logger != nil {
			logger.Warn("iris_dependency_client_create_failed", slog.Any("error", err))
		}

		return false
	}

	defer func() {
		_ = client.Close()
	}()

	return client.Ping(ctx)
}

func newIrisDependencyClient(cfg *config.Config) (*iris.H2CClient, error) {
	if cfg == nil {
		return nil, errors.New("missing config")
	}

	botToken := strings.TrimSpace(cfg.IrisBotToken)

	client, err := iris.NewClient(
		iris.WithBaseURL(strings.TrimSpace(cfg.IrisBaseURL)),
		iris.WithBotToken(botToken),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithH3CACertFile(cfg.IrisH3CACertFile),
		iris.WithH3ServerName(cfg.IrisH3ServerName),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
		iris.WithHMACSecret(botToken),
	)
	if err != nil {
		return nil, fmt.Errorf("create Iris dependency client: %w", err)
	}

	return client, nil
}
