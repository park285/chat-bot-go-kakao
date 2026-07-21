package config

import (
	"log/slog"
	"time"
)

const (
	FixedChatModel                     = "gpt-5.6-terra"
	DefaultImageGenerationModel        = FixedChatModel
	DefaultImageEditModel              = "gpt-image-2"
	DefaultImageGenerationSize         = "1024x1536"
	DefaultImageGenerationQuality      = "high"
	DefaultImageGenerationModeration   = "low"
	DefaultImageGenerationGrounding    = "force"
	DefaultImageGroundingTimeout       = 10 * time.Minute
	DefaultImageGroundingHeaderTimeout = 10 * time.Minute
	DefaultCLIProxyTimeout             = 3 * time.Minute
	WebSearchModeDisabled              = "disabled"
	WebSearchModeNative                = "native"
)

type IrisConfig struct {
	IrisBaseURL               string
	IrisTransport             string
	IrisH3CACertFile          string
	IrisH3ServerName          string
	IrisMaxIdleConns          int
	IrisMaxIdleConnsPerHost   int
	IrisWebhookToken          string
	IrisWebhookRequireHMAC    bool
	IrisBotToken              string
	IrisClientTimeout         time.Duration
	IrisDialTimeout           time.Duration
	IrisResponseHeaderTimeout time.Duration
	IrisIdleConnTimeout       time.Duration
}

type CLIProxyConfig struct {
	CLIProxyBaseURL               string
	CLIProxyAPIKey                string
	CLIProxyModel                 string
	CLIProxyProvider              string
	FallbackChatModel             string
	FallbackChatProvider          string
	CLIProxyReasoningEffort       string
	CLIProxyTemperature           float64
	CLIProxyMaxIdleConns          int
	CLIProxyMaxIdleConnsPerHost   int
	CLIProxyBreakerEnabled        bool
	CLIProxyBreakerInterval       time.Duration
	CLIProxyBreakerOpenTimeout    time.Duration
	CLIProxyBreakerFailureCount   uint32
	CLIProxyBreakerHalfOpenMax    uint32
	CLIProxyTimeout               time.Duration
	CLIProxyStreamTimeout         time.Duration
	CLIProxyDialTimeout           time.Duration
	CLIProxyResponseHeaderTimeout time.Duration
	CLIProxyIdleConnTimeout       time.Duration
}

type GeminiConfig struct {
	GeminiAPIKey     string
	GCPProject       string
	GCPLocation      string
	GCPIndexLocation string
	GeminiIndexModel string
	GeminiTimeout    time.Duration
}

type ImageConfig struct {
	ImageGenerationEnabled      bool
	ImageGenerationModel        string
	ImageEditModel              string
	ImageGenerationSize         string
	ImageGenerationQuality      string
	ImageGenerationModeration   string
	ImageGenerationGrounding    string
	ImageGroundingTimeout       time.Duration
	ImageGroundingHeaderTimeout time.Duration
	RetiredImageRoutingSet      bool // 은퇴한 이미지 backend 선택 환경변수 설정 여부
	ImageQuotaDaily             int
	ImageQuotaFailOpen          bool
	ImageQuotaDisabled          bool
	ImageQuotaExemptRoomIDs     []string
	ImageQuotaExemptUserIDs     []string
	ImageVisionTimeout          time.Duration
	ImageVisionMinBudget        time.Duration
	ImageThreadGraftReady       bool
	CommandWorkers              int
	CommandQueueSize            int
	DrawWorkers                 int
	DrawQueueSize               int
	DrawWorkerProfile           DrawWorkerProfile
}

type AIUsageConfig struct {
	AIUsageRetentionDays        int
	QuestionStatusLookupTimeout time.Duration
	AIUsageWriteTimeout         time.Duration
	AIUsagePruneTimeout         time.Duration
	aiUsageConfigLoaded         bool
}

type MemoryStoreConfig struct {
	DatabaseURL               string
	DatabaseMaxOpenConns      int
	DatabaseQuotaMaxOpenConns int
	DatabaseMaxIdleConns      int
	DatabaseConnMaxLifetime   time.Duration
	DatabaseConnMaxIdleTime   time.Duration
	MemoryTopK                int
	MemoryContextLimit        int
	IndexingTimeout           time.Duration
	MemoryIndexWorkers        int
	MemoryIndexQueueSize      int
	MemoryIndexRateLimit      float64
	MemoryIndexRateBurst      int
	MemoryRetention           time.Duration
	MemoryPruneInterval       time.Duration
	MemoryPruneBatchSize      int
}

type WebhookConfig struct {
	WebhookWorkerCount         int
	WebhookQueueSize           int
	WebhookEnqueueTimeout      time.Duration
	WebhookHandlerTimeout      time.Duration
	WorkerProfileVersion       int
	WorkerProfileHash          string
	IrisPipelineProfileHash    string
	ChatbotJobProfileHash      string
	EffectiveWorkerProfileHash string
	WebhookDedupTTL            time.Duration
	WebhookDedupTimeout        time.Duration
	WebhookMaxBodyBytes        int64
}

type WorkerJobConfig struct {
	InboxWorkers              int
	InboxQueueSize            int
	InboxJobTimeout           time.Duration
	InboxMaxQueueAge          time.Duration
	InboxCleanupTimeout       time.Duration
	CommandAskJobTimeout      time.Duration
	CommandImageJobTimeout    time.Duration
	CommandLawJobTimeout      time.Duration
	CommandSimJobTimeout      time.Duration
	CommandMaxQueueAge        time.Duration
	CommandCleanupTimeout     time.Duration
	DrawJobTimeout            time.Duration
	DrawMaxQueueAge           time.Duration
	DrawCleanupTimeout        time.Duration
	DrawPrimaryTimeout        time.Duration
	DrawCleanupReserve        time.Duration
	ChatSummaryWorkers        int
	ChatSummaryQueueSize      int
	ChatSummaryJobTimeout     time.Duration
	ChatSummaryMaxQueueAge    time.Duration
	ChatSummaryCleanupTimeout time.Duration
	CaptureMaxQueueAge        time.Duration
	CaptureCleanupTimeout     time.Duration
	CaptureDBCommitReserve    time.Duration
	CompactionWorkers         int
	CompactionQueueSize       int
	CompactionJobTimeout      time.Duration
	CompactionMaxQueueAge     time.Duration
	CompactionCleanupTimeout  time.Duration
	WorkerShutdownTimeout     time.Duration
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
	HTTPTransports        []string
	HTTPReadHeaderTimeout time.Duration
	HTTPReadTimeout       time.Duration
	HTTPWriteTimeout      time.Duration
	HTTPIdleTimeout       time.Duration
	HTTPShutdownTimeout   time.Duration
}

type H3Config struct {
	H3Addr              string
	H3CertFile          string
	H3KeyFile           string
	H3ClientCAFile      string
	H3RequireClientCert bool
	H3RequireWebhook    bool
	H3QlogDir           string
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
	// 운영 표면이 H3+mTLS 전용이라 Prometheus가 직접 scrape하지 못해 분리한다(PR-P1-05).
	// 빈 값이면 비활성. compose에서 127.0.0.1로만 publish한다.
	MetricsListenAddr       string
	MetricsAllowNonLoopback bool
	MetricsAuthToken        string

	// PprofListenAddr: net/http/pprof 디버그 리스너 주소.
	// 빈 값이면 비활성. loopback 바인딩 전제, compose에서 127.0.0.1로만 publish한다(PR-P0-04).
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
	WebSearchMode string
}

type AssetPathsConfig struct {
	MessagesPath         string
	PromptsPath          string
	ResponseSchemaDir    string
	UILabelsPath         string
	ResponseRendererPath string
	UserTemplatesDir     string
	HangangCommentsPath  string
	HangangAPIURL        string
	HangangFallbackURL   string
	HangangAPITimeout    time.Duration
}

type LawBotConfig struct {
	LawBotBeopmangURL string
	LawBotMaxArticles int
	LawBotMaxCases    int
}

type StreamConfig struct {
	StreamNotifyFirstDelay      time.Duration
	StreamNotifySecondDelay     time.Duration
	LawKeywordExtractionTimeout time.Duration
}

type Config struct {
	ObservabilityConfig
	AdminConfig
	IrisConfig
	CLIProxyConfig
	GeminiConfig
	ImageConfig
	AIUsageConfig

	MemoryStoreConfig
	WorkerJobConfig
	MentionInboxConfig

	WebhookConfig
	HTTPServerConfig
	H3Config

	StreamConfig
	AssetPathsConfig
	GuardConfig
	WebSearchConfig
	LawBotConfig

	ServerPort    int
	LogLevel      slog.Level
	LogFormat     string
	LogDir        string
	LogFile       string
	LogMaxSizeMB  int
	LogMaxBackups int
	LogMaxAgeDays int
	LogCompress   bool

	ValkeyURL          string
	ValkeyDisableCache bool
	Session            SessionConfig

	BannedUserIDs                []string
	BannedRoomIDs                []string
	DesignatedUserNames          map[string]string
	NicknameHistoryDisplayLimits map[string]int
	LongTermMemoryEnabled        bool
	PlaintextRenderEnabled       bool
	PromptsStructuredOutputs     bool
}

// SessionConfig는 세션 관리 및 자동 압축 설정을 그룹화한다.
type SessionConfig struct {
	TTL                            time.Duration // SESSION_TTL (기본 24h)
	MaxTurns                       int           // SESSION_MAX_TURNS (기본 30)
	MaxCount                       int           // SESSION_MAX_COUNT (기본 50)
	MaxPinned                      int           // SESSION_MAX_PINNED (기본 10)
	MaxListSize                    int           // SESSION_MAX_LIST_SIZE (기본 20)
	IndexPruneInterval             time.Duration // SESSION_INDEX_PRUNE_INTERVAL (기본 1h)
	RetiredAllowedModelsConfigured bool          // 은퇴한 SESSION_ALLOWED_MODELS(_FILE) 설정 여부
	TemperatureMin                 float64       // 고정 completion temperature 하한 (항상 1.0)
	TemperatureMax                 float64       // 고정 completion temperature 상한 (항상 1.0)
}
