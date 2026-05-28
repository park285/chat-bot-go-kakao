package bot

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type Options struct {
	AsyncOptions
	SimOptions
	ImageOptions
	LawOptions
	SessionManagementOptions
	StructuredOutputOptions
	StreamOptions

	GenerationTimeout       time.Duration
	ImageVisionTimeout      time.Duration
	ImageVisionMinBudget    time.Duration
	SessionAppendTimeout    time.Duration
	LongTermMemoryEnabled   bool
	BannedUserIDs           []string
	ImageQuotaExemptRoomIDs []string
	ImageQuotaExemptUserIDs []string
	Hangang                 hangangReporter
	ChatAnalytics           chatAnalyticsClient
	ChatSummaryCursorStore  chatSummaryCursorStore
	UserLocker              userLocker
	ProfileLookup           profile.LookupClient
	NicknameHistoryStore    profile.NicknameHistoryStore
	QuotaEnforcer           *quota.Enforcer
	Admin                   *AdminOptions
	AnswerRenderer          func(string) string
	UserTemplateStore       *prompt.UserTemplateStore
	MarkdownReplier         markdownReplier
}

type AsyncOptions struct {
	CaptureTimeout       time.Duration
	CaptureWorkers       int
	CaptureQueueSize     int
	CaptureRateLimit     float64
	CaptureRateBurst     int
	CommandWorkers       int
	CommandQueueSize     int
	ChatSummaryWorkers   int
	ChatSummaryQueueSize int
	DrawWorkers          int
	DrawQueueSize        int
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
	PendingImageStore     image.PendingRepository
	ObservedImageStore    image.ObservedRepository
	DrawStateStore        drawStateRepository
	ImageThreadGraftReady bool
}

type LawOptions struct {
	LawProvider                 *lawbot.Provider
	LawSystemPrompt             string
	LawStructuredSystemPrompt   string
	LawKeywordExtractionPrompt  string
	LawKeywordExtractionTimeout time.Duration
	LawNoResultsMsg             string
}

type SessionManagementOptions struct {
	Catalog               sessionCatalog      // nil이면 세션 관리 비활성화
	MetadataRepo          sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxListSize    int                 // 세션 목록 최대 항목 수 (기본 20)
	SessionMaxPinned      int                 // 핀 세션 최대 수 (기본 10)
	SessionAllowedModels  []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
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
