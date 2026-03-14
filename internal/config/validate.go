package config

import (
	"errors"
	"fmt"
	"strings"
)

func (c *Config) Validate() error {
	return joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
		c.validateMemorySpecific(),
	)
}

func (c *Config) ValidateBot() error {
	return joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
	)
}

func (c *Config) ValidateMemory() error {
	return joinValidationProblems(
		c.validateShared(),
		c.validateMemorySpecific(),
	)
}

func joinValidationProblems(groups ...[]string) error {
	total := 0
	for _, group := range groups {
		total += len(group)
	}
	if total == 0 {
		return nil
	}

	problems := make([]string, 0, total)
	for _, group := range groups {
		problems = append(problems, group...)
	}
	return errors.New(strings.Join(problems, "; "))
}

func (c *Config) validateShared() []string {
	problems := make([]string, 0, 24)
	problems = append(problems, c.validateSharedBase()...)
	problems = append(problems, c.validateSharedAdmin()...)
	problems = append(problems, c.validateSharedStreams()...)
	return problems
}

func (c *Config) validateSharedBase() []string {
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
	if c.ValkeyURL == "" {
		problems = append(problems, "VALKEY_URL is required")
	}
	if c.PromptsPath == "" {
		problems = append(problems, "PROMPTS_PATH is required")
	}
	if c.GuardEnabled && c.GuardRulepacksDir == "" {
		problems = append(problems, "GUARD_RULEPACKS_DIR is required when guard is enabled")
	}
	return problems
}

func (c *Config) validateSharedAdmin() []string {
	var problems []string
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
	return problems
}

func (c *Config) validateSharedStreams() []string {
	var problems []string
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
	problems := make([]string, 0, 24)
	problems = append(problems, c.validateBotIris()...)
	problems = append(problems, c.validateBotCLIProxy()...)
	problems = append(problems, c.validateBotMessagesAndSession()...)
	problems = append(problems, c.validateBotWebhookAndMemoryService()...)
	return problems
}

func (c *Config) validateBotIris() []string {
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
	return problems
}

func (c *Config) validateBotCLIProxy() []string {
	var problems []string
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
	return problems
}

func (c *Config) validateBotMessagesAndSession() []string {
	var problems []string
	if c.MessagesPath == "" {
		problems = append(problems, "MESSAGES_PATH is required")
	}
	if c.SessionMaxTurns < 2 {
		problems = append(problems, "SESSION_MAX_TURNS must be >= 2")
	}
	return problems
}

func (c *Config) validateBotWebhookAndMemoryService() []string {
	var problems []string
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
	problems := make([]string, 0, 24)
	problems = append(problems, c.validateMemoryGemini()...)
	problems = append(problems, c.validateMemoryDatabase()...)
	problems = append(problems, c.validateMemorySearch()...)
	problems = append(problems, c.validateMemoryIndexing()...)
	problems = append(problems, c.validateMemoryCorpus()...)
	return problems
}

func (c *Config) validateMemoryGemini() []string {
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
	return problems
}

func (c *Config) validateMemoryDatabase() []string {
	var problems []string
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
	return problems
}

func (c *Config) validateMemorySearch() []string {
	var problems []string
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
	return problems
}

func (c *Config) validateMemoryIndexing() []string {
	var problems []string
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
	return problems
}

func (c *Config) validateMemoryCorpus() []string {
	var problems []string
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
