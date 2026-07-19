package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"golang.org/x/time/rate"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

type serviceCoreDeps struct {
	sessions   sessionStore
	memory     memoryContextClient
	generator  generator
	irisClient replier
	guard      promptGuard
	messages   *messageprovider.Provider
	prompts    *prompt.Store
	metrics    botMetrics
	logger     *slog.Logger
}

func newServiceCoreDeps(
	sessions sessionStore,
	memory memoryContextClient,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	metrics botMetrics,
	logger *slog.Logger,
) *serviceCoreDeps {
	return &serviceCoreDeps{
		sessions:   sessions,
		memory:     memory,
		generator:  generator,
		irisClient: irisClient,
		guard:      guard,
		messages:   messages,
		prompts:    prompts,
		metrics:    metrics,
		logger:     logger,
	}
}

type serviceAsyncDeps struct {
	memoryCapture   *memcapture.Coordinator
	indexPool       managedTaskQueue
	indexLimiter    *rate.Limiter
	commandPool     managedTaskQueue
	drawPool        managedTaskQueue
	chatSummaryPool managedTaskQueue
}

func newServiceAsyncDeps(
	opts *Options,
	publisher capturePublisher,
	pool managedTaskQueue,
	limiter *rate.Limiter,
	commandPool managedTaskQueue,
	drawPool managedTaskQueue,
	chatSummaryPool managedTaskQueue,
	logger *slog.Logger,
	metrics botMetrics,
) *serviceAsyncDeps {
	return &serviceAsyncDeps{
		memoryCapture:   newMemoryCaptureCoordinatorIfEnabled(opts.LongTermMemoryEnabled, publisher, opts, pool, limiter, logger, metrics),
		indexPool:       pool,
		indexLimiter:    limiter,
		commandPool:     commandPool,
		drawPool:        drawPool,
		chatSummaryPool: chatSummaryPool,
	}
}

type serviceFeatureDeps struct {
	imageGen                   ImageGenerator
	userTemplates              *prompt.UserTemplateStore
	hangang                    hangangReporter
	chatAnalytics              chatAnalyticsClient
	chatSummaryCursors         chatSummaryCursorStore
	admin                      *adminchat.Chat
	simSessions                sessionStore
	simStates                  simStateStore
	simSerializer              simStateSerializer
	simCheckpoints             simCheckpointStore
	simHistory                 simHistoryStore
	observedImages             image.ObservedRepository
	drawStates                 drawStateRepository
	userLocker                 userLocker
	escalation                 abuse.Tracker
	imageCreator               imageCreator
	imageReplier               imageReplier
	profileLookup              profile.LookupClient
	observedRoomStore          profile.ObservedRoomStore
	nicknameProjection         profile.NicknameProjectionStore
	quotaEnforcer              *quota.Enforcer
	questionStatus             questionStatusDeps
	lawProvider                *lawbot.Provider
	lawSystemPrompt            string
	lawDeveloperPrompt         string
	lawStructuredSystemPrompt  string
	lawKeywordSystemPrompt     string
	lawKeywordExtractionPrompt string
	lawFollowUpDeveloperPrompt string
	lawNoResultsMsg            string
	answerRenderer             func(string) string
	structuredOutputsEnabled   bool
	structuredOutputSchema     map[string]any
	structuredOutputLawSchema  map[string]any
	structuredOutputSimSchema  map[string]any
	structuredOutputRenderer   structuredOutputRenderer
	markdownReplier            markdownReplier
}

type questionStatusDeps struct {
	helpCards       *questionHelpCardLimiter
	usage           questionUsageRepository
	creditDivisor   int
	retentionDays   int
	lookupTimeout   time.Duration
	writeTimeout    time.Duration
	pruneTimeout    time.Duration
	reportFailure   func(context.Context)
	reportPermanent func(context.Context)
	pruner          *questionUsagePruneLifecycle
}

type questionUsageRepository interface {
	Record(ctx context.Context, canonicalMessageID, userID string, tokens int64) error
	Get(ctx context.Context, userID string) (usage.DailyUsage, error)
	PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error)
}

type questionUsageLedger interface {
	Reserve(ctx context.Context, canonicalMessageID, userID string, tokens int64) (usage.Reservation, error)
	Finalize(ctx context.Context, canonicalMessageID string, tokens int64, preserve bool) error
}

type questionReplyOutbox interface {
	LoadReply(ctx context.Context, canonicalMessageID string) (usage.StagedReply, bool, error)
	StageReply(ctx context.Context, staged usage.StagedReply) (usage.StagedReply, error)
	MarkReplyDelivered(ctx context.Context, canonicalMessageID string) error
	ClearReply(ctx context.Context, canonicalMessageID string) error
	BlockReply(ctx context.Context, canonicalMessageID string) error
}

type questionReplySessionGuard interface {
	CheckSessionReplyAllowed(ctx context.Context, sessionID string) error
}

func newServiceFeatureDeps(opts *Options) *serviceFeatureDeps {
	var usageRepository questionUsageRepository

	if opts.UsageRepository != nil {
		usageRepository = opts.UsageRepository
	}

	return &serviceFeatureDeps{
		imageGen:           opts.ImageGen,
		userTemplates:      opts.UserTemplateStore,
		hangang:            opts.Hangang,
		chatAnalytics:      opts.ChatAnalytics,
		chatSummaryCursors: opts.ChatSummaryCursorStore,
		admin:              adminchat.NewChat(opts.Admin),
		simSessions:        opts.SimSessionStore,
		simStates:          opts.SimStateStore,
		simSerializer:      opts.SimStateSerializer,
		simCheckpoints:     opts.SimCheckpointStore,
		simHistory:         opts.SimHistoryStore,
		observedImages:     opts.ObservedImageStore,
		drawStates:         opts.DrawStateStore,
		userLocker:         opts.UserLocker,
		escalation:         opts.EscalationTracker,
		imageCreator:       opts.ImageCreator,
		imageReplier:       opts.ImageReplier,
		profileLookup:      opts.ProfileLookup,
		observedRoomStore:  opts.ObservedRoomStore,
		nicknameProjection: opts.NicknameProjection,
		quotaEnforcer:      opts.QuotaEnforcer,
		questionStatus: questionStatusDeps{
			helpCards:       newQuestionHelpCardLimiter(questionHelpCardWindow),
			usage:           usageRepository,
			creditDivisor:   opts.AICreditTokensPerCredit,
			retentionDays:   opts.AIUsageRetentionDays,
			lookupTimeout:   opts.QuestionStatusLookupTimeout,
			writeTimeout:    opts.AIUsageWriteTimeout,
			pruneTimeout:    opts.AIUsagePruneTimeout,
			reportFailure:   webhookinbox.ReportProcessingFailure,
			reportPermanent: webhookinbox.ReportProcessingPermanentFailure,
		},
		lawProvider:                opts.LawProvider,
		lawSystemPrompt:            opts.LawSystemPrompt,
		lawDeveloperPrompt:         opts.LawDeveloperPrompt,
		lawStructuredSystemPrompt:  opts.LawStructuredSystemPrompt,
		lawKeywordSystemPrompt:     opts.LawKeywordSystemPrompt,
		lawKeywordExtractionPrompt: opts.LawKeywordExtractionPrompt,
		lawFollowUpDeveloperPrompt: opts.LawFollowUpDeveloperPrompt,
		lawNoResultsMsg:            opts.LawNoResultsMsg,
		answerRenderer:             opts.AnswerRenderer,
		structuredOutputsEnabled:   opts.StructuredOutputsEnabled,
		structuredOutputSchema:     opts.StructuredOutputSchema,
		structuredOutputLawSchema:  opts.StructuredOutputLawSchema,
		structuredOutputSimSchema:  opts.StructuredOutputSimSchema,
		structuredOutputRenderer:   opts.StructuredOutputRenderer,
		markdownReplier:            opts.MarkdownReplier,
	}
}

type serviceSessionDeps struct {
	catalog               sessionCatalog
	metadataRepo          sessionMetadataRepo
	sessionMaxCount       int
	sessionMaxListSize    int
	sessionMaxPinned      int
	defaultChatModel      string
	sessionTemperatureMin float64
	sessionTemperatureMax float64
}

func newServiceSessionDeps(opts *Options) *serviceSessionDeps {
	return &serviceSessionDeps{
		catalog:               opts.Catalog,
		metadataRepo:          opts.MetadataRepo,
		sessionMaxCount:       defaultSessionMaxCount(opts.SessionMaxCount),
		sessionMaxListSize:    defaultSessionMaxListSize(opts.SessionMaxListSize),
		sessionMaxPinned:      defaultSessionMaxPinned(opts.SessionMaxPinned),
		defaultChatModel:      strings.TrimSpace(opts.DefaultChatModel),
		sessionTemperatureMin: opts.SessionTemperatureMin,
		sessionTemperatureMax: opts.SessionTemperatureMax,
	}
}

type serviceRuntimeConfig struct {
	generationTimeout            time.Duration
	imageVisionTimeout           time.Duration
	imageVisionMinBudget         time.Duration
	workerPolicy                 managedWorkerPolicy
	streamGen                    streamGenerator
	streamGenerationTimeout      time.Duration
	streamNotifyFirstDelay       time.Duration
	streamNotifySecondDelay      time.Duration
	sessionAppendTimeout         time.Duration
	lawKeywordExtractionTimeout  time.Duration
	bannedUserIDs                map[string]struct{}
	bannedRoomIDs                map[string]struct{}
	designatedUserNames          map[string]map[string]string
	designatedNameIndex          profile.DesignatedNameIndex
	nicknameHistoryDisplayLimits map[string]map[string]int
	imageQuotaExemptRooms        map[string]struct{}
	imageQuotaExemptUsers        map[string]struct{}
	imageThreadGraftReady        bool
	longTermMemoryEnabled        bool
	nativeWebSearchEnabled       bool
}

type managedWorkerPolicy struct {
	commandMaxQueueAge        time.Duration
	commandCleanupTimeout     time.Duration
	commandAskJobTimeout      time.Duration
	commandImageJobTimeout    time.Duration
	commandLawJobTimeout      time.Duration
	commandSimJobTimeout      time.Duration
	drawJobTimeout            time.Duration
	drawMaxQueueAge           time.Duration
	drawCleanupTimeout        time.Duration
	chatSummaryJobTimeout     time.Duration
	chatSummaryMaxQueueAge    time.Duration
	chatSummaryCleanupTimeout time.Duration
}

func newServiceRuntimeConfig(opts *Options, generator generator) *serviceRuntimeConfig {
	designatedUserNames := normalizeRoomScopedUserNames(opts.DesignatedUserNames)
	designatedNameIndex, _ := profile.BuildDesignatedNameIndex(designatedUserNames)

	return &serviceRuntimeConfig{
		generationTimeout:    opts.GenerationTimeout,
		imageVisionTimeout:   opts.ImageVisionTimeout,
		imageVisionMinBudget: opts.ImageVisionMinBudget,
		workerPolicy: managedWorkerPolicy{
			commandMaxQueueAge:        opts.CommandMaxQueueAge,
			commandCleanupTimeout:     opts.CommandCleanupTimeout,
			commandAskJobTimeout:      opts.CommandAskJobTimeout,
			commandImageJobTimeout:    opts.CommandImageJobTimeout,
			commandLawJobTimeout:      opts.CommandLawJobTimeout,
			commandSimJobTimeout:      opts.CommandSimJobTimeout,
			drawJobTimeout:            opts.DrawJobTimeout,
			drawMaxQueueAge:           opts.DrawMaxQueueAge,
			drawCleanupTimeout:        opts.DrawCleanupTimeout,
			chatSummaryJobTimeout:     opts.ChatSummaryJobTimeout,
			chatSummaryMaxQueueAge:    opts.ChatSummaryMaxQueueAge,
			chatSummaryCleanupTimeout: opts.ChatSummaryCleanupTimeout,
		},
		streamGen:                    resolveStreamGenerator(generator),
		streamGenerationTimeout:      positiveDuration(opts.StreamGenerationTimeout, 3*time.Minute),
		streamNotifyFirstDelay:       positiveDuration(opts.StreamNotifyFirstDelay, 10*time.Second),
		streamNotifySecondDelay:      positiveDuration(opts.StreamNotifySecondDelay, 40*time.Second),
		sessionAppendTimeout:         opts.SessionAppendTimeout,
		lawKeywordExtractionTimeout:  opts.LawKeywordExtractionTimeout,
		bannedUserIDs:                normalizeUserIDSet(opts.BannedUserIDs),
		bannedRoomIDs:                normalizeRoomIDSet(opts.BannedRoomIDs),
		designatedUserNames:          designatedUserNames,
		designatedNameIndex:          designatedNameIndex,
		nicknameHistoryDisplayLimits: normalizeRoomScopedUserIntMap(opts.NicknameHistoryDisplayLimits),
		imageQuotaExemptRooms:        normalizeRoomIDSet(opts.ImageQuotaExemptRoomIDs),
		imageQuotaExemptUsers:        normalizeUserIDSet(opts.ImageQuotaExemptUserIDs),
		imageThreadGraftReady:        opts.ImageThreadGraftReady,
		longTermMemoryEnabled:        opts.LongTermMemoryEnabled,
		nativeWebSearchEnabled:       opts.NativeWebSearchEnabled,
	}
}
