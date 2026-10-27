package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v4/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/stock"
	"github.com/kapu/chat-bot-go-kakao/internal/claude"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/userprefs"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

type chatGenerator interface {
	Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error)
}

func buildBoundaryClients(ctx context.Context, in *botBuildInput) (boundaryClients, error) {
	guard, err := buildPromptGuard(in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build prompt guard: %w", err)
	}

	var openAIClient *openaicompat.Client

	if in.Cfg.ChatProvider == config.ChatProviderOpenAI || in.Cfg.ChatProvider == "" || in.Cfg.DrawEnabled {
		client, err := buildOpenAIClient(in)
		if err != nil {
			return boundaryClients{}, fmt.Errorf("build OpenAI client: %w", err)
		}

		openAIClient = client
	}

	generator, err := buildChatGenerator(ctx, in, openAIClient)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build chat generator: %w", err)
	}

	webSearch, err := buildWebSearch(in, openAIClient)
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

	hangangReporter, err := buildHangangReporter(in)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("build hangang reporter: %w", err)
	}

	contextClient := botMemoryContextContract(userprefs.NewStore(in.MetadataPool))

	return boundaryClients{
		Guard:             guard,
		OpenAIClient:      openAIClient,
		Generator:         generator,
		NativeWebSearch:   webSearch.native,
		WebSearchGrounder: webSearch.grounder,
		IrisClient:        irisClient,
		ContextClient:     contextClient,
		HangangReporter:   hangangReporter,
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

func buildChatGenerator(ctx context.Context, in *botBuildInput, openAIClient *openaicompat.Client) (chatGenerator, error) {
	generator, err := buildChatGeneratorWithVertexFactory(ctx, in, openAIClient, func(ctx context.Context, cfg vertexai.Config) (chatGenerator, error) {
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
	openAIClient *openaicompat.Client,
	vertexFactory vertexGeneratorFactory,
) (chatGenerator, error) {
	provider := strings.ToLower(strings.TrimSpace(in.Cfg.ChatProvider))
	if provider == "" {
		provider = config.ChatProviderOpenAI
	}

	switch provider {
	case config.ChatProviderOpenAI:
		if openAIClient == nil {
			return nil, errors.New("OpenAI chat client is required")
		}

		return openAIClient, nil
	case config.ChatProviderDeepSeek:
		client, err := openaicompat.NewClient(
			openaicompat.DeepSeekBaseURL,
			in.Cfg.DeepSeekAPIKey,
			in.Cfg.ChatModel,
			in.Cfg.ChatReasoningEffort,
			directAIClientOptions(in, "deepseek_chat_completions"),
		)
		if err != nil {
			return nil, fmt.Errorf("create DeepSeek chat client: %w", err)
		}

		return client, nil
	case config.ChatProviderVertex:
		if vertexFactory == nil {
			return nil, errors.New("vertex ai client factory is required")
		}

		generator, err := vertexFactory(ctx, vertexai.Config{
			Project:       in.Cfg.VertexProject,
			Location:      in.Cfg.VertexLocation,
			Model:         in.Cfg.ChatModel,
			ThinkingLevel: in.Cfg.VertexThinkingLevel,
			Recorder:      in.Analytics,
		})
		if err != nil {
			return nil, fmt.Errorf("create native vertex ai generator: %w", err)
		}

		return generator, nil
	case config.ChatProviderAnthropic:
		return buildClaudeGenerator(in)
	case config.ChatProviderGemini:
		return buildGeminiGenerator(ctx, in)
	default:
		return nil, fmt.Errorf("unsupported chat provider %q", provider)
	}
}

func buildClaudeGenerator(in *botBuildInput) (chatGenerator, error) {
	generator, err := claude.NewClient(claude.Config{
		Recorder:    in.Analytics,
		Logger:      in.Logger,
		APIKey:      in.Cfg.AnthropicAPIKey,
		WorkspaceID: in.Cfg.AnthropicWorkspaceID,
		Model:       in.Cfg.ChatModel,
		Effort:      in.Cfg.AnthropicEffort,
	})
	if err != nil {
		return nil, fmt.Errorf("create claude generator: %w", err)
	}

	return generator, nil
}

func buildGeminiGenerator(ctx context.Context, in *botBuildInput) (chatGenerator, error) {
	generator, err := vertexai.NewGeminiAPIClient(ctx, vertexai.GeminiAPIConfig{
		Recorder:      in.Analytics,
		APIKey:        in.Cfg.GeminiAPIKey,
		Model:         in.Cfg.ChatModel,
		ThinkingLevel: in.Cfg.GeminiThinkingLevel,
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini api generator: %w", err)
	}

	return generator, nil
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

func buildOpenAIClient(in *botBuildInput) (*openaicompat.Client, error) {
	model := in.Cfg.ImageGenerationModel
	if in.Cfg.ChatProvider == config.ChatProviderOpenAI || in.Cfg.ChatProvider == "" {
		model = in.Cfg.ChatModel
	}

	client, err := openaicompat.NewClient(
		openaicompat.OpenAIBaseURL,
		in.Cfg.OpenAIAPIKey,
		model,
		in.Cfg.ChatReasoningEffort,
		directAIClientOptions(in, "openai_responses"),
	)
	if err != nil {
		return nil, fmt.Errorf("create OpenAI client: %w", err)
	}

	return client, nil
}

func buildOpenAIImageGroundingClient(in *botBuildInput) (*openaicompat.Client, error) {
	options := directAIClientOptions(in, "openai_responses")

	options.Timeout = in.Cfg.ImageGroundingTimeout
	options.ResponseHeaderTimeout = in.Cfg.ImageGroundingHeaderTimeout

	client, err := openaicompat.NewClient(
		openaicompat.OpenAIBaseURL,
		in.Cfg.OpenAIAPIKey,
		in.Cfg.ImageGenerationModel,
		in.Cfg.ChatReasoningEffort,
		options,
	)
	if err != nil {
		return nil, fmt.Errorf("create OpenAI image grounding client: %w", err)
	}

	return client, nil
}

func directAIClientOptions(in *botBuildInput, provider string) *openaicompat.ClientOptions {
	return &openaicompat.ClientOptions{
		Recorder:              in.Analytics,
		Logger:                in.Logger,
		Timeout:               aiRequestTimeout(in.Cfg.AITimeout, in.Cfg.ImageVisionTimeout, in.Cfg.AIStreamTimeout),
		DialTimeout:           in.Cfg.AIDialTimeout,
		ResponseHeaderTimeout: in.Cfg.AIResponseHeaderTimeout,
		IdleConnTimeout:       in.Cfg.AIIdleConnTimeout,
		MaxIdleConns:          in.Cfg.AIMaxIdleConns,
		MaxIdleConnsPerHost:   in.Cfg.AIMaxIdleConnsPerHost,
		BreakerEnabled:        in.Cfg.AIBreakerEnabled,
		BreakerInterval:       in.Cfg.AIBreakerInterval,
		BreakerOpenTimeout:    in.Cfg.AIBreakerOpenTimeout,
		BreakerFailureCount:   in.Cfg.AIBreakerFailureCount,
		BreakerHalfOpenMax:    in.Cfg.AIBreakerHalfOpenMax,
		Provider:              provider,
	}
}

// irisReplyRetryAttempts는 SDK의 /reply 시도 수다. 재시도는 reply outbox와 irisreply sender가 소유하므로 SDK는 한 번만 보낸다.
const irisReplyRetryAttempts = 1

func buildIrisClient(ctx context.Context, in *botBuildInput) (*iris.APIClient, error) {
	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	configOptions, err := irisClientOptionsFromConfig(
		ctx,
		in.Cfg,
		in.Logger,
		iris.WithReplyRetry(irisReplyRetryAttempts),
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

// aiRequestTimeout은 SSE 본문 수신까지 포함한 요청 전체 상한이다. !질문 생성도 같은 클라이언트를 쓰므로
// AI_STREAM_TIMEOUT보다 짧으면 호출자 deadline보다 먼저 답변이 끊긴다.
func aiRequestTimeout(textTimeout, imageTimeout, streamTimeout time.Duration) time.Duration {
	return max(textTimeout, imageTimeout, streamTimeout)
}

// buildHangangReporter는 이미지에 포함된 필수 코멘트 자산을 읽는다. 읽지 못하면 기능을 끄지 않고 기동을 거절한다.
func buildHangangReporter(in *botBuildInput) (*hangang.Reporter, error) {
	commentPicker, err := hangang.NewCommentPickerFromPath(in.Cfg.HangangCommentsPath)
	if err != nil {
		return nil, fmt.Errorf("load hangang comments: %w", err)
	}

	hangangClient := hangang.NewClient(
		in.Cfg.HangangAPIURL,
		&hangang.ClientOptions{Timeout: in.Cfg.HangangAPITimeout},
	)

	return hangang.NewReporter(hangangClient, commentPicker), nil
}
