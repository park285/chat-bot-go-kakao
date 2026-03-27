package bot

import (
	"database/sql"
	"os"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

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
		if _, err := db.ExecContext(t.Context(), "DROP TABLE IF EXISTS image_quota_usage"); err != nil {
			t.Errorf("drop table: %v", err)
		}

		if err := db.Close(); err != nil {
			t.Errorf("close db: %v", err)
		}
	})

	return db
}

func TestPostgresQuotaRepo_IncrementAndGet(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo, err := NewPostgresQuotaRepo(ctx, db)
	if err != nil {
		t.Fatalf("new repo: %v", err)
	}

	today := kstToday(time.Now())

	usage, err := repo.GetUsage(ctx, "user1", today)
	if err != nil {
		t.Fatalf("get usage: %v", err)
	}

	if usage != 0 {
		t.Errorf("usage = %d, want 0", usage)
	}

	count, err := repo.Increment(ctx, "user1", today)
	if err != nil {
		t.Fatalf("increment: %v", err)
	}

	if count != 1 {
		t.Errorf("count = %d, want 1", count)
	}

	count, err = repo.Increment(ctx, "user1", today)
	if err != nil {
		t.Fatalf("increment: %v", err)
	}

	if count != 2 {
		t.Errorf("count = %d, want 2", count)
	}

	usage, err = repo.GetUsage(ctx, "user1", today)
	if err != nil {
		t.Fatalf("get usage: %v", err)
	}

	if usage != 2 {
		t.Errorf("usage = %d, want 2", usage)
	}
}
