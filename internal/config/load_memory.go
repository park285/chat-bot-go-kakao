package config

import (
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/pkg/envutil"
)

func applyMemoryRuntimeEnvConfig(cfg *Config) error {
	if err := applyMemoryGeminiEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply memory gemini env config: %w", err)
	}

	if err := applyMemoryDatabaseEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply memory database env config: %w", err)
	}

	applyMemorySearchEnvConfig(cfg)
	applyMemoryIndexingEnvConfig(cfg)
	applyMemoryRetentionEnvConfig(cfg)
	applyMemoryClientTimeoutEnvConfig(cfg)

	return nil
}

func applyMemoryGeminiEnvConfig(cfg *Config) error {
	geminiAPIKey, err := envutil.FirstStringOrSecretFile([]string{"GEMINI_APIKEY", "GEMINI_API_KEY"}, "")
	if err != nil {
		return fmt.Errorf("load Gemini API key: %w", err)
	}

	cfg.GeminiAPIKey = geminiAPIKey

	cfg.GCPProject = envutil.String("GCP_PROJECT", "")
	cfg.GCPLocation = envutil.String("GCP_LOCATION", "us-central1")
	cfg.GCPIndexLocation = envutil.String("MEMORY_INDEX_LOCATION", "global")
	cfg.GCPImageLocation = envutil.String("GCP_IMAGE_LOCATION", "global")
	cfg.GeminiIndexModel = envutil.String("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview")
	cfg.GeminiImageGenModel = envutil.String("GEMINI_IMAGE_GEN_MODEL", "gemini-3.1-flash-image-preview")
	cfg.GeminiImageAPIKey = cfg.GeminiAPIKey

	cfg.GeminiImageFallbackModel = envutil.String("GEMINI_IMAGE_FALLBACK_MODEL", "gemini-3-pro-image-preview")

	return nil
}

func applyMemoryDatabaseEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_URL", "")
	if err != nil {
		return fmt.Errorf("load DATABASE_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL

	cfg.DatabaseBootstrapEnabled = envutil.Bool("DATABASE_BOOTSTRAP_ENABLED", false)
	if cfg.DatabaseBootstrapEnabled {
		return errors.New("runtime DB bootstrap is no longer supported; run cmd/db-migrate before service start")
	}

	cfg.DatabaseMaxOpenConns = envutil.Int("DATABASE_MAX_OPEN_CONNS", 8)
	cfg.DatabaseQuotaMaxOpenConns = envutil.Int("DATABASE_QUOTA_MAX_OPEN_CONNS", 4)
	cfg.DatabaseMaxIdleConns = envutil.Int("DATABASE_MAX_IDLE_CONNS", 8)
	cfg.DatabaseConnMaxLifetime = envutil.Duration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envutil.Duration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)

	return nil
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

func applyMemoryRetentionEnvConfig(cfg *Config) {
	cfg.MemoryRetention = envutil.Duration("MEMORY_RETENTION", 180*24*time.Hour)
	cfg.MemoryPruneInterval = envutil.Duration("MEMORY_PRUNE_INTERVAL", 24*time.Hour)
	cfg.MemoryPruneBatchSize = envutil.Int("MEMORY_PRUNE_BATCH_SIZE", 500)
}

func applyMemoryClientTimeoutEnvConfig(cfg *Config) {
	cfg.GeminiTimeout = envutil.Duration("GEMINI_TIMEOUT", 20*time.Second)
}
