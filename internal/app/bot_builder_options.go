package app

import (
	"context"
	"maps"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/emoticon"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
)

func buildBotOptions(
	ctx context.Context,
	in *botBuildInput,
	deps *botCoreDeps,
	soRuntime structuredOutputRuntime,
) *bot.Options {
	nicknameProjection := buildNicknameProjectionStore(ctx, in)
	mentionInboxRepository := buildMentionInboxRepository(in)

	options := &bot.Options{
		GenerationTimeout:             in.Cfg.AITimeout,
		ImageVisionTimeout:            in.Cfg.ImageVisionTimeout,
		ImageVisionMinBudget:          in.Cfg.ImageVisionMinBudget,
		SessionAppendTimeout:          in.Cfg.Session.AppendTimeout,
		ImageVisionModel:              in.Cfg.ImageVisionModel,
		AsyncOptions:                  buildAsyncOptions(in.Cfg),
		NativeWebSearchEnabled:        deps.Boundary.NativeWebSearch,
		WebSearchGrounder:             deps.Boundary.WebSearchGrounder,
		WebSearchGroundingTimeout:     in.Cfg.WebSearchGroundingTimeout,
		BannedUserIDs:                 append([]string(nil), in.Cfg.BannedUserIDs...),
		BannedRoomIDs:                 append([]string(nil), in.Cfg.BannedRoomIDs...),
		DesignatedUserNames:           maps.Clone(in.Cfg.DesignatedUserNames),
		NicknameHistoryDisplayLimits:  maps.Clone(in.Cfg.NicknameHistoryDisplayLimits),
		ImageQuotaExemptRoomIDs:       append([]string(nil), in.Cfg.ImageQuotaExemptRoomIDs...),
		ImageQuotaExemptUserIDs:       append([]string(nil), in.Cfg.ImageQuotaExemptUserIDs...),
		ImageOptions:                  buildBotImageOptions(deps),
		ChatAnalytics:                 deps.Boundary.IrisClient,
		ChatSummaryCursorStore:        buildChatSummaryCursorStore(ctx, in),
		ProfileLookup:                 buildProfileLookup(in, deps, nicknameProjection),
		NicknameProjection:            nicknameProjection,
		UserLocker:                    deps.Image.UserLocker,
		TTLWindows:                    buildTTLWindowStore(in),
		EscalationTracker:             buildEscalationTracker(in),
		QuotaEnforcer:                 deps.Image.QuotaEnforcer,
		UsageRepository:               buildUsageRepository(in),
		UsageRetention:                buildUsageRetention(in),
		AIUsageRetentionDays:          in.Cfg.AIUsageRetentionDays,
		QuestionStatusLookupTimeout:   in.Cfg.QuestionStatusLookupTimeout,
		AIUsageWriteTimeout:           in.Cfg.AIUsageWriteTimeout,
		AIUsagePruneTimeout:           in.Cfg.AIUsagePruneTimeout,
		AnswerRenderer:                plaintext.RenderMathMarkdown,
		PersonaPrompts:                in.PersonaRegistry,
		SkillPrompts:                  in.SkillRegistry,
		StructuredOutputOptions:       buildBotStructuredOutputOptions(soRuntime),
		MarkdownReplier:               deps.Reply.MarkdownReplier,
		MentionInboxEnabled:           in.Cfg.MentionInboxEnabled,
		MentionInboxRepository:        mentionInboxRepository,
		MentionInboxFailureRepository: mentionInboxRepository,
		MentionInboxMetrics:           in.Metrics,
		MentionInboxDisabledRoomIDs:   append([]string(nil), in.Cfg.MentionInboxDisabledRoomIDs...),
		MentionInboxDisabledUserIDs:   append([]string(nil), in.Cfg.MentionInboxDisabledUserIDs...),
		Hangang:                       deps.Boundary.HangangReporter,
		Emoticons:                     buildEmoticonStore(in),
		StockCards:                    deps.Boundary.StockCards,
		Admin:                         deps.Admin,
		StreamOptions:                 buildBotStreamOptions(in.Cfg),
		SessionManagementOptions:      buildSessionManagementOptions(in),
	}

	return options
}

func buildEmoticonStore(in *botBuildInput) *emoticon.Store {
	opts := []emoticon.StoreOption{
		emoticon.WithStatCheckInterval(emoticon.DefaultStatCheckInterval),
	}

	if in != nil && in.Metrics != nil {
		opts = append(opts, emoticon.WithCacheObserver(in.Metrics))
	}

	dir := ""

	if in != nil {
		dir = in.Cfg.EmoticonDir
	}

	return emoticon.NewStore(dir, opts...)
}

func buildTTLWindowStore(in *botBuildInput) ttlwindow.Store {
	if in == nil || in.ValkeyClient == nil {
		return nil
	}

	return ttlwindow.NewValkeyStore(in.ValkeyClient)
}

func buildUsageRepository(in *botBuildInput) *usage.Repository {
	if in == nil || in.StateDB == nil {
		return nil
	}

	return usage.NewRepository(in.StateDB)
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
		CommandStockJobTimeout:         cfg.CommandStockJobTimeout,
		DrawEnabled:                    cfg.DrawEnabled,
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

func buildBotImageOptions(deps *botCoreDeps) bot.ImageOptions {
	return bot.ImageOptions{
		ImageCreator:       deps.Image.ImageCreator,
		ImageReplier:       deps.Reply.ImageReplier,
		ObservedImageStore: deps.Image.ObservedStore,
		MediaClient:        deps.Boundary.IrisClient,
		DrawStateStore:     deps.Image.DrawStateStore,
	}
}

func buildBotStructuredOutputOptions(rt structuredOutputRuntime) bot.StructuredOutputOptions {
	return bot.StructuredOutputOptions{
		StructuredOutputSchema:   rt.botSchema,
		StructuredOutputRenderer: rt.renderer,
	}
}

func buildBotStreamOptions(cfg *config.Config) bot.StreamOptions {
	return bot.StreamOptions{
		StreamGenerationTimeout: cfg.AIStreamTimeout,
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
		DefaultChatModel:   in.Cfg.ChatModel,
	}
}
