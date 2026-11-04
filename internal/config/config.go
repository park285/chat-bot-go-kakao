package config

import (
	"log/slog"
	"time"
)

const (
	DefaultChatModel                   = "gpt-5.6-terra"
	DefaultVertexChatModel             = "gemini-4-argon"
	DefaultImageGenerationModel        = DefaultChatModel
	DefaultImageEditModel              = "gpt-image-2"
	DefaultImageGenerationSize         = "1024x1536"
	DefaultImageGenerationQuality      = "high"
	DefaultImageGenerationModeration   = "low"
	DefaultImageGroundingTimeout       = 10 * time.Minute
	DefaultImageGroundingHeaderTimeout = 10 * time.Minute
	DefaultAITimeout                   = 3 * time.Minute
	DefaultAIResponseHeaderTimeout     = 2 * time.Minute
)

// ChatProvider는 CHAT_PROVIDER의 닫힌 집합이다. LoadBot이 trim·소문자 정규화와 기본값을 한 번만 적용하고,
// 소비자는 다시 정규화하지 않고 아래 술어로 배선을 정한다.
type ChatProvider string

const (
	ChatProviderOpenAI    ChatProvider = "openai"
	ChatProviderDeepSeek  ChatProvider = "deepseek"
	ChatProviderVertex    ChatProvider = "vertex"
	ChatProviderAnthropic ChatProvider = "anthropic"
	ChatProviderGemini    ChatProvider = "gemini"
)

// UsesOpenAIChat은 질문 생성이 OpenAI client를 쓰는지 알린다.
func (p ChatProvider) UsesOpenAIChat() bool { return p == ChatProviderOpenAI }

// HasBuiltinSearchTool은 생성 요청 안의 공급자 검색 tool로 native web search를 처리하는 공급자인지 알린다.
func (p ChatProvider) HasBuiltinSearchTool() bool {
	switch p {
	case ChatProviderVertex, ChatProviderGemini, ChatProviderAnthropic:
		return true
	case ChatProviderOpenAI, ChatProviderDeepSeek:
		return false
	default:
		return false
	}
}

// RejectsNativeWebSearch는 native web search를 지원하지 않아 disabled나 anthropic_messages가 필요한 공급자인지 알린다.
func (p ChatProvider) RejectsNativeWebSearch() bool { return p == ChatProviderDeepSeek }

// WebSearchMode는 WEB_SEARCH_MODE의 닫힌 집합이다. LoadBot이 한 번만 정규화한다.
type WebSearchMode string

const (
	WebSearchModeDisabled          WebSearchMode = "disabled"
	WebSearchModeNative            WebSearchMode = "native"
	WebSearchModeAnthropicMessages WebSearchMode = "anthropic_messages"
)

// UsesSeparateGrounding은 final generation 앞에 별도 grounding 호출이 있는 모드인지 알린다.
func (m WebSearchMode) UsesSeparateGrounding() bool { return m == WebSearchModeAnthropicMessages }

type ChatProviderConfig struct {
	ChatProvider         ChatProvider
	VertexProject        string
	VertexLocation       string
	VertexThinkingLevel  string
	AnthropicAPIKey      string
	AnthropicWorkspaceID string
	AnthropicEffort      string
	GeminiAPIKey         string
	GeminiThinkingLevel  string
}

type IrisConfig struct {
	IrisBaseURL       string
	IrisTransport     string
	IrisH3CACertFile  string
	IrisH3ServerName  string
	IrisWebhookToken  string
	IrisBotToken      string
	IrisClientTimeout time.Duration
}

type AIConfig struct {
	OpenAIAPIKey                 string
	DeepSeekAPIKey               string
	ChatModel                    string
	ChatReasoningEffort          string
	AIMaxIdleConns               int
	AIMaxIdleConnsPerHost        int
	AIBreakerEnabled             bool
	AIBreakerInterval            time.Duration
	AIBreakerOpenTimeout         time.Duration
	AIBreakerFailureCount        uint32
	AIBreakerHalfOpenMax         uint32
	AITimeout                    time.Duration
	AIStreamTimeout              time.Duration
	AIDialTimeout                time.Duration
	AIResponseHeaderTimeout      time.Duration
	AIIdleConnTimeout            time.Duration
	AIModelContextWindows        map[string]int
	AIModelContextWindowFallback int
}

type ImageConfig struct {
	ImageGenerationModel        string
	ImageEditModel              string
	ImageGenerationSize         string
	ImageGenerationQuality      string
	ImageGenerationModeration   string
	ImageGroundingTimeout       time.Duration
	ImageGroundingHeaderTimeout time.Duration
	ImageQuotaDaily             int
	ImageQuotaDisabled          bool
	ImageQuotaExemptRoomIDs     []string
	ImageQuotaExemptUserIDs     []string
	ImageVisionTimeout          time.Duration
	ImageVisionMinBudget        time.Duration
	ImageVisionModel            string
	CommandWorkers              int
	CommandQueueSize            int
	DrawEnabled                 bool // worker profile의 draw.executor.enabled에서만 적용한다.
	DrawWorkers                 int
	DrawQueueSize               int
}

type AIUsageConfig struct {
	AIUsageRetentionDays        int
	QuestionStatusLookupTimeout time.Duration
	AIUsageWriteTimeout         time.Duration
	AIUsagePruneTimeout         time.Duration
	aiUsageConfigLoaded         bool
}

type DatabaseConfig struct {
	DatabaseURL               string
	DatabaseMaxOpenConns      int
	DatabaseQuotaMaxOpenConns int
	DatabaseConnMaxLifetime   time.Duration
	DatabaseConnMaxIdleTime   time.Duration
}

// ValkeyConfig는 직접 접속과 Sentinel 접속 중 하나만 선택한다.
// Sentinel 장애 시 직접 주소로 돌아가면 옛 primary에 쓸 수 있으므로 대체 경로를 두지 않는다.
type ValkeyConfig struct {
	ValkeyURL               string
	ValkeyDisableCache      bool
	ValkeySentinelMasterSet string
	ValkeySentinelAddrs     []string
	ValkeyUsername          string
	ValkeyPassword          string
	ValkeySentinelUsername  string
	ValkeySentinelPassword  string
	ValkeyTLSCAFile         string
}

type WebhookConfig struct {
	WebhookEnqueueTimeout time.Duration
	WebhookDedupTimeout   time.Duration
	WebhookMaxBodyBytes   int64
}

type WorkerJobConfig struct {
	InboxWorkers                   int
	InboxQueueSize                 int
	InboxJobTimeout                time.Duration
	InboxMaxQueueAge               time.Duration
	InboxCleanupTimeout            time.Duration
	InboxFinalizeConcurrency       int
	InboxFinalizeCapacity          int
	InboxPollInterval              time.Duration
	InboxClaimBatchSize            int
	InboxProcessingLease           time.Duration
	InboxRetryBaseDelay            time.Duration
	InboxMaxAttempts               int
	InboxTerminalRetention         time.Duration
	InboxPruneInterval             time.Duration
	InboxPruneBatchSize            int
	InboxPruneMaxBatches           int
	CommandAskJobTimeout           time.Duration
	CommandImageJobTimeout         time.Duration
	CommandStockJobTimeout         time.Duration
	CommandMaxQueueAge             time.Duration
	CommandCleanupTimeout          time.Duration
	CommandFinalizeConcurrency     int
	CommandFinalizeCapacity        int
	DrawJobTimeout                 time.Duration
	DrawMaxQueueAge                time.Duration
	DrawCleanupTimeout             time.Duration
	DrawFinalizeConcurrency        int
	DrawFinalizeCapacity           int
	DrawPrimaryTimeout             time.Duration
	DrawCleanupReserve             time.Duration
	ChatSummaryWorkers             int
	ChatSummaryQueueSize           int
	ChatSummaryJobTimeout          time.Duration
	ChatSummaryMaxQueueAge         time.Duration
	ChatSummaryCleanupTimeout      time.Duration
	ChatSummaryFinalizeConcurrency int
	ChatSummaryFinalizeCapacity    int
	CompactionWorkers              int
	CompactionQueueSize            int
	CompactionJobTimeout           time.Duration
	CompactionMaxQueueAge          time.Duration
	CompactionCleanupTimeout       time.Duration
	CompactionFinalizeConcurrency  int
	CompactionFinalizeCapacity     int
}

type MentionInboxConfig struct {
	MentionInboxEnabled         bool
	MentionInboxDisabledRoomIDs []string
	MentionInboxDisabledUserIDs []string
	MentionInboxRecentWindow    time.Duration
	MentionInboxRetention       time.Duration
	MentionInboxPruneInterval   time.Duration
	MentionInboxPruneBatchSize  int
}

type HTTPServerConfig struct {
	HTTPReadHeaderTimeout time.Duration
	HTTPReadTimeout       time.Duration
	HTTPWriteTimeout      time.Duration
	HTTPIdleTimeout       time.Duration
	HTTPShutdownTimeout   time.Duration
}

type H3Config struct {
	H3Addr     string
	H3CertFile string
	H3KeyFile  string
	H3QlogDir  string
}

type ObservabilityConfig struct {
	OTelServiceName      string
	OTelServiceVersion   string
	OTelEnvironment      string
	OTelExporterEndpoint string
	OTelExporterInsecure bool
	OTelTraceSampleRatio float64
	MetricsEnabled       bool
	MetricsPublicEnabled bool
	ReadyCacheTTL        time.Duration
	ReadyTimeout         time.Duration

	// MetricsListenAddr: Prometheus scrape용 평문 HTTP/1.1 /metrics 전용 리스너 주소.
	// 운영 표면이 H3 전용이라 Prometheus가 직접 scrape하지 못해 분리한다(PR-P1-05).
	// 빈 값이면 비활성. Quadlet unit(chatbotgo-bot.container)이 127.0.0.1로만 publish한다.
	MetricsListenAddr       string
	MetricsAllowNonLoopback bool
	MetricsAuthToken        string

	// PprofListenAddr: net/http/pprof 디버그 리스너 주소.
	// 빈 값이면 비활성. loopback 바인딩 전제, Quadlet unit(chatbotgo-bot.container)이 127.0.0.1로만 publish한다(PR-P0-04).
	PprofListenAddr string

	PprofAllowNonLoopback bool

	ReadyRuntimePublic bool
}

type AdminConfig struct {
	AdminEnabled         bool
	AdminToken           string
	AdminUserIDs         []string
	AdminUserRoles       map[string]string
	AdminRoomIDs         []string
	AdminRateLimit       int
	AdminRateWindow      time.Duration
	AdminAuditMaxEntries int
	AdminAuditRetention  time.Duration
}

type GuardConfig struct {
	GuardEnabled      bool
	GuardRulepacksDir string
	GuardCacheSize    int
	GuardCacheTTL     time.Duration

	GuardEscalationEnabled   bool
	GuardEscalationWindow    time.Duration
	GuardEscalationThreshold int
	GuardEscalationBaseMute  time.Duration
	GuardEscalationMaxMute   time.Duration
}

type WebSearchConfig struct {
	WebSearchMode             WebSearchMode
	WebSearchAnthropicBaseURL string
	WebSearchAnthropicAPIKey  string
	WebSearchAnthropicModel   string
	WebSearchAnthropicMaxUses int
	WebSearchGroundingTimeout time.Duration
}

type TossInvestConfig struct {
	TossInvestEnabled      bool
	TossInvestClientID     string
	TossInvestClientSecret string
}

type AssetPathsConfig struct {
	MessagesPath         string
	PromptsPath          string
	PersonasPath         string
	SkillsDir            string
	ResponseSchemaDir    string
	UILabelsPath         string
	ResponseRendererPath string
	HangangCommentsPath  string
	HangangAPIURL        string
	HangangAPITimeout    time.Duration
}

type StreamConfig struct {
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
}

type Config struct {
	ObservabilityConfig
	AdminConfig
	IrisConfig
	ChatProviderConfig
	AIConfig
	ImageConfig
	AIUsageConfig

	DatabaseConfig
	ValkeyConfig
	WorkerJobConfig
	MentionInboxConfig

	WebhookConfig
	HTTPServerConfig
	H3Config

	StreamConfig
	AssetPathsConfig
	GuardConfig
	WebSearchConfig
	TossInvestConfig

	WorkerProfile *BotWorkerProfile
	// WorkerShutdownTimeout은 종료 시 전체 워커의 처리 완료 대기 시간을 제한한다.
	WorkerShutdownTimeout time.Duration

	ServerPort    int
	LogLevel      slog.Level
	LogFormat     string
	LogDir        string
	LogFile       string
	LogMaxSizeMB  int
	LogMaxBackups int
	LogMaxAgeDays int
	LogCompress   bool

	Session SessionConfig

	BannedUserIDs                []string
	BannedRoomIDs                []string
	DesignatedUserNames          map[string]string
	NicknameHistoryDisplayLimits map[string]int
}

// SessionConfig는 세션 관리 및 자동 압축 설정을 그룹화한다.
type SessionConfig struct {
	TTL                time.Duration // SESSION_TTL (기본 24h)
	MaxCount           int           // SESSION_MAX_COUNT (기본 50)
	MaxPinned          int           // SESSION_MAX_PINNED (기본 10)
	MaxListSize        int           // SESSION_MAX_LIST_SIZE (기본 20)
	IndexPruneInterval time.Duration // SESSION_INDEX_PRUNE_INTERVAL (기본 1h)
	AppendTimeout      time.Duration // SESSION_APPEND_TIMEOUT (기본 3s): 답변 뒤 session turn append의 Valkey 시간 예산
}
