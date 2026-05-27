package config

import (
	"log/slog"
	"time"
)

const (
	ImageBackendIMA2         = "ima2"
	ImageBackendCLIProxy     = "cliproxy"
	ImageBackendGeminiAPI    = "gemini_api"
	ImageBackendGeminiVertex = "gemini_vertex"
	DefaultImageBackends     = ImageBackendCLIProxy + "," + ImageBackendGeminiAPI + "," + ImageBackendGeminiVertex
	DefaultIMA2ImageSize     = "1024x1536"
)

type Config struct {
	ServerPort int
	LogLevel   slog.Level
	LogFormat  string
	LogDir     string
	LogFile    string

	OTelServiceName      string
	OTelServiceVersion   string
	OTelEnvironment      string
	OTelExporterEndpoint string
	OTelExporterInsecure bool
	OTelTraceSampleRatio float64
	MetricsEnabled       bool
	MetricsPublicEnabled bool
	ReadyCacheTTL        time.Duration

	AdminEnabled             bool
	AdminToken               string
	AdminUserIDs             []string
	AdminUserRoles           map[string]string
	AdminRoomIDs             []string
	BannedUserIDs            []string
	ImageThreadGraftReady    bool
	PlaintextRenderEnabled   bool
	LongTermMemoryEnabled    bool
	PromptsStructuredOutputs bool
	AdminRateLimit           int
	AdminRateWindow          time.Duration
	AdminAuditMaxEntries     int
	AdminAuditRetention      time.Duration

	IrisBaseURL             string
	IrisTransport           string
	IrisRequireHTTP2        bool
	IrisH3CACertFile        string
	IrisH3ServerName        string
	IrisMaxIdleConns        int
	IrisMaxIdleConnsPerHost int
	IrisWebhookToken        string
	IrisBotToken            string

	CLIProxyBaseURL             string
	CLIProxyAPIKey              string
	CLIProxyModel               string
	CLIProxyProvider            string
	CLIProxyReasoningEffort     string
	CLIProxyTemperature         float64
	CLIProxyMaxIdleConns        int
	CLIProxyMaxIdleConnsPerHost int
	CLIProxyBreakerEnabled      bool
	CLIProxyBreakerInterval     time.Duration
	CLIProxyBreakerOpenTimeout  time.Duration
	CLIProxyBreakerFailureCount uint32
	CLIProxyBreakerHalfOpenMax  uint32

	GeminiAPIKey             string
	GCPProject               string
	GCPLocation              string
	GCPIndexLocation         string
	GCPImageLocation         string
	GeminiIndexModel         string
	GeminiEmbeddingModel     string
	GeminiEmbeddingDim       int
	GeminiVisionModel        string
	GeminiImageGenModel      string
	GeminiImageAPIKey        string
	GeminiImageFallbackModel string
	ImageBackends            []string
	IMA2ServerURL            string
	IMA2ImageSize            string
	ImageQuotaDaily          int
	ImageQuotaFailOpen       bool
	ImageQuotaExemptRoomIDs  []string
	ImageQuotaExemptUserIDs  []string
	CommandWorkers           int
	CommandQueueSize         int
	DrawWorkers              int
	DrawQueueSize            int
	DrawWorkerProfile        DrawWorkerProfile

	ValkeyURL          string
	ValkeyDisableCache bool
	Session            SessionConfig

	MemoryServiceBaseURL               string
	MemoryServiceToken                 string
	MemoryServiceTimeout               time.Duration
	MemoryServiceDialTimeout           time.Duration
	MemoryServiceResponseHeaderTimeout time.Duration
	MemoryServiceIdleConnTimeout       time.Duration
	MemoryServiceMaxIdleConns          int
	MemoryServiceMaxIdleConnsPerHost   int

	DatabaseURL                     string
	DatabaseBootstrapEnabled        bool
	DatabaseMaxOpenConns            int
	DatabaseMaxIdleConns            int
	DatabaseConnMaxLifetime         time.Duration
	DatabaseConnMaxIdleTime         time.Duration
	MemoryTopK                      int
	MemoryMinScore                  float64
	MemoryContextLimit              int
	MemoryScoreSemanticWeight       float64
	MemoryScoreImportanceWeight     float64
	MemoryScoreFreshnessWeight      float64
	MemoryFreshnessHalfLife         time.Duration
	MemorySearchCandidateMultiplier int
	MemoryHNSWEFSearch              int
	MemoryHNSWIterativeScan         string
	IndexingTimeout                 time.Duration
	MemoryIndexWorkers              int
	MemoryIndexQueueSize            int
	MemoryIndexRateLimit            float64
	MemoryIndexRateBurst            int
	MemoryCaptureStreamKey          string
	MemoryCaptureDLQStreamKey       string
	MemoryCaptureConsumerGroup      string
	MemoryCaptureConsumerCount      int
	MemoryCaptureMaxRetries         int
	MemoryCaptureClaimIdle          time.Duration
	PromptImprovementLogPath        string

	WebhookWorkerCount    int
	WebhookQueueSize      int
	WebhookEnqueueTimeout time.Duration
	WebhookHandlerTimeout time.Duration
	WorkerProfileVersion  int
	WorkerProfileHash     string
	WebhookDedupTTL       time.Duration
	WebhookDedupTimeout   time.Duration
	WebhookMaxBodyBytes   int64

	HTTPTransports      []string
	H2CAddr             string
	H3Addr              string
	H3CertFile          string
	H3KeyFile           string
	H3ClientCAFile      string
	H3RequireClientCert bool
	H3RequireWebhook    bool
	H3QlogDir           string

	HTTPReadHeaderTimeout time.Duration
	HTTPReadTimeout       time.Duration
	HTTPWriteTimeout      time.Duration
	HTTPIdleTimeout       time.Duration
	HTTPShutdownTimeout   time.Duration

	IrisClientTimeout         time.Duration
	IrisDialTimeout           time.Duration
	IrisResponseHeaderTimeout time.Duration
	IrisIdleConnTimeout       time.Duration

	CLIProxyTimeout               time.Duration
	CLIProxyStreamTimeout         time.Duration // 스트리밍 generation context timeout (기본 3분)
	StreamNotifyFirstDelay        time.Duration // 1차 알림 지연 (기본 10초)
	StreamNotifySecondDelay       time.Duration // 2차 알림 지연 (기본 40초)
	LawKeywordExtractionTimeout   time.Duration
	CLIProxyDialTimeout           time.Duration
	CLIProxyResponseHeaderTimeout time.Duration
	CLIProxyIdleConnTimeout       time.Duration
	GeminiTimeout                 time.Duration
	ImageVisionTimeout            time.Duration
	ImageVisionMinBudget          time.Duration

	MessagesPath         string
	PromptsPath          string
	ResponseSchemaDir    string
	UILabelsPath         string
	ResponseRendererPath string
	UserTemplatesDir     string
	HangangCommentsPath  string
	HangangAPITimeout    time.Duration

	GuardEnabled      bool
	GuardThreshold    float64
	GuardRulepacksDir string
	GuardCacheSize    int
	GuardCacheTTL     time.Duration

	// Law Bot
	LawBotBeopmangURL string
	LawBotMaxArticles int
	LawBotMaxCases    int
}

// SessionConfig는 세션 관리 및 자동 압축 설정을 그룹화한다.
type SessionConfig struct {
	TTL                time.Duration // SESSION_TTL (기본 24h)
	MaxTurns           int           // SESSION_MAX_TURNS (기본 30)
	MaxCount           int           // SESSION_MAX_COUNT (기본 50)
	MaxPinned          int           // SESSION_MAX_PINNED (기본 10)
	MaxListSize        int           // SESSION_MAX_LIST_SIZE (기본 20)
	IndexPruneInterval time.Duration // SESSION_INDEX_PRUNE_INTERVAL (기본 1h)
	AllowedModels      []string      // SESSION_ALLOWED_MODELS (기본: gpt-5.5, gpt-5.4, gpt-5.4-mini, gemini-3.1-pro-preview)
	TemperatureMin     float64       // 고정 completion temperature 하한 (항상 1.0)
	TemperatureMax     float64       // 고정 completion temperature 상한 (항상 1.0)
}
