package config

import (
	"os"
	"path/filepath"
	"testing"
	"time"
)

func writeStructuredOutputSchemaFixtureDir(t *testing.T, files map[string]string) string {
	t.Helper()

	dir := filepath.Join(t.TempDir(), "schemas")
	if err := os.MkdirAll(dir, 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", dir, err)
	}

	for name, content := range files {
		path := filepath.Join(dir, name+".json")
		if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
			t.Fatalf("WriteFile(%q) error = %v", path, err)
		}
	}

	return dir
}

func writeStructuredOutputFixtureFile(t *testing.T, name, content string) string {
	t.Helper()

	path := filepath.Join(t.TempDir(), name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile(%q) error = %v", path, err)
	}

	return path
}

func applyValidRuntimeConfig(cfg *Config) {
	applyValidObservabilityRuntimeConfig(cfg)
	applyValidIrisRuntimeConfig(cfg)
	applyValidCLIProxyRuntimeConfig(cfg)
	applyValidDatabaseRuntimeConfig(cfg)
}

func applyValidObservabilityRuntimeConfig(cfg *Config) {
	cfg.OTelServiceName = "chat-bot-go-kakao"
	cfg.OTelTraceSampleRatio = 0.1
	cfg.MetricsEnabled = true
	cfg.ReadyCacheTTL = time.Second
}

func applyValidIrisRuntimeConfig(cfg *Config) {
	cfg.IrisBaseURL = "https://iris.example"
	cfg.IrisTransport = "h3"
	cfg.HTTPTransports = []string{"h3"}
	cfg.H3Addr = ":31001"
	cfg.H3CertFile = "/run/chatbotgo/certs/chatbotgo-h3.crt"
	cfg.H3KeyFile = "/run/chatbotgo/certs/chatbotgo-h3.key"
	cfg.IrisWebhookToken = testIrisWebhookFixture
	cfg.IrisWebhookRequireHMAC = true
	cfg.IrisBotToken = testIrisBotFixture
	cfg.IrisMaxIdleConns = 10
	cfg.IrisMaxIdleConnsPerHost = 10
	cfg.IrisIdleConnTimeout = 90 * time.Second
	cfg.WorkerProfileVersion = 1
	cfg.WorkerProfileHash = "runtime-profile-hash"
	cfg.ImageQuotaDaily = 0
	cfg.ImageQuotaExemptRoomIDs = []string{"room-1"}
	cfg.ImageQuotaExemptUserIDs = []string{"user-1"}
	cfg.DrawWorkers = 2
	cfg.DrawQueueSize = 32
}
