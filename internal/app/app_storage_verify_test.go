package app

import (
	"log/slog"
	"net/url"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/userprefs"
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

	if err := dbmigrate.Apply(t.Context(), migratePool, migratePool.Config().ConnConfig.User); err != nil {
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

func TestRuntimePoolRejectsShadowPreferences(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	admin, dsn := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	role := admin.Config().ConnConfig.User

	if err := dbmigrate.Apply(ctx, admin, role); err != nil {
		t.Fatal(err)
	}

	shadow := pgx.Identifier{role}.Sanitize()
	if _, err := admin.Exec(ctx, "CREATE SCHEMA "+shadow+"; CREATE TABLE "+shadow+".user_preferences (LIKE public.user_preferences INCLUDING ALL)"); err != nil {
		t.Fatal(err)
	}

	cfg := &config.Config{
		DatabaseMaxOpenConns: 2, DatabaseQuotaMaxOpenConns: 2,
		DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute,
	}
	logger := slog.New(slog.DiscardHandler)

	u, err := url.Parse(dsn)
	if err != nil {
		t.Fatal(err)
	}

	params := u.Query()
	params.Set("search_path", shadow+",public")

	u.RawQuery = params.Encode()

	if pool, _, openErr := openVerifiedMetadataRepo(ctx, u.String(), cfg, logger); openErr == nil {
		pool.Close()
		t.Fatal("metadata pool accepted shadow schema")
	}

	if pool, openErr := openQuotaPool(ctx, u.String(), cfg, logger); openErr == nil {
		pool.Close()
		t.Fatal("quota pool accepted shadow schema")
	}

	params.Set("search_path", "public,pg_temp")

	u.RawQuery = params.Encode()

	pool, _, err := openVerifiedMetadataRepo(ctx, u.String(), cfg, logger)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	if err = userprefs.NewStore(pool).SetThreadRepliesEnabled(ctx, "role-shadow", false); err != nil {
		t.Fatal(err)
	}

	var publicRows, shadowRows int

	if err = admin.QueryRow(ctx, "SELECT (SELECT count(*) FROM public.user_preferences WHERE NOT thread_replies_enabled), (SELECT count(*) FROM "+shadow+".user_preferences)").Scan(&publicRows, &shadowRows); err != nil || publicRows != 1 || shadowRows != 0 {
		t.Fatalf("preferences: public=%d shadow=%d error=%v", publicRows, shadowRows, err)
	}
}
