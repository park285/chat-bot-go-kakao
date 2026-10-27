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
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

func buildImageRuntime(ctx context.Context, in *botBuildInput, creator draw.ImageCreator) (imageRuntime, error) {
	var runtime imageRuntime

	if in.Cfg.DrawEnabled {
		if creator == nil {
			return imageRuntime{}, errors.New("image generation requires an OpenAI Responses provider")
		}

		runtime.ImageCreator = drawgeneration.NewChainedImageCreatorWithReserves(
			creator,
			in.Cfg.DrawPrimaryTimeout,
			in.Cfg.DrawCleanupReserve,
		)

		enforcer, err := buildQuotaEnforcer(ctx, in)
		if err != nil {
			return imageRuntime{}, fmt.Errorf("build quota enforcer: %w", err)
		}

		runtime.QuotaEnforcer = enforcer
	}

	runtime.UserLocker = userlock.NewInMemoryLocker()

	// 관찰 이미지와 그림 상태는 재기동 뒤에도 남아야 하므로 Valkey 없이 기동하지 않는다.
	if in.ValkeyClient == nil {
		return imageRuntime{}, errors.New("image runtime requires a Valkey client")
	}

	runtime.ObservedStore = imageobserved.NewValkeyStore(in.ValkeyClient, 0, in.Logger)
	runtime.DrawStateStore = draw.NewValkeyDrawStateStore(in.ValkeyClient, 0, in.Logger)

	return runtime, nil
}

func buildOpenAIImageCreator(in *botBuildInput, openAIClient *openaicompat.Client) (draw.ImageCreator, error) {
	if openAIClient == nil || !openAIClient.SupportsImageGeneration() {
		return nil, nil //nolint:nilnil // Responses provider가 없으면 그림 생성기를 만들지 않으며 buildImageRuntime이 거절한다.
	}

	groundingClient, err := buildOpenAIImageGroundingClient(in)
	if err != nil {
		return nil, fmt.Errorf("build image grounding client: %w", err)
	}

	return imagecreator.New(imagecreator.Config{
		Client:          openAIClient,
		GroundingClient: groundingClient,
		Model:           in.Cfg.ImageGenerationModel,
		EditModel:       in.Cfg.ImageEditModel,
		Size:            in.Cfg.ImageGenerationSize,
		Quality:         in.Cfg.ImageGenerationQuality,
		Moderation:      in.Cfg.ImageGenerationModeration,
		Logger:          in.Logger,
	}), nil
}

func buildQuotaEnforcer(_ context.Context, in *botBuildInput) (*quota.Enforcer, error) {
	limit := in.Cfg.ImageQuotaDaily

	if in.QuotaPool == nil && limit > 0 {
		in.Logger.Warn(
			"image_quota_database_missing",
			slog.Int("image_quota_daily", limit),
		)

		return nil, fmt.Errorf("image quota requires database but DATABASE_URL is empty (image_quota_daily=%d)", limit)
	}

	quotaRepo := quota.NewPostgresRepo(in.QuotaPool)

	return quota.NewEnforcer(quotaRepo, limit, in.Logger), nil
}
