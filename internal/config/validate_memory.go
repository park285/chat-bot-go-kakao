package config

import (
	"fmt"
	"strings"
)

func (c *Config) validateMemorySpecific() []string {
	if !c.LongTermMemoryEnabled {
		return nil
	}

	problems := make([]string, 0, 24)

	problems = append(problems, c.validateMemoryServiceBoundary()...)
	problems = append(problems, c.validateMemoryGemini()...)
	problems = append(problems, c.validateMemoryDatabase()...)
	problems = append(problems, c.validateMemorySearch()...)
	problems = append(problems, c.validateMemoryCaptureConsumer()...)

	return problems
}

func (c *Config) validateMemoryServiceBoundary() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MemoryServiceToken, "MEMORY_SERVICE_TOKEN is required")

	return problems
}

func (c *Config) validateMemoryGemini() []string {
	var problems []string

	problems = appendRequiredString(problems, c.GCPProject, "GCP_PROJECT is required")

	problems = appendRequiredString(problems, c.GeminiIndexModel, "MEMORY_INDEX_MODEL is required")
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

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")

	problems = appendMinInt(problems, c.DatabaseMaxOpenConns, 1, "DATABASE_MAX_OPEN_CONNS must be >= 1")
	if c.DatabaseMaxIdleConns < 0 {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be >= 0")
	}

	if c.DatabaseMaxIdleConns > c.DatabaseMaxOpenConns {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be <= DATABASE_MAX_OPEN_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxLifetime), "DATABASE_CONN_MAX_LIFETIME must be > 0")
	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxIdleTime), "DATABASE_CONN_MAX_IDLE_TIME must be > 0")

	return problems
}

func (c *Config) validateMemorySearch() []string {
	var problems []string

	problems = appendMinInt(problems, c.MemoryTopK, 1, "MEMORY_TOP_K must be >= 1")

	problems = appendMinInt(problems, c.MemoryContextLimit, 1, "MEMORY_CONTEXT_LIMIT must be >= 1")
	if c.MemoryContextLimit > c.MemoryTopK {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K")
	}

	problems = appendFloatRange(problems, c.MemoryMinScore, -1, 1, "MEMORY_MIN_SCORE must be between -1 and 1")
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

	problems = appendPositiveDuration(problems, int64(c.MemoryFreshnessHalfLife), "MEMORY_FRESHNESS_HALF_LIFE must be > 0")
	problems = appendMinInt(problems, c.MemorySearchCandidateMultiplier, 1, "MEMORY_SEARCH_CANDIDATE_MULTIPLIER must be >= 1")

	problems = appendMinInt(problems, c.MemoryHNSWEFSearch, 1, "MEMORY_HNSW_EF_SEARCH must be >= 1")
	if !validHNSWIterativeScanMode(c.MemoryHNSWIterativeScan) {
		problems = append(problems, "MEMORY_HNSW_ITERATIVE_SCAN must be empty, off, strict_order, or relaxed_order")
	}

	return problems
}

func (c *Config) validateMemoryCaptureConsumer() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MemoryCaptureDLQStreamKey, "MEMORY_CAPTURE_DLQ_STREAM_KEY is required")
	problems = appendRequiredString(problems, c.MemoryCaptureConsumerGroup, "MEMORY_CAPTURE_CONSUMER_GROUP is required")
	problems = appendMinInt(problems, c.MemoryCaptureConsumerCount, 1, "MEMORY_CAPTURE_CONSUMER_COUNT must be >= 1")
	problems = appendMinInt(problems, c.MemoryCaptureMaxRetries, 1, "MEMORY_CAPTURE_MAX_RETRIES must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.MemoryCaptureClaimIdle), "MEMORY_CAPTURE_CLAIM_IDLE must be > 0")

	return problems
}
