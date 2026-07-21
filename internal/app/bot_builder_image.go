package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
)

func buildImageRuntime(ctx context.Context, in *botBuildInput, cliProxyClient *cliproxy.Client) (imageRuntime, error) {
	var runtime imageRuntime

	if in.Cfg.ImageGenerationEnabled {
		creator, buildErr := buildImageCreator(in, cliProxyClient)
		if buildErr != nil {
			return imageRuntime{}, fmt.Errorf("build image creator: %w", buildErr)
		}

		runtime.ImageCreator = draw.NewChainedImageCreatorWithReserves(
			creator,
			nil,
			in.Cfg.DrawPrimaryTimeout,
			0,
			in.Cfg.DrawCleanupReserve,
			in.Logger,
		)
	}

	enforcer, err := buildQuotaEnforcer(ctx, in)
	if err != nil {
		return imageRuntime{}, fmt.Errorf("build quota enforcer: %w", err)
	}

	runtime.QuotaEnforcer = enforcer
	runtime.UserLocker = userlock.NewInMemoryLocker()

	if in.ValkeyClient != nil {
		runtime.ObservedStore = botimage.NewValkeyObservedStore(in.ValkeyClient, 0, in.Logger)
		runtime.DrawStateStore = draw.NewValkeyDrawStateStore(in.ValkeyClient, 0, in.Logger)
	}

	return runtime, nil
}

func buildImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) (imageCreatorIface, error) {
	switch in.Cfg.ImageGenerationBackend {
	case config.ImageGenerationBackendIMA2:
		return &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{
			ServerURL: in.Cfg.IMA2ServerURL,
			ImageSize: in.Cfg.ImageGenerationSize,
		})}, nil
	case config.ImageGenerationBackendCLIProxy:
		creator := buildCLIProxyImageCreator(in, cliProxyClient)
		if creator == nil {
			return nil, errors.New("image generation requires a CLIProxy Responses provider")
		}

		return creator, nil
	default:
		return nil, fmt.Errorf("unsupported image generation backend %q", in.Cfg.ImageGenerationBackend)
	}
}

func buildCLIProxyImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) imageCreatorIface {
	if cliProxyClient == nil || !cliProxyClient.SupportsImageGeneration() {
		return nil
	}

	return &cliproxyImageCreatorAdapter{
		client:     cliProxyClient,
		model:      in.Cfg.ImageGenerationModel,
		editModel:  in.Cfg.ImageEditModel,
		size:       in.Cfg.ImageGenerationSize,
		moderation: in.Cfg.ImageGenerationModeration,
	}
}

func buildQuotaEnforcer(_ context.Context, in *botBuildInput) (*quota.Enforcer, error) {
	limit := in.Cfg.ImageQuotaDaily
	if limit <= 0 {
		return nil, nil //nolint:nilnil // 쿼터 미설정 시 enforcer가 불필요하다.
	}

	failOpen := in.Cfg.ImageQuotaFailOpen

	if in.QuotaDB == nil {
		in.Logger.Warn(
			"image_quota_database_missing",
			slog.Int("image_quota_daily", limit),
			slog.Bool("image_quota_fail_open", failOpen),
		)

		if !failOpen {
			return nil, fmt.Errorf("image quota requires database but DATABASE_URL is empty (image_quota_daily=%d)", limit)
		}

		return quota.NewUnavailableEnforcer(limit, true, in.Logger), nil
	}

	quotaRepo := quota.NewPostgresRepo(in.QuotaDB)

	return quota.NewEnforcerWithPolicy(quotaRepo, limit, failOpen, in.Logger), nil
}
