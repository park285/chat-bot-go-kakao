package app

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func buildBotRuntime(ctx context.Context, in *botBuildInput) (result builtBotRuntime, resultErr error) {
	if in.QuotaPool != nil {
		in.Analytics = analytics.NewRepository(in.QuotaPool, in.Logger)
		if err := in.Analytics.Start(); err != nil {
			return builtBotRuntime{}, fmt.Errorf("start analytics: %w", err)
		}

		defer func() {
			if resultErr != nil {
				cleanupCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), 2*time.Second)
				defer cancel()

				warnInitUnwindClose(in.Logger, "analytics", in.Analytics.CloseContext(cleanupCtx))
			}
		}()
	}

	clients, err := buildBoundaryClients(ctx, in)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build boundary clients: %w", err)
	}

	replies, err := buildReplyRuntime(in, clients.IrisClient)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build reply runtime: %w", err)
	}

	images, err := buildImageRuntime(ctx, in, clients.CLIProxyClient)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build image runtime: %w", err)
	}

	sim := buildSimStores(in)
	adminRuntime := buildAdminRuntime(in, clients.IrisClient)

	service, err := buildBotCore(ctx, in, &botCoreDeps{
		Boundary: clients,
		Reply:    replies,
		Image:    images,
		Admin:    adminRuntime,
		Sim:      sim,
	})
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build bot core: %w", err)
	}

	return builtBotRuntime{
		Analytics:  in.Analytics,
		Handler:    bot.NewKakaoFeedEventHandler(in.Logger, in.Metrics, bot.NewIrisMessageHandler(service)),
		Service:    service,
		IrisClient: clients.IrisClient,
	}, nil
}

func buildSimStores(in *botBuildInput) simStores {
	return simStores{
		StateStore:      simstate.NewStore(in.ValkeyClient, in.Cfg.Session.TTL, 0),
		SessionStore:    simstate.NewSessionStore(in.ValkeyClient, in.Cfg.Session.TTL, in.Cfg.Session.MaxTurns),
		CheckpointStore: simstate.NewStore(in.ValkeyClient, in.Cfg.Session.TTL, 0),
		HistoryStore:    simstate.NewHistoryStore(in.ValkeyClient, in.Cfg.Session.TTL),
	}
}

func buildBotCore(ctx context.Context, in *botBuildInput, deps *botCoreDeps) (*bot.Service, error) {
	patchClient := deps.Boundary.Generator
	structuredOutputsEnabled := in.Cfg.PromptsStructuredOutputs

	structuredCapability, supportsStructuredOutputs := patchClient.(interface {
		SupportsStructuredOutputs() bool
	})
	if patchClient != nil && (!supportsStructuredOutputs || !structuredCapability.SupportsStructuredOutputs()) {
		structuredOutputsEnabled = false
		patchClient = nil

		if in.Logger != nil {
			in.Logger.Warn("chat_provider_disables_strict_structured_outputs",
				"model", in.Cfg.CLIProxyModel,
				"provider", in.Cfg.ChatProvider)
		}
	}

	soRuntime, err := buildStructuredOutputRuntime(in.Cfg)
	if err != nil {
		return nil, fmt.Errorf("build structured output runtime: %w", err)
	}

	if in.SessionStore != nil {
		if configureErr := in.SessionStore.ConfigureMemoryV2(session.MemoryV2Options{
			PatchClient:                   patchClient,
			PatchModel:                    in.Cfg.CLIProxyModel,
			DefaultModel:                  in.Cfg.CLIProxyModel,
			PatchTimeout:                  in.Cfg.CLIProxyTimeout,
			CompactTimeout:                in.Cfg.CompactionJobTimeout,
			CompactionWorkers:             in.Cfg.CompactionWorkers,
			CompactionQueueSize:           in.Cfg.CompactionQueueSize,
			CompactionMaxQueueAge:         in.Cfg.CompactionMaxQueueAge,
			CompactionCleanupTimeout:      in.Cfg.CompactionCleanupTimeout,
			CompactionFinalizeConcurrency: in.Cfg.CompactionFinalizeConcurrency,
			CompactionFinalizeCapacity:    in.Cfg.CompactionFinalizeCapacity,
			Logger:                        in.Logger,
			Guard:                         deps.Boundary.Guard,
			ModelContextWindows:           in.Cfg.CLIProxyModelContextWindows,
			ModelContextWindowFallback:    in.Cfg.CLIProxyModelContextWindowFallback,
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
		buildBotOptions(ctx, in, deps, structuredOutputsEnabled, soRuntime),
		in.Logger,
	)
	if err != nil {
		return nil, fmt.Errorf("create bot service: %w", err)
	}

	return service, nil
}

type structuredOutputRuntime struct {
	botSchema map[string]any
	lawSchema map[string]any
	simSchema map[string]any
	renderer  *botresponse.Renderer
}

func buildStructuredOutputRuntime(cfg *config.Config) (structuredOutputRuntime, error) {
	if cfg == nil || !cfg.PromptsStructuredOutputs {
		return structuredOutputRuntime{}, nil
	}

	schemaStore, err := prompt.NewSchemaStoreFromDir(cfg.ResponseSchemaDir)
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load schema store: %w", err)
	}

	botSchema, err := schemaStore.Load("bot")
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load bot schema: %w", err)
	}

	lawSchema, err := schemaStore.Load("law")
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load law schema: %w", err)
	}

	simSchema, err := schemaStore.Load("sim")
	if err != nil {
		return structuredOutputRuntime{}, fmt.Errorf("load sim schema: %w", err)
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
		lawSchema: lawSchema,
		simSchema: simSchema,
		renderer:  renderer,
	}, nil
}
