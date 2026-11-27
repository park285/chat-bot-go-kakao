package profile

import (
	"context"
	"fmt"
	"strings"
	"testing"
	"time"
)

func countNegativeQueries(ctx context.Context, t *testing.T, store *StateNicknameProjectionStore, roomID string) int {
	t.Helper()

	var n int

	if err := store.db.Reader().QueryRowContext(ctx,
		`SELECT count(*) FROM nickname_projection_negative_queries WHERE room_id = ?1`,
		roomID,
	).Scan(&n); err != nil {
		t.Fatalf("count negative queries: %v", err)
	}

	return n
}

func TestNegativeMarkersBoundedPerRoom(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-cap"

	total := nicknameNegativeQueryRoomCap + 25
	for i := range total {
		query := fmt.Sprintf("없는닉-%05d", i)
		if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
			complete:               true,
			durableHeadSourceLogID: 100,
			query:                  query,
			matches:                nil,
		}); err != nil {
			t.Fatalf("WriteThrough(%q) error = %v", query, err)
		}
	}

	if got := countNegativeQueries(ctx, t, store, roomID); got != nicknameNegativeQueryRoomCap {
		t.Fatalf("negative query rows = %d, want capped at %d (unbounded growth)", got, nicknameNegativeQueryRoomCap)
	}

	newest := fmt.Sprintf("없는닉-%05d", total-1)
	if hit, err := store.NegativeLookup(ctx, roomID, newest); err != nil || !hit {
		t.Fatalf("NegativeLookup(newest=%q) hit=%v err=%v, want true (newest retained)", newest, hit, err)
	}

	oldest := fmt.Sprintf("없는닉-%05d", 0)
	if hit, err := store.NegativeLookup(ctx, roomID, oldest); err != nil || hit {
		t.Fatalf("NegativeLookup(oldest=%q) hit=%v err=%v, want false (oldest evicted)", oldest, hit, err)
	}
}

func TestNegativeMarkerRejectsOverlongQuery(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-overlong"

	overlong := strings.Repeat("가", nicknameNegativeQueryMaxLen+1)
	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  overlong,
		matches:                nil,
	}); err != nil {
		t.Fatalf("WriteThrough(overlong) error = %v", err)
	}

	if got := countNegativeQueries(ctx, t, store, roomID); got != 0 {
		t.Fatalf("overlong negative query rows = %d, want 0 (length cap rejects before cache)", got)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, overlong); err != nil || hit {
		t.Fatalf("NegativeLookup(overlong) hit=%v err=%v, want false", hit, err)
	}

	atLimit := strings.Repeat("가", nicknameNegativeQueryMaxLen)
	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  atLimit,
		matches:                nil,
	}); err != nil {
		t.Fatalf("WriteThrough(at-limit) error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, atLimit); err != nil || !hit {
		t.Fatalf("NegativeLookup(at-limit) hit=%v err=%v, want true (boundary length still cached)", hit, err)
	}
}

func TestNegativeMarkersPhysicallyPurgeExpired(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-purge"

	if _, err := store.db.Writer().ExecContext(ctx,
		`INSERT INTO nickname_projection_negative_queries (room_id, query, expires_at)
         VALUES (?1, ?2, ?3)`,
		roomID, "만료닉", time.Now().Add(-time.Second).UnixMilli(),
	); err != nil {
		t.Fatalf("seed expired negative marker: %v", err)
	}

	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  "새닉",
		matches:                nil,
	}); err != nil {
		t.Fatalf("WriteThrough(fresh) error = %v", err)
	}

	var lingering int

	if err := store.db.Reader().QueryRowContext(ctx,
		`SELECT count(*) FROM nickname_projection_negative_queries WHERE room_id = ?1 AND query = ?2`,
		roomID, "만료닉",
	).Scan(&lingering); err != nil {
		t.Fatalf("count expired marker: %v", err)
	}

	if lingering != 0 {
		t.Fatalf("expired negative marker rows = %d, want 0 (physical purge missing)", lingering)
	}
}

func TestNegativeMarkerRoundTripAndScoping(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative"

	empty := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  testMissingNick,
		matches:                nil,
	}

	if err := store.WriteThrough(ctx, roomID, empty); err != nil {
		t.Fatalf("empty WriteThrough() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || !hit {
		t.Fatalf("NegativeLookup(searched-empty) hit=%v err=%v, want true", hit, err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, "검색안한닉"); err != nil || hit {
		t.Fatalf("NegativeLookup(never-searched) hit=%v err=%v, want false (no over-claim)", hit, err)
	}
}

func TestNegativeMarkerClearedByPositiveWriteThrough(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const (
		roomID = "room-negative-clear"
		query  = "닉A"
	)

	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  query,
		matches:                nil,
	}); err != nil {
		t.Fatalf("empty WriteThrough() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, query); err != nil || !hit {
		t.Fatalf("NegativeLookup after empty hit=%v err=%v, want true", hit, err)
	}

	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 110,
		query:                  query,
		matches: []NicknameLookupResult{
			{UserID: "1", History: []NicknameHistoryEntry{
				{OldNickname: "닉A", NewNickname: "닉B", Timestamp: 1000},
			}},
		},
	}); err != nil {
		t.Fatalf("positive WriteThrough() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, query); err != nil || hit {
		t.Fatalf("NegativeLookup after positive write hit=%v err=%v, want false (positive clears negative)", hit, err)
	}
}

func TestNegativeMarkersClearedByAdvanceHead(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-advance"

	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  testMissingNick,
		matches:                nil,
	}); err != nil {
		t.Fatalf("empty WriteThrough() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || !hit {
		t.Fatalf("NegativeLookup before advance hit=%v err=%v, want true", hit, err)
	}

	if err := store.AdvanceHead(ctx, roomID, 200); err != nil {
		t.Fatalf("AdvanceHead() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || hit {
		t.Fatalf("NegativeLookup after AdvanceHead hit=%v err=%v, want false (nickname change invalidates negatives)", hit, err)
	}
}

func TestNegativeMarkerStaleAfterHeadAdvanceIsNotHonored(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-stale-head"

	if err := store.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  testMissingNick,
		matches:                nil,
	}); err != nil {
		t.Fatalf("empty WriteThrough() error = %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || !hit {
		t.Fatalf("NegativeLookup at observed head hit=%v err=%v, want true", hit, err)
	}

	if _, err := store.db.Writer().ExecContext(ctx,
		`UPDATE nickname_projection_sync_state SET iris_head_source_log_id = 200 WHERE room_id = ?1`,
		roomID,
	); err != nil {
		t.Fatalf("bump head past observed_head without deleting the marker: %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || hit {
		t.Fatalf("NegativeLookup after head advance hit=%v err=%v, want false (stale negative not honored)", hit, err)
	}
}

func TestNegativeMarkerExpires(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-expiry"

	if _, err := store.db.Writer().ExecContext(ctx,
		`INSERT INTO nickname_projection_negative_queries (room_id, query, expires_at)
         VALUES (?1, ?2, ?3)`,
		roomID, "만료닉", time.Now().Add(-time.Second).UnixMilli(),
	); err != nil {
		t.Fatalf("seed expired negative marker: %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, "만료닉"); err != nil || hit {
		t.Fatalf("NegativeLookup(expired) hit=%v err=%v, want false", hit, err)
	}
}
