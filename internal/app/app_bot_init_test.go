package app

import (
	"log/slog"
	"strings"
	"testing"
)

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
