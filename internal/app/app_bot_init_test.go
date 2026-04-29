package app

import (
	"io"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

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

	writeTestFile(t, filepath.Join(configDir, "prompts.law.yml"), "law:\n  system: \"law system {law_text}\"\n  no_results: \"law no results\"\n")
	t.Chdir(dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	cfg.PromptsStructuredOutputs = true
	cfg.LawBotBeopmangURL = "https://api.beopmang.example"

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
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

	cfg := newMemoryHTTPTransportConfig(paths)

	cfg.LawBotBeopmangURL = "https://api.beopmang.example"

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want law prompt validation failure")
	}

	if !strings.Contains(err.Error(), "law system is required") {
		t.Fatalf("prepareBotInit() error = %v, want law system validation failure", err)
	}
}

func TestPrepareBotInitRequiresSessionMetadataRepo(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	t.Chdir(dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want session metadata repo failure")
	}

	if !strings.Contains(err.Error(), "DATABASE_URL is required for bot session metadata") {
		t.Fatalf("prepareBotInit() error = %v, want missing DATABASE_URL guidance", err)
	}
}
