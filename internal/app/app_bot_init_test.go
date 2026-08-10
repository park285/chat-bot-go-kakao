package app

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

const testBeopmangURL = "https://api.beopmang.example"

func TestPrepareBotInitRequiresStructuredLawPromptWhenStructuredOutputsEnabled(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)
	stubMetadataRepoOpen(t)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	configDir := filepath.Join(dir, "configs")
	if err := os.MkdirAll(configDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	writeTestFile(t, filepath.Join(configDir, "prompts.law.yml"), "law:\n  system: \"law system {law_text}\"\n  developer: \"law developer\"\n  followup_developer: \"law followup developer\"\n  no_results: \"law no results\"\n")
	t.Chdir(dir)

	cfg := newBotHTTPTransportConfig(paths)

	cfg.PromptsStructuredOutputs = true
	cfg.LawBotBeopmangURL = testBeopmangURL

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.DiscardHandler), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want structured law prompt validation failure")
	}

	if !strings.Contains(err.Error(), "law structured_system") {
		t.Fatalf("prepareBotInit() error = %v, want structured law prompt failure", err)
	}
}

func TestPrepareBotInitRequiresLawPromptBundleWhenLawProviderEnabled(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)
	stubMetadataRepoOpen(t)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	configDir := filepath.Join(dir, "configs")
	if err := os.MkdirAll(configDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	writeTestFile(t, filepath.Join(configDir, "prompts.law.yml"), "law:\n  system: \"\"\n  no_results: \"\"\n")
	t.Chdir(dir)

	cfg := newBotHTTPTransportConfig(paths)

	cfg.LawBotBeopmangURL = testBeopmangURL

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.DiscardHandler), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want law prompt validation failure")
	}

	if !strings.Contains(err.Error(), "law system is required") {
		t.Fatalf("prepareBotInit() error = %v, want law system validation failure", err)
	}
}

func TestPrepareBotInitRequiresDatabaseStorage(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	t.Chdir(dir)

	cfg := newBotHTTPTransportConfig(paths)

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.DiscardHandler), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want database storage failure")
	}

	if !strings.Contains(err.Error(), "DATABASE_URL is required for usage and reply outbox storage") {
		t.Fatalf("prepareBotInit() error = %v, want missing DATABASE_URL guidance", err)
	}
}

func TestValidateRequiredQuotaPoolRejectsNil(t *testing.T) {
	err := validateRequiredQuotaPool(nil)
	if err == nil || !strings.Contains(err.Error(), "required usage database pool is nil") {
		t.Fatalf("validateRequiredQuotaPool() error = %v, want nil usage database pool failure", err)
	}
}
