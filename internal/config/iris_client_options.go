package config

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
)

// ClientOptions는 송신 설정과 H3 주소 경계를 적용한 뒤 호출자의 추가 옵션을 적용한다.
func (cfg *IrisClientConfig) ClientOptions(
	ctx context.Context,
	logger *slog.Logger,
	extra ...iris.ClientOption,
) ([]iris.ClientOption, error) {
	if cfg == nil {
		return append([]iris.ClientOption(nil), extra...), nil
	}

	if logger == nil {
		logger = slog.New(slog.DiscardHandler)
	}

	options := []iris.ClientOption{
		iris.WithBaseURL(strings.TrimSpace(cfg.IrisBaseURL)),
		iris.WithBotToken(strings.TrimSpace(cfg.IrisBotToken)),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithH3CACertFile(cfg.IrisH3CACertFile),
		iris.WithH3ServerName(cfg.IrisH3ServerName),
		iris.WithTimeout(cfg.IrisClientTimeout),
	}

	// http1은 loopback probe 전용이라 dial guard가 필요 없다. 그 밖의 값은 h3이거나 NewClient가 거절한다.
	usesH3DialGuard := strings.ToLower(strings.TrimSpace(cfg.IrisTransport)) != iris.TransportHTTP1

	if strings.TrimSpace(cfg.IrisBaseURL) != "" && usesH3DialGuard {
		guardOption, err := irisH3DialGuardOption(ctx, cfg.IrisBaseURL, logger)
		if err != nil {
			return nil, fmt.Errorf("build Iris H3 dial guard option: %w", err)
		}

		options = append(options, guardOption)
	}

	return append(options, extra...), nil
}

func irisH3DialGuardOption(ctx context.Context, baseURL string, logger *slog.Logger) (iris.ClientOption, error) {
	option, err := iris.WithH3DialGuardForBaseURL(
		ctx,
		strings.TrimSpace(baseURL),
		iris.WithH3DialGuardTTL(time.Minute),
		iris.WithH3DialGuardResolveTimeout(5*time.Second),
		iris.WithH3DialGuardLogger(logger),
	)
	if err != nil {
		return nil, fmt.Errorf("create Iris H3 dial guard option: %w", err)
	}

	return option, nil
}
