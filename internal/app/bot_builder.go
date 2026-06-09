package app

import (
	"context"
	"fmt"
	"maps"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func buildBotRuntime(ctx context.Context, in *botBuildInput) (builtBotRuntime, error) {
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
		Handler:    bot.NewIrisMessageHandler(service),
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

//nolint:funlen,maintidx // 의존성 와이어링 함수라 길어질 수밖에 없다.
func buildBotCore(ctx context.Context, in *botBuildInput, deps *botCoreDeps) (*bot.Service, error) {
	hangangReporter := deps.Boundary.HangangReporter
	answerRenderer := buildAnswerRenderer(in.Cfg)
	patchClient := deps.Boundary.CLIProxyClient
	structuredOutputsEnabled := in.Cfg.PromptsStructuredOutputs

	if patchClient != nil && !patchClient.SupportsStrictStructuredOutputs() {
		structuredOutputsEnabled = false
		patchClient = nil

		if in.Logger != nil {
			in.Logger.Warn("cliproxy_provider_disables_strict_structured_outputs",
				"model", in.Cfg.CLIProxyModel,
				"provider", in.Cfg.CLIProxyProvider)
		}
	}

	structuredOutputRuntime, err := buildStructuredOutputRuntime(in.Cfg)
	if err != nil {
		return nil, fmt.Errorf("build structured output runtime: %w", err)
	}

	if in.SessionStore != nil {
		in.SessionStore.ConfigureMemoryV2(session.MemoryV2Options{
			PatchClient:  patchClient,
			PatchModel:   in.Cfg.CLIProxyModel,
			DefaultModel: in.Cfg.CLIProxyModel,
			PatchTimeout: in.Cfg.CLIProxyTimeout,
			Logger:       in.Logger,
		})
	}

	service, err := bot.NewService(
		in.SessionStore,
		deps.Boundary.ContextClient,
		deps.Boundary.Publisher,
		deps.Boundary.Generator,
		deps.Reply.ReplySender,
		deps.Boundary.Guard,
		in.MsgProvider,
		in.PromptStore,
		in.Metrics,
		&bot.Options{
			GenerationTimeout:    in.Cfg.CLIProxyTimeout,
			ImageVisionTimeout:   in.Cfg.ImageVisionTimeout,
			ImageVisionMinBudget: in.Cfg.ImageVisionMinBudget,
			AsyncOptions: bot.AsyncOptions{
				CaptureTimeout:   in.Cfg.IndexingTimeout,
				CaptureWorkers:   in.Cfg.MemoryIndexWorkers,
				CaptureQueueSize: in.Cfg.MemoryIndexQueueSize,
				CommandWorkers:   in.Cfg.CommandWorkers,
				CommandQueueSize: in.Cfg.CommandQueueSize,
				DrawWorkers:      in.Cfg.DrawWorkers,
				DrawQueueSize:    in.Cfg.DrawQueueSize,
				CaptureRateLimit: in.Cfg.MemoryIndexRateLimit,
				CaptureRateBurst: in.Cfg.MemoryIndexRateBurst,
			},
			LawOptions: bot.LawOptions{
				LawKeywordExtractionTimeout: in.Cfg.LawKeywordExtractionTimeout,
				LawProvider:                 in.LawProvider,
				LawSystemPrompt:             in.LawSystemPrompt,
				LawStructuredSystemPrompt:   in.LawStructuredSystemPrompt,
				LawKeywordExtractionPrompt:  in.LawKeywordExtractionPrompt,
				LawNoResultsMsg:             in.LawNoResultsMsg,
			},
			LongTermMemoryEnabled:   in.Cfg.LongTermMemoryEnabled,
			BannedUserIDs:           append([]string(nil), in.Cfg.BannedUserIDs...),
			DesignatedUserNames:     maps.Clone(in.Cfg.DesignatedUserNames),
			ImageQuotaExemptRoomIDs: append([]string(nil), in.Cfg.ImageQuotaExemptRoomIDs...),
			ImageQuotaExemptUserIDs: append([]string(nil), in.Cfg.ImageQuotaExemptUserIDs...),
			ImageOptions: bot.ImageOptions{
				ImageThreadGraftReady: in.Cfg.ImageThreadGraftReady,
				ImageCreator:          deps.Image.ImageCreator,
				ImageReplier:          deps.Reply.ImageReplier,
				PendingImageStore:     deps.Image.PendingStore,
				ObservedImageStore:    deps.Image.ObservedStore,
				DrawStateStore:        deps.Image.DrawStateStore,
			},
			SimOptions: bot.SimOptions{
				SimSessionStore:    deps.Sim.SessionStore,
				SimStateStore:      deps.Sim.StateStore,
				SimStateSerializer: deps.Sim.StateStore,
				SimCheckpointStore: deps.Sim.CheckpointStore,
				SimHistoryStore:    deps.Sim.HistoryStore,
			},
			ChatAnalytics:          deps.Boundary.IrisClient,
			ChatSummaryCursorStore: buildChatSummaryCursorStore(ctx, in),
			ProfileLookup:          profile.NewIrisProfileLookup(deps.Boundary.IrisClient),
			NicknameHistoryStore:   buildNicknameHistoryStore(ctx, in),
			UserLocker:             deps.Image.UserLocker,
			EscalationTracker:      buildEscalationTracker(in),
			QuotaEnforcer:          deps.Image.QuotaEnforcer,
			AnswerRenderer:         answerRenderer,
			UserTemplateStore:      in.UserTemplateStore,
			StructuredOutputOptions: bot.StructuredOutputOptions{
				StructuredOutputsEnabled:  structuredOutputsEnabled,
				StructuredOutputSchema:    structuredOutputRuntime.botSchema,
				StructuredOutputLawSchema: structuredOutputRuntime.lawSchema,
				StructuredOutputSimSchema: structuredOutputRuntime.simSchema,
				StructuredOutputRenderer:  structuredOutputRuntime.renderer,
			},
			MarkdownReplier: deps.Reply.MarkdownReplier,
			Hangang:         hangangReporter,
			Admin:           deps.Admin,
			StreamOptions: bot.StreamOptions{
				StreamGenerationTimeout: in.Cfg.CLIProxyStreamTimeout,
				StreamNotifyFirstDelay:  in.Cfg.StreamNotifyFirstDelay,
				StreamNotifySecondDelay: in.Cfg.StreamNotifySecondDelay,
			},
			SessionManagementOptions: bot.SessionManagementOptions{
				Catalog:               in.Catalog,
				MetadataRepo:          in.MetadataRepo,
				SessionMaxListSize:    in.Cfg.Session.MaxListSize,
				SessionMaxPinned:      in.Cfg.Session.MaxPinned,
				SessionAllowedModels:  append([]string(nil), in.Cfg.Session.AllowedModels...),
				DefaultChatModel:      in.Cfg.CLIProxyModel,
				SessionTemperatureMin: in.Cfg.Session.TemperatureMin,
				SessionTemperatureMax: in.Cfg.Session.TemperatureMax,
			},
		},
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

func buildAnswerRenderer(cfg *config.Config) func(string) string {
	if cfg != nil && cfg.PlaintextRenderEnabled {
		return plaintext.Render
	}

	return func(input string) string { return input }
}
