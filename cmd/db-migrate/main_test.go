package main

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"net/url"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestRunFailsFastWhenMigrationAdvisoryLockIsHeld(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	holder, err := db.Conn(ctx)
	if err != nil {
		t.Fatalf("open lock holder conn: %v", err)
	}

	defer func() { _ = holder.Close() }()

	if _, err = holder.ExecContext(ctx, "SELECT pg_advisory_lock($1)", dbMigrateAdvisoryLockKey); err != nil {
		t.Fatalf("hold advisory lock: %v", err)
	}

	defer func() {
		_, _ = holder.ExecContext(t.Context(), "SELECT pg_advisory_unlock($1)", dbMigrateAdvisoryLockKey)
	}()

	t.Setenv("DATABASE_URL", tempDBDSN(t, dsn, db))
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "2s")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "75ms")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "75ms")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "1s")

	started := time.Now()

	err = run(ctx)

	elapsed := time.Since(started)

	if err == nil {
		t.Fatal("run() error = nil, want advisory lock contention error")
	}

	if elapsed > time.Second {
		t.Fatalf("run() took %v, want bounded advisory lock wait", elapsed)
	}

	if !strings.Contains(err.Error(), "migration advisory lock") {
		t.Fatalf("run() error = %v, want advisory lock context", err)
	}
}

func TestRunHonorsOverallCommandTimeout(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	t.Setenv("DATABASE_URL", tempDBDSN(t, dsn, db))
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "1ns")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "1s")

	err := run(t.Context())
	if err == nil {
		t.Fatal("run() error = nil, want context deadline error")
	}

	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("run() error = %v, want context deadline", err)
	}
}

func TestRunAppliesMigrationsAndReleasesAdvisoryLock(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	t.Setenv("DATABASE_URL", tempDBDSN(t, dsn, db))
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "30s")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "10s")

	if err := run(ctx); err != nil {
		t.Fatalf("first run() error = %v", err)
	}

	if err := run(ctx); err != nil {
		t.Fatalf("second run() error = %v", err)
	}

	if _, err := db.ExecContext(ctx, "SELECT pg_advisory_lock($1)", dbMigrateAdvisoryLockKey); err != nil {
		t.Fatalf("re-acquire advisory lock after run: %v", err)
	}

	if _, err := db.ExecContext(ctx, "SELECT pg_advisory_unlock($1)", dbMigrateAdvisoryLockKey); err != nil {
		t.Fatalf("release re-acquired advisory lock: %v", err)
	}
}

func tempDBDSN(t *testing.T, baseDSN string, db *sql.DB) string {
	t.Helper()

	var currentDB string

	if err := db.QueryRowContext(t.Context(), "SELECT current_database()").Scan(&currentDB); err != nil {
		t.Fatalf("read temp db name: %v", err)
	}

	if u, err := url.Parse(baseDSN); err == nil && u.Scheme != "" && u.Host != "" {
		u.Path = "/" + currentDB

		return u.String()
	}

	parts := strings.Fields(baseDSN)
	replaced := false

	for i, part := range parts {
		if strings.HasPrefix(part, "dbname=") {
			parts[i] = fmt.Sprintf("dbname=%s", currentDB)
			replaced = true
		}
	}

	if !replaced {
		parts = append(parts, fmt.Sprintf("dbname=%s", currentDB))
	}

	return strings.Join(parts, " ")
}
