package profile

import (
	"context"
	"database/sql"
	"os"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

const testRoomID = "18219201472247343"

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

func seedNicknameHistory(t *testing.T, db *sql.DB, roomID, userID, oldNickname, newNickname string, timestamp int64) {
	t.Helper()

	eventTS := NormalizeEventTimestamp(timestamp)

	if _, err := db.ExecContext(t.Context(),
		`INSERT INTO nickname_history (room_id, user_id, old_nickname, new_nickname, event_ts, changed_at)
         VALUES ($1, $2, $3, $4, $5, $6)
         ON CONFLICT (room_id, user_id, event_ts, old_nickname, new_nickname) DO NOTHING`,
		roomID, userID, oldNickname, newNickname, eventTS, time.Unix(eventTS, 0).UTC(),
	); err != nil {
		t.Fatalf("seed nickname_history: %v", err)
	}
}

func TestPostgresNicknameHistoryStore_List(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS nickname_history"); err != nil {
			t.Errorf("drop nickname_history: %v", err)
		}
	})

	if err := MigrateNicknameHistorySchema(ctx, db); err != nil {
		t.Fatalf("migrate: %v", err)
	}

	store := NewPostgresNicknameHistoryStore(db)
	firstAt := time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()
	secondAt := time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()

	seedNicknameHistory(t, db, testRoomID, "user-1", "왜됨", testWhy, firstAt)
	seedNicknameHistory(t, db, testRoomID, "user-1", testWhy, testConsecutiveChange, secondAt)
	seedNicknameHistory(t, db, testRoomID, "user-1", testWhy, testConsecutiveChange, secondAt)

	got, err := store.ListNicknameHistory(ctx, testRoomID, "user-1", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	want := []NicknameHistoryEntry{
		{OldNickname: testWhy, NewNickname: testConsecutiveChange, Timestamp: secondAt},
		{OldNickname: "왜됨", NewNickname: testWhy, Timestamp: firstAt},
	}
	if len(got) != len(want) {
		t.Fatalf("ListNicknameHistory() = %#v, want %#v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("ListNicknameHistory()[%d] = %#v, want %#v", i, got[i], want[i])
		}
	}
}

func TestPostgresNicknameHistoryStore_ObservedRoomsFeedReconcileRooms(t *testing.T) {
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

	seedNicknameHistory(t, db, "room-seeded", "user-1", "초기닉", "현재닉",
		time.Date(2026, time.June, 4, 7, 37, 23, 0, nicknameHistoryTimeZone).Unix())

	got, err := store.ListReconcileRooms(ctx)
	if err != nil {
		t.Fatalf("ListReconcileRooms() error = %v", err)
	}

	want := map[string]bool{"room-observed": true, "room-seeded": true}
	if len(got) != len(want) {
		t.Fatalf("ListReconcileRooms() = %#v, want rooms %#v", got, want)
	}

	for _, roomID := range got {
		if !want[roomID] {
			t.Fatalf("ListReconcileRooms() returned unexpected room %q in %#v", roomID, got)
		}
	}
}

func TestPostgresNicknameHistoryStore_ListByNicknameMatchesOnlyLatestNickname(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS nickname_history"); err != nil {
			t.Errorf("drop nickname_history: %v", err)
		}
	})

	if err := MigrateNicknameHistorySchema(ctx, db); err != nil {
		t.Fatalf("migrate: %v", err)
	}

	store := NewPostgresNicknameHistoryStore(db)
	firstAt := time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()
	secondAt := time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()

	seedNicknameHistory(t, db, testRoomID, "user-1", "초기닉", "거쳐간닉", firstAt)
	seedNicknameHistory(t, db, testRoomID, "user-1", "거쳐간닉", "현재닉", secondAt)

	past, err := store.listNicknameHistoriesByNickname(ctx, testRoomID, "거쳐간닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(past) error = %v", err)
	}

	if len(past) != 0 {
		t.Fatalf("listNicknameHistoriesByNickname(past) = %#v, want none", past)
	}

	current, err := store.listNicknameHistoriesByNickname(ctx, testRoomID, "현재닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(current) error = %v", err)
	}

	if len(current) != 1 || current[0].UserID != "user-1" {
		t.Fatalf("listNicknameHistoriesByNickname(current) = %#v, want user-1", current)
	}
}
