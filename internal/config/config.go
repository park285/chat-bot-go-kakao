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

type ChatProvider string

const (
	ChatProviderOpenAI    ChatProvider = "openai"
	ChatProviderDeepSeek  ChatProvider = "deepseek"
	ChatProviderVertex    ChatProvider = "vertex"
	ChatProviderAnthropic ChatProvider = "anthropic"
	ChatProviderGemini    ChatProvider = "gemini"
)

func (p ChatProvider) UsesOpenAIChat() bool { return p == ChatProviderOpenAI }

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

func (p ChatProvider) RejectsNativeWebSearch() bool { return p == ChatProviderDeepSeek }

type WebSearchMode string

const (
	WebSearchModeDisabled          WebSearchMode = "disabled"
	WebSearchModeNative            WebSearchMode = "native"
	WebSearchModeAnthropicMessages WebSearchMode = "anthropic_messages"
)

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

type IrisClientConfig struct {
	IrisBaseURL       string
	IrisTransport     string
	IrisH3CACertFile  string
	IrisH3ServerName  string
	IrisBotToken      string
	IrisClientTimeout time.Duration
}

type IrisConfig struct {
	IrisClientConfig

	IrisWebhookToken string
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
	DrawEnabled                 bool
	DrawWorkers                 int
	DrawQueueSize               int
}

type AIUsageConfig struct {
	AIUsageRetentionDays        int
	QuestionStatusLookupTimeout time.Duration
	AIUsageWriteTimeout         time.Duration
	AIUsagePruneTimeout         time.Duration
}

type DatabaseConfig struct {
	DatabaseURL               string
	DatabaseMaxOpenConns      int
	DatabaseQuotaMaxOpenConns int
	DatabaseConnMaxLifetime   time.Duration
	DatabaseConnMaxIdleTime   time.Duration
}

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
}

type ObservabilityConfig struct {
	MetricsEnabled       bool
	MetricsPublicEnabled bool
	ReadyCacheTTL        time.Duration
	ReadyTimeout         time.Duration

	MetricsListenAddr       string
	MetricsAllowNonLoopback bool
	MetricsAuthToken        string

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

	WorkerProfile         *BotWorkerProfile
	WorkerShutdownTimeout time.Duration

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

type SessionConfig struct {
	TTL                time.Duration
	MaxCount           int
	MaxPinned          int
	MaxListSize        int
	IndexPruneInterval time.Duration
	AppendTimeout      time.Duration
}
