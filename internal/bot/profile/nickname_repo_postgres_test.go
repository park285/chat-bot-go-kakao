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

func TestPostgresNicknameHistoryStore_SaveAndList(t *testing.T) {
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

	if err := store.SaveNicknameHistory(ctx, testRoomID, "user-1", NicknameHistoryEntry{OldNickname: "왜됨", NewNickname: testWhy, Timestamp: firstAt}); err != nil {
		t.Fatalf("SaveNicknameHistory(first) error = %v", err)
	}

	if err := store.SaveNicknameHistory(ctx, testRoomID, "user-1", NicknameHistoryEntry{OldNickname: testWhy, NewNickname: testConsecutiveChange, Timestamp: secondAt}); err != nil {
		t.Fatalf("SaveNicknameHistory(second) error = %v", err)
	}

	if err := store.SaveNicknameHistory(ctx, testRoomID, "user-1", NicknameHistoryEntry{OldNickname: testWhy, NewNickname: testConsecutiveChange, Timestamp: secondAt}); err != nil {
		t.Fatalf("SaveNicknameHistory(duplicate) error = %v", err)
	}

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

func TestPostgresNicknameHistoryStore_SaveNicknameUpdateIsIdempotentByRoomAndSourceLog(t *testing.T) {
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
	event := NicknameUpdateRecord{
		ChatID:              testRoomID,
		UserID:              "user-1",
		PreviousDisplayName: "카푸치노",
		CurrentDisplayName:  "카푸카푸",
		SourceLogID:         165595,
		CreatedAtMs:         time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).UnixMilli(),
	}

	inserted, err := store.SaveNicknameUpdate(ctx, &event)
	if err != nil {
		t.Fatalf("SaveNicknameUpdate(first) error = %v", err)
	}

	if !inserted {
		t.Fatal("SaveNicknameUpdate(first) inserted = false, want true")
	}

	inserted, err = store.SaveNicknameUpdate(ctx, &event)
	if err != nil {
		t.Fatalf("SaveNicknameUpdate(duplicate) error = %v", err)
	}

	if inserted {
		t.Fatal("SaveNicknameUpdate(duplicate) inserted = true, want false")
	}

	got, err := store.ListNicknameHistory(ctx, testRoomID, "user-1", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if len(got) != 1 {
		t.Fatalf("ListNicknameHistory() = %#v, want one row", got)
	}

	if got[0].OldNickname != "카푸치노" || got[0].NewNickname != "카푸카푸" {
		t.Fatalf("ListNicknameHistory()[0] = %#v, want saved display names", got[0])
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

	if err := store.SaveNicknameHistory(ctx, testRoomID, "user-1", NicknameHistoryEntry{OldNickname: "초기닉", NewNickname: "거쳐간닉", Timestamp: firstAt}); err != nil {
		t.Fatalf("SaveNicknameHistory(first) error = %v", err)
	}

	if err := store.SaveNicknameHistory(ctx, testRoomID, "user-1", NicknameHistoryEntry{OldNickname: "거쳐간닉", NewNickname: "현재닉", Timestamp: secondAt}); err != nil {
		t.Fatalf("SaveNicknameHistory(second) error = %v", err)
	}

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
