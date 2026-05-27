package config

import (
	"os"
	"strings"
	"time"
)

func applyMemoryRuntimeEnvConfig(cfg *Config) {
	applyMemoryServiceEnvConfig(cfg)
	applyMemoryGeminiEnvConfig(cfg)
	applyMemoryDatabaseEnvConfig(cfg)
	applyMemorySearchEnvConfig(cfg)
	applyMemoryIndexingEnvConfig(cfg)
	applyMemoryClientTimeoutEnvConfig(cfg)
}

func applyMemoryServiceEnvConfig(cfg *Config) {
	cfg.MemoryServiceToken = envOrFile("MEMORY_SERVICE_TOKEN", "")
}

func applyMemoryGeminiEnvConfig(cfg *Config) {
	cfg.GeminiAPIKey = envOrFile("GEMINI_APIKEY", "")
	if strings.TrimSpace(cfg.GeminiAPIKey) == "" {
		cfg.GeminiAPIKey = envOrFile("GEMINI_API_KEY", "")
	}

	cfg.GCPProject = env("GCP_PROJECT", "")
	cfg.GCPLocation = env("GCP_LOCATION", "us-central1")
	cfg.GCPIndexLocation = env("MEMORY_INDEX_LOCATION", "global")
	cfg.GCPImageLocation = env("GCP_IMAGE_LOCATION", "global")
	cfg.GeminiIndexModel = env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview")
	cfg.GeminiEmbeddingModel = env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview")
	cfg.GeminiEmbeddingDim = envInt("MEMORY_EMBED_DIM", 1536)
	cfg.GeminiVisionModel = env("GEMINI_VISION_MODEL", "gemini-3.1-pro-preview")
	cfg.GeminiImageGenModel = env("GEMINI_IMAGE_GEN_MODEL", "gemini-3.1-flash-image-preview")
	cfg.GeminiImageAPIKey = cfg.GeminiAPIKey

	cfg.GeminiImageFallbackModel = env("GEMINI_IMAGE_FALLBACK_MODEL", "gemini-3-pro-image-preview")
}

func applyMemoryDatabaseEnvConfig(cfg *Config) {
	cfg.DatabaseURL = envOrFile("DATABASE_URL", "")
	cfg.DatabaseBootstrapEnabled = envBool("DATABASE_BOOTSTRAP_ENABLED", false)
	cfg.DatabaseMaxOpenConns = envInt("DATABASE_MAX_OPEN_CONNS", 20)
	cfg.DatabaseMaxIdleConns = envInt("DATABASE_MAX_IDLE_CONNS", 10)
	cfg.DatabaseConnMaxLifetime = envDuration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envDuration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)
}

func applyMemorySearchEnvConfig(cfg *Config) {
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
}

func applyMemoryIndexingEnvConfig(cfg *Config) {
	cfg.IndexingTimeout = envDuration("MEMORY_INDEX_TIMEOUT", 20*time.Second)
	cfg.MemoryIndexWorkers = envInt("MEMORY_INDEX_WORKERS", 4)
	cfg.MemoryIndexQueueSize = envInt("MEMORY_INDEX_QUEUE_SIZE", 256)
	cfg.MemoryIndexRateLimit = envFloat("MEMORY_INDEX_RATE_LIMIT", 0)
	cfg.MemoryIndexRateBurst = envInt("MEMORY_INDEX_RATE_BURST", 1)
}

func applyMemoryClientTimeoutEnvConfig(cfg *Config) {
	cfg.GeminiTimeout = envDuration("GEMINI_TIMEOUT", 20*time.Second)
}
