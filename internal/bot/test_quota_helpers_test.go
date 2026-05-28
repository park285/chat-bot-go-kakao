package bot

import (
	"context"
	"database/sql"
	"log/slog"
	"os"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
)

type stubQuotaRepo struct {
	usage        int
	usageErr     error
	reserve      quota.ReserveResult
	reserveErr   error
	reserveCalls int
}

func (s *stubQuotaRepo) GetUsage(_ context.Context, _ string, _ time.Time) (int, error) {
	return s.usage, s.usageErr
}

func (s *stubQuotaRepo) Reserve(_ context.Context, _ string, _ time.Time, limit int) (quota.ReserveResult, error) {
	s.reserveCalls++
	if s.reserveErr != nil {
		return quota.ReserveResult{}, s.reserveErr
	}

	if s.reserve != (quota.ReserveResult{}) {
		return s.reserve, nil
	}

	if s.usage >= limit {
		return quota.ReserveResult{Allowed: false, Used: s.usage}, nil
	}

	return quota.ReserveResult{Allowed: true, Used: s.usage + 1}, nil
}

func nullLogger() *slog.Logger {
	return slog.New(slog.NewTextHandler(nullWriter{}, nil))
}

type nullWriter struct{}

func (nullWriter) Write(p []byte) (int, error) { return len(p), nil }

func testDB(t *testing.T) *sql.DB {
	t.Helper()

	dsn := os.Getenv("TEST_DATABASE_URL")
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL not set, skipping integration test")
	}

	db, err := sql.Open("pgx", dsn)
	if err != nil {
		t.Fatalf("open db: %v", err)
	}

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS image_quota_usage"); err != nil {
			t.Errorf("drop table: %v", err)
		}

		if err := db.Close(); err != nil {
			t.Errorf("close db: %v", err)
		}
	})

	return db
}
