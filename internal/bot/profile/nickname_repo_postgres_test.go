package profile

import (
	"context"
	"database/sql"
	"os"
	"testing"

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
		_ = db.Close()
	})

	return db
}

func TestPostgresNicknameHistoryStore_ObserveRoomIsIdempotent(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS chatbotgo_observed_rooms"); err != nil {
			t.Errorf("drop chatbotgo_observed_rooms: %v", err)
		}

		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS nickname_history"); err != nil {
			t.Errorf("drop nickname_history: %v", err)
		}
	})

	if err := MigrateNicknameHistorySchema(ctx, db); err != nil {
		t.Fatalf("migrate: %v", err)
	}

	store := NewPostgresNicknameHistoryStore(db)
	if err := store.ObserveRoom(ctx, "room-observed"); err != nil {
		t.Fatalf("ObserveRoom(first) error = %v", err)
	}

	if err := store.ObserveRoom(ctx, "room-observed"); err != nil {
		t.Fatalf("ObserveRoom(duplicate) error = %v", err)
	}

	var count int

	if err := db.QueryRowContext(ctx,
		"SELECT count(*) FROM chatbotgo_observed_rooms WHERE room_id = $1", "room-observed",
	).Scan(&count); err != nil {
		t.Fatalf("count observed rooms: %v", err)
	}

	if count != 1 {
		t.Fatalf("observed room count = %d, want 1", count)
	}
}
