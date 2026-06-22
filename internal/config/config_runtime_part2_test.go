package config

import (
	"log/slog"
	"testing"
)

func TestLoadRoleEnvConfigAppliesMemoryDefaults(t *testing.T) {
	t.Setenv("OTEL_SERVICE_NAME", "")
	t.Setenv("LOG_FILE", "")

	cfg := loadRoleEnvConfig("memory", slog.LevelWarn)

	if cfg.LogLevel != slog.LevelWarn {
		t.Fatalf("loadRoleEnvConfig() LogLevel = %v, want %v", cfg.LogLevel, slog.LevelWarn)
	}

	if cfg.OTelServiceName != "chat-bot-go-kakao-memory" {
		t.Fatalf("loadRoleEnvConfig() OTelServiceName = %q, want %q", cfg.OTelServiceName, "chat-bot-go-kakao-memory")
	}

	if cfg.LogFile != "memory.log" {
		t.Fatalf("loadRoleEnvConfig() LogFile = %q, want %q", cfg.LogFile, "memory.log")
	}
}

func TestLoadRoleEnvConfigKeepsExplicitMemoryOverrides(t *testing.T) {
	t.Setenv("OTEL_SERVICE_NAME", "custom-memory")
	t.Setenv("LOG_FILE", "custom-memory.log")

	cfg := loadRoleEnvConfig("memory", slog.LevelInfo)

	if cfg.OTelServiceName != "custom-memory" {
		t.Fatalf("loadRoleEnvConfig() OTelServiceName = %q, want %q", cfg.OTelServiceName, "custom-memory")
	}

	if cfg.LogFile != "custom-memory.log" {
		t.Fatalf("loadRoleEnvConfig() LogFile = %q, want %q", cfg.LogFile, "custom-memory.log")
	}
}

func TestApplySharedRuntimeEnvConfigKeepsRoleRuntimeFieldsUntouched(t *testing.T) {
	t.Setenv("SERVER_PORT", "32000")
	t.Setenv("VALKEY_URL", "redis://127.0.0.1:6379/9")
	t.Setenv("PROMPTS_PATH", "shared-prompts.yml")

	cfg := &Config{
		GeminiConfig: GeminiConfig{
			GeminiAPIKey: "keep-gemini",
			GCPProject:   "keep-project",
			GCPLocation:  "keep-location",
		}, MemoryStoreConfig: MemoryStoreConfig{DatabaseURL: "keep-db"}, AssetPathsConfig: AssetPathsConfig{MessagesPath: "keep-messages"},
	}

	applySharedRuntimeEnvConfig(cfg)

	if cfg.ServerPort != 32000 {
		t.Fatalf("applySharedRuntimeEnvConfig() ServerPort = %d, want %d", cfg.ServerPort, 32000)
	}

	if cfg.ValkeyURL != "redis://127.0.0.1:6379/9" {
		t.Fatalf("applySharedRuntimeEnvConfig() ValkeyURL = %q, want %q", cfg.ValkeyURL, "redis://127.0.0.1:6379/9")
	}

	if cfg.PromptsPath != "shared-prompts.yml" {
		t.Fatalf("applySharedRuntimeEnvConfig() PromptsPath = %q, want %q", cfg.PromptsPath, "shared-prompts.yml")
	}

	if cfg.MessagesPath != "keep-messages" {
		t.Fatalf("applySharedRuntimeEnvConfig() MessagesPath = %q, want %q", cfg.MessagesPath, "keep-messages")
	}

	if cfg.GeminiAPIKey != "keep-gemini" {
		t.Fatalf("applySharedRuntimeEnvConfig() GeminiAPIKey = %q, want %q", cfg.GeminiAPIKey, "keep-gemini")
	}

	if cfg.GCPProject != "keep-project" {
		t.Fatalf("applySharedRuntimeEnvConfig() GCPProject = %q, want %q", cfg.GCPProject, "keep-project")
	}

	if cfg.GCPLocation != "keep-location" {
		t.Fatalf("applySharedRuntimeEnvConfig() GCPLocation = %q, want %q", cfg.GCPLocation, "keep-location")
	}

	if cfg.DatabaseURL != "keep-db" {
		t.Fatalf("applySharedRuntimeEnvConfig() DatabaseURL = %q, want %q", cfg.DatabaseURL, "keep-db")
	}
}

func TestApplyRuntimeEnvConfigKeepsRoleBoundaries(t *testing.T) {
	t.Run("bot keeps memory runtime fields untouched", func(t *testing.T) {
		tc := newBotRuntimeBoundaryTestCase()
		assertRuntimeEnvLeavesUntouched(t, tc.cfg, tc.apply, tc.env, tc.mutated, tc.untouched)
	})

	t.Run("memory keeps bot runtime fields untouched", func(t *testing.T) {
		tc := newMemoryRuntimeBoundaryTestCase()
		assertRuntimeEnvLeavesUntouched(t, tc.cfg, tc.apply, tc.env, tc.mutated, tc.untouched)
	})
}

func TestApplyMemoryDatabaseEnvConfigDefaultsPoolToEnvelope(t *testing.T) {
	t.Setenv("DATABASE_MAX_OPEN_CONNS", "")
	t.Setenv("DATABASE_MAX_IDLE_CONNS", "")

	var cfg Config

	if err := applyMemoryDatabaseEnvConfig(&cfg); err != nil {
		t.Fatalf("applyMemoryDatabaseEnvConfig() error = %v", err)
	}

	if cfg.DatabaseMaxOpenConns != 8 || cfg.DatabaseMaxIdleConns != 8 {
		t.Fatalf("database pool defaults = (%d,%d), want (8,8)", cfg.DatabaseMaxOpenConns, cfg.DatabaseMaxIdleConns)
	}
}

func TestApplyMemoryGeminiEnvConfigSupportsLegacyAPIKeyEnv(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "")
	t.Setenv("GEMINI_API_KEY", "legacy-gemini-key")

	var cfg Config

	if err := applyMemoryGeminiEnvConfig(&cfg); err != nil {
		t.Fatalf("applyMemoryGeminiEnvConfig() error = %v", err)
	}

	if got, want := cfg.GeminiAPIKey, "legacy-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiAPIKey = %q, want %q", got, want)
	}
}

func TestApplyMemoryGeminiEnvConfigUsesSharedGeminiAPIKeyForImages(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "shared-gemini-key")
	t.Setenv("GEMINI_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_APIKEY", "")

	var cfg Config

	if err := applyMemoryGeminiEnvConfig(&cfg); err != nil {
		t.Fatalf("applyMemoryGeminiEnvConfig() error = %v", err)
	}

	if got, want := cfg.GeminiImageAPIKey, "shared-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiImageAPIKey = %q, want %q", got, want)
	}
}

func TestApplyMemoryGeminiEnvConfigIgnoresImageSpecificAPIKeyEnv(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "shared-gemini-key")
	t.Setenv("GEMINI_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_API_KEY", "image-only-key")
	t.Setenv("GEMINI_IMAGE_APIKEY", "legacy-image-key")

	var cfg Config

	if err := applyMemoryGeminiEnvConfig(&cfg); err != nil {
		t.Fatalf("applyMemoryGeminiEnvConfig() error = %v", err)
	}

	if got, want := cfg.GeminiImageAPIKey, "shared-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiImageAPIKey = %q, want %q", got, want)
	}
}
