package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type serviceCoreDeps struct {
	sessions        sessionStore
	userPreferences userPreferencesStore
	generator       generator
	irisClient      replier
	guard           promptGuard
	messages        *messageprovider.Provider
	prompts         *prompt.Store
	metrics         botMetrics
	logger          *slog.Logger
}

func newServiceCoreDeps(
	sessions sessionStore,
	preferences userPreferencesStore,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	metrics botMetrics,
	logger *slog.Logger,
) *serviceCoreDeps {
	return &serviceCoreDeps{
		sessions:        sessions,
		userPreferences: preferences,
		generator:       generator,
		irisClient:      irisClient,
		guard:           guard,
		messages:        messages,
		prompts:         prompts,
		metrics:         metrics,
		logger:          logger,
	}
}

type serviceAsyncDeps struct {
	commandPool     managedTaskQueue
	drawPool        managedTaskQueue
	chatSummaryPool managedTaskQueue
}

func newServiceAsyncDeps(
	commandPool managedTaskQueue,
	drawPool managedTaskQueue,
	chatSummaryPool managedTaskQueue,
) *serviceAsyncDeps {
	return &serviceAsyncDeps{
		commandPool:     commandPool,
		drawPool:        drawPool,
		chatSummaryPool: chatSummaryPool,
	}
}

type serviceImageDeps struct {
	imageGen       ImageGenerator
	observedImages imageobserved.Repository
	mediaAssembler *media.Assembler
	drawStates     draw.StateRepository
	imageCreator   draw.ImageCreator
	imageReplier   bottypes.ReplySender
	quotaEnforcer  *quota.Enforcer
}

type serviceProfileDeps struct {
	profileLookup      profile.LookupClient
	observedRoomStore  profile.ObservedRoomStore
	nicknameProjection profile.NicknameProjectionStore
}

type serviceCommandDeps struct {
	hangang            hangangReporter
	stockCards         StockCardGenerator
	chatAnalytics      chatstats.Analytics
	chatSummaryCursors chatstats.CursorStore
	admin              *adminchat.Chat
}

type servicePromptDeps struct {
	userTemplates    *prompt.UserTemplateStore
	answerRenderer   func(string) string
	structuredOutput serviceStructuredOutputDeps
	markdownReplier  markdownReplier
	personaPrompts   personaPromptCatalog
	skillDeveloper   string
	clock            func() time.Time
}

type serviceSafetyDeps struct {
	userLocker userlock.Locker
	escalation abuse.Tracker
}

type serviceSimDeps struct {
	sessions    simSessionStore
	states      simStateStore
	serializer  simStateSerializer
	checkpoints simCheckpointStore
	history     simHistoryStore
}

type serviceStructuredOutputDeps struct {
	enabled   bool
	schema    map[string]any
	lawSchema map[string]any
	simSchema map[string]any
	renderer  structuredOutputRenderer
}

type serviceLawDeps struct {
	provider                *lawbot.Provider
	systemPrompt            string
	developerPrompt         string
	structuredSystemPrompt  string
	keywordSystemPrompt     string
	keywordExtractionPrompt string
	followUpDeveloperPrompt string
	noResultsMsg            string
}

type questionStatusDeps struct {
	helpCards       *questionhelp.Limiter
	usage           questionUsageRepository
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

// 프로덕션 usage repo가 outbox/guard 계약에서 이탈(메서드 rename 등)하면 런타임 type assertion이
// 무음으로 비-outbox 경로로 강등되므로, 컴파일 타임에 계약 일치를 고정한다.
var (
	_ questionReplyOutbox       = (*usage.Repository)(nil)
	_ questionReplySessionGuard = (*usage.Repository)(nil)
)

func newServiceImageDeps(opts *Options) (serviceImageDeps, error) {
	var mediaAssembler *media.Assembler

	if opts.MediaClient != nil {
		var err error

		mediaAssembler, err = media.NewAssembler(opts.MediaClient)
		if err != nil {
			return serviceImageDeps{}, fmt.Errorf("create media assembler: %w", err)
		}
	}

	return serviceImageDeps{
		imageGen:       opts.ImageGen,
		observedImages: opts.ObservedImageStore,
		mediaAssembler: mediaAssembler,
		drawStates:     opts.DrawStateStore,
		imageCreator:   opts.ImageCreator,
		imageReplier:   opts.ImageReplier,
		quotaEnforcer:  opts.QuotaEnforcer,
	}, nil
}

func newServiceProfileDeps(opts *Options) serviceProfileDeps {
	return serviceProfileDeps{
		profileLookup:      opts.ProfileLookup,
		observedRoomStore:  opts.ObservedRoomStore,
		nicknameProjection: opts.NicknameProjection,
	}
}

func newServiceCommandDeps(opts *Options) serviceCommandDeps {
	return serviceCommandDeps{
		hangang:            opts.Hangang,
		stockCards:         opts.StockCards,
		chatAnalytics:      opts.ChatAnalytics,
		chatSummaryCursors: opts.ChatSummaryCursorStore,
		admin:              adminchat.NewChat(opts.Admin),
	}
}

func newServicePromptDeps(opts *Options) servicePromptDeps {
	return servicePromptDeps{
		userTemplates:  opts.UserTemplateStore,
		answerRenderer: opts.AnswerRenderer,
		structuredOutput: serviceStructuredOutputDeps{
			enabled:   opts.StructuredOutputsEnabled,
			schema:    opts.StructuredOutputSchema,
			lawSchema: opts.StructuredOutputLawSchema,
			simSchema: opts.StructuredOutputSimSchema,
			renderer:  opts.StructuredOutputRenderer,
		},
		markdownReplier: opts.MarkdownReplier,
		personaPrompts:  opts.PersonaPrompts,
		skillDeveloper:  snapshotSkillDeveloperPrompt(opts.SkillPrompts),
	}
}

func newServiceSafetyDeps(opts *Options) serviceSafetyDeps {
	return serviceSafetyDeps{
		userLocker: opts.UserLocker,
		escalation: opts.EscalationTracker,
	}
}

func newServiceSimDeps(opts *Options) serviceSimDeps {
	return serviceSimDeps{
		sessions:    opts.SimSessionStore,
		states:      opts.SimStateStore,
		serializer:  opts.SimStateSerializer,
		checkpoints: opts.SimCheckpointStore,
		history:     opts.SimHistoryStore,
	}
}

func newServiceLawDeps(opts *Options) serviceLawDeps {
	return serviceLawDeps{
		provider:                opts.LawProvider,
		systemPrompt:            opts.LawSystemPrompt,
		developerPrompt:         opts.LawDeveloperPrompt,
		structuredSystemPrompt:  opts.LawStructuredSystemPrompt,
		keywordSystemPrompt:     opts.LawKeywordSystemPrompt,
		keywordExtractionPrompt: opts.LawKeywordExtractionPrompt,
		followUpDeveloperPrompt: opts.LawFollowUpDeveloperPrompt,
		noResultsMsg:            opts.LawNoResultsMsg,
	}
}

func newQuestionStatusDeps(opts *Options) questionStatusDeps {
	var usageRepository questionUsageRepository

	if opts.UsageRepository != nil {
		usageRepository = opts.UsageRepository
	}

	return questionStatusDeps{
		helpCards:       questionhelp.NewLimiter(questionhelp.DefaultWindow),
		usage:           usageRepository,
		retentionDays:   opts.AIUsageRetentionDays,
		lookupTimeout:   opts.QuestionStatusLookupTimeout,
		writeTimeout:    opts.AIUsageWriteTimeout,
		pruneTimeout:    opts.AIUsagePruneTimeout,
		reportFailure:   webhookinbox.ReportProcessingFailure,
		reportPermanent: webhookinbox.ReportProcessingPermanentFailure,
	}
}

type serviceSessionDeps struct {
	catalog            sessionCatalog
	metadataRepo       sessionMetadataRepo
	sessionMaxCount    int
	sessionMaxListSize int
	sessionMaxPinned   int
	defaultChatModel   string
}

func newServiceSessionDeps(opts *Options) *serviceSessionDeps {
	return &serviceSessionDeps{
		catalog:            opts.Catalog,
		metadataRepo:       opts.MetadataRepo,
		sessionMaxCount:    defaultSessionMaxCount(opts.SessionMaxCount),
		sessionMaxListSize: defaultSessionMaxListSize(opts.SessionMaxListSize),
		sessionMaxPinned:   defaultSessionMaxPinned(opts.SessionMaxPinned),
		defaultChatModel:   strings.TrimSpace(opts.DefaultChatModel),
	}
}

type serviceRuntimeConfig struct {
	generationTimeout            time.Duration
	imageVisionTimeout           time.Duration
	imageVisionMinBudget         time.Duration
	imageVisionModel             string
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
	designatedNameIndex          designated.Index
	nicknameHistoryDisplayLimits map[string]map[string]int
	imageQuotaExemptRooms        map[string]struct{}
	imageQuotaExemptUsers        map[string]struct{}
	imageThreadGraftReady        bool
	nativeWebSearchEnabled       bool
	webSearchGrounder            websearch.Grounder
	webSearchGroundingTimeout    time.Duration
}

type managedWorkerPolicy struct {
	commandMaxQueueAge        time.Duration
	commandCleanupTimeout     time.Duration
	commandAskJobTimeout      time.Duration
	commandImageJobTimeout    time.Duration
	commandLawJobTimeout      time.Duration
	commandSimJobTimeout      time.Duration
	commandStockJobTimeout    time.Duration
	drawJobTimeout            time.Duration
	drawMaxQueueAge           time.Duration
	drawCleanupTimeout        time.Duration
	chatSummaryJobTimeout     time.Duration
	chatSummaryMaxQueueAge    time.Duration
	chatSummaryCleanupTimeout time.Duration
}

func newServiceRuntimeConfig(opts *Options, generator generator) *serviceRuntimeConfig {
	designatedUserNames := normalizeRoomScopedUserNames(opts.DesignatedUserNames)
	designatedNameIndex, _ := designated.Build(designatedUserNames)

	return &serviceRuntimeConfig{
		generationTimeout:    opts.GenerationTimeout,
		imageVisionTimeout:   opts.ImageVisionTimeout,
		imageVisionMinBudget: opts.ImageVisionMinBudget,
		imageVisionModel:     strings.TrimSpace(opts.ImageVisionModel),
		workerPolicy: managedWorkerPolicy{
			commandMaxQueueAge:        opts.CommandMaxQueueAge,
			commandCleanupTimeout:     opts.CommandCleanupTimeout,
			commandAskJobTimeout:      opts.CommandAskJobTimeout,
			commandImageJobTimeout:    opts.CommandImageJobTimeout,
			commandLawJobTimeout:      opts.CommandLawJobTimeout,
			commandSimJobTimeout:      opts.CommandSimJobTimeout,
			commandStockJobTimeout:    opts.CommandStockJobTimeout,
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
		nativeWebSearchEnabled:       opts.NativeWebSearchEnabled,
		webSearchGrounder:            opts.WebSearchGrounder,
		webSearchGroundingTimeout:    opts.webSearchGroundingBudget(),
	}
}
