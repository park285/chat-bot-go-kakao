//nolint:wsl_v5 // 이미지 런타임 초기화는 분기 묶음을 유지하는 편이 읽기 쉽다.
package app

import (
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

//nolint:gocognit,gocyclo // 이미지 기능 초기화는 환경별 조합이 많아 분기 수가 자연스럽게 늘어난다.
func buildImageRuntime(in *botBuildInput) (imageRuntime, error) {
	var runtime imageRuntime

	if in.Cfg.GCPProject != "" && (in.Cfg.GeminiVisionModel != "" || in.Cfg.GeminiImageGenModel != "") {
		geminiClient, err := buildGeminiClient(in.Ctx, in.Cfg, in.PromptStore, in.Logger)
		if err != nil {
			in.Logger.Warn("gemini_vision_client_init_failed", slog.Any("error", err))
		} else {
			runtime.ImageGen = geminiClient
		}
	}

	var primaryImageCreator, fallbackImageCreator imageCreatorIface
	if in.Cfg.GeminiImageAPIKey != "" && in.Cfg.GeminiImageGenModel != "" {
		apiKeyModels, err := gemini.NewAPIKeyModelAPI(in.Ctx, in.Cfg.GeminiImageAPIKey, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			in.Logger.Warn("image_api_key_client_init_failed_skipping_primary", slog.Any("error", err))
		} else {
			apiKeyClient := gemini.NewImageOnlyClient(apiKeyModels, in.Cfg.GeminiImageGenModel, in.Logger)
			primaryImageCreator = &geminiImageCreatorAdapter{client: apiKeyClient}
		}
	}

	if in.Cfg.GCPProject != "" && in.Cfg.GeminiImageFallbackModel != "" {
		fallbackImageModels, err := gemini.NewImageModelAPI(in.Ctx, in.Cfg.GCPProject, in.Cfg.GCPImageLocation, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			in.Logger.Warn("fallback_image_client_init_failed", slog.Any("error", err))
		} else {
			fallbackClient := gemini.NewImageOnlyClient(fallbackImageModels, in.Cfg.GeminiImageFallbackModel, in.Logger)
			fallbackImageCreator = &geminiImageCreatorAdapter{client: fallbackClient}
		}
	}

	switch {
	case primaryImageCreator != nil && fallbackImageCreator != nil:
		runtime.ImageCreator = bot.NewChainedImageCreator(primaryImageCreator, fallbackImageCreator, 90*time.Second, 90*time.Second, in.Logger)
	case primaryImageCreator != nil:
		runtime.ImageCreator = primaryImageCreator
	case fallbackImageCreator != nil:
		runtime.ImageCreator = fallbackImageCreator
	}

	enforcer, err := buildQuotaEnforcer(in)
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

func buildQuotaEnforcer(in *botBuildInput) (*bot.QuotaEnforcer, error) {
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

	if err := bot.MigrateQuotaSchema(in.Ctx, in.QuotaDB); err != nil {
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
