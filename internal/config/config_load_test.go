package config

import (
	"slices"
	"strings"
	"testing"
	"time"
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

func TestLoadHangangAPIURLDefaults(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.HangangAPIURL != "https://api.hangang.life/" {
		t.Fatalf("HangangAPIURL = %q, want %q", cfg.HangangAPIURL, "https://api.hangang.life/")
	}

	if cfg.HangangFallbackURL != "https://api.ivl.is/hangangtemp" {
		t.Fatalf("HangangFallbackURL = %q, want %q", cfg.HangangFallbackURL, "https://api.ivl.is/hangangtemp")
	}
}

func TestLoadHangangAPIURLOverride(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("HANGANG_API_URL", "https://primary.example/temp")
	t.Setenv("HANGANG_FALLBACK_URL", "https://fallback.example/temp")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.HangangAPIURL != "https://primary.example/temp" {
		t.Fatalf("HangangAPIURL = %q, want %q", cfg.HangangAPIURL, "https://primary.example/temp")
	}

	if cfg.HangangFallbackURL != "https://fallback.example/temp" {
		t.Fatalf("HangangFallbackURL = %q, want %q", cfg.HangangFallbackURL, "https://fallback.example/temp")
	}
}

func TestLoadDrawWorkerProfileJSONOverridesDrawEnv(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("DRAW_WORKERS", "1")
	t.Setenv("DRAW_QUEUE_SIZE", "8")
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", `{"version":1,"profile_id":"chatbotgo-prod-draw-20260526","draw_pool":{"workers":4,"queue_size":32},"validation":{"min_queue_per_worker":8}}`)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.DrawWorkers != 4 || cfg.DrawQueueSize != 32 {
		t.Fatalf("draw pool = (%d,%d), want (4,32)", cfg.DrawWorkers, cfg.DrawQueueSize)
	}

	if cfg.DrawWorkerProfile.ProfileID != "chatbotgo-prod-draw-20260526" || cfg.DrawWorkerProfile.Hash == "" || cfg.DrawWorkerProfile.Source != "profile-json" {
		t.Fatalf("DrawWorkerProfile = %#v, want profile-json source with hash", cfg.DrawWorkerProfile)
	}
}

func TestLoadWorkerProfileAppliesDurableInboxPool(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", `{
		"version":1,
		"profile_id":"chatbotgo-inbox-test",
		"inbox_pool":{"workers":3,"queue_size":24,"job_timeout_ms":42000,"max_queue_age_ms":180000,"cleanup_timeout_ms":7000},
		"draw_pool":{"workers":1,"queue_size":8},
		"validation":{"min_queue_per_worker":8}
	}`)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.InboxWorkers != 3 || cfg.InboxQueueSize != 24 {
		t.Fatalf("inbox pool = (%d,%d), want (3,24)", cfg.InboxWorkers, cfg.InboxQueueSize)
	}

	if cfg.InboxJobTimeout != 42*time.Second || cfg.InboxMaxQueueAge != 3*time.Minute || cfg.InboxCleanupTimeout != 7*time.Second {
		t.Fatalf("inbox budgets = (%v,%v,%v)", cfg.InboxJobTimeout, cfg.InboxMaxQueueAge, cfg.InboxCleanupTimeout)
	}
}

func TestLoadDrawWorkerProfileJSONFileOverridesDrawEnv(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("DRAW_WORKERS", "1")
	t.Setenv("DRAW_QUEUE_SIZE", "8")
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE", writeStructuredOutputFixtureFile(t, "worker-profile.json", `{"version":1,"profile_id":"chatbotgo-file-draw","draw_pool":{"workers":4,"queue_size":32},"validation":{"min_queue_per_worker":8}}`))

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.DrawWorkers != 4 || cfg.DrawQueueSize != 32 {
		t.Fatalf("draw pool = (%d,%d), want (4,32)", cfg.DrawWorkers, cfg.DrawQueueSize)
	}

	if cfg.DrawWorkerProfile.ProfileID != "chatbotgo-file-draw" || cfg.DrawWorkerProfile.Source != "profile-json-file" {
		t.Fatalf("DrawWorkerProfile = %#v, want profile-json-file source", cfg.DrawWorkerProfile)
	}
}

func TestLoadRejectsDrawWorkerProfileWithUndersizedQueue(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", `{"version":1,"profile_id":"chatbotgo-bad-draw","draw_pool":{"workers":4,"queue_size":16},"validation":{"min_queue_per_worker":8}}`)

	_, err := Load()
	if err == nil || !strings.Contains(err.Error(), "draw_pool.queue_size must be >= draw_pool.workers * validation.min_queue_per_worker") {
		t.Fatalf("Load() error = %v, want undersized draw worker profile queue error", err)
	}
}

func TestLoadRejectsEmptyDrawWorkerProfileFile(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE", writeStructuredOutputFixtureFile(t, "worker-profile.json", " \n"))

	_, err := Load()
	if err == nil || !strings.Contains(err.Error(), "CHATBOTGO_WORKER_PROFILE_JSON_FILE is empty") {
		t.Fatalf("Load() error = %v, want empty draw worker profile file error", err)
	}
}

func TestLoadRejectsUnknownAndTrailingJobProfileFields(t *testing.T) {
	for _, test := range []struct {
		name string
		raw  string
		want string
	}{
		{name: "unknown", raw: `{"version":1,"profile_id":"bad","unknown":true}`, want: "unknown field"},
		{name: "trailing", raw: `{"version":1,"profile_id":"bad"}{}`, want: "multiple JSON values"},
	} {
		t.Run(test.name, func(t *testing.T) {
			setLoadTestEnv(t)
			t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", test.raw)

			_, err := Load()
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("Load() error = %v, want %q", err, test.want)
			}
		})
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
		testModelGPT54Mini,
	}
	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func TestLoadDefaultsSessionAllowedModelsIncludesKimiDefaultModel(t *testing.T) {
	t.Setenv("SESSION_ALLOWED_MODELS", "")
	t.Setenv("SESSION_ALLOWED_MODELS_FILE", "")

	cfg := &Config{CLIProxyConfig: CLIProxyConfig{CLIProxyModel: " kimi-k2.6 "}}
	applyBotSessionAndMessageEnvConfig(cfg)

	want := []string{
		testModelGPT54Mini,
		testModelKimiK26,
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

func TestEnvExampleIncludesRequiredAgentMemoryFields(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"GCP_PROJECT",
		"MEMORY_INDEX_MODEL",
		"DATABASE_URL",
	} {
		if _, ok := keys[key]; !ok {
			t.Fatalf(".env.example missing required agent-memory key %q", key)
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
			t.Setenv("LONG_TERM_MEMORY_ENABLED", testBoolTrue)

			if tc.name == "LoadBot wraps validation" {
				server := newIrisRuntimeDiagnosticsServer(t, loadTestWorkerProfileDiagnosticsJSON())
				t.Setenv("IRIS_BASE_URL", server.URL)
				t.Setenv("IRIS_TRANSPORT", protocolHTTP1)
				t.Setenv("IRIS_BOT_TOKEN", "test-bot-token")
				t.Setenv("IRIS_WEBHOOK_TOKEN", "test-webhook-token")
			}

			_, err := tc.load()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadMemoryMigrateSkipsFullRuntimeValidation(t *testing.T) {
	t.Chdir(t.TempDir())
	t.Setenv("LOG_LEVEL", "info")
	t.Setenv("DATABASE_URL", testPostgresURL)

	cfg, err := LoadMemoryMigrate()
	if err != nil {
		t.Fatalf("LoadMemoryMigrate() error = %v", err)
	}

	if cfg.DatabaseURL != testPostgresURL {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, testPostgresURL)
	}
}

func TestLoadDefaultsLogRotation(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.LogMaxSizeMB != 5 || cfg.LogMaxBackups != 5 || cfg.LogMaxAgeDays != 30 || !cfg.LogCompress {
		t.Fatalf(
			"log rotation = (%d,%d,%d,%t), want (5,5,30,true)",
			cfg.LogMaxSizeMB, cfg.LogMaxBackups, cfg.LogMaxAgeDays, cfg.LogCompress,
		)
	}
}

func TestLoadCustomLogRotation(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("LOG_MAX_SIZE_MB", "10")
	t.Setenv("LOG_MAX_BACKUPS", "7")
	t.Setenv("LOG_MAX_AGE_DAYS", "14")
	t.Setenv("LOG_COMPRESS", "false")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.LogMaxSizeMB != 10 || cfg.LogMaxBackups != 7 || cfg.LogMaxAgeDays != 14 || cfg.LogCompress {
		t.Fatalf(
			"log rotation = (%d,%d,%d,%t), want (10,7,14,false)",
			cfg.LogMaxSizeMB, cfg.LogMaxBackups, cfg.LogMaxAgeDays, cfg.LogCompress,
		)
	}
}
