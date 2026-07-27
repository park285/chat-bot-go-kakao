package app

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestOpenMetadataRepoSetsStatementTimeoutIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	cfg := &config.Config{}
	logger := slog.New(slog.DiscardHandler)

	pool, _, err := openMetadataRepo(ctx, dsn, cfg, logger)
	if err != nil {
		t.Fatalf("openMetadataRepo() error = %v", err)
	}

	t.Cleanup(pool.Close)

	var got string

	if err := pool.QueryRow(ctx, "SHOW statement_timeout").Scan(&got); err != nil {
		t.Fatalf("SHOW statement_timeout error = %v", err)
	}

	if got != runtimeStatementTimeout {
		t.Fatalf("statement_timeout = %q, want %q", got, runtimeStatementTimeout)
	}
}

func TestOpenQuotaDBSetsStatementTimeoutIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	cfg := &config.Config{}
	logger := slog.New(slog.DiscardHandler)

	db, err := openQuotaDB(ctx, dsn, cfg, logger)
	if err != nil {
		t.Fatalf("openQuotaDB() error = %v", err)
	}

	t.Cleanup(func() { _ = db.Close() })

	var got string

	if err := db.QueryRowContext(ctx, "SHOW statement_timeout").Scan(&got); err != nil {
		t.Fatalf("SHOW statement_timeout error = %v", err)
	}

	if got != runtimeStatementTimeout {
		t.Fatalf("statement_timeout = %q, want %q", got, runtimeStatementTimeout)
	}
}
