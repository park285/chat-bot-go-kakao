package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func (a *App) irisDependencyReady(ctx context.Context) bool {
	if a == nil {
		return false
	}

	return irisDependencyReady(ctx, a.cfg, a.irisClient, a.logger)
}

func irisDependencyReady(ctx context.Context, cfg *config.Config, fallback appIrisClient, logger *slog.Logger) bool {
	// /ready warmer가 이 경로를 ~2/s로 호출하므로, 매번 새 클라이언트(H3면 QUIC handshake +
	// cert-watch goroutine)를 만들지 않도록 동일 endpoint·transport인 long-lived fallback을 우선 재사용한다.
	if fallback != nil {
		return fallback.Ping(ctx)
	}

	if cfg == nil || strings.TrimSpace(cfg.IrisBaseURL) == "" {
		return false
	}

	client, err := newIrisDependencyClient(ctx, cfg)
	if err != nil {
		if logger != nil {
			logger.Warn("iris_dependency_client_create_failed", slog.Any("error", err))
		}

		return false
	}

	defer func() {
		if err := client.Close(); err != nil && logger != nil {
			logger.Warn("iris_dependency_client_close_failed", slog.Any("error", err))
		}
	}()

	return client.Ping(ctx)
}

func newIrisDependencyClient(ctx context.Context, cfg *config.Config) (*iris.APIClient, error) {
	if cfg == nil {
		return nil, errors.New("missing config")
	}

	botToken := strings.TrimSpace(cfg.IrisBotToken)

	configOptions, err := irisClientOptionsFromConfig(
		ctx,
		cfg,
		nil,
		botToken,
	)
	if err != nil {
		return nil, fmt.Errorf("build Iris dependency client options: %w", err)
	}

	options := append([]iris.ClientOption{
		iris.WithBaseURL(strings.TrimSpace(cfg.IrisBaseURL)),
		iris.WithBotToken(botToken),
	}, configOptions...)

	client, err := iris.NewClient(options...)
	if err != nil {
		return nil, fmt.Errorf("create Iris dependency client: %w", err)
	}

	return client, nil
}
