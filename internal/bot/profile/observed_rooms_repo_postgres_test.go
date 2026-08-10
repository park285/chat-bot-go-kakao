package profile

import (
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func testDB(t *testing.T) *pgxpool.Pool {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}

	return pool
}

func TestPostgresObservedRoomStore_ObserveRoomIsIdempotent(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	store := NewPostgresObservedRoomStore(db)
	if err := store.ObserveRoom(ctx, "room-observed"); err != nil {
		t.Fatalf("ObserveRoom(first) error = %v", err)
	}

	if err := store.ObserveRoom(ctx, "room-observed"); err != nil {
		t.Fatalf("ObserveRoom(duplicate) error = %v", err)
	}

	var count int

	if err := db.QueryRow(ctx,
		"SELECT count(*) FROM chatbotgo_observed_rooms WHERE room_id = $1", "room-observed",
	).Scan(&count); err != nil {
		t.Fatalf("count observed rooms: %v", err)
	}

	if count != 1 {
		t.Fatalf("observed room count = %d, want 1", count)
	}
}
