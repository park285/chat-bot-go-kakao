package main

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestRunFailsFastWhenMigrationAdvisoryLockIsHeld(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	pool, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	holder, err := pool.Acquire(ctx)
	if err != nil {
		t.Fatalf("acquire lock holder conn: %v", err)
	}

	defer holder.Release()

	if _, err = holder.Exec(ctx, "SELECT pg_advisory_lock($1)", dbmigrate.AdvisoryLockKey); err != nil {
		t.Fatalf("hold advisory lock: %v", err)
	}

	defer func() {
		if _, unlockErr := holder.Exec(t.Context(), "SELECT pg_advisory_unlock($1)", dbmigrate.AdvisoryLockKey); unlockErr != nil {
			t.Errorf("release advisory lock: %v", unlockErr)
		}
	}()

	t.Setenv("DATABASE_MIGRATION_URL", tempDSN)
	t.Setenv("DB_MIGRATE_RUNTIME_ROLE", "postgres")
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "2s")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "75ms")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "75ms")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "1s")

	started := time.Now()

	err = run(ctx, false)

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
	_, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	t.Setenv("DATABASE_MIGRATION_URL", tempDSN)
	t.Setenv("DB_MIGRATE_RUNTIME_ROLE", "postgres")
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "1ns")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "1s")

	err := run(t.Context(), false)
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
	_, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	t.Setenv("DATABASE_MIGRATION_URL", tempDSN)
	t.Setenv("DB_MIGRATE_RUNTIME_ROLE", "postgres")
	t.Setenv("DB_MIGRATE_COMMAND_TIMEOUT", "30s")
	t.Setenv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_LOCK_TIMEOUT", "1s")
	t.Setenv("DB_MIGRATE_STATEMENT_TIMEOUT", "10s")

	if err := run(ctx, false); err != nil {
		t.Fatalf("first run() error = %v", err)
	}

	if err := run(ctx, false); err != nil {
		t.Fatalf("second run() error = %v", err)
	}

	pool, err := pgxpool.New(ctx, tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	verifier, err := pool.Acquire(ctx)
	if err != nil {
		t.Fatalf("acquire lock verifier conn: %v", err)
	}

	defer verifier.Release()

	if _, err := verifier.Exec(ctx, "SELECT pg_advisory_lock($1)", dbmigrate.AdvisoryLockKey); err != nil {
		t.Fatalf("re-acquire advisory lock after run: %v", err)
	}

	if _, err := verifier.Exec(ctx, "SELECT pg_advisory_unlock($1)", dbmigrate.AdvisoryLockKey); err != nil {
		t.Fatalf("release re-acquired advisory lock: %v", err)
	}
}

func TestApplyMigrationsWithSessionGuardSetsSessionTimeouts(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	_, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	conn, err := pgx.Connect(ctx, tempDSN)
	if err != nil {
		t.Fatalf("pgx.Connect() error = %v", err)
	}

	t.Cleanup(func() {
		if closeErr := conn.Close(context.WithoutCancel(ctx)); closeErr != nil {
			t.Errorf("close migration conn: %v", closeErr)
		}
	})

	cfg := dbMigrateRuntimeConfig{
		RuntimeRole:         "postgres",
		AdvisoryLockTimeout: time.Second,
		LockTimeout:         1500 * time.Millisecond,
		StatementTimeout:    7 * time.Second,
	}
	if err := applyMigrationsWithSessionGuard(ctx, conn, cfg); err != nil {
		t.Fatalf("applyMigrationsWithSessionGuard() error = %v", err)
	}

	var lockTimeout, statementTimeout string

	if err := conn.QueryRow(ctx, "SELECT current_setting('lock_timeout'), current_setting('statement_timeout')").
		Scan(&lockTimeout, &statementTimeout); err != nil {
		t.Fatalf("read session timeouts: %v", err)
	}

	if lockTimeout != "1500ms" || statementTimeout != "7s" {
		t.Fatalf("session timeouts = (lock %q, statement %q), want (1500ms, 7s)", lockTimeout, statementTimeout)
	}
}
