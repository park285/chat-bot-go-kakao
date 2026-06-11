package config

import (
	"strings"
	"time"

	"github.com/park285/shared-go/pkg/envutil"
)

func applyMemoryRuntimeEnvConfig(cfg *Config) {
	applyMemoryGeminiEnvConfig(cfg)
	applyMemoryDatabaseEnvConfig(cfg)
	applyMemorySearchEnvConfig(cfg)
	applyMemoryIndexingEnvConfig(cfg)
	applyMemoryClientTimeoutEnvConfig(cfg)
}

func applyMemoryGeminiEnvConfig(cfg *Config) {
	cfg.GeminiAPIKey = envutil.StringOrFile("GEMINI_APIKEY", "")
	if strings.TrimSpace(cfg.GeminiAPIKey) == "" {
		cfg.GeminiAPIKey = envutil.StringOrFile("GEMINI_API_KEY", "")
	}

	cfg.GCPProject = envutil.String("GCP_PROJECT", "")
	cfg.GCPLocation = envutil.String("GCP_LOCATION", "us-central1")
	cfg.GCPIndexLocation = envutil.String("MEMORY_INDEX_LOCATION", "global")
	cfg.GCPImageLocation = envutil.String("GCP_IMAGE_LOCATION", "global")
	cfg.GeminiIndexModel = envutil.String("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview")
	cfg.GeminiVisionModel = envutil.String("GEMINI_VISION_MODEL", "gemini-3.1-pro-preview")
	cfg.GeminiImageGenModel = envutil.String("GEMINI_IMAGE_GEN_MODEL", "gemini-3.1-flash-image-preview")
	cfg.GeminiImageAPIKey = cfg.GeminiAPIKey

	cfg.GeminiImageFallbackModel = envutil.String("GEMINI_IMAGE_FALLBACK_MODEL", "gemini-3-pro-image-preview")
}

func applyMemoryDatabaseEnvConfig(cfg *Config) {
	cfg.DatabaseURL = envutil.StringOrFile("DATABASE_URL", "")
	cfg.DatabaseBootstrapEnabled = envutil.Bool("DATABASE_BOOTSTRAP_ENABLED", false)
	cfg.DatabaseMaxOpenConns = envutil.Int("DATABASE_MAX_OPEN_CONNS", 16)
	cfg.DatabaseQuotaMaxOpenConns = envutil.Int("DATABASE_QUOTA_MAX_OPEN_CONNS", 4)
	cfg.DatabaseMaxIdleConns = envutil.Int("DATABASE_MAX_IDLE_CONNS", 8)
	cfg.DatabaseConnMaxLifetime = envutil.Duration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envutil.Duration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)
}

func applyMemorySearchEnvConfig(cfg *Config) {
	cfg.MemoryTopK = envutil.Int("MEMORY_TOP_K", 5)
	cfg.MemoryContextLimit = envutil.Int("MEMORY_CONTEXT_LIMIT", 3)
}

func applyMemoryIndexingEnvConfig(cfg *Config) {
	cfg.IndexingTimeout = envutil.Duration("MEMORY_INDEX_TIMEOUT", 20*time.Second)
	cfg.MemoryIndexWorkers = envutil.Int("MEMORY_INDEX_WORKERS", 4)
	cfg.MemoryIndexQueueSize = envutil.Int("MEMORY_INDEX_QUEUE_SIZE", 256)
	cfg.MemoryIndexRateLimit = envutil.Float("MEMORY_INDEX_RATE_LIMIT", 0)
	cfg.MemoryIndexRateBurst = envutil.Int("MEMORY_INDEX_RATE_BURST", 1)
}

func applyMemoryClientTimeoutEnvConfig(cfg *Config) {
	cfg.GeminiTimeout = envutil.Duration("GEMINI_TIMEOUT", 20*time.Second)
}
