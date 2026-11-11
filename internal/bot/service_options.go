package bot

import (
	"errors"
	"fmt"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type Options struct {
	AsyncOptions
	ImageOptions
	SessionManagementOptions
	StructuredOutputOptions
	StreamOptions
	WebSearchOptions

	GenerationTimeout             time.Duration
	ImageVisionTimeout            time.Duration
	ImageVisionMinBudget          time.Duration
	ImageVisionModel              string
	SessionAppendTimeout          time.Duration
	BannedUserIDs                 []string
	BannedRoomIDs                 []string
	DesignatedUserNames           map[string]string
	NicknameHistoryDisplayLimits  map[string]int
	ImageQuotaExemptRoomIDs       []string
	ImageQuotaExemptUserIDs       []string
	Hangang                       hangangReporter
	StockCards                    StockCardGenerator
	ChatAnalytics                 chatstats.Analytics
	ChatSummaryCursorStore        chatstats.CursorStore
	UserLocker                    userlock.Locker
	TTLWindows                    ttlwindow.Store
	EscalationTracker             abuse.Tracker
	ProfileLookup                 profile.LookupClient
	NicknameProjection            profile.NicknameProjectionStore
	QuotaEnforcer                 *quota.Enforcer
	UsageRepository               question.Repository
	UsageRetention                *question.PruneRotation
	AIUsageRetentionDays          int
	QuestionStatusLookupTimeout   time.Duration
	AIUsageWriteTimeout           time.Duration
	AIUsagePruneTimeout           time.Duration
	Admin                         *adminchat.Options
	AnswerRenderer                func(string) string
	PersonaPrompts                personaPromptCatalog
	SkillPrompts                  skillPromptCatalog
	MarkdownReplier               markdownReplier
	MentionInboxEnabled           bool
	MentionInboxRepository        mentioninbox.DeliveryRepository
	MentionInboxFailureRepository mentioninbox.FailureRepository
	MentionInboxMetrics           mentioninbox.DeliveryMetrics
	MentionInboxDisabledRoomIDs   []string
	MentionInboxDisabledUserIDs   []string
}

type WebSearchOptions struct {
	NativeWebSearchEnabled    bool
	WebSearchGrounder         websearch.Grounder
	WebSearchGroundingTimeout time.Duration
}

type AsyncOptions struct {
	CommandWorkers                 int
	CommandQueueSize               int
	CommandMaxQueueAge             time.Duration
	CommandCleanupTimeout          time.Duration
	CommandFinalizeConcurrency     int
	CommandFinalizeCapacity        int
	CommandAskJobTimeout           time.Duration
	CommandImageJobTimeout         time.Duration
	CommandStockJobTimeout         time.Duration
	ChatSummaryWorkers             int
	ChatSummaryQueueSize           int
	ChatSummaryJobTimeout          time.Duration
	ChatSummaryMaxQueueAge         time.Duration
	ChatSummaryCleanupTimeout      time.Duration
	ChatSummaryFinalizeConcurrency int
	ChatSummaryFinalizeCapacity    int
	DrawEnabled                    bool
	DrawWorkers                    int
	DrawQueueSize                  int
	DrawJobTimeout                 time.Duration
	DrawMaxQueueAge                time.Duration
	DrawCleanupTimeout             time.Duration
	DrawFinalizeConcurrency        int
	DrawFinalizeCapacity           int
}

type ImageOptions struct {
	ImageCreator       draw.ImageCreator
	ImageReplier       bottypes.ReplySender
	ObservedImageStore imageobserved.Repository
	MediaClient        iris.MediaClient
	DrawStateStore     draw.StateRepository
}

type SessionManagementOptions struct {
	Catalog            sessioncmd.Catalog  // nil이면 세션 관리 비활성화
	MetadataRepo       sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxCount    int                 // 유저별 세션 최대 수
	SessionMaxListSize int                 // 세션 목록 최대 항목 수
	SessionMaxPinned   int                 // 핀 세션 최대 수
	DefaultChatModel   string              // 시스템 기본 모델
}

// StructuredOutputOptions는 질문 답변의 유일한 경로인 structured output의 schema와 renderer다. 둘 다 필수다.
type StructuredOutputOptions struct {
	StructuredOutputSchema   map[string]any
	StructuredOutputRenderer structuredOutputRenderer
}

type StreamOptions struct {
	StreamGenerationTimeout time.Duration
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
}

func validateServiceOptions(opts *Options) error {
	if opts == nil {
		return nil
	}

	if reflectutil.IsNil(opts.MarkdownReplier) {
		return errors.New("markdown replier is required")
	}

	if err := validateWorkerOptions(opts); err != nil {
		return fmt.Errorf("validate worker options: %w", err)
	}

	if err := validateSessionLimits(opts); err != nil {
		return fmt.Errorf("validate session limits: %w", err)
	}

	if err := workerbudget.ValidateAskTimeout(
		opts.CommandAskJobTimeout,
		opts.StreamGenerationTimeout,
		opts.CommandCleanupTimeout,
		opts.webSearchGroundingBudget(),
	); err != nil {
		return fmt.Errorf("validate command ask timeout budget: %w", err)
	}

	if err := workerbudget.ValidateImageTimeout(
		opts.CommandImageJobTimeout,
		media.MaxMediaCount,
		media.ImageDownloadTimeout,
		opts.ImageVisionTimeout,
	); err != nil {
		return fmt.Errorf("validate command image timeout budget: %w", err)
	}

	if err := validateMentionInboxOptions(opts); err != nil {
		return fmt.Errorf("validate mention inbox options: %w", err)
	}

	if opts.MediaClient != nil && reflectutil.IsNil(opts.MediaClient) {
		return errors.New("media client must not be a typed nil")
	}

	if len(opts.StructuredOutputSchema) == 0 {
		return errors.New("structured output schema is required")
	}

	if opts.StructuredOutputRenderer == nil {
		return errors.New("structured output renderer is required")
	}

	if opts.AnswerRenderer == nil {
		return errors.New("answer renderer is required")
	}

	return nil
}

func validateWorkerOptions(opts *Options) error {
	// 시간 예산과 보존 기간은 config가 기본값과 검증을 소유한다. 0 이하를 여기서 조용히 바꾸지 않고 거절한다.
	if opts.AIUsageRetentionDays <= 0 {
		return errors.New("ai usage retention days must be positive")
	}

	positiveDurations := map[string]time.Duration{
		"generation timeout":             opts.GenerationTimeout,
		"stream notify first delay":      opts.StreamNotifyFirstDelay,
		"stream notify second delay":     opts.StreamNotifySecondDelay,
		"image vision timeout":           opts.ImageVisionTimeout,
		"image vision min budget":        opts.ImageVisionMinBudget,
		"session append timeout":         opts.SessionAppendTimeout,
		"question status lookup timeout": opts.QuestionStatusLookupTimeout,
		"ai usage write timeout":         opts.AIUsageWriteTimeout,
		"ai usage prune timeout":         opts.AIUsagePruneTimeout,
		"command max queue age":          opts.CommandMaxQueueAge,
		"command cleanup timeout":        opts.CommandCleanupTimeout,
		"command stock timeout":          opts.CommandStockJobTimeout,
		"summary job timeout":            opts.ChatSummaryJobTimeout,
		"summary max queue age":          opts.ChatSummaryMaxQueueAge,
		"summary cleanup timeout":        opts.ChatSummaryCleanupTimeout,
	}
	if opts.WebSearchGrounder != nil {
		positiveDurations["web search grounding timeout"] = opts.WebSearchGroundingTimeout
	}

	if opts.DrawEnabled {
		positiveDurations["draw job timeout"] = opts.DrawJobTimeout
		positiveDurations["draw max queue age"] = opts.DrawMaxQueueAge
		positiveDurations["draw cleanup timeout"] = opts.DrawCleanupTimeout
	}

	for name, value := range positiveDurations {
		if value <= 0 {
			return fmt.Errorf("%s must be positive", name)
		}
	}

	return nil
}

func validateSessionLimits(opts *Options) error {
	if opts.Catalog == nil {
		return nil
	}

	if opts.SessionMaxCount <= 0 || opts.SessionMaxListSize <= 0 || opts.SessionMaxPinned <= 0 {
		return errors.New("session max count, list size and pinned must be positive")
	}

	return nil
}

func validateMentionInboxOptions(opts *Options) error {
	if opts == nil || !opts.MentionInboxEnabled {
		return nil
	}

	if reflectutil.IsNil(opts.MentionInboxRepository) {
		return errors.New("mention inbox repository is required when mention inbox is enabled")
	}

	if reflectutil.IsNil(opts.MentionInboxFailureRepository) {
		return errors.New("mention inbox failure repository is required when the mention inbox repository is configured")
	}

	return nil
}

func (opts *Options) webSearchGroundingBudget() time.Duration {
	if opts == nil || opts.WebSearchGrounder == nil {
		return 0
	}

	return opts.WebSearchGroundingTimeout
}
