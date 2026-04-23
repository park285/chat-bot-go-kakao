package app

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	defaultImagePrimaryTimeout  = 90 * time.Second
	defaultImageFallbackBudget  = 90 * time.Second
	cliproxyImagePrimaryTimeout = 0
	cliproxyImageFallbackBudget = 45 * time.Second
)

//nolint:gocognit,gocyclo // 이미지 기능 초기화는 환경별 조합이 많아 분기 수가 자연스럽게 늘어난다.
func buildImageRuntime(ctx context.Context, in *botBuildInput, cliProxyClient *cliproxy.Client) (imageRuntime, error) {
	var runtime imageRuntime

	if in.Cfg.GCPProject != "" && (in.Cfg.GeminiVisionModel != "" || in.Cfg.GeminiImageGenModel != "") {
		geminiClient, err := buildGeminiClient(ctx, in.Cfg, in.PromptStore, in.Logger)
		if err != nil {
			in.Logger.Warn("gemini_vision_client_init_failed", slog.Any("error", err))
		} else {
			runtime.ImageGen = geminiClient
		}
	}

	var creators []imageCreatorIface

	if cliProxyClient != nil && cliProxyClient.SupportsImageGeneration() {
		creators = append(creators, &cliproxyImageCreatorAdapter{
			client: cliProxyClient,
		})
	}

	if in.Cfg.GeminiImageAPIKey != "" && in.Cfg.GeminiImageGenModel != "" {
		apiKeyModels, err := gemini.NewAPIKeyModelAPI(ctx, in.Cfg.GeminiImageAPIKey, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			in.Logger.Warn("image_api_key_client_init_failed_skipping_primary", slog.Any("error", err))
		} else {
			apiKeyClient := gemini.NewImageOnlyClient(apiKeyModels, in.Cfg.GeminiImageGenModel, in.Logger)

			creators = append(creators, &geminiImageCreatorAdapter{client: apiKeyClient})
		}
	}

	if in.Cfg.GCPProject != "" && in.Cfg.GeminiImageFallbackModel != "" {
		fallbackImageModels, err := gemini.NewImageModelAPI(ctx, in.Cfg.GCPProject, in.Cfg.GCPImageLocation, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			in.Logger.Warn("fallback_image_client_init_failed", slog.Any("error", err))
		} else {
			fallbackClient := gemini.NewImageOnlyClient(fallbackImageModels, in.Cfg.GeminiImageFallbackModel, in.Logger)

			creators = append(creators, &geminiImageCreatorAdapter{client: fallbackClient})
		}
	}

	primaryTimeout, minFallback := imageCreatorTimeouts(creators)

	runtime.ImageCreator = chainImageCreators(creators, primaryTimeout, minFallback, in.Logger)
	runtime.ImageCreator = wrapPreparedImageCreator(runtime.ImageCreator, cliProxyClient, in.PromptStore, in.Logger)

	enforcer, err := buildQuotaEnforcer(ctx, in)
	if err != nil {
		return imageRuntime{}, fmt.Errorf("build quota enforcer: %w", err)
	}

	runtime.QuotaEnforcer = enforcer

	if in.ValkeyClient != nil {
		runtime.PendingStore = bot.NewValkeyPendingImageStore(in.ValkeyClient, 0, in.Logger)
		runtime.UserLocker = bot.NewValkeyUserLocker(in.ValkeyClient)
	}

	return runtime, nil
}

func wrapPreparedImageCreator(inner imageCreatorIface, cliProxyClient *cliproxy.Client, prompts *prompt.Store, logger *slog.Logger) imageCreatorIface {
	if inner == nil || cliProxyClient == nil {
		return inner
	}

	return &imagePromptPreparingCreator{
		inner:        inner,
		promptClient: cliProxyClient,
		prompts:      prompts,
		logger:       logger,
	}
}

func chainImageCreators(creators []imageCreatorIface, primaryTimeout, minFallback time.Duration, logger *slog.Logger) imageCreatorIface {
	if len(creators) == 0 {
		return nil
	}

	chained := creators[len(creators)-1]
	for i := len(creators) - 2; i >= 0; i-- {
		chained = bot.NewChainedImageCreator(creators[i], chained, primaryTimeout, minFallback, logger)
	}

	return chained
}

//nolint:gocritic // 두 개의 duration을 함께 반환하는 편이 호출부 의도를 더 잘 드러낸다.
func imageCreatorTimeouts(creators []imageCreatorIface) (time.Duration, time.Duration) {
	if len(creators) == 0 {
		return defaultImagePrimaryTimeout, defaultImageFallbackBudget
	}

	if _, ok := creators[0].(*cliproxyImageCreatorAdapter); ok {
		return cliproxyImagePrimaryTimeout, cliproxyImageFallbackBudget
	}

	return defaultImagePrimaryTimeout, defaultImageFallbackBudget
}

func buildQuotaEnforcer(ctx context.Context, in *botBuildInput) (*bot.QuotaEnforcer, error) {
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

		return bot.NewUnavailableQuotaEnforcer(limit, true, in.Logger), nil
	}

	if err := bot.MigrateQuotaSchema(ctx, in.QuotaDB); err != nil {
		in.Logger.Warn(
			"quota_schema_migration_failed",
			slog.Int("image_quota_daily", limit),
			slog.Bool("image_quota_fail_open", failOpen),
			slog.Any("error", err),
		)

		if !failOpen {
			return nil, fmt.Errorf("quota schema migration: %w", err)
		}

		return bot.NewUnavailableQuotaEnforcer(limit, true, in.Logger), nil
	}

	quotaRepo := bot.NewPostgresQuotaRepo(in.QuotaDB)

	return bot.NewQuotaEnforcerWithPolicy(quotaRepo, limit, failOpen, in.Logger), nil
}
