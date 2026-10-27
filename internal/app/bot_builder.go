package app

import (
	"context"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func buildBotRuntime(ctx context.Context, in *botBuildInput) (result builtBotRuntime, resultErr error) {
	if in.QuotaPool != nil {
		in.Analytics = analytics.NewRepository(in.QuotaPool, in.Logger)
		result.Analytics = in.Analytics

		if err := in.Analytics.Start(); err != nil {
			return result, fmt.Errorf("start analytics: %w", err)
		}
	}

	clients, err := buildBoundaryClients(ctx, in)
	if err != nil {
		return result, fmt.Errorf("build boundary clients: %w", err)
	}

	result.IrisClient = clients.IrisClient

	replies, err := buildReplyRuntime(in, clients.IrisClient)
	if err != nil {
		return result, fmt.Errorf("build reply runtime: %w", err)
	}

	var creator draw.ImageCreator

	if in.Cfg.DrawEnabled {
		creator, err = buildOpenAIImageCreator(in, clients.OpenAIClient)
		if err != nil {
			return result, fmt.Errorf("build image creator: %w", err)
		}
	}

	images, err := buildImageRuntime(ctx, in, creator)
	if err != nil {
		return result, fmt.Errorf("build image runtime: %w", err)
	}

	adminRuntime := buildAdminRuntime(in, clients.IrisClient)

	service, err := buildBotCore(ctx, in, &botCoreDeps{
		Boundary: clients,
		Reply:    replies,
		Image:    images,
		Admin:    adminRuntime,
	})
	if err != nil {
		return result, fmt.Errorf("build bot core: %w", err)
	}

	return builtBotRuntime{
		Analytics:  in.Analytics,
		Handler:    bot.NewKakaoFeedEventHandler(in.Logger, in.Metrics, bot.NewIrisMessageHandler(service)),
		Service:    service,
		IrisClient: clients.IrisClient,
	}, nil
}

func buildBotCore(ctx context.Context, in *botBuildInput, deps *botCoreDeps) (*bot.Service, error) {
	// 질문 답변과 memoryv2 patch에 필요한 structured output을 지원하지 않으면 기동을 거절한다.
	if err := requireStructuredOutputProvider(deps.Boundary.Generator); err != nil {
		return nil, fmt.Errorf("chat provider %q model %q: %w", in.Cfg.ChatProvider, in.Cfg.ChatModel, err)
	}

	soRuntime, err := buildStructuredOutputRuntime(in.Cfg)
	if err != nil {
		return nil, fmt.Errorf("build structured output runtime: %w", err)
	}

	if in.SessionStore != nil {
		if configureErr := in.SessionStore.ConfigureMemoryV2(session.MemoryV2Options{
			PatchClient:                   deps.Boundary.Generator,
			PatchModel:                    in.Cfg.ChatModel,
			DefaultModel:                  in.Cfg.ChatModel,
			PatchTimeout:                  in.Cfg.AITimeout,
			CompactTimeout:                in.Cfg.CompactionJobTimeout,
			CompactionWorkers:             in.Cfg.CompactionWorkers,
			CompactionQueueSize:           in.Cfg.CompactionQueueSize,
			CompactionMaxQueueAge:         in.Cfg.CompactionMaxQueueAge,
			CompactionCleanupTimeout:      in.Cfg.CompactionCleanupTimeout,
			CompactionFinalizeConcurrency: in.Cfg.CompactionFinalizeConcurrency,
			CompactionFinalizeCapacity:    in.Cfg.CompactionFinalizeCapacity,
			Logger:                        in.Logger,
			Guard:                         deps.Boundary.Guard,
			ModelContextWindows:           in.Cfg.AIModelContextWindows,
			ModelContextWindowFallback:    in.Cfg.AIModelContextWindowFallback,
		}); configureErr != nil {
			return nil, fmt.Errorf("configure session compaction worker: %w", configureErr)
		}
	}

	service, err := bot.NewService( //nolint:contextcheck // 사용량 정리는 Service 수명 주기 context를 소유하고 CloseContext에서 종료한다.
		in.SessionStore,
		deps.Boundary.ContextClient,
		deps.Boundary.Generator,
		deps.Reply.ReplySender,
		deps.Boundary.Guard,
		in.MsgProvider,
		in.PromptStore,
		in.Metrics,
		buildBotOptions(ctx, in, deps, soRuntime),
		in.Logger,
	)
	if err != nil {
		return nil, fmt.Errorf("create bot service: %w", err)
	}

	return service, nil
}

var errStructuredOutputsUnsupported = errors.New("chat generator does not support structured outputs")

func requireStructuredOutputProvider(generator chatGenerator) error {
	capability, ok := generator.(interface{ SupportsStructuredOutputs() bool })
	if !ok || !capability.SupportsStructuredOutputs() {
		return errStructuredOutputsUnsupported
	}

	return nil
}

type structuredOutputRuntime struct {
	botSchema map[string]any
	renderer  *botresponse.Renderer
}

func buildStructuredOutputRuntime(cfg *config.Config) (structuredOutputRuntime, error) {
	schemaStore, err := prompt.NewSchemaStoreFromDir(cfg.ResponseSchemaDir)
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load schema store: %w", err)
	}

	botSchema, err := schemaStore.Load("bot")
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load bot schema: %w", err)
	}

	labels, err := botresponse.LoadLabelCatalogFromPath(cfg.UILabelsPath)
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load response labels: %w", err)
	}

	renderer, err := botresponse.NewRendererFromPath(cfg.ResponseRendererPath, labels)
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load response renderer: %w", err)
	}

	return structuredOutputRuntime{
		botSchema: botSchema,
		renderer:  renderer,
	}, nil
}
