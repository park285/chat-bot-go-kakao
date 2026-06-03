package app

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

func buildBoundaryClients(ctx context.Context, in *botBuildInput) (boundaryClients, error) {
	guard, err := security.NewGuard(security.Config{
		Enabled:      in.Cfg.GuardEnabled,
		Threshold:    in.Cfg.GuardThreshold,
		RulepacksDir: in.Cfg.GuardRulepacksDir,
		CacheMaxSize: in.Cfg.GuardCacheSize,
		CacheTTL:     in.Cfg.GuardCacheTTL,
		OnReview: func(security.Evaluation) {
			if in.Metrics != nil {
				in.Metrics.ObserveGuardReview()
			}
		},
	}, in.Logger)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("create guard: %w", err)
	}

	cliProxyClient := buildCLIProxyClient(in)

	generator := chatGenerator(cliProxyClient)

	if strings.TrimSpace(in.Cfg.FallbackChatModel) != "" {
		generator = &fallbackChatGenerator{
			primary:  cliProxyClient,
			fallback: buildFallbackCLIProxyClient(in),
			logger:   in.Logger,
		}
	}

	irisClient, err := buildIrisClient(in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build iris client: %w", err)
	}

	agentStore := agentmemory.NewStore(in.MetadataPool)
	contextClient := botMemoryContextContract(&botMemoryContextClient{
		store:    agentStore,
		limit:    configuredMemoryContextLimit(in),
		disabled: !in.Cfg.LongTermMemoryEnabled,
	})
	publisher := interface {
		Publish(context.Context, *memcapture.CaptureRequest) error
	}(disabledCapturePublisher{})

	if in.Cfg.LongTermMemoryEnabled {
		extractor, extractorErr := buildAgentMemoryExtractor(ctx, in)
		if extractorErr != nil {
			return boundaryClients{}, fmt.Errorf("build agent memory extractor: %w", extractorErr)
		}

		publisher = &agentMemoryCapturePublisher{
			store:     agentStore,
			extractor: extractor,
			validator: guard,
			logger:    in.Logger,
		}
	}

	return boundaryClients{
		Guard:           guard,
		CLIProxyClient:  cliProxyClient,
		Generator:       generator,
		IrisClient:      irisClient,
		Publisher:       publisher,
		ContextClient:   contextClient,
		HangangReporter: buildHangangReporter(in),
	}, nil
}

func configuredMemoryContextLimit(in *botBuildInput) int {
	if in == nil || in.Cfg == nil {
		return defaultMemoryContextLimit
	}

	if in.Cfg.MemoryContextLimit > 0 {
		return in.Cfg.MemoryContextLimit
	}

	if in.Cfg.MemoryTopK > 0 {
		return in.Cfg.MemoryTopK
	}

	return defaultMemoryContextLimit
}

func buildAgentMemoryExtractor(ctx context.Context, in *botBuildInput) (memoryExtractor, error) {
	promptStore := in.PromptStore
	if promptStore == nil {
		var err error

		promptStore, err = prompt.NewStoreFromPath(in.Cfg.PromptsPath)
		if err != nil {
			return nil, fmt.Errorf("load memory prompts: %w", err)
		}
	}

	if err := promptStore.RequireStatic("memory.extract.system"); err != nil {
		return nil, fmt.Errorf("require memory extract system prompt: %w", err)
	}

	if err := promptStore.Require("memory.extract.user"); err != nil {
		return nil, fmt.Errorf("require memory extract user prompt: %w", err)
	}

	if strings.TrimSpace(in.Cfg.GCPProject) == "" {
		apiKeyAPI, err := gemini.NewAPIKeyModelAPI(ctx, in.Cfg.GeminiAPIKey, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			return nil, fmt.Errorf("create gemini api-key model api: %w", err)
		}

		return geminiMemoryExtractor{
			client: gemini.NewIndexOnlyClient(apiKeyAPI, in.Cfg.GeminiIndexModel, in.Cfg.GeminiTimeout, promptStore, in.Logger),
		}, nil
	}

	var opts []gemini.ClientOption

	if in.Cfg.GCPIndexLocation != "" && in.Cfg.GCPIndexLocation != in.Cfg.GCPLocation {
		indexAPI, err := gemini.NewIndexModelAPI(ctx, in.Cfg.GCPProject, in.Cfg.GCPIndexLocation, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			return nil, fmt.Errorf("create gemini index model api: %w", err)
		}

		opts = append(opts, gemini.WithIndexModels(indexAPI))
	}

	if in.Cfg.GeminiAPIKey != "" {
		apiKeyAPI, err := gemini.NewAPIKeyModelAPI(ctx, in.Cfg.GeminiAPIKey, in.Cfg.GeminiTimeout, in.Logger)
		if err != nil {
			return nil, fmt.Errorf("create gemini api-key model api: %w", err)
		}

		opts = append(opts, gemini.WithIndexModels(apiKeyAPI))
	}

	geminiClient, err := gemini.NewClient(ctx, in.Cfg.GCPProject, in.Cfg.GCPLocation, in.Cfg.GeminiIndexModel, "", "", in.Cfg.GeminiTimeout, promptStore, in.Logger, opts...)
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return geminiMemoryExtractor{client: geminiClient}, nil
}

func buildCLIProxyClient(in *botBuildInput) *cliproxy.Client {
	return cliproxy.NewClient(
		in.Cfg.CLIProxyBaseURL,
		in.Cfg.CLIProxyAPIKey,
		in.Cfg.CLIProxyModel,
		in.Cfg.CLIProxyReasoningEffort,
		in.Cfg.CLIProxyTemperature,
		cliProxyClientOptions(in, in.Cfg.CLIProxyProvider),
	)
}

func buildFallbackCLIProxyClient(in *botBuildInput) *cliproxy.Client {
	return cliproxy.NewClient(
		in.Cfg.CLIProxyBaseURL,
		in.Cfg.CLIProxyAPIKey,
		in.Cfg.FallbackChatModel,
		"",
		in.Cfg.CLIProxyTemperature,
		cliProxyClientOptions(in, in.Cfg.FallbackChatProvider),
	)
}

func cliProxyClientOptions(in *botBuildInput, provider string) *cliproxy.ClientOptions {
	return &cliproxy.ClientOptions{
		Logger:                in.Logger,
		Timeout:               cliProxyRequestTimeout(in.Cfg.CLIProxyTimeout, in.Cfg.ImageVisionTimeout),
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
		Provider:              provider,
	}
}

func buildIrisClient(in *botBuildInput) (*iris.H2CClient, error) {
	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	irisClient, err := iris.NewClient(
		iris.WithBaseURL(baseURL),
		iris.WithBotToken(botToken),
		iris.WithLogger(in.Logger),
		iris.WithTransport(in.Cfg.IrisTransport),
		iris.WithH3CACertFile(in.Cfg.IrisH3CACertFile),
		iris.WithH3ServerName(in.Cfg.IrisH3ServerName),
		iris.WithTimeout(in.Cfg.IrisClientTimeout),
		iris.WithDialTimeout(in.Cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(in.Cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(in.Cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(in.Cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(in.Cfg.IrisMaxIdleConnsPerHost),
		iris.WithHMACSecret(botToken),
		iris.WithReplyRetry(3),
	)
	if err != nil {
		return nil, fmt.Errorf("create iris client: %w", err)
	}

	return irisClient, nil
}

func cliProxyRequestTimeout(textTimeout, imageTimeout time.Duration) time.Duration {
	if imageTimeout > textTimeout {
		return imageTimeout
	}

	return textTimeout
}

func buildHangangReporter(in *botBuildInput) *hangang.Reporter {
	commentPicker, err := hangang.NewCommentPickerFromPath(in.Cfg.HangangCommentsPath)
	if err != nil {
		in.Logger.Warn("hangang_comments_load_failed_feature_disabled", slog.Any("error", err))

		return nil
	}

	hangangClient := hangang.NewClient(
		"https://api.hangang.life/",
		"https://api.ivl.is/hangangtemp",
		&hangang.ClientOptions{Timeout: in.Cfg.HangangAPITimeout},
	)

	return hangang.NewReporter(hangangClient, commentPicker)
}
