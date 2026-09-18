package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	drawgeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/draw/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw/imagecreator"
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
			in.Cfg.DrawPrimaryTimeout,
			in.Cfg.DrawCleanupReserve,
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
	} else {
		runtime.ObservedStore = imageobserved.NewInMemoryStore()
		runtime.DrawStateStore = draw.NewInMemoryStateStore()
	}

	return runtime, nil
}

func buildImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) (draw.ImageCreator, error) {
	creator := buildCLIProxyImageCreator(in, cliProxyClient)
	if creator == nil {
		return nil, errors.New("image generation requires a CLIProxy Responses provider")
	}

	return creator, nil
}

func buildCLIProxyImageCreator(in *botBuildInput, cliProxyClient *cliproxy.Client) draw.ImageCreator {
	if cliProxyClient == nil || !cliProxyClient.SupportsImageGeneration() {
		return nil
	}

	return imagecreator.New(imagecreator.Config{
		Client:          cliProxyClient,
		GroundingClient: buildCLIProxyImageGroundingClient(in),
		Backend:         in.Cfg.ImageGenerationBackend,
		Model:           in.Cfg.ImageGenerationModel,
		EditModel:       in.Cfg.ImageEditModel,
		Size:            in.Cfg.ImageGenerationSize,
		Quality:         in.Cfg.ImageGenerationQuality,
		Moderation:      in.Cfg.ImageGenerationModeration,
		Grounding:       in.Cfg.ImageGenerationGrounding,
		Logger:          in.Logger,
	})
}

func buildQuotaEnforcer(_ context.Context, in *botBuildInput) (*quota.Enforcer, error) {
	limit := in.Cfg.ImageQuotaDaily
	if limit <= 0 {
		return nil, nil //nolint:nilnil // 쿼터 미설정 시 enforcer가 불필요하다.
	}

	if in.QuotaPool == nil {
		in.Logger.Warn(
			"image_quota_database_missing",
			slog.Int("image_quota_daily", limit),
		)

		return nil, fmt.Errorf("image quota requires database but DATABASE_URL is empty (image_quota_daily=%d)", limit)
	}

	quotaRepo := quota.NewPostgresRepo(in.QuotaPool)

	return quota.NewEnforcer(quotaRepo, limit, in.Logger), nil
}
