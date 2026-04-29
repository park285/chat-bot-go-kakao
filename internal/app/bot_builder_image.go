package app

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	defaultImagePrimaryTimeout  = 90 * time.Second
	defaultImageFallbackBudget  = 90 * time.Second
	ima2ImagePrimaryTimeout     = 0
	ima2ImageFallbackBudget     = 45 * time.Second
	cliproxyImagePrimaryTimeout = 0
	cliproxyImageFallbackBudget = 45 * time.Second
)

var defaultImageBackends = []string{
	config.ImageBackendCLIProxy,
	config.ImageBackendGeminiAPI,
	config.ImageBackendGeminiVertex,
}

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

	creators := buildConfiguredImageCreators(ctx, in, cliProxyClient)

	primaryTimeout, minFallback := imageCreatorTimeouts(creators)

	promptPreparationClient := buildImagePromptPreparationClient(in, cliProxyClient)

	creators = wrapPreparedImageCreators(creators, promptPreparationClient, in.PromptStore, in.Logger)
	runtime.ImageCreator = chainImageCreators(creators, primaryTimeout, minFallback, in.Logger)

	enforcer, err := buildQuotaEnforcer(ctx, in)
	if err != nil {
		return imageRuntime{}, fmt.Errorf("build quota enforcer: %w", err)
	}

	runtime.QuotaEnforcer = enforcer

	if in.ValkeyClient != nil {
		runtime.PendingStore = bot.NewValkeyPendingImageStore(in.ValkeyClient, 0, in.Logger)
		runtime.ObservedStore = bot.NewValkeyObservedImageStore(in.ValkeyClient, 0, in.Logger)
		runtime.DrawStateStore = bot.NewValkeyDrawStateStore(in.ValkeyClient, 0, in.Logger)
		runtime.UserLocker = bot.NewValkeyUserLocker(in.ValkeyClient)
	}

	return runtime, nil
}

func buildConfiguredImageCreators(ctx context.Context, in *botBuildInput, cliProxyClient *cliproxy.Client) []imageCreatorIface {
	backends := imageBackendsOrDefault(in.Cfg.ImageBackends)
	creators := make([]imageCreatorIface, 0, len(backends))

	for _, backend := range backends {
		if creator := buildConfiguredImageCreator(ctx, in, cliProxyClient, backend); creator != nil {
			creators = append(creators, creator)
		}
	}

	return creators
}

func buildConfiguredImageCreator(
	ctx context.Context,
	in *botBuildInput,
	cliProxyClient *cliproxy.Client,
	backend string,
) imageCreatorIface {
	switch strings.ToLower(strings.TrimSpace(backend)) {
	case config.ImageBackendIMA2:
		return buildIMA2ImageCreator(in)
	case config.ImageBackendCLIProxy:
		return buildCLIProxyImageCreator(cliProxyClient)
	case config.ImageBackendGeminiAPI:
		return buildGeminiAPIKeyImageCreator(ctx, in)
	case config.ImageBackendGeminiVertex:
		return buildGeminiVertexImageCreator(ctx, in)
	default:
		return nil
	}
}

func imageBackendsOrDefault(backends []string) []string {
	if len(backends) == 0 {
		return defaultImageBackends
	}

	return backends
}

func buildIMA2ImageCreator(in *botBuildInput) imageCreatorIface {
	if in.Cfg.IMA2ServerURL == "" {
		return nil
	}

	return &ima2ImageCreatorAdapter{
		client: ima2.NewClient(ima2.Config{
			ServerURL: in.Cfg.IMA2ServerURL,
			ImageSize: in.Cfg.IMA2ImageSize,
		}),
	}
}

func buildCLIProxyImageCreator(cliProxyClient *cliproxy.Client) imageCreatorIface {
	if cliProxyClient == nil || !cliProxyClient.SupportsImageGeneration() {
		return nil
	}

	return &cliproxyImageCreatorAdapter{
		client: cliProxyClient,
	}
}

func buildGeminiAPIKeyImageCreator(ctx context.Context, in *botBuildInput) imageCreatorIface {
	if in.Cfg.GeminiImageAPIKey == "" || in.Cfg.GeminiImageGenModel == "" {
		return nil
	}

	apiKeyModels, err := gemini.NewAPIKeyModelAPI(ctx, in.Cfg.GeminiImageAPIKey, in.Cfg.GeminiTimeout, in.Logger)
	if err != nil {
		in.Logger.Warn("image_api_key_client_init_failed_skipping_primary", slog.Any("error", err))

		return nil
	}

	apiKeyClient := gemini.NewImageOnlyClient(apiKeyModels, in.Cfg.GeminiImageGenModel, in.Logger)

	return &geminiImageCreatorAdapter{client: apiKeyClient}
}

func buildGeminiVertexImageCreator(ctx context.Context, in *botBuildInput) imageCreatorIface {
	if in.Cfg.GCPProject == "" || in.Cfg.GeminiImageFallbackModel == "" {
		return nil
	}

	fallbackImageModels, err := gemini.NewImageModelAPI(ctx, in.Cfg.GCPProject, in.Cfg.GCPImageLocation, in.Cfg.GeminiTimeout, in.Logger)
	if err != nil {
		in.Logger.Warn("fallback_image_client_init_failed", slog.Any("error", err))

		return nil
	}

	fallbackClient := gemini.NewImageOnlyClient(fallbackImageModels, in.Cfg.GeminiImageFallbackModel, in.Logger)

	return &geminiImageCreatorAdapter{client: fallbackClient}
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

func buildImagePromptPreparationClient(in *botBuildInput, fallback *cliproxy.Client) *cliproxy.Client {
	if fallback == nil || in == nil || in.Cfg == nil {
		return fallback
	}

	return cliproxy.NewClient(
		in.Cfg.CLIProxyBaseURL,
		in.Cfg.CLIProxyAPIKey,
		in.Cfg.CLIProxyModel,
		in.Cfg.CLIProxyReasoningEffort,
		in.Cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Logger:                in.Logger,
			DisableRequestTimeout: true,
			DialTimeout:           in.Cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: in.Cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       in.Cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          in.Cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   in.Cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        in.Cfg.CLIProxyBreakerEnabled,
			BreakerInterval:       in.Cfg.CLIProxyBreakerInterval,
			BreakerOpenTimeout:    in.Cfg.CLIProxyBreakerOpenTimeout,
			BreakerFailureCount:   in.Cfg.CLIProxyBreakerFailureCount,
			BreakerHalfOpenMax:    in.Cfg.CLIProxyBreakerHalfOpenMax,
			Provider:              in.Cfg.CLIProxyProvider,
		},
	)
}

func wrapPreparedImageCreators(creators []imageCreatorIface, cliProxyClient *cliproxy.Client, prompts *prompt.Store, logger *slog.Logger) []imageCreatorIface {
	if len(creators) == 0 || cliProxyClient == nil {
		return creators
	}

	wrapped := make([]imageCreatorIface, 0, len(creators))

	for i := 0; i < len(creators); {
		if isIMA2ImageCreator(creators[i]) {
			wrapped = append(wrapped, creators[i])
			i++

			continue
		}

		end := i + 1
		for end < len(creators) && !isIMA2ImageCreator(creators[end]) {
			end++
		}

		segment := creators[i:end]
		segmentPrimaryTimeout, segmentMinFallback := imageCreatorTimeouts(segment)
		segmentCreator := chainImageCreators(segment, segmentPrimaryTimeout, segmentMinFallback, logger)

		wrapped = append(wrapped, wrapPreparedImageCreator(segmentCreator, cliProxyClient, prompts, logger))
		i = end
	}

	return wrapped
}

func isIMA2ImageCreator(creator imageCreatorIface) bool {
	_, ok := creator.(*ima2ImageCreatorAdapter)

	return ok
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

	if _, ok := creators[0].(*ima2ImageCreatorAdapter); ok {
		return ima2ImagePrimaryTimeout, ima2ImageFallbackBudget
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
