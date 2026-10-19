package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/stock"
	"github.com/kapu/chat-bot-go-kakao/internal/claude"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/userprefs"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

type chatGenerator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

func buildBoundaryClients(ctx context.Context, in *botBuildInput) (boundaryClients, error) {
	guard, err := buildPromptGuard(in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build prompt guard: %w", err)
	}

	cliProxyClient := buildCLIProxyClient(in)
	if presetErr := cliProxyClient.ResponsesPresetErr(); presetErr != nil {
		return boundaryClients{}, fmt.Errorf("build cliproxy client: %w", presetErr)
	}

	generator, err := buildChatGenerator(ctx, in, cliProxyClient)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build chat generator: %w", err)
	}

	webSearch, err := buildWebSearch(in, cliProxyClient)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build web search: %w", err)
	}

	stockCards, err := buildStockCardGenerator(in.Cfg)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build stock cards: %w", err)
	}

	irisClient, err := buildIrisClient(ctx, in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build iris client: %w", err)
	}

	contextClient := botMemoryContextContract(userprefs.NewStore(in.MetadataPool))

	return boundaryClients{
		Guard:             guard,
		CLIProxyClient:    cliProxyClient,
		Generator:         generator,
		NativeWebSearch:   webSearch.native,
		WebSearchGrounder: webSearch.grounder,
		IrisClient:        irisClient,
		ContextClient:     contextClient,
		HangangReporter:   buildHangangReporter(in),
		StockCards:        stockCards,
	}, nil
}

func buildStockCardGenerator(cfg *config.Config) (*stock.CardGenerator, error) {
	if cfg == nil || !cfg.TossInvestEnabled {
		return nil, nil //nolint:nilnil // 비활성 기능은 주입할 client가 없는 정상 상태입니다.
	}

	client, err := tossinvest.NewClient(cfg.TossInvestClientID, cfg.TossInvestClientSecret, nil)
	if err != nil {
		return nil, fmt.Errorf("create Toss Invest client: %w", err)
	}

	resolver, err := stock.NewResolver(client, nil)
	if err != nil {
		return nil, fmt.Errorf("create stock resolver: %w", err)
	}

	builder, err := stock.NewSnapshotBuilder(resolver, client)
	if err != nil {
		return nil, fmt.Errorf("create stock snapshot builder: %w", err)
	}

	renderer, err := stock.NewRenderer()
	if err != nil {
		return nil, fmt.Errorf("create stock renderer: %w", err)
	}

	generator, err := stock.NewCardGenerator(builder, renderer)
	if err != nil {
		return nil, fmt.Errorf("create stock card generator: %w", err)
	}

	return generator, nil
}

type vertexGeneratorFactory func(context.Context, vertexai.Config) (chatGenerator, error)

func buildChatGenerator(ctx context.Context, in *botBuildInput, cliProxyClient *cliproxy.Client) (chatGenerator, error) {
	generator, err := buildChatGeneratorWithVertexFactory(ctx, in, cliProxyClient, func(ctx context.Context, cfg vertexai.Config) (chatGenerator, error) {
		return vertexai.NewClient(ctx, cfg)
	})
	if err != nil {
		return nil, fmt.Errorf("select chat generator: %w", err)
	}

	return generator, nil
}

func buildChatGeneratorWithVertexFactory(
	ctx context.Context,
	in *botBuildInput,
	cliProxyClient *cliproxy.Client,
	vertexFactory vertexGeneratorFactory,
) (chatGenerator, error) {
	provider := strings.ToLower(strings.TrimSpace(in.Cfg.ChatProvider))
	if provider == "" {
		provider = config.ChatProviderCLIProxy
	}

	switch provider {
	case config.ChatProviderCLIProxy:
		if cliProxyClient == nil {
			return nil, errors.New("cliproxy chat client is required")
		}

		return cliProxyClient, nil
	case config.ChatProviderVertex:
		if vertexFactory == nil {
			return nil, errors.New("vertex ai client factory is required")
		}

		generator, err := vertexFactory(ctx, vertexai.Config{
			Project:       in.Cfg.VertexProject,
			Location:      in.Cfg.VertexLocation,
			Model:         in.Cfg.CLIProxyModel,
			Temperature:   in.Cfg.CLIProxyTemperature,
			ThinkingLevel: in.Cfg.VertexThinkingLevel,
			Recorder:      in.Analytics,
		})
		if err != nil {
			return nil, fmt.Errorf("create native vertex ai generator: %w", err)
		}

		return generator, nil
	case config.ChatProviderAnthropic:
		generator, err := claude.NewClient(claude.Config{
			Recorder:    in.Analytics,
			Logger:      in.Logger,
			APIKey:      in.Cfg.AnthropicAPIKey,
			WorkspaceID: in.Cfg.AnthropicWorkspaceID,
			Model:       in.Cfg.CLIProxyModel,
			Effort:      in.Cfg.AnthropicEffort,
		})
		if err != nil {
			return nil, fmt.Errorf("create claude generator: %w", err)
		}

		return generator, nil
	case config.ChatProviderGemini:
		generator, err := vertexai.NewGeminiAPIClient(ctx, vertexai.GeminiAPIConfig{
			Recorder:      in.Analytics,
			APIKey:        in.Cfg.GeminiAPIKey,
			Model:         in.Cfg.CLIProxyModel,
			Temperature:   in.Cfg.CLIProxyTemperature,
			ThinkingLevel: in.Cfg.GeminiThinkingLevel,
		})
		if err != nil {
			return nil, fmt.Errorf("create gemini api generator: %w", err)
		}

		return generator, nil
	default:
		return nil, fmt.Errorf("unsupported chat provider %q", provider)
	}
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
		Recorder:              in.Analytics,
		Logger:                in.Logger,
		Timeout:               cliProxyRequestTimeout(in.Cfg.CLIProxyTimeout, in.Cfg.ImageVisionTimeout, in.Cfg.CLIProxyStreamTimeout),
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

func buildIrisClient(ctx context.Context, in *botBuildInput) (*iris.APIClient, error) {
	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	configOptions, err := irisClientOptionsFromConfig(
		ctx,
		in.Cfg,
		in.Logger,
		iris.WithReplyRetry(1),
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

// cliProxyRequestTimeout은 SSE 본문 수신까지 포함한 요청 전체 상한이다. !질문 생성도 같은 클라이언트를 쓰므로
// CLIPROXY_STREAM_TIMEOUT보다 짧으면 호출자 deadline보다 먼저 답변이 끊긴다.
func cliProxyRequestTimeout(textTimeout, imageTimeout, streamTimeout time.Duration) time.Duration {
	return max(textTimeout, imageTimeout, streamTimeout)
}

func buildHangangReporter(in *botBuildInput) *hangang.Reporter {
	commentPicker, err := hangang.NewCommentPickerFromPath(in.Cfg.HangangCommentsPath)
	if err != nil {
		in.Logger.Warn("hangang_comments_load_failed_feature_disabled", slog.Any("error", err))

		return nil
	}

	hangangClient := hangang.NewClient(
		in.Cfg.HangangAPIURL,
		&hangang.ClientOptions{Timeout: in.Cfg.HangangAPITimeout},
	)

	return hangang.NewReporter(hangangClient, commentPicker)
}
