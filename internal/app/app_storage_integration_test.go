package app

import (
	"log/slog"
	"os"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestOpenMetadataRepoSetsTrgmThresholdIntegration(t *testing.T) {
	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL is not set")
	}

	ctx := t.Context()
	cfg := &config.Config{}
	logger := slog.New(slog.DiscardHandler)

	pool, _, err := openMetadataRepo(ctx, dsn, cfg, logger)
	if err != nil {
		t.Fatalf("openMetadataRepo() error = %v", err)
	}

	t.Cleanup(pool.Close)

	var got string

	if err := pool.QueryRow(ctx, "SHOW pg_trgm.similarity_threshold").Scan(&got); err != nil {
		t.Fatalf("SHOW pg_trgm.similarity_threshold error = %v", err)
	}

	if got != "0.1" {
		t.Fatalf("pg_trgm.similarity_threshold = %q, want %q", got, "0.1")
	}
}
