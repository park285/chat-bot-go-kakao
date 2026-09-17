package config

import (
	"path/filepath"
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/workercontract"
)

func TestLoad(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	assertConfigLoad(t, cfg)
}

func TestLoadPlaintextRenderEnabled(t *testing.T) {
	for _, tc := range []struct {
		name  string
		value string
		want  bool
	}{
		{name: "default renders plaintext", want: true},
		{name: "explicit plaintext", value: "true", want: true},
		{name: "explicit native markdown", value: "false"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			setLoadTestEnv(t)
			t.Setenv("PLAINTEXT_RENDER_ENABLED", tc.value)

			cfg, err := Load()
			if err != nil {
				t.Fatalf("Load() error = %v", err)
			}

			if cfg.PlaintextRenderEnabled != tc.want {
				t.Fatalf("PlaintextRenderEnabled = %t, want %t", cfg.PlaintextRenderEnabled, tc.want)
			}
		})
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

	if cfg.HangangFallbackURL != "" {
		t.Fatalf("HangangFallbackURL = %q, want empty", cfg.HangangFallbackURL)
	}
}

func TestLoadHangangAPIURLOverride(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("HANGANG_API_URL", "https://primary.example/temp")
	t.Setenv("HANGANG_FALLBACK_URL", "https://fallback.example/temp")

	_, err := Load()
	if err == nil || !strings.Contains(err.Error(), "HANGANG_FALLBACK_URL is not supported") {
		t.Fatalf("Load() error = %v, want HANGANG_FALLBACK_URL rejection", err)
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
	}

	for _, tc := range testCases {
		t.Run(tc.name, func(t *testing.T) {
			profilePath, pathErr := filepath.Abs(filepath.Join("testdata", "stack-worker-profile.json"))
			if pathErr != nil {
				t.Fatal(pathErr)
			}

			t.Chdir(t.TempDir())
			t.Setenv("LOG_LEVEL", tc.level)
			t.Setenv(workercontract.ProfileFileEnv, profilePath)

			_, err := tc.load()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadRejectsInvalidOptionalEnvValues(t *testing.T) {
	tests := []struct {
		key   string
		value string
		wants []string
	}{
		{key: "IRIS_HTTP_TIMEOUT_SECONDS", value: "abc", wants: []string{"load default bot config", "apply bot client timeout env config", "load IRIS_HTTP_TIMEOUT_SECONDS"}},
		{key: "IRIS_HTTP_DIAL_TIMEOUT_SECONDS", value: "0", wants: []string{"load default bot config", "load IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "must be > 0 seconds"}},
		{key: "NICKNAME_HISTORY_DISPLAY_LIMITS", value: "room/user:zero", wants: []string{"load default bot config", "load NICKNAME_HISTORY_DISPLAY_LIMITS", "entry #1 of 1: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.key, func(t *testing.T) {
			setLoadTestEnv(t)
			t.Setenv(tc.key, tc.value)

			_, err := Load()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadDatabaseMigrateSkipsFullRuntimeValidation(t *testing.T) {
	t.Chdir(t.TempDir())
	t.Setenv("LOG_LEVEL", "info")
	t.Setenv("DATABASE_MIGRATION_URL", testPostgresURL)

	cfg, err := LoadDatabaseMigrateContext(t.Context())
	if err != nil {
		t.Fatalf("LoadDatabaseMigrateContext() error = %v", err)
	}

	if cfg.DatabaseURL != testPostgresURL {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, testPostgresURL)
	}
}

func TestLoadDatabaseMigrateRejectsInvalidSharedACLValues(t *testing.T) {
	t.Chdir(t.TempDir())
	t.Setenv("LOG_LEVEL", "info")
	t.Setenv("DATABASE_MIGRATION_URL", testPostgresURL)
	t.Setenv("NICKNAME_HISTORY_DISPLAY_LIMITS", "room/user:zero")

	_, err := LoadDatabaseMigrateContext(t.Context())
	assertErrorContainsAll(t, err,
		"load database migrate config",
		"apply shared runtime env config",
		"load NICKNAME_HISTORY_DISPLAY_LIMITS",
		"entry #1 of 1: value is not a positive integer",
	)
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
