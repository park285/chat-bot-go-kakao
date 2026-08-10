package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	drawgeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/draw/generation"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func buildImageRuntime(ctx context.Context, in *botBuildInput, cliProxyClient *cliproxy.Client) (imageRuntime, error) {
	var runtime imageRuntime

	if in.Cfg.ImageGenerationEnabled {
		creator, buildErr := buildImageCreator(in, cliProxyClient)
		if buildErr != nil {
			return imageRuntime{}, fmt.Errorf("build image creator: %w", buildErr)
		}

		runtime.ImageCreator = drawgeneration.NewChainedImageCreatorWithReserves(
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
		runtime.ObservedStore = imageobserved.NewValkeyStore(in.ValkeyClient, 0, in.Logger)
		runtime.DrawStateStore = draw.NewValkeyDrawStateStore(in.ValkeyClient, 0, in.Logger)
	}

	return runtime, nil
}

func buildImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) (imageCreatorIface, error) {
	creator := buildCLIProxyImageCreator(in, cliProxyClient)
	if creator == nil {
		return nil, errors.New("image generation requires a CLIProxy Responses provider")
	}

	return creator, nil
}

func buildCLIProxyImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) imageCreatorIface {
	if cliProxyClient == nil || !cliProxyClient.SupportsImageGeneration() {
		return nil
	}

	return &cliproxyImageCreatorAdapter{
		client:            cliProxyClient,
		imagesClient:      cliproxy.NewImagesAPIClient(cliProxyClient),
		groundingClient:   buildCLIProxyImageGroundingClient(in),
		backend:           in.Cfg.ImageGenerationBackend,
		model:             in.Cfg.ImageGenerationModel,
		apiGroundingModel: in.Cfg.ImageAPIGroundingModel,
		apiModel:          in.Cfg.ImageAPIModel,
		editModel:         in.Cfg.ImageEditModel,
		size:              in.Cfg.ImageGenerationSize,
		quality:           in.Cfg.ImageGenerationQuality,
		moderation:        in.Cfg.ImageGenerationModeration,
		grounding:         in.Cfg.ImageGenerationGrounding,
		logger:            in.Logger,
	}
}

func buildQuotaEnforcer(_ context.Context, in *botBuildInput) (*quota.Enforcer, error) {
	limit := in.Cfg.ImageQuotaDaily
	if limit <= 0 {
		return nil, nil //nolint:nilnil // 쿼터 미설정 시 enforcer가 불필요하다.
	}

	failOpen := in.Cfg.ImageQuotaFailOpen

	if in.QuotaPool == nil {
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

	quotaRepo := quota.NewPostgresRepo(in.QuotaPool)

	return quota.NewEnforcerWithPolicy(quotaRepo, limit, failOpen, in.Logger), nil
}
