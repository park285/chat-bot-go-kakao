package config

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"os"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/shared-go/pkg/workerconfig"
)

func applyBotWebhookEnvConfig(ctx context.Context, cfg *Config) error {
	mode := resolveIrisWorkerProfileMode()
	if mode == irisWorkerProfileModeLegacy {
		applyIrisBotWebhookWorkerProfile(cfg, workerconfig.LegacyIrisBotWebhookWorkerProfile())

		return nil
	}

	profile, err := fetchIrisBotWebhookWorkerProfile(ctx, cfg)
	if err != nil {
		if !errors.Is(err, workerconfig.ErrWorkerProfileDisabled) {
			if mode == irisWorkerProfileModeStrict {
				return fmt.Errorf("fetch Iris bot webhook worker profile: %w", err)
			}

			slog.Warn("iris worker profile fetch failed; falling back to legacy worker profile",
				slog.String("mode", mode),
				slog.String("iris_base_url", redactBaseURL(cfg.IrisBaseURL)),
				slog.Any("error", err),
			)
		}

		profile = workerconfig.LegacyIrisBotWebhookWorkerProfile()
	}

	applyIrisBotWebhookWorkerProfile(cfg, profile)

	return nil
}

func resolveIrisWorkerProfileMode() string {
	switch strings.ToLower(strings.TrimSpace(os.Getenv(irisWorkerProfileModeEnv))) {
	case irisWorkerProfileModeStrict:
		return irisWorkerProfileModeStrict
	case irisWorkerProfileModeLegacy, "off", "disabled":
		return irisWorkerProfileModeLegacy
	default:
		return irisWorkerProfileModeAuto
	}
}

func fetchIrisBotWebhookWorkerProfile(ctx context.Context, cfg *Config) (workerconfig.IrisBotWebhookWorkerProfile, error) {
	if strings.TrimSpace(cfg.IrisBaseURL) == "" || strings.TrimSpace(cfg.IrisBotToken) == "" {
		return workerconfig.LegacyIrisBotWebhookWorkerProfile(), workerconfig.ErrWorkerProfileDisabled
	}

	irisClient, err := iris.NewClient(
		iris.WithBaseURL(cfg.IrisBaseURL),
		iris.WithBotToken(cfg.IrisBotToken),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
		iris.WithH3CACertFile(cfg.IrisH3CACertFile),
		iris.WithH3ServerName(cfg.IrisH3ServerName),
	)
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("create Iris diagnostics client: %w", err)
	}

	defer func() {
		_ = irisClient.Close()
	}()

	ctx, cancel := context.WithTimeout(ctx, cfg.IrisClientTimeout)
	defer cancel()

	diagnostics, err := irisClient.GetRuntimeDiagnostics(ctx)
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("get Iris runtime diagnostics: %w", err)
	}

	profile, err := workerconfig.DecodeIrisBotWebhookWorkerProfileFromRuntimeDiagnostics(bytes.NewReader(diagnostics))
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("decode Iris bot webhook worker profile: %w", err)
	}

	return profile, nil
}

func applyIrisBotWebhookWorkerProfile(cfg *Config, profile workerconfig.IrisBotWebhookWorkerProfile) {
	cfg.WebhookWorkerCount = profile.Receive.Workers
	cfg.WebhookQueueSize = profile.Receive.QueueSize
	cfg.WebhookEnqueueTimeout = profile.Receive.EnqueueTimeout
	cfg.WebhookHandlerTimeout = profile.Receive.HandlerTimeout
	cfg.WorkerProfileVersion = profile.Version
	cfg.WorkerProfileHash = profile.ProfileHash()
	cfg.WebhookDedupTTL = profile.Receive.DedupTTL
	cfg.WebhookDedupTimeout = profile.Receive.DedupTimeout
	cfg.WebhookMaxBodyBytes = profile.Receive.MaxBodyBytes
	cfg.CommandWorkers = profile.BotPool.Workers
	cfg.CommandQueueSize = profile.BotPool.QueueSize
}
