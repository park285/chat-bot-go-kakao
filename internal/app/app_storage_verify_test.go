package app

import (
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestOpenVerifiedMetadataRepoFailsOnMissingSchema(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	_, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	cfg := &config.Config{DatabaseMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}

	pool, repo, err := openVerifiedMetadataRepo(t.Context(), tempDSN, cfg, slog.New(slog.DiscardHandler))
	if err == nil {
		pool.Close()

		t.Fatal("openVerifiedMetadataRepo() error = nil, want schema verification failure")
	}

	if pool != nil || repo != nil {
		t.Fatalf("openVerifiedMetadataRepo() pool=%v repo=%v, want nil on failure", pool, repo)
	}
}

func TestOpenVerifiedMetadataRepoPassesAfterMigrations(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migratePool, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), migratePool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	cfg := &config.Config{DatabaseMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}

	pool, repo, err := openVerifiedMetadataRepo(t.Context(), tempDSN, cfg, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("openVerifiedMetadataRepo() error = %v", err)
	}

	t.Cleanup(pool.Close)

	if repo == nil {
		t.Fatal("openVerifiedMetadataRepo() repo = nil, want live repo")
	}
}

func TestOpenVerifiedMetadataRepoRequiresDatabaseURL(t *testing.T) {
	t.Parallel()

	pool, repo, err := openVerifiedMetadataRepo(t.Context(), "", &config.Config{}, slog.New(slog.DiscardHandler))
	if err == nil || pool != nil || repo != nil {
		t.Fatalf("openVerifiedMetadataRepo(\"\") = (%v, %v, %v), want error", pool, repo, err)
	}
}
