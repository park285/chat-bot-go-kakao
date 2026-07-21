package bot

import (
	"errors"
	"fmt"
	"reflect"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/workerbudget"
)

type Options struct {
	AsyncOptions
	SimOptions
	ImageOptions
	LawOptions
	SessionManagementOptions
	StructuredOutputOptions
	StreamOptions

	GenerationTimeout             time.Duration
	ImageVisionTimeout            time.Duration
	ImageVisionMinBudget          time.Duration
	SessionAppendTimeout          time.Duration
	LongTermMemoryEnabled         bool
	NativeWebSearchEnabled        bool
	BannedUserIDs                 []string
	BannedRoomIDs                 []string
	DesignatedUserNames           map[string]string
	NicknameHistoryDisplayLimits  map[string]int
	ImageQuotaExemptRoomIDs       []string
	ImageQuotaExemptUserIDs       []string
	Hangang                       hangangReporter
	ChatAnalytics                 chatAnalyticsClient
	ChatSummaryCursorStore        chatSummaryCursorStore
	UserLocker                    userLocker
	EscalationTracker             abuse.Tracker
	ProfileLookup                 profile.LookupClient
	ObservedRoomStore             profile.ObservedRoomStore
	NicknameProjection            profile.NicknameProjectionStore
	QuotaEnforcer                 *quota.Enforcer
	UsageRepository               *usage.Repository
	AIUsageRetentionDays          int
	QuestionStatusLookupTimeout   time.Duration
	AIUsageWriteTimeout           time.Duration
	AIUsagePruneTimeout           time.Duration
	Admin                         *AdminOptions
	AnswerRenderer                func(string) string
	UserTemplateStore             *prompt.UserTemplateStore
	MarkdownReplier               markdownReplier
	MentionInboxEnabled           bool
	MentionInboxRepository        mentioninbox.DeliveryRepository
	MentionInboxFailureRepository mentioninbox.FailureRepository
	MentionInboxMetrics           mentioninbox.DeliveryMetrics
	MentionInboxDisabledRoomIDs   []string
	MentionInboxDisabledUserIDs   []string
}

type AsyncOptions struct {
	CaptureTimeout            time.Duration
	CaptureMaxQueueAge        time.Duration
	CaptureCleanupTimeout     time.Duration
	CaptureDBCommitReserve    time.Duration
	CaptureWorkers            int
	CaptureQueueSize          int
	CaptureRateLimit          float64
	CaptureRateBurst          int
	CommandWorkers            int
	CommandQueueSize          int
	CommandMaxQueueAge        time.Duration
	CommandCleanupTimeout     time.Duration
	CommandAskJobTimeout      time.Duration
	CommandImageJobTimeout    time.Duration
	CommandLawJobTimeout      time.Duration
	CommandSimJobTimeout      time.Duration
	ChatSummaryWorkers        int
	ChatSummaryQueueSize      int
	ChatSummaryJobTimeout     time.Duration
	ChatSummaryMaxQueueAge    time.Duration
	ChatSummaryCleanupTimeout time.Duration
	DrawWorkers               int
	DrawQueueSize             int
	DrawJobTimeout            time.Duration
	DrawMaxQueueAge           time.Duration
	DrawCleanupTimeout        time.Duration
}

type SimOptions struct {
	SimSessionStore    sessionStore
	SimStateStore      simStateStore
	SimStateSerializer simStateSerializer
	SimCheckpointStore simCheckpointStore
	SimHistoryStore    simHistoryStore
}

type ImageOptions struct {
	ImageGen              ImageGenerator
	ImageCreator          imageCreator
	ImageReplier          imageReplier
	ObservedImageStore    image.ObservedRepository
	DrawStateStore        drawStateRepository
	ImageThreadGraftReady bool
}

type LawOptions struct {
	LawProvider                 *lawbot.Provider
	LawSystemPrompt             string
	LawDeveloperPrompt          string
	LawStructuredSystemPrompt   string
	LawKeywordSystemPrompt      string
	LawKeywordExtractionPrompt  string
	LawFollowUpDeveloperPrompt  string
	LawKeywordExtractionTimeout time.Duration
	LawNoResultsMsg             string
}

type SessionManagementOptions struct {
	Catalog               sessionCatalog      // nil이면 세션 관리 비활성화
	MetadataRepo          sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxCount       int                 // 유저별 세션 최대 수 (기본 50)
	SessionMaxListSize    int                 // 세션 목록 최대 항목 수 (기본 20)
	SessionMaxPinned      int                 // 핀 세션 최대 수 (기본 10)
	DefaultChatModel      string              // 시스템 기본 모델
	SessionTemperatureMin float64             // 사용자 temperature 하한
	SessionTemperatureMax float64             // 사용자 temperature 상한
}

type StructuredOutputOptions struct {
	StructuredOutputsEnabled  bool
	StructuredOutputSchema    map[string]any
	StructuredOutputLawSchema map[string]any
	StructuredOutputSimSchema map[string]any
	StructuredOutputRenderer  structuredOutputRenderer
}

type StreamOptions struct {
	StreamGenerationTimeout time.Duration
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
}

func withDefaultOptions(opts *Options) *Options {
	if opts == nil {
		opts = &Options{}
	}

	opts.CaptureTimeout = positiveDuration(opts.CaptureTimeout, 20*time.Second)
	opts.CaptureMaxQueueAge = positiveDuration(opts.CaptureMaxQueueAge, 30*time.Second)
	opts.CaptureCleanupTimeout = positiveDuration(opts.CaptureCleanupTimeout, 5*time.Second)
	opts.CaptureDBCommitReserve = positiveDuration(opts.CaptureDBCommitReserve, 3*time.Second)
	opts.GenerationTimeout = positiveDuration(opts.GenerationTimeout, 45*time.Second)
	opts.ImageVisionTimeout = positiveDuration(opts.ImageVisionTimeout, 90*time.Second)
	opts.ImageVisionMinBudget = positiveDuration(opts.ImageVisionMinBudget, 30*time.Second)
	opts.SessionAppendTimeout = positiveDuration(opts.SessionAppendTimeout, 3*time.Second)
	opts.QuestionStatusLookupTimeout = positiveDuration(opts.QuestionStatusLookupTimeout, 2*time.Second)
	opts.AIUsageWriteTimeout = positiveDuration(opts.AIUsageWriteTimeout, 2*time.Second)
	opts.AIUsagePruneTimeout = positiveDuration(opts.AIUsagePruneTimeout, 5*time.Second)
	opts.AIUsageRetentionDays = positiveInt(opts.AIUsageRetentionDays, 30)
	opts.LawKeywordExtractionTimeout = positiveDuration(opts.LawKeywordExtractionTimeout, opts.GenerationTimeout)
	opts.CaptureWorkers = positiveInt(opts.CaptureWorkers, 4)
	opts.CaptureQueueSize = positiveInt(opts.CaptureQueueSize, 256)
	opts.CommandWorkers = positiveInt(opts.CommandWorkers, 4)
	opts.CommandQueueSize = positiveInt(opts.CommandQueueSize, 128)
	opts.CommandMaxQueueAge = positiveDuration(opts.CommandMaxQueueAge, 30*time.Second)
	applyCommandTimeoutDefaults(opts)

	opts.ChatSummaryWorkers = positiveInt(opts.ChatSummaryWorkers, 4)
	opts.ChatSummaryQueueSize = positiveInt(opts.ChatSummaryQueueSize, 64)
	opts.ChatSummaryJobTimeout = positiveDuration(opts.ChatSummaryJobTimeout, 2*time.Minute)
	opts.ChatSummaryMaxQueueAge = positiveDuration(opts.ChatSummaryMaxQueueAge, 30*time.Second)
	opts.ChatSummaryCleanupTimeout = positiveDuration(opts.ChatSummaryCleanupTimeout, 15*time.Second)
	opts.DrawWorkers = positiveInt(opts.DrawWorkers, 2)
	opts.DrawQueueSize = positiveInt(opts.DrawQueueSize, 32)
	opts.DrawJobTimeout = positiveDuration(opts.DrawJobTimeout, 10*time.Minute)
	opts.DrawMaxQueueAge = positiveDuration(opts.DrawMaxQueueAge, 30*time.Second)
	opts.DrawCleanupTimeout = positiveDuration(opts.DrawCleanupTimeout, 15*time.Second)
	opts.CaptureRateBurst = positiveInt(opts.CaptureRateBurst, 1)

	if opts.ObservedImageStore == nil {
		opts.ObservedImageStore = newInMemoryObservedImageStore()
	}

	if opts.DrawStateStore == nil {
		opts.DrawStateStore = newInMemoryDrawStateStore()
	}

	if opts.ChatSummaryCursorStore == nil {
		opts.ChatSummaryCursorStore = newInMemoryChatSummaryCursorStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = userlock.NewInMemoryLocker()
	}

	if opts.AnswerRenderer == nil {
		opts.AnswerRenderer = func(input string) string { return input }
	}

	return opts
}

func applyCommandTimeoutDefaults(opts *Options) {
	if opts.StreamGenerationTimeout == 0 {
		opts.StreamGenerationTimeout = 3 * time.Minute
	}

	if opts.CommandCleanupTimeout == 0 {
		opts.CommandCleanupTimeout = 15 * time.Second
	}

	if opts.CommandAskJobTimeout == 0 {
		if budget, err := workerbudget.CalculateAskTimeoutBudget(opts.StreamGenerationTimeout, opts.CommandCleanupTimeout); err == nil {
			opts.CommandAskJobTimeout = budget.Minimum
		}
	}
}

func validateServiceOptions(opts *Options) error {
	if opts == nil {
		return nil
	}

	if err := workerbudget.ValidateAskTimeout(
		opts.CommandAskJobTimeout,
		opts.StreamGenerationTimeout,
		opts.CommandCleanupTimeout,
	); err != nil {
		return fmt.Errorf("validate command ask timeout budget: %w", err)
	}

	if err := validateMentionInboxOptions(opts); err != nil {
		return fmt.Errorf("validate mention inbox options: %w", err)
	}

	if !opts.StructuredOutputsEnabled {
		return nil
	}

	if len(opts.StructuredOutputSchema) == 0 {
		return errors.New("structured output schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputLawSchema) == 0 {
		return errors.New("structured output law schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputSimSchema) == 0 {
		return errors.New("structured output sim schema is required when structured outputs are enabled")
	}

	if opts.StructuredOutputRenderer == nil {
		return errors.New("structured output renderer is required when structured outputs are enabled")
	}

	return nil
}

func validateMentionInboxOptions(opts *Options) error {
	if opts == nil || !opts.MentionInboxEnabled {
		return nil
	}

	if isNilDependency(opts.MentionInboxRepository) {
		return errors.New("mention inbox repository is required when mention inbox is enabled")
	}

	if isNilDependency(opts.MentionInboxFailureRepository) {
		return errors.New("mention inbox failure repository is required when the mention inbox repository is configured")
	}

	if isNilDependency(opts.MarkdownReplier) {
		return errors.New("markdown replier is required when the mention inbox repository is configured")
	}

	return nil
}

func isNilDependency(value any) bool {
	if value == nil {
		return true
	}

	rv := reflect.ValueOf(value)
	switch rv.Kind() {
	case reflect.Chan, reflect.Func, reflect.Interface, reflect.Map, reflect.Pointer, reflect.Slice:
		return rv.IsNil()
	default:
		return false
	}
}
