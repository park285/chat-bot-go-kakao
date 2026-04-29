package config

import (
	"slices"
	"testing"
)

func TestLoad(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	assertConfigLoad(t, cfg)
}

func TestLoadDefaultsImageBackends(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_BACKENDS", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	want := []string{
		ImageBackendCLIProxy,
		ImageBackendGeminiAPI,
		ImageBackendGeminiVertex,
	}
	if !slices.Equal(cfg.ImageBackends, want) {
		t.Fatalf("ImageBackends = %v, want %v", cfg.ImageBackends, want)
	}
}

func TestLoadCustomImageBackendsPreservesOrder(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_BACKENDS", "ima2,cliproxy,gemini_vertex")
	t.Setenv("IMA2_SERVER_URL", "http://ima2.example")
	t.Setenv("IMA2_IMAGE_SIZE", "1024x1536")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	want := []string{
		ImageBackendIMA2,
		ImageBackendCLIProxy,
		ImageBackendGeminiVertex,
	}
	if !slices.Equal(cfg.ImageBackends, want) {
		t.Fatalf("ImageBackends = %v, want %v", cfg.ImageBackends, want)
	}

	if cfg.IMA2ImageSize != "1024x1536" {
		t.Fatalf("IMA2ImageSize = %q, want 1024x1536", cfg.IMA2ImageSize)
	}
}

func TestLoadDefaultsIMA2ImageSizeToPortrait(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMA2_IMAGE_SIZE", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.IMA2ImageSize != DefaultIMA2ImageSize {
		t.Fatalf("IMA2ImageSize = %q, want %q", cfg.IMA2ImageSize, DefaultIMA2ImageSize)
	}
}

func TestLoadDefaultsSessionAllowedModels(t *testing.T) {
	t.Setenv("SESSION_ALLOWED_MODELS", "")
	t.Setenv("SESSION_ALLOWED_MODELS_FILE", "")

	cfg := &Config{}
	applyBotSessionAndMessageEnvConfig(cfg)

	want := []string{
		"gpt-5.5",
		"gpt-5.4",
		"gpt-5.4-mini",
		"gemini-3.1-pro-preview",
	}
	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func TestLoadDefaultsSessionAllowedModelsIncludesKimiDefaultModel(t *testing.T) {
	t.Setenv("SESSION_ALLOWED_MODELS", "")
	t.Setenv("SESSION_ALLOWED_MODELS_FILE", "")

	cfg := &Config{CLIProxyModel: " kimi-k2.6 "}
	applyBotSessionAndMessageEnvConfig(cfg)

	want := []string{
		"gpt-5.5",
		"gpt-5.4",
		"gpt-5.4-mini",
		"gemini-3.1-pro-preview",
		"kimi-k2.6",
	}
	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func TestEnvExampleOmitsRemovedSessionCompressVars(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"SESSION_COMPRESS_THRESHOLD",
		"SESSION_COMPRESS_RECENT_TURNS",
		"SESSION_COMPRESS_TIMEOUT",
	} {
		if _, ok := keys[key]; ok {
			t.Fatalf(".env.example contains removed key %q", key)
		}
	}
}

func TestEnvExampleIncludesRequiredMemoryServiceFields(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"MEMORY_SERVICE_TOKEN",
		"GCP_PROJECT",
		"MEMORY_INDEX_MODEL",
		"MEMORY_EMBED_MODEL",
		"DATABASE_URL",
	} {
		if _, ok := keys[key]; !ok {
			t.Fatalf(".env.example missing required memory-service key %q", key)
		}
	}
}

func TestEnvExampleIncludesStructuredOutputFields(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"PROMPTS_STRUCTURED_OUTPUTS",
		"RESPONSE_SCHEMA_DIR",
		"UI_LABELS_PATH",
		"RESPONSE_RENDERER_PATH",
		"USER_TEMPLATES_DIR",
	} {
		if _, ok := keys[key]; !ok {
			t.Fatalf(".env.example missing structured-output key %q", key)
		}
	}
}

func TestLoadFunctionsWrapErrors(t *testing.T) {
	testCases := []struct {
		name  string
		level string
		load  func() (*Config, error)
		wants []string
	}{
		{
			name:  "Load wraps log level parsing",
			level: "verbose",
			load:  Load,
			wants: []string{"load default bot config", "parse LOG_LEVEL"},
		},
		{
			name:  "LoadBot wraps validation",
			level: "info",
			load:  LoadBot,
			wants: []string{"validate loaded bot config", "CLIPROXY_API_KEY is required"},
		},
		{
			name:  "LoadMemory wraps validation",
			level: "info",
			load:  LoadMemory,
			wants: []string{"validate loaded memory config", "DATABASE_URL is required"},
		},
	}

	for _, tc := range testCases {
		t.Run(tc.name, func(t *testing.T) {
			t.Chdir(t.TempDir())
			t.Setenv("LOG_LEVEL", tc.level)
			t.Setenv("LONG_TERM_MEMORY_ENABLED", "true")

			_, err := tc.load()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadMemoryMigrateSkipsFullRuntimeValidation(t *testing.T) {
	t.Chdir(t.TempDir())
	t.Setenv("LOG_LEVEL", "info")
	t.Setenv("DATABASE_URL", "postgres://localhost/chatbot")
	t.Setenv("MEMORY_EMBED_DIM", "1536")

	cfg, err := LoadMemoryMigrate()
	if err != nil {
		t.Fatalf("LoadMemoryMigrate() error = %v", err)
	}

	if cfg.DatabaseURL != "postgres://localhost/chatbot" {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, "postgres://localhost/chatbot")
	}
}
