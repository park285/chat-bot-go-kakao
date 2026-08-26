package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func applyValidCLIProxyRuntimeConfig(cfg *Config) {
	cfg.CLIProxyBaseURL = "http://proxy.example/v1"
	cfg.CLIProxyAPIKey = testCLIProxyAPIKey
	cfg.CLIProxyModel = DefaultChatModel
	cfg.CLIProxyTimeout = DefaultCLIProxyTimeout
	cfg.CLIProxyMaxIdleConns = 20
	cfg.CLIProxyMaxIdleConnsPerHost = 20
	cfg.CLIProxyStreamTimeout = 3 * time.Minute
	cfg.StreamNotifyFirstDelay = 10 * time.Second
	cfg.StreamNotifySecondDelay = 40 * time.Second
	cfg.LawKeywordExtractionTimeout = 45 * time.Second
	cfg.ImageVisionTimeout = 90 * time.Second
	cfg.ImageVisionMinBudget = 30 * time.Second
	cfg.ImageGroundingTimeout = DefaultImageGroundingTimeout
	cfg.ImageGroundingHeaderTimeout = DefaultImageGroundingHeaderTimeout
	cfg.CLIProxyDialTimeout = 3 * time.Second
	cfg.CLIProxyResponseHeaderTimeout = 5 * time.Second
	cfg.CLIProxyIdleConnTimeout = 90 * time.Second
	cfg.CLIProxyBreakerEnabled = true
	cfg.CLIProxyBreakerInterval = time.Minute
	cfg.CLIProxyBreakerOpenTimeout = 30 * time.Second
	cfg.CLIProxyBreakerFailureCount = 5
	cfg.CLIProxyBreakerHalfOpenMax = 1
}

func applyValidDatabaseRuntimeConfig(cfg *Config) {
	cfg.DatabaseURL = testPostgresURL
	cfg.DatabaseMaxOpenConns = 20
	cfg.DatabaseQuotaMaxOpenConns = 4
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = 15 * time.Minute
}

func newValidSplitBotConfig() *Config {
	return newValidConfig()
}

func assertErrorContainsAll(t *testing.T, err error, wants ...string) {
	t.Helper()

	if err == nil {
		t.Fatal("expected error, got nil")
	}

	for _, want := range wants {
		if !strings.Contains(err.Error(), want) {
			t.Fatalf("error = %q, want substring %q", err.Error(), want)
		}
	}
}

func loadExampleEnvKeys(t *testing.T) map[string]struct{} {
	t.Helper()

	data, err := os.ReadFile(filepath.Join("..", "..", ".env.example"))
	if err != nil {
		t.Fatalf("read .env.example: %v", err)
	}

	keys := make(map[string]struct{})

	for line := range strings.SplitSeq(string(data), "\n") {
		line = strings.TrimSpace(line)
		if line == "" || strings.HasPrefix(line, "#") {
			continue
		}

		key, _, ok := strings.Cut(line, "=")
		if !ok {
			continue
		}

		key = strings.TrimSpace(key)
		if key == "" {
			continue
		}

		keys[key] = struct{}{}
	}

	return keys
}

func invalidConfigForValidation(valid *Config) *Config {
	invalid := *valid

	applyInvalidValidationFields(&invalid)

	return &invalid
}

func applyInvalidValidationFields(cfg *Config) {
	applyInvalidSharedValidationFields(cfg)
	applyInvalidBotValidationFields(cfg)
}

func applyInvalidSharedValidationFields(cfg *Config) {
	cfg.LogFormat = "yaml"
	cfg.LogDir = ""
	cfg.LogFile = ""
	cfg.LogMaxSizeMB = 0
	cfg.LogMaxBackups = -1
	cfg.LogMaxAgeDays = 0
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""
	cfg.OTelTraceSampleRatio = 2
	cfg.ReadyCacheTTL = -time.Second
	cfg.ReadyTimeout = -time.Second
	cfg.AdminToken = ""
	cfg.AdminUserIDs = nil
	cfg.AdminUserRoles = map[string]string{"admin-2": "super"}
	cfg.AdminRateLimit = 0
	cfg.AdminRateWindow = 0
	cfg.AdminAuditMaxEntries = 0
	cfg.AdminAuditRetention = 0
}

func applyInvalidBotValidationFields(cfg *Config) {
	cfg.IrisMaxIdleConnsPerHost = 11
	cfg.CLIProxyBreakerHalfOpenMax = 0
	cfg.WebhookMaxBodyBytes = 0
	cfg.LawKeywordExtractionTimeout = 0
	cfg.CLIProxyIdleConnTimeout = 0
}
