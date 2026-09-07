package app

import (
	"context"
	"maps"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

func buildBotOptions(
	ctx context.Context,
	in *botBuildInput,
	deps *botCoreDeps,
	structuredOutputsEnabled bool,
	soRuntime structuredOutputRuntime,
) *bot.Options {
	nicknameProjection := buildNicknameProjectionStore(ctx, in)
	mentionInboxRepository := buildMentionInboxRepository(in)

	options := &bot.Options{
		GenerationTimeout:             in.Cfg.CLIProxyTimeout,
		ImageVisionTimeout:            in.Cfg.ImageVisionTimeout,
		ImageVisionMinBudget:          in.Cfg.ImageVisionMinBudget,
		ImageVisionModel:              in.Cfg.ImageVisionModel,
		AsyncOptions:                  buildAsyncOptions(in.Cfg),
		LawOptions:                    buildLawOptions(in),
		NativeWebSearchEnabled:        deps.Boundary.NativeWebSearch,
		WebSearchGrounder:             deps.Boundary.WebSearchGrounder,
		WebSearchGroundingTimeout:     in.Cfg.WebSearchGroundingTimeout,
		BannedUserIDs:                 append([]string(nil), in.Cfg.BannedUserIDs...),
		BannedRoomIDs:                 append([]string(nil), in.Cfg.BannedRoomIDs...),
		DesignatedUserNames:           maps.Clone(in.Cfg.DesignatedUserNames),
		NicknameHistoryDisplayLimits:  maps.Clone(in.Cfg.NicknameHistoryDisplayLimits),
		ImageQuotaExemptRoomIDs:       append([]string(nil), in.Cfg.ImageQuotaExemptRoomIDs...),
		ImageQuotaExemptUserIDs:       append([]string(nil), in.Cfg.ImageQuotaExemptUserIDs...),
		ImageOptions:                  buildBotImageOptions(in, deps),
		SimOptions:                    buildBotSimOptions(deps),
		ChatAnalytics:                 deps.Boundary.IrisClient,
		ChatSummaryCursorStore:        resolveChatSummaryCursorStore(ctx, in),
		ProfileLookup:                 buildProfileLookup(in, deps, nicknameProjection),
		ObservedRoomStore:             buildObservedRoomStore(ctx, in),
		NicknameProjection:            nicknameProjection,
		UserLocker:                    deps.Image.UserLocker,
		EscalationTracker:             buildEscalationTracker(in),
		QuotaEnforcer:                 deps.Image.QuotaEnforcer,
		UsageRepository:               buildUsageRepository(in),
		AIUsageRetentionDays:          in.Cfg.AIUsageRetentionDays,
		QuestionStatusLookupTimeout:   in.Cfg.QuestionStatusLookupTimeout,
		AIUsageWriteTimeout:           in.Cfg.AIUsageWriteTimeout,
		AIUsagePruneTimeout:           in.Cfg.AIUsagePruneTimeout,
		AnswerRenderer:                plaintext.RenderMathMarkdown,
		PersonaPrompts:                in.PersonaRegistry,
		SkillPrompts:                  in.SkillRegistry,
		UserTemplateStore:             in.UserTemplateStore,
		StructuredOutputOptions:       buildBotStructuredOutputOptions(structuredOutputsEnabled, soRuntime),
		MarkdownReplier:               deps.Reply.MarkdownReplier,
		MentionInboxEnabled:           in.Cfg.MentionInboxEnabled,
		MentionInboxRepository:        mentionInboxRepository,
		MentionInboxFailureRepository: mentionInboxRepository,
		MentionInboxMetrics:           in.Metrics,
		MentionInboxDisabledRoomIDs:   append([]string(nil), in.Cfg.MentionInboxDisabledRoomIDs...),
		MentionInboxDisabledUserIDs:   append([]string(nil), in.Cfg.MentionInboxDisabledUserIDs...),
		Hangang:                       deps.Boundary.HangangReporter,
		StockCards:                    deps.Boundary.StockCards,
		Admin:                         deps.Admin,
		StreamOptions:                 buildBotStreamOptions(in.Cfg),
		SessionManagementOptions:      buildSessionManagementOptions(in),
	}

	return options
}

func buildUsageRepository(in *botBuildInput) *usage.Repository {
	if in == nil || in.QuotaPool == nil {
		return nil
	}

	return usage.NewRepository(in.QuotaPool)
}

func buildAsyncOptions(cfg *config.Config) bot.AsyncOptions {
	return bot.AsyncOptions{
		CommandWorkers:                 cfg.CommandWorkers,
		CommandQueueSize:               cfg.CommandQueueSize,
		CommandMaxQueueAge:             cfg.CommandMaxQueueAge,
		CommandCleanupTimeout:          cfg.CommandCleanupTimeout,
		CommandFinalizeConcurrency:     cfg.CommandFinalizeConcurrency,
		CommandFinalizeCapacity:        cfg.CommandFinalizeCapacity,
		CommandAskJobTimeout:           cfg.CommandAskJobTimeout,
		CommandImageJobTimeout:         cfg.CommandImageJobTimeout,
		CommandLawJobTimeout:           cfg.CommandLawJobTimeout,
		CommandSimJobTimeout:           cfg.CommandSimJobTimeout,
		CommandStockJobTimeout:         cfg.CommandStockJobTimeout,
		DrawWorkers:                    cfg.DrawWorkers,
		DrawQueueSize:                  cfg.DrawQueueSize,
		DrawJobTimeout:                 cfg.DrawJobTimeout,
		DrawMaxQueueAge:                cfg.DrawMaxQueueAge,
		DrawCleanupTimeout:             cfg.DrawCleanupTimeout,
		DrawFinalizeConcurrency:        cfg.DrawFinalizeConcurrency,
		DrawFinalizeCapacity:           cfg.DrawFinalizeCapacity,
		ChatSummaryWorkers:             cfg.ChatSummaryWorkers,
		ChatSummaryQueueSize:           cfg.ChatSummaryQueueSize,
		ChatSummaryJobTimeout:          cfg.ChatSummaryJobTimeout,
		ChatSummaryMaxQueueAge:         cfg.ChatSummaryMaxQueueAge,
		ChatSummaryCleanupTimeout:      cfg.ChatSummaryCleanupTimeout,
		ChatSummaryFinalizeConcurrency: cfg.ChatSummaryFinalizeConcurrency,
		ChatSummaryFinalizeCapacity:    cfg.ChatSummaryFinalizeCapacity,
	}
}

func buildLawOptions(in *botBuildInput) bot.LawOptions {
	return bot.LawOptions{
		LawProvider:                 in.LawProvider,
		LawSystemPrompt:             in.LawSystemPrompt,
		LawDeveloperPrompt:          in.LawDeveloperPrompt,
		LawStructuredSystemPrompt:   in.LawStructuredSystemPrompt,
		LawKeywordSystemPrompt:      in.LawKeywordSystemPrompt,
		LawKeywordExtractionPrompt:  in.LawKeywordExtractionPrompt,
		LawFollowUpDeveloperPrompt:  in.LawFollowUpDeveloperPrompt,
		LawKeywordExtractionTimeout: in.Cfg.LawKeywordExtractionTimeout,
		LawNoResultsMsg:             in.LawNoResultsMsg,
	}
}

func buildBotImageOptions(in *botBuildInput, deps *botCoreDeps) bot.ImageOptions {
	return bot.ImageOptions{
		ImageCreator:          deps.Image.ImageCreator,
		ImageReplier:          deps.Reply.ImageReplier,
		ObservedImageStore:    deps.Image.ObservedStore,
		MediaClient:           deps.Boundary.IrisClient,
		DrawStateStore:        deps.Image.DrawStateStore,
		ImageThreadGraftReady: in.Cfg.ImageThreadGraftReady,
	}
}

func buildBotSimOptions(deps *botCoreDeps) bot.SimOptions {
	return bot.SimOptions{
		SimSessionStore:    deps.Sim.SessionStore,
		SimStateStore:      deps.Sim.StateStore,
		SimStateSerializer: deps.Sim.StateStore,
		SimCheckpointStore: deps.Sim.CheckpointStore,
		SimHistoryStore:    deps.Sim.HistoryStore,
	}
}

func buildBotStructuredOutputOptions(enabled bool, rt structuredOutputRuntime) bot.StructuredOutputOptions {
	return bot.StructuredOutputOptions{
		StructuredOutputsEnabled:  enabled,
		StructuredOutputSchema:    rt.botSchema,
		StructuredOutputLawSchema: rt.lawSchema,
		StructuredOutputSimSchema: rt.simSchema,
		StructuredOutputRenderer:  rt.renderer,
	}
}

func buildBotStreamOptions(cfg *config.Config) bot.StreamOptions {
	return bot.StreamOptions{
		StreamGenerationTimeout: cfg.CLIProxyStreamTimeout,
		StreamNotifyFirstDelay:  cfg.StreamNotifyFirstDelay,
		StreamNotifySecondDelay: cfg.StreamNotifySecondDelay,
	}
}

func buildSessionManagementOptions(in *botBuildInput) bot.SessionManagementOptions {
	return bot.SessionManagementOptions{
		Catalog:            in.Catalog,
		MetadataRepo:       in.MetadataRepo,
		SessionMaxCount:    in.Cfg.Session.MaxCount,
		SessionMaxListSize: in.Cfg.Session.MaxListSize,
		SessionMaxPinned:   in.Cfg.Session.MaxPinned,
		DefaultChatModel:   in.Cfg.CLIProxyModel,
	}
}
