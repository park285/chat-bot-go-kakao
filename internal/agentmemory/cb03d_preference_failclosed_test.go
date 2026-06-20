package agentmemory

import (
	"context"
	"fmt"
	"os"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

func TestCB03dMemoryPreferenceSchemaMissFailsClosed_e50cedcc(t *testing.T) {
	t.Parallel()

	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL is not set")
	}

	schema := fmt.Sprintf("cb03d_failclosed_%d", time.Now().UnixNano())

	poolCfg, err := pgxpool.ParseConfig(dsn)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig() error = %v", err)
	}

	poolCfg.AfterConnect = func(ctx context.Context, conn *pgx.Conn) error {
		if _, execErr := conn.Exec(ctx, "SET search_path TO "+schema); execErr != nil {
			return fmt.Errorf("set search_path: %w", execErr)
		}

		return nil
	}

	ctx := t.Context()

	pool, err := pgxpool.NewWithConfig(ctx, poolCfg)
	if err != nil {
		t.Fatalf("pgxpool.NewWithConfig() error = %v", err)
	}

	if _, schemaErr := pool.Exec(ctx, "CREATE SCHEMA IF NOT EXISTS "+schema); schemaErr != nil {
		t.Fatalf("create empty schema error = %v", schemaErr)
	}

	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		_, _ = pool.Exec(cleanupCtx, "DROP SCHEMA IF EXISTS "+schema+" CASCADE")
		pool.Close()
	})

	store := NewStore(pool)

	enabled, err := store.IsMemoryEnabled(ctx, "user-1")
	if err == nil {
		t.Fatal("IsMemoryEnabled() returned nil error on schema miss; must fail closed with an error")
	}

	if enabled {
		t.Fatal("IsMemoryEnabled() = true on schema miss; must fail closed (false)")
	}
}
