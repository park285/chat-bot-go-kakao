package config

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"
)

// IrisClientOptions는 config가 정하는 Iris transport 옵션만 만든다. Bot token은 호출자가 WithBotToken으로
// bot-control 역할에만 넘기며, 서버 Inbound 역할(/config*)의 서명 비밀로 공유하지 않는다
// (DEC-20260926-stack-iris-client-go-role-secrets).
func IrisClientOptions(
	ctx context.Context,
	cfg *Config,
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

	normalizedTransport, recognizedTransport := normalizeHTTPTransport(cfg.IrisTransport)
	usesH3DialGuard := !recognizedTransport || normalizedTransport != protocolHTTP1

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
		iris.WithH3DialGuardLenientInit(),
		iris.WithH3DialGuardLogger(logger),
	)
	if err != nil {
		return nil, fmt.Errorf("create Iris H3 dial guard option: %w", err)
	}

	return option, nil
}
