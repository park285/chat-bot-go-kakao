package config

import (
	"fmt"
	"log/slog"
	"os"
	"strings"
	"time"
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

	AdminEnabled         bool
	AdminToken           string
	AdminUserIDs         []string
	AdminUserRoles       map[string]string
	AdminRoomIDs         []string
	AdminRateLimit       int
	AdminRateWindow      time.Duration
	AdminAuditMaxEntries int
	AdminAuditRetention  time.Duration

	IrisBaseURL             string
	IrisWebhookToken        string
	IrisBotToken            string
	IrisTransport           string
	IrisRequireHTTP2        bool
	IrisMaxIdleConns        int
	IrisMaxIdleConnsPerHost int

	CLIProxyBaseURL             string
	CLIProxyAPIKey              string
	CLIProxyModel               string
	CLIProxyReasoningEffort     string
	CLIProxyTemperature         float64
	CLIProxyMaxIdleConns        int
	CLIProxyMaxIdleConnsPerHost int
	CLIProxyBreakerEnabled      bool
	CLIProxyBreakerInterval     time.Duration
	CLIProxyBreakerOpenTimeout  time.Duration
	CLIProxyBreakerFailureCount uint32
	CLIProxyBreakerHalfOpenMax  uint32

	GeminiAPIKey         string
	GeminiIndexModel     string
	GeminiEmbeddingModel string
	GeminiEmbeddingDim   int

	ValkeyURL          string
	ValkeyDisableCache bool
	SessionTTL         time.Duration
	SessionMaxTurns    int

	MemoryServiceBaseURL string
	MemoryServiceToken   string
	MemoryServiceTimeout time.Duration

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
	MemoryCaptureMaxRetries         int
	MemoryCaptureClaimIdle          time.Duration
	HololiveCorpusEnabled           bool
	HololiveCorpusScope             string
	HololiveCorpusTopK              int
	HololiveCorpusMinScore          float64
	HololiveCorpusContextLimit      int

	WebhookWorkerCount    int
	WebhookQueueSize      int
	WebhookEnqueueTimeout time.Duration
	WebhookHandlerTimeout time.Duration
	WebhookDedupTTL       time.Duration
	WebhookDedupTimeout   time.Duration
	WebhookMaxBodyBytes   int64

	HTTPReadHeaderTimeout time.Duration
	HTTPIdleTimeout       time.Duration
	HTTPShutdownTimeout   time.Duration

	IrisClientTimeout         time.Duration
	IrisDialTimeout           time.Duration
	IrisResponseHeaderTimeout time.Duration
	IrisIdleConnTimeout       time.Duration

	CLIProxyTimeout               time.Duration
	CLIProxyDialTimeout           time.Duration
	CLIProxyResponseHeaderTimeout time.Duration
	CLIProxyIdleConnTimeout       time.Duration
	GeminiTimeout                 time.Duration

	MessagesPath string
	PromptsPath  string

	GuardEnabled      bool
	GuardThreshold    float64
	GuardRulepacksDir string
	GuardCacheSize    int
	GuardCacheTTL     time.Duration
}

func Load() (*Config, error) {
	return LoadBot()
}

func LoadBot() (*Config, error) {
	cfg, err := load("bot")
	if err != nil {
		return nil, err
	}
	if err := cfg.ValidateBot(); err != nil {
		return nil, err
	}
	return cfg, nil
}

func LoadMemory() (*Config, error) {
	cfg, err := load("memory")
	if err != nil {
		return nil, err
	}
	if err := cfg.ValidateMemory(); err != nil {
		return nil, err
	}
	return cfg, nil
}

func load(role string) (*Config, error) {
	if err := loadDotEnvFile(".env"); err != nil {
		return nil, fmt.Errorf("load .env: %w", err)
	}

	level, err := parseLogLevel(env("LOG_LEVEL", "info"))
	if err != nil {
		return nil, err
	}

	cfg := loadConfigFromEnv(level)
	applyRoleDefaults(cfg, role)
	return cfg, nil
}

func loadConfigFromEnv(level slog.Level) *Config {
	cfg := &Config{
		ServerPort:                  envInt("SERVER_PORT", 30001),
		LogLevel:                    level,
		LogFormat:                   env("LOG_FORMAT", "json"),
		LogDir:                      env("LOG_DIR", "logs"),
		LogFile:                     env("LOG_FILE", "bot.log"),
		OTelServiceName:             env("OTEL_SERVICE_NAME", "chat-bot-go-kakao"),
		OTelServiceVersion:          strings.TrimSpace(os.Getenv("OTEL_SERVICE_VERSION")),
		OTelEnvironment:             strings.TrimSpace(os.Getenv("OTEL_ENVIRONMENT")),
		OTelExporterEndpoint:        strings.TrimSpace(os.Getenv("OTEL_EXPORTER_OTLP_ENDPOINT")),
		OTelExporterInsecure:        envBool("OTEL_EXPORTER_OTLP_INSECURE", false),
		OTelTraceSampleRatio:        envFloat("OTEL_TRACE_SAMPLE_RATIO", 0.1),
		MetricsEnabled:              envBool("METRICS_ENABLED", false),
		MetricsPublicEnabled:        envBool("METRICS_PUBLIC_ENABLED", false),
		ReadyCacheTTL:               envDuration("READY_CACHE_TTL", time.Second),
		AdminEnabled:                envBool("ADMIN_ENABLED", false),
		AdminToken:                  envOrFile("ADMIN_TOKEN", ""),
		AdminUserIDs:                envList("ADMIN_USER_IDS"),
		AdminUserRoles:              envMap("ADMIN_USER_ROLES"),
		AdminRoomIDs:                envList("ADMIN_ROOM_IDS"),
		AdminRateLimit:              envInt("ADMIN_RATE_LIMIT", 60),
		AdminRateWindow:             envDuration("ADMIN_RATE_WINDOW", time.Minute),
		AdminAuditMaxEntries:        envInt("ADMIN_AUDIT_MAX_ENTRIES", 500),
		AdminAuditRetention:         envDuration("ADMIN_AUDIT_RETENTION", 30*24*time.Hour),
		IrisBaseURL:                 strings.TrimSpace(os.Getenv("IRIS_BASE_URL")),
		IrisWebhookToken:            envOrFile("IRIS_WEBHOOK_TOKEN", ""),
		IrisBotToken:                envOrFile("IRIS_BOT_TOKEN", ""),
		IrisTransport:               env("IRIS_TRANSPORT", "h2c"),
		IrisRequireHTTP2:            envBool("IRIS_REQUIRE_HTTP2", false),
		IrisMaxIdleConns:            envInt("IRIS_MAX_IDLE_CONNS", 10),
		IrisMaxIdleConnsPerHost:     envInt("IRIS_MAX_IDLE_CONNS_PER_HOST", 10),
		CLIProxyBaseURL:             env("CLIPROXY_BASE_URL", "http://172.17.0.1:8787/v1"),
		CLIProxyAPIKey:              envOrFile("CLIPROXY_API_KEY", ""),
		CLIProxyModel:               env("CHAT_MODEL", "gpt-5.3-codex-spark"),
		CLIProxyReasoningEffort:     strings.TrimSpace(os.Getenv("CLIPROXY_REASONING_EFFORT")),
		CLIProxyTemperature:         envFloat("CLIPROXY_TEMPERATURE", 0.2),
		CLIProxyMaxIdleConns:        envInt("CLIPROXY_MAX_IDLE_CONNS", 20),
		CLIProxyMaxIdleConnsPerHost: envInt("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20),
		CLIProxyBreakerEnabled:      envBool("CLIPROXY_BREAKER_ENABLED", true),
		CLIProxyBreakerInterval:     envDuration("CLIPROXY_BREAKER_INTERVAL", time.Minute),
		CLIProxyBreakerOpenTimeout:  envDuration("CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second),
		CLIProxyBreakerFailureCount: uint32(envInt("CLIPROXY_BREAKER_FAILURE_COUNT", 5)),
		CLIProxyBreakerHalfOpenMax:  uint32(envInt("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1)),
		GeminiAPIKey:                envOrFile("GEMINI_API_KEY", ""),
		GeminiIndexModel:            env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview"),
		GeminiEmbeddingModel:        env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview"),
		GeminiEmbeddingDim:          envInt("MEMORY_EMBED_DIM", 1536),
		ValkeyURL:                   envOrFile("VALKEY_URL", "redis://127.0.0.1:6379/0"),
		ValkeyDisableCache:          envBool("VALKEY_DISABLE_CACHE", true),
		SessionTTL:                  envDuration("SESSION_TTL", 24*time.Hour),
		SessionMaxTurns:             envInt("SESSION_MAX_TURNS", 12),
		MemoryServiceBaseURL:        strings.TrimSpace(os.Getenv("MEMORY_SERVICE_BASE_URL")),
		MemoryServiceToken:          envOrFile("MEMORY_SERVICE_TOKEN", ""),
		MemoryServiceTimeout:        envDuration("MEMORY_SERVICE_TIMEOUT", 5*time.Second),
		DatabaseURL:                 envOrFile("DATABASE_URL", ""),
		DatabaseBootstrapEnabled:    envBool("DATABASE_BOOTSTRAP_ENABLED", true),
		DatabaseMaxOpenConns:        envInt("DATABASE_MAX_OPEN_CONNS", 20),
		DatabaseMaxIdleConns:        envInt("DATABASE_MAX_IDLE_CONNS", 10),
		DatabaseConnMaxLifetime:     envDuration("DATABASE_CONN_MAX_LIFETIME", time.Hour),
		DatabaseConnMaxIdleTime:     envDuration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute),
		MessagesPath:                env("MESSAGES_PATH", "configs/messages.ko.yml"),
		PromptsPath:                 env("PROMPTS_PATH", "configs/prompts.ko.yml"),
		GuardEnabled:                envBool("GUARD_ENABLED", true),
		GuardThreshold:              envFloat("GUARD_THRESHOLD", 0.65),
		GuardRulepacksDir:           env("GUARD_RULEPACKS_DIR", "configs/rulepacks"),
		GuardCacheSize:              envInt("GUARD_CACHE_SIZE", 10000),
		GuardCacheTTL:               envDuration("GUARD_CACHE_TTL", time.Hour),
	}
	applyMemoryEnvConfig(cfg)
	applyWebhookAndTimeoutEnvConfig(cfg)
	return cfg
}

func applyMemoryEnvConfig(cfg *Config) {
	cfg.MemoryTopK = envInt("MEMORY_TOP_K", 5)
	cfg.MemoryMinScore = envFloat("MEMORY_MIN_SCORE", 0.25)
	cfg.MemoryContextLimit = envInt("MEMORY_CONTEXT_LIMIT", 3)
	cfg.MemoryScoreSemanticWeight = envFloat("MEMORY_SCORE_SEMANTIC_WEIGHT", 0.8)
	cfg.MemoryScoreImportanceWeight = envFloat("MEMORY_SCORE_IMPORTANCE_WEIGHT", 0.15)
	cfg.MemoryScoreFreshnessWeight = envFloat("MEMORY_SCORE_FRESHNESS_WEIGHT", 0.05)
	cfg.MemoryFreshnessHalfLife = envDuration("MEMORY_FRESHNESS_HALF_LIFE", 30*24*time.Hour)
	cfg.MemorySearchCandidateMultiplier = envInt("MEMORY_SEARCH_CANDIDATE_MULTIPLIER", 8)
	cfg.MemoryHNSWEFSearch = envInt("MEMORY_HNSW_EF_SEARCH", 100)
	cfg.MemoryHNSWIterativeScan = strings.TrimSpace(os.Getenv("MEMORY_HNSW_ITERATIVE_SCAN"))
	cfg.IndexingTimeout = envDuration("MEMORY_INDEX_TIMEOUT", 20*time.Second)
	cfg.MemoryIndexWorkers = envInt("MEMORY_INDEX_WORKERS", 4)
	cfg.MemoryIndexQueueSize = envInt("MEMORY_INDEX_QUEUE_SIZE", 256)
	cfg.MemoryIndexRateLimit = envFloat("MEMORY_INDEX_RATE_LIMIT", 0)
	cfg.MemoryIndexRateBurst = envInt("MEMORY_INDEX_RATE_BURST", 1)
	cfg.MemoryCaptureStreamKey = env("MEMORY_CAPTURE_STREAM_KEY", "chatbot:memory:capture")
	cfg.MemoryCaptureDLQStreamKey = env("MEMORY_CAPTURE_DLQ_STREAM_KEY", "chatbot:memory:capture:dlq")
	cfg.MemoryCaptureConsumerGroup = env("MEMORY_CAPTURE_CONSUMER_GROUP", "memory-service")
	cfg.MemoryCaptureMaxRetries = envInt("MEMORY_CAPTURE_MAX_RETRIES", 5)
	cfg.MemoryCaptureClaimIdle = envDuration("MEMORY_CAPTURE_CLAIM_IDLE", time.Minute)
	cfg.HololiveCorpusEnabled = envBool("HOLOLIVE_CORPUS_ENABLED", false)
	cfg.HololiveCorpusScope = env("HOLOLIVE_CORPUS_SCOPE", "corpus::hololive:official_profiles_ko")
	cfg.HololiveCorpusTopK = envInt("HOLOLIVE_CORPUS_TOP_K", 4)
	cfg.HololiveCorpusMinScore = envFloat("HOLOLIVE_CORPUS_MIN_SCORE", 0.2)
	cfg.HololiveCorpusContextLimit = envInt("HOLOLIVE_CORPUS_CONTEXT_LIMIT", 3)
}

func applyWebhookAndTimeoutEnvConfig(cfg *Config) {
	cfg.WebhookWorkerCount = envInt("WEBHOOK_WORKER_COUNT", 16)
	cfg.WebhookQueueSize = envInt("WEBHOOK_QUEUE_SIZE", 1000)
	cfg.WebhookEnqueueTimeout = envDuration("WEBHOOK_ENQUEUE_TIMEOUT", 50*time.Millisecond)
	cfg.WebhookHandlerTimeout = envDuration("WEBHOOK_HANDLER_TIMEOUT", 30*time.Second)
	cfg.WebhookDedupTTL = envDuration("WEBHOOK_DEDUP_TTL", 60*time.Second)
	cfg.WebhookDedupTimeout = envDuration("WEBHOOK_DEDUP_TIMEOUT", 200*time.Millisecond)
	cfg.WebhookMaxBodyBytes = envInt64("WEBHOOK_MAX_BODY_BYTES", 64<<10)
	cfg.HTTPReadHeaderTimeout = envDuration("HTTP_READ_HEADER_TIMEOUT", 5*time.Second)
	cfg.HTTPIdleTimeout = envDuration("HTTP_IDLE_TIMEOUT", 120*time.Second)
	cfg.HTTPShutdownTimeout = envDuration("HTTP_SHUTDOWN_TIMEOUT", 10*time.Second)
	cfg.IrisClientTimeout = envDuration("IRIS_CLIENT_TIMEOUT", 10*time.Second)
	cfg.IrisDialTimeout = envDuration("IRIS_DIAL_TIMEOUT", 3*time.Second)
	cfg.IrisResponseHeaderTimeout = envDuration("IRIS_RESPONSE_HEADER_TIMEOUT", 5*time.Second)
	cfg.IrisIdleConnTimeout = envDuration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyTimeout = envDuration("CLIPROXY_TIMEOUT", 45*time.Second)
	cfg.CLIProxyDialTimeout = envDuration("CLIPROXY_DIAL_TIMEOUT", 3*time.Second)
	cfg.CLIProxyResponseHeaderTimeout = envDuration("CLIPROXY_RESPONSE_HEADER_TIMEOUT", 5*time.Second)
	cfg.CLIProxyIdleConnTimeout = envDuration("CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.GeminiTimeout = envDuration("GEMINI_TIMEOUT", 20*time.Second)
}

func applyRoleDefaults(cfg *Config, role string) {
	if strings.TrimSpace(os.Getenv("OTEL_SERVICE_NAME")) == "" && role == "memory" {
		cfg.OTelServiceName = "chat-bot-go-kakao-memory"
	}
	if strings.TrimSpace(os.Getenv("LOG_FILE")) == "" && role == "memory" {
		cfg.LogFile = "memory-service.log"
	}
}
