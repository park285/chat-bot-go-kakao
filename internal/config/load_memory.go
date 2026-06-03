package config

import (
	"strings"
	"time"
)

func applyMemoryRuntimeEnvConfig(cfg *Config) {
	applyMemoryGeminiEnvConfig(cfg)
	applyMemoryDatabaseEnvConfig(cfg)
	applyMemorySearchEnvConfig(cfg)
	applyMemoryIndexingEnvConfig(cfg)
	applyMemoryClientTimeoutEnvConfig(cfg)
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
	cfg.MemoryContextLimit = envInt("MEMORY_CONTEXT_LIMIT", 3)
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
