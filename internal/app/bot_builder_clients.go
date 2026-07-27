package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/userprefs"
)

func buildBoundaryClients(ctx context.Context, in *botBuildInput) (boundaryClients, error) {
	guard, err := buildPromptGuard(in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build prompt guard: %w", err)
	}

	cliProxyClient := buildCLIProxyClient(in)

	webSearch, err := buildNativeWebSearch(in, cliProxyClient)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build native web search: %w", err)
	}

	generator := chatGenerator(cliProxyClient)

	if strings.TrimSpace(in.Cfg.FallbackChatModel) != "" {
		generator = &fallbackChatGenerator{
			primary:  cliProxyClient,
			fallback: buildFallbackCLIProxyClient(in),
			logger:   in.Logger,
		}
	}

	irisClient, err := buildIrisClient(ctx, in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build iris client: %w", err)
	}

	contextClient := botMemoryContextContract(userprefs.NewStore(in.MetadataPool))

	return boundaryClients{
		Guard:           guard,
		CLIProxyClient:  cliProxyClient,
		Generator:       generator,
		NativeWebSearch: webSearch.native,
		IrisClient:      irisClient,
		ContextClient:   contextClient,
		HangangReporter: buildHangangReporter(in),
	}, nil
}

func buildPromptGuard(in *botBuildInput) (*promptguard.Guard, error) {
	guard, err := promptguard.NewGuard(promptguard.Config{
		Enabled:             in.Cfg.GuardEnabled,
		RulepacksDir:        in.Cfg.GuardRulepacksDir,
		UseEmbeddedDefaults: true,
		CacheMaxSize:        in.Cfg.GuardCacheSize,
		CacheTTL:            in.Cfg.GuardCacheTTL,
		OnEvaluation: func(event promptguard.EvaluationEvent) {
			if in.Metrics != nil {
				if event.Decision == promptguard.DecisionReview {
					in.Metrics.ObserveGuardReview()
				}

				in.Metrics.ObserveGuardEvaluation(event)
			}
		},
	}, in.Logger)
	if err != nil {
		return nil, fmt.Errorf("create guard: %w", err)
	}

	if in.Cfg.GuardEnabled {
		digest := guard.PolicyDigest()
		if digest == "" {
			return nil, errors.New("create guard: empty effective policy digest")
		}

		if in.Logger != nil {
			in.Logger.Info("prompt_guard_policy_loaded", slog.String("policy_digest", digest))
		}
	}

	return guard, nil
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

func buildCLIProxyImageGroundingClient(in *botBuildInput) *cliproxy.Client {
	options := cliProxyClientOptions(in, in.Cfg.CLIProxyProvider)

	options.Timeout = in.Cfg.ImageGroundingTimeout
	options.ResponseHeaderTimeout = in.Cfg.ImageGroundingHeaderTimeout

	return cliproxy.NewClient(
		in.Cfg.CLIProxyBaseURL,
		in.Cfg.CLIProxyAPIKey,
		in.Cfg.ImageGenerationModel,
		in.Cfg.CLIProxyReasoningEffort,
		in.Cfg.CLIProxyTemperature,
		options,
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

func buildIrisClient(ctx context.Context, in *botBuildInput) (*iris.H2CClient, error) {
	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	configOptions, err := irisClientOptionsFromConfig(
		ctx,
		in.Cfg,
		in.Logger,
		botToken,
		iris.WithReplyRetry(3),
	)
	if err != nil {
		return nil, fmt.Errorf("build iris client options: %w", err)
	}

	options := append([]iris.ClientOption{
		iris.WithBaseURL(baseURL),
		iris.WithBotToken(botToken),
	}, configOptions...)

	irisClient, err := iris.NewClient(options...)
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
		in.Cfg.HangangAPIURL,
		in.Cfg.HangangFallbackURL,
		&hangang.ClientOptions{Timeout: in.Cfg.HangangAPITimeout},
	)

	return hangang.NewReporter(hangangClient, commentPicker)
}
