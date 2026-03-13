package config

import (
	"bufio"
	"errors"
	"fmt"
	"log/slog"
	"os"
	"strconv"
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

	cfg := &Config{
		ServerPort:                      envInt("SERVER_PORT", 30001),
		LogLevel:                        level,
		LogFormat:                       env("LOG_FORMAT", "json"),
		LogDir:                          env("LOG_DIR", "logs"),
		LogFile:                         env("LOG_FILE", "bot.log"),
		OTelServiceName:                 env("OTEL_SERVICE_NAME", "chat-bot-go-kakao"),
		OTelServiceVersion:              strings.TrimSpace(os.Getenv("OTEL_SERVICE_VERSION")),
		OTelEnvironment:                 strings.TrimSpace(os.Getenv("OTEL_ENVIRONMENT")),
		OTelExporterEndpoint:            strings.TrimSpace(os.Getenv("OTEL_EXPORTER_OTLP_ENDPOINT")),
		OTelExporterInsecure:            envBool("OTEL_EXPORTER_OTLP_INSECURE", false),
		OTelTraceSampleRatio:            envFloat("OTEL_TRACE_SAMPLE_RATIO", 0.1),
		MetricsEnabled:                  envBool("METRICS_ENABLED", false),
		MetricsPublicEnabled:            envBool("METRICS_PUBLIC_ENABLED", false),
		ReadyCacheTTL:                   envDuration("READY_CACHE_TTL", time.Second),
		AdminEnabled:                    envBool("ADMIN_ENABLED", false),
		AdminToken:                      envOrFile("ADMIN_TOKEN", ""),
		AdminUserIDs:                    envList("ADMIN_USER_IDS"),
		AdminUserRoles:                  envMap("ADMIN_USER_ROLES"),
		AdminRateLimit:                  envInt("ADMIN_RATE_LIMIT", 60),
		AdminRateWindow:                 envDuration("ADMIN_RATE_WINDOW", time.Minute),
		AdminAuditMaxEntries:            envInt("ADMIN_AUDIT_MAX_ENTRIES", 500),
		AdminAuditRetention:             envDuration("ADMIN_AUDIT_RETENTION", 30*24*time.Hour),
		IrisBaseURL:                     strings.TrimSpace(os.Getenv("IRIS_BASE_URL")),
		IrisWebhookToken:                envOrFile("IRIS_WEBHOOK_TOKEN", ""),
		IrisBotToken:                    envOrFile("IRIS_BOT_TOKEN", ""),
		IrisTransport:                   env("IRIS_TRANSPORT", "h2c"),
		IrisRequireHTTP2:                envBool("IRIS_REQUIRE_HTTP2", false),
		IrisMaxIdleConns:                envInt("IRIS_MAX_IDLE_CONNS", 10),
		IrisMaxIdleConnsPerHost:         envInt("IRIS_MAX_IDLE_CONNS_PER_HOST", 10),
		CLIProxyBaseURL:                 env("CLIPROXY_BASE_URL", "http://172.17.0.1:8787/v1"),
		CLIProxyAPIKey:                  envOrFile("CLIPROXY_API_KEY", ""),
		CLIProxyModel:                   env("CHAT_MODEL", "gpt-5.3-codex-spark"),
		CLIProxyReasoningEffort:         strings.TrimSpace(os.Getenv("CLIPROXY_REASONING_EFFORT")),
		CLIProxyTemperature:             envFloat("CLIPROXY_TEMPERATURE", 0.2),
		CLIProxyMaxIdleConns:            envInt("CLIPROXY_MAX_IDLE_CONNS", 20),
		CLIProxyMaxIdleConnsPerHost:     envInt("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20),
		CLIProxyBreakerEnabled:          envBool("CLIPROXY_BREAKER_ENABLED", true),
		CLIProxyBreakerInterval:         envDuration("CLIPROXY_BREAKER_INTERVAL", time.Minute),
		CLIProxyBreakerOpenTimeout:      envDuration("CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second),
		CLIProxyBreakerFailureCount:     uint32(envInt("CLIPROXY_BREAKER_FAILURE_COUNT", 5)),
		CLIProxyBreakerHalfOpenMax:      uint32(envInt("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1)),
		GeminiAPIKey:                    envOrFile("GEMINI_API_KEY", ""),
		GeminiIndexModel:                env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview"),
		GeminiEmbeddingModel:            env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview"),
		GeminiEmbeddingDim:              envInt("MEMORY_EMBED_DIM", 1536),
		ValkeyURL:                       envOrFile("VALKEY_URL", "redis://127.0.0.1:6379/0"),
		ValkeyDisableCache:              envBool("VALKEY_DISABLE_CACHE", true),
		SessionTTL:                      envDuration("SESSION_TTL", 24*time.Hour),
		SessionMaxTurns:                 envInt("SESSION_MAX_TURNS", 12),
		MemoryServiceBaseURL:            strings.TrimSpace(os.Getenv("MEMORY_SERVICE_BASE_URL")),
		MemoryServiceToken:              envOrFile("MEMORY_SERVICE_TOKEN", ""),
		MemoryServiceTimeout:            envDuration("MEMORY_SERVICE_TIMEOUT", 5*time.Second),
		DatabaseURL:                     envOrFile("DATABASE_URL", ""),
		DatabaseBootstrapEnabled:        envBool("DATABASE_BOOTSTRAP_ENABLED", true),
		DatabaseMaxOpenConns:            envInt("DATABASE_MAX_OPEN_CONNS", 20),
		DatabaseMaxIdleConns:            envInt("DATABASE_MAX_IDLE_CONNS", 10),
		DatabaseConnMaxLifetime:         envDuration("DATABASE_CONN_MAX_LIFETIME", time.Hour),
		DatabaseConnMaxIdleTime:         envDuration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute),
		MemoryTopK:                      envInt("MEMORY_TOP_K", 5),
		MemoryMinScore:                  envFloat("MEMORY_MIN_SCORE", 0.25),
		MemoryContextLimit:              envInt("MEMORY_CONTEXT_LIMIT", 3),
		MemoryScoreSemanticWeight:       envFloat("MEMORY_SCORE_SEMANTIC_WEIGHT", 0.8),
		MemoryScoreImportanceWeight:     envFloat("MEMORY_SCORE_IMPORTANCE_WEIGHT", 0.15),
		MemoryScoreFreshnessWeight:      envFloat("MEMORY_SCORE_FRESHNESS_WEIGHT", 0.05),
		MemoryFreshnessHalfLife:         envDuration("MEMORY_FRESHNESS_HALF_LIFE", 30*24*time.Hour),
		MemorySearchCandidateMultiplier: envInt("MEMORY_SEARCH_CANDIDATE_MULTIPLIER", 8),
		MemoryHNSWEFSearch:              envInt("MEMORY_HNSW_EF_SEARCH", 100),
		MemoryHNSWIterativeScan:         strings.TrimSpace(os.Getenv("MEMORY_HNSW_ITERATIVE_SCAN")),
		IndexingTimeout:                 envDuration("MEMORY_INDEX_TIMEOUT", 20*time.Second),
		MemoryIndexWorkers:              envInt("MEMORY_INDEX_WORKERS", 4),
		MemoryIndexQueueSize:            envInt("MEMORY_INDEX_QUEUE_SIZE", 256),
		MemoryIndexRateLimit:            envFloat("MEMORY_INDEX_RATE_LIMIT", 0),
		MemoryIndexRateBurst:            envInt("MEMORY_INDEX_RATE_BURST", 1),
		MemoryCaptureStreamKey:          env("MEMORY_CAPTURE_STREAM_KEY", "chatbot:memory:capture"),
		MemoryCaptureDLQStreamKey:       env("MEMORY_CAPTURE_DLQ_STREAM_KEY", "chatbot:memory:capture:dlq"),
		MemoryCaptureConsumerGroup:      env("MEMORY_CAPTURE_CONSUMER_GROUP", "memory-service"),
		MemoryCaptureMaxRetries:         envInt("MEMORY_CAPTURE_MAX_RETRIES", 5),
		MemoryCaptureClaimIdle:          envDuration("MEMORY_CAPTURE_CLAIM_IDLE", time.Minute),
		HololiveCorpusEnabled:           envBool("HOLOLIVE_CORPUS_ENABLED", false),
		HololiveCorpusScope:             env("HOLOLIVE_CORPUS_SCOPE", "corpus::hololive:official_profiles_ko"),
		HololiveCorpusTopK:              envInt("HOLOLIVE_CORPUS_TOP_K", 4),
		HololiveCorpusMinScore:          envFloat("HOLOLIVE_CORPUS_MIN_SCORE", 0.2),
		HololiveCorpusContextLimit:      envInt("HOLOLIVE_CORPUS_CONTEXT_LIMIT", 3),
		WebhookWorkerCount:              envInt("WEBHOOK_WORKER_COUNT", 16),
		WebhookQueueSize:                envInt("WEBHOOK_QUEUE_SIZE", 1000),
		WebhookEnqueueTimeout:           envDuration("WEBHOOK_ENQUEUE_TIMEOUT", 50*time.Millisecond),
		WebhookHandlerTimeout:           envDuration("WEBHOOK_HANDLER_TIMEOUT", 30*time.Second),
		WebhookDedupTTL:                 envDuration("WEBHOOK_DEDUP_TTL", 60*time.Second),
		WebhookDedupTimeout:             envDuration("WEBHOOK_DEDUP_TIMEOUT", 200*time.Millisecond),
		WebhookMaxBodyBytes:             envInt64("WEBHOOK_MAX_BODY_BYTES", 64<<10),
		HTTPReadHeaderTimeout:           envDuration("HTTP_READ_HEADER_TIMEOUT", 5*time.Second),
		HTTPIdleTimeout:                 envDuration("HTTP_IDLE_TIMEOUT", 120*time.Second),
		HTTPShutdownTimeout:             envDuration("HTTP_SHUTDOWN_TIMEOUT", 10*time.Second),
		IrisClientTimeout:               envDuration("IRIS_CLIENT_TIMEOUT", 10*time.Second),
		IrisDialTimeout:                 envDuration("IRIS_DIAL_TIMEOUT", 3*time.Second),
		IrisResponseHeaderTimeout:       envDuration("IRIS_RESPONSE_HEADER_TIMEOUT", 5*time.Second),
		IrisIdleConnTimeout:             envDuration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second),
		CLIProxyTimeout:                 envDuration("CLIPROXY_TIMEOUT", 45*time.Second),
		CLIProxyDialTimeout:             envDuration("CLIPROXY_DIAL_TIMEOUT", 3*time.Second),
		CLIProxyResponseHeaderTimeout:   envDuration("CLIPROXY_RESPONSE_HEADER_TIMEOUT", 5*time.Second),
		CLIProxyIdleConnTimeout:         envDuration("CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second),
		GeminiTimeout:                   envDuration("GEMINI_TIMEOUT", 20*time.Second),
		MessagesPath:                    env("MESSAGES_PATH", "configs/messages.ko.yml"),
		PromptsPath:                     env("PROMPTS_PATH", "configs/prompts.ko.yml"),
		GuardEnabled:                    envBool("GUARD_ENABLED", true),
		GuardThreshold:                  envFloat("GUARD_THRESHOLD", 0.65),
		GuardRulepacksDir:               env("GUARD_RULEPACKS_DIR", "configs/rulepacks"),
		GuardCacheSize:                  envInt("GUARD_CACHE_SIZE", 10000),
		GuardCacheTTL:                   envDuration("GUARD_CACHE_TTL", time.Hour),
	}

	if strings.TrimSpace(os.Getenv("OTEL_SERVICE_NAME")) == "" && role == "memory" {
		cfg.OTelServiceName = "chat-bot-go-kakao-memory"
	}
	if strings.TrimSpace(os.Getenv("LOG_FILE")) == "" && role == "memory" {
		cfg.LogFile = "memory-service.log"
	}
	return cfg, nil
}

func (c *Config) Validate() error {
	var problems []string
	problems = append(problems, c.validateShared()...)
	problems = append(problems, c.validateBotSpecific()...)
	problems = append(problems, c.validateMemorySpecific()...)
	if len(problems) > 0 {
		return errors.New(strings.Join(problems, "; "))
	}
	return nil
}

func (c *Config) ValidateBot() error {
	var problems []string
	problems = append(problems, c.validateShared()...)
	problems = append(problems, c.validateBotSpecific()...)
	if len(problems) > 0 {
		return errors.New(strings.Join(problems, "; "))
	}
	return nil
}

func (c *Config) ValidateMemory() error {
	var problems []string
	problems = append(problems, c.validateShared()...)
	problems = append(problems, c.validateMemorySpecific()...)
	if len(problems) > 0 {
		return errors.New(strings.Join(problems, "; "))
	}
	return nil
}

func (c *Config) validateShared() []string {
	var problems []string
	if c.ServerPort <= 0 {
		problems = append(problems, "SERVER_PORT must be positive")
	}
	if c.LogFormat != "" && c.LogFormat != "json" && c.LogFormat != "text" {
		problems = append(problems, "LOG_FORMAT must be json or text")
	}
	if strings.TrimSpace(c.LogDir) == "" {
		problems = append(problems, "LOG_DIR must not be empty")
	}
	if strings.TrimSpace(c.LogFile) == "" {
		problems = append(problems, "LOG_FILE must not be empty")
	}
	if c.OTelExporterEndpoint != "" && c.OTelServiceName == "" {
		problems = append(problems, "OTEL_SERVICE_NAME is required when OTEL_EXPORTER_OTLP_ENDPOINT is set")
	}
	if c.OTelTraceSampleRatio < 0 || c.OTelTraceSampleRatio > 1 {
		problems = append(problems, "OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1")
	}
	if c.ReadyCacheTTL < 0 {
		problems = append(problems, "READY_CACHE_TTL must be >= 0")
	}
	if c.AdminEnabled && c.AdminToken == "" {
		problems = append(problems, "ADMIN_TOKEN is required when ADMIN_ENABLED is true")
	}
	if c.AdminEnabled && len(c.AdminUserIDs) == 0 {
		problems = append(problems, "ADMIN_USER_IDS is required when ADMIN_ENABLED is true")
	}
	if len(c.AdminUserRoles) > 0 {
		allowed := make(map[string]struct{}, len(c.AdminUserIDs))
		for _, id := range c.AdminUserIDs {
			allowed[strings.TrimSpace(id)] = struct{}{}
		}
		for userID, role := range c.AdminUserRoles {
			if userID == "" {
				problems = append(problems, "ADMIN_USER_ROLES contains an empty userId")
				continue
			}
			if !validAdminRole(role) {
				problems = append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] must be one of viewer, operator, admin", userID))
				continue
			}
			if _, ok := allowed[userID]; !ok {
				problems = append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] requires userId to be present in ADMIN_USER_IDS", userID))
			}
		}
	}
	if c.AdminRateLimit < 1 {
		problems = append(problems, "ADMIN_RATE_LIMIT must be >= 1")
	}
	if c.AdminRateWindow <= 0 {
		problems = append(problems, "ADMIN_RATE_WINDOW must be > 0")
	}
	if c.AdminAuditMaxEntries < 1 {
		problems = append(problems, "ADMIN_AUDIT_MAX_ENTRIES must be >= 1")
	}
	if c.AdminAuditRetention <= 0 {
		problems = append(problems, "ADMIN_AUDIT_RETENTION must be > 0")
	}
	if c.ValkeyURL == "" {
		problems = append(problems, "VALKEY_URL is required")
	}
	if c.PromptsPath == "" {
		problems = append(problems, "PROMPTS_PATH is required")
	}
	if c.GuardEnabled && c.GuardRulepacksDir == "" {
		problems = append(problems, "GUARD_RULEPACKS_DIR is required when guard is enabled")
	}
	if c.MemoryCaptureStreamKey == "" {
		problems = append(problems, "MEMORY_CAPTURE_STREAM_KEY is required")
	}
	if c.MemoryCaptureDLQStreamKey == "" {
		problems = append(problems, "MEMORY_CAPTURE_DLQ_STREAM_KEY is required")
	}
	if c.MemoryCaptureConsumerGroup == "" {
		problems = append(problems, "MEMORY_CAPTURE_CONSUMER_GROUP is required")
	}
	if c.MemoryCaptureMaxRetries < 1 {
		problems = append(problems, "MEMORY_CAPTURE_MAX_RETRIES must be >= 1")
	}
	if c.MemoryCaptureClaimIdle <= 0 {
		problems = append(problems, "MEMORY_CAPTURE_CLAIM_IDLE must be > 0")
	}
	return problems
}

func (c *Config) validateBotSpecific() []string {
	var problems []string
	if c.IrisBaseURL == "" {
		problems = append(problems, "IRIS_BASE_URL is required")
	}
	if c.IrisWebhookToken == "" {
		problems = append(problems, "IRIS_WEBHOOK_TOKEN is required")
	}
	if c.IrisBotToken == "" {
		problems = append(problems, "IRIS_BOT_TOKEN is required")
	}
	if c.IrisMaxIdleConns < 1 {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS must be >= 1")
	}
	if c.IrisMaxIdleConnsPerHost < 1 {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	}
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}
	if c.IrisIdleConnTimeout <= 0 {
		problems = append(problems, "IRIS_IDLE_CONN_TIMEOUT must be > 0")
	}
	if c.CLIProxyAPIKey == "" {
		problems = append(problems, "CLIPROXY_API_KEY is required")
	}
	if c.CLIProxyBaseURL == "" {
		problems = append(problems, "CLIPROXY_BASE_URL is required")
	}
	if c.CLIProxyModel == "" {
		problems = append(problems, "CHAT_MODEL is required")
	}
	if c.CLIProxyMaxIdleConns < 1 {
		problems = append(problems, "CLIPROXY_MAX_IDLE_CONNS must be >= 1")
	}
	if c.CLIProxyMaxIdleConnsPerHost < 1 {
		problems = append(problems, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	}
	if c.CLIProxyMaxIdleConnsPerHost > c.CLIProxyMaxIdleConns {
		problems = append(problems, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be <= CLIPROXY_MAX_IDLE_CONNS")
	}
	if c.CLIProxyBreakerEnabled && c.CLIProxyBreakerInterval <= 0 {
		problems = append(problems, "CLIPROXY_BREAKER_INTERVAL must be > 0 when breaker is enabled")
	}
	if c.CLIProxyBreakerEnabled && c.CLIProxyBreakerOpenTimeout <= 0 {
		problems = append(problems, "CLIPROXY_BREAKER_OPEN_TIMEOUT must be > 0 when breaker is enabled")
	}
	if c.CLIProxyBreakerEnabled && c.CLIProxyBreakerFailureCount < 1 {
		problems = append(problems, "CLIPROXY_BREAKER_FAILURE_COUNT must be >= 1 when breaker is enabled")
	}
	if c.CLIProxyBreakerEnabled && c.CLIProxyBreakerHalfOpenMax < 1 {
		problems = append(problems, "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled")
	}
	if c.CLIProxyDialTimeout <= 0 {
		problems = append(problems, "CLIPROXY_DIAL_TIMEOUT must be > 0")
	}
	if c.CLIProxyResponseHeaderTimeout <= 0 {
		problems = append(problems, "CLIPROXY_RESPONSE_HEADER_TIMEOUT must be > 0")
	}
	if c.CLIProxyIdleConnTimeout <= 0 {
		problems = append(problems, "CLIPROXY_IDLE_CONN_TIMEOUT must be > 0")
	}
	if c.MessagesPath == "" {
		problems = append(problems, "MESSAGES_PATH is required")
	}
	if c.SessionMaxTurns < 2 {
		problems = append(problems, "SESSION_MAX_TURNS must be >= 2")
	}
	if c.WebhookWorkerCount < 1 {
		problems = append(problems, "WEBHOOK_WORKER_COUNT must be >= 1")
	}
	if c.WebhookQueueSize < 1 {
		problems = append(problems, "WEBHOOK_QUEUE_SIZE must be >= 1")
	}
	if c.WebhookEnqueueTimeout <= 0 {
		problems = append(problems, "WEBHOOK_ENQUEUE_TIMEOUT must be > 0")
	}
	if c.WebhookHandlerTimeout <= 0 {
		problems = append(problems, "WEBHOOK_HANDLER_TIMEOUT must be > 0")
	}
	if c.WebhookDedupTTL <= 0 {
		problems = append(problems, "WEBHOOK_DEDUP_TTL must be > 0")
	}
	if c.WebhookDedupTimeout <= 0 {
		problems = append(problems, "WEBHOOK_DEDUP_TIMEOUT must be > 0")
	}
	if c.WebhookMaxBodyBytes < 1 {
		problems = append(problems, "WEBHOOK_MAX_BODY_BYTES must be >= 1")
	}
	if c.MemoryServiceBaseURL == "" {
		problems = append(problems, "MEMORY_SERVICE_BASE_URL is required")
	}
	if c.MemoryServiceToken == "" {
		problems = append(problems, "MEMORY_SERVICE_TOKEN is required")
	}
	if c.MemoryServiceTimeout <= 0 {
		problems = append(problems, "MEMORY_SERVICE_TIMEOUT must be > 0")
	}
	return problems
}

func (c *Config) validateMemorySpecific() []string {
	var problems []string
	if c.GeminiAPIKey == "" {
		problems = append(problems, "GEMINI_API_KEY is required")
	}
	if c.GeminiIndexModel == "" {
		problems = append(problems, "MEMORY_INDEX_MODEL is required")
	}
	if !strings.HasPrefix(strings.ToLower(c.GeminiEmbeddingModel), "gemini-embedding-2") {
		problems = append(problems, fmt.Sprintf("MEMORY_EMBED_MODEL must start with gemini-embedding-2, got %q", c.GeminiEmbeddingModel))
	}
	if c.GeminiEmbeddingDim < 128 || c.GeminiEmbeddingDim > 3072 {
		problems = append(problems, "MEMORY_EMBED_DIM must be between 128 and 3072")
	}
	if c.DatabaseURL == "" {
		problems = append(problems, "DATABASE_URL is required")
	}
	if c.DatabaseMaxOpenConns < 1 {
		problems = append(problems, "DATABASE_MAX_OPEN_CONNS must be >= 1")
	}
	if c.DatabaseMaxIdleConns < 0 {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be >= 0")
	}
	if c.DatabaseMaxIdleConns > c.DatabaseMaxOpenConns {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be <= DATABASE_MAX_OPEN_CONNS")
	}
	if c.DatabaseConnMaxLifetime <= 0 {
		problems = append(problems, "DATABASE_CONN_MAX_LIFETIME must be > 0")
	}
	if c.DatabaseConnMaxIdleTime <= 0 {
		problems = append(problems, "DATABASE_CONN_MAX_IDLE_TIME must be > 0")
	}
	if c.MemoryTopK < 1 {
		problems = append(problems, "MEMORY_TOP_K must be >= 1")
	}
	if c.MemoryContextLimit < 1 {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be >= 1")
	}
	if c.MemoryContextLimit > c.MemoryTopK {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K")
	}
	if c.MemoryMinScore < -1 || c.MemoryMinScore > 1 {
		problems = append(problems, "MEMORY_MIN_SCORE must be between -1 and 1")
	}
	if c.MemoryScoreSemanticWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_SEMANTIC_WEIGHT must be >= 0")
	}
	if c.MemoryScoreImportanceWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_IMPORTANCE_WEIGHT must be >= 0")
	}
	if c.MemoryScoreFreshnessWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_FRESHNESS_WEIGHT must be >= 0")
	}
	if c.MemoryScoreSemanticWeight+c.MemoryScoreImportanceWeight+c.MemoryScoreFreshnessWeight <= 0 {
		problems = append(problems, "memory score weights must sum to > 0")
	}
	if c.MemoryFreshnessHalfLife <= 0 {
		problems = append(problems, "MEMORY_FRESHNESS_HALF_LIFE must be > 0")
	}
	if c.MemorySearchCandidateMultiplier < 1 {
		problems = append(problems, "MEMORY_SEARCH_CANDIDATE_MULTIPLIER must be >= 1")
	}
	if c.MemoryHNSWEFSearch < 1 {
		problems = append(problems, "MEMORY_HNSW_EF_SEARCH must be >= 1")
	}
	if !validHNSWIterativeScanMode(c.MemoryHNSWIterativeScan) {
		problems = append(problems, "MEMORY_HNSW_ITERATIVE_SCAN must be empty, strict_order, or relaxed_order")
	}
	if c.MemoryIndexWorkers < 1 {
		problems = append(problems, "MEMORY_INDEX_WORKERS must be >= 1")
	}
	if c.MemoryIndexQueueSize < 0 {
		problems = append(problems, "MEMORY_INDEX_QUEUE_SIZE must be >= 0")
	}
	if c.MemoryIndexRateLimit < 0 {
		problems = append(problems, "MEMORY_INDEX_RATE_LIMIT must be >= 0")
	}
	if c.MemoryIndexRateBurst < 1 {
		problems = append(problems, "MEMORY_INDEX_RATE_BURST must be >= 1")
	}
	if c.HololiveCorpusScope == "" {
		problems = append(problems, "HOLOLIVE_CORPUS_SCOPE is required")
	}
	if c.HololiveCorpusTopK < 1 {
		problems = append(problems, "HOLOLIVE_CORPUS_TOP_K must be >= 1")
	}
	if c.HololiveCorpusMinScore < -1 || c.HololiveCorpusMinScore > 1 {
		problems = append(problems, "HOLOLIVE_CORPUS_MIN_SCORE must be between -1 and 1")
	}
	if c.HololiveCorpusContextLimit < 1 {
		problems = append(problems, "HOLOLIVE_CORPUS_CONTEXT_LIMIT must be >= 1")
	}
	if c.HololiveCorpusContextLimit > c.HololiveCorpusTopK {
		problems = append(problems, "HOLOLIVE_CORPUS_CONTEXT_LIMIT must be <= HOLOLIVE_CORPUS_TOP_K")
	}
	return problems
}

func env(key, fallback string) string {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	return value
}

func envOrFile(key, fallback string) string {
	if value := strings.TrimSpace(os.Getenv(key)); value != "" {
		return value
	}
	filePath := strings.TrimSpace(os.Getenv(key + "_FILE"))
	if filePath == "" {
		return fallback
	}
	data, err := os.ReadFile(filePath)
	if err != nil {
		return fallback
	}
	if value := strings.TrimSpace(string(data)); value != "" {
		return value
	}
	return fallback
}

func envList(key string) []string {
	raw := envOrFile(key, "")
	if raw == "" {
		return nil
	}
	parts := strings.FieldsFunc(raw, func(r rune) bool {
		return r == ',' || r == '\n' || r == '\r' || r == '\t' || r == ' '
	})
	out := make([]string, 0, len(parts))
	seen := make(map[string]struct{}, len(parts))
	for _, part := range parts {
		part = strings.TrimSpace(part)
		if part == "" {
			continue
		}
		if _, ok := seen[part]; ok {
			continue
		}
		seen[part] = struct{}{}
		out = append(out, part)
	}
	return out
}

func envMap(key string) map[string]string {
	raw := envOrFile(key, "")
	if raw == "" {
		return nil
	}
	parts := strings.FieldsFunc(raw, func(r rune) bool {
		return r == ',' || r == '\n' || r == '\r' || r == '\t'
	})
	out := make(map[string]string, len(parts))
	for _, part := range parts {
		part = strings.TrimSpace(part)
		if part == "" {
			continue
		}
		idx := strings.IndexAny(part, ":=")
		if idx <= 0 || idx >= len(part)-1 {
			continue
		}
		key := strings.TrimSpace(part[:idx])
		value := strings.TrimSpace(part[idx+1:])
		if key == "" || value == "" {
			continue
		}
		out[key] = value
	}
	if len(out) == 0 {
		return nil
	}
	return out
}

func envBool(key string, fallback bool) bool {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	switch strings.ToLower(value) {
	case "1", "true", "yes", "y", "on":
		return true
	case "0", "false", "no", "n", "off":
		return false
	default:
		return fallback
	}
}

func envInt(key string, fallback int) int {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	parsed, err := strconv.Atoi(value)
	if err != nil {
		return fallback
	}
	return parsed
}

func envFloat(key string, fallback float64) float64 {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	parsed, err := strconv.ParseFloat(value, 64)
	if err != nil {
		return fallback
	}
	return parsed
}

func envDuration(key string, fallback time.Duration) time.Duration {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	parsed, err := time.ParseDuration(value)
	if err != nil {
		return fallback
	}
	return parsed
}

func validHNSWIterativeScanMode(value string) bool {
	switch strings.TrimSpace(value) {
	case "", "strict_order", "relaxed_order":
		return true
	default:
		return false
	}
}

func validAdminRole(value string) bool {
	switch strings.ToLower(strings.TrimSpace(value)) {
	case "viewer", "operator", "admin":
		return true
	default:
		return false
	}
}

func envInt64(key string, fallback int64) int64 {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}
	parsed, err := strconv.ParseInt(value, 10, 64)
	if err != nil {
		return fallback
	}
	return parsed
}

func parseLogLevel(raw string) (slog.Level, error) {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "debug":
		return slog.LevelDebug, nil
	case "info", "":
		return slog.LevelInfo, nil
	case "warn", "warning":
		return slog.LevelWarn, nil
	case "error":
		return slog.LevelError, nil
	default:
		return slog.LevelInfo, fmt.Errorf("invalid LOG_LEVEL %q", raw)
	}
}

func loadDotEnvFile(path string) error {
	file, err := os.Open(path)
	if err != nil {
		if errors.Is(err, os.ErrNotExist) {
			return nil
		}
		return err
	}
	defer file.Close()

	scanner := bufio.NewScanner(file)
	for scanner.Scan() {
		line := strings.TrimSpace(scanner.Text())
		if line == "" || strings.HasPrefix(line, "#") {
			continue
		}
		if strings.HasPrefix(line, "export ") {
			line = strings.TrimSpace(strings.TrimPrefix(line, "export "))
		}

		key, value, ok := strings.Cut(line, "=")
		if !ok {
			continue
		}
		key = strings.TrimSpace(key)
		if key == "" {
			continue
		}
		if _, exists := os.LookupEnv(key); exists {
			continue
		}

		value = strings.TrimSpace(value)
		if len(value) >= 2 {
			if (value[0] == '"' && value[len(value)-1] == '"') || (value[0] == '\'' && value[len(value)-1] == '\'') {
				value = value[1 : len(value)-1]
			}
		}
		if err := os.Setenv(key, value); err != nil {
			return err
		}
	}
	return scanner.Err()
}
