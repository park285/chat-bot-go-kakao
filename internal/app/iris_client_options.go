package app

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func irisClientOptionsFromConfig(
	ctx context.Context,
	cfg *config.Config,
	logger *slog.Logger,
	botToken string,
	extra ...iris.ClientOption,
) ([]iris.ClientOption, error) {
	options, err := config.IrisClientOptions(ctx, cfg, logger, botToken, extra...)
	if err != nil {
		return nil, fmt.Errorf("build iris client options: %w", err)
	}

	return options, nil
}
