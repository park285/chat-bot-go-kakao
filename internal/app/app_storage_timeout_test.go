package app

import (
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestOpenMetadataRepoSetsStatementTimeoutIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	cfg := &config.Config{DatabaseMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}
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

	if err := pool.QueryRow(ctx, "SHOW application_name").Scan(&got); err != nil || got != "chatbotgo-metadata" {
		t.Fatalf("metadata application_name = %q, error = %v", got, err)
	}
}

func TestOpenQuotaPoolSetsStatementTimeoutIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	cfg := &config.Config{DatabaseQuotaMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}
	logger := slog.New(slog.DiscardHandler)

	pool, err := openQuotaPool(ctx, dsn, cfg, logger)
	if err != nil {
		t.Fatalf("openQuotaPool() error = %v", err)
	}

	t.Cleanup(pool.Close)

	var got string

	if err := pool.QueryRow(ctx, "SHOW statement_timeout").Scan(&got); err != nil {
		t.Fatalf("SHOW statement_timeout error = %v", err)
	}

	if got != runtimeStatementTimeout {
		t.Fatalf("statement_timeout = %q, want %q", got, runtimeStatementTimeout)
	}

	if err := pool.QueryRow(ctx, "SHOW application_name").Scan(&got); err != nil || got != "chatbotgo-quota" {
		t.Fatalf("quota application_name = %q, error = %v", got, err)
	}
}

func TestPoolCloseStepHonorsStageBudgetIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	cfg := &config.Config{DatabaseQuotaMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}
	logger := slog.New(slog.DiscardHandler)

	pool, err := openQuotaPool(ctx, dsn, cfg, logger)
	if err != nil {
		t.Fatalf("openQuotaPool() error = %v", err)
	}

	held, acquireErr := pool.Acquire(ctx)
	if acquireErr != nil {
		t.Fatalf("Acquire() error = %v", acquireErr)
	}

	released := false

	t.Cleanup(func() {
		if !released {
			held.Release()
		}
	})

	budgetCtx, cancel := context.WithTimeout(ctx, 150*time.Millisecond)
	defer cancel()

	step := poolCloseStep("quota pool", pool)

	start := time.Now()
	closeErr := step.Close(budgetCtx)
	elapsed := time.Since(start)

	if !errors.Is(closeErr, context.DeadlineExceeded) {
		t.Fatalf("Close() error = %v, want context.DeadlineExceeded while a connection is still checked out", closeErr)
	}

	if elapsed > time.Second {
		t.Fatalf("Close() blocked for %v, want it to abandon the wait at the stage budget", elapsed)
	}

	held.Release()

	released = true
}
