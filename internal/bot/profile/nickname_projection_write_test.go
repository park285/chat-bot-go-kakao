package profile

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

func TestCollectProjectionEventRowsDedupesCollidingSourceLogID(t *testing.T) {
	t.Parallel()

	entry := chatstats.NicknameHistoryEntry{OldNickname: "a", NewNickname: "b", Timestamp: 1000}
	matches := []NicknameLookupResult{
		{UserID: "dup-user", History: []chatstats.NicknameHistoryEntry{entry}},
		{UserID: "dup-user", History: []chatstats.NicknameHistoryEntry{entry}},
	}

	rows := collectProjectionEventRows("room-collide", matches)

	if len(rows.sourceLogIDs) != 1 {
		t.Fatalf("rows = %d, want 1 (colliding source_log_id deduped)", len(rows.sourceLogIDs))
	}

	seen := make(map[int64]bool)

	for _, id := range rows.sourceLogIDs {
		if seen[id] {
			t.Fatal("duplicate source_log_id survived dedup")
		}

		seen[id] = true
	}
}

func TestCollectProjectionEventRowsKeepsDistinctEntries(t *testing.T) {
	t.Parallel()

	matches := []NicknameLookupResult{
		{UserID: "u1", History: []chatstats.NicknameHistoryEntry{
			{OldNickname: "a", NewNickname: "b", Timestamp: 1000},
			{OldNickname: "b", NewNickname: "c", Timestamp: 2000},
		}},
	}

	rows := collectProjectionEventRows("room-distinct", matches)

	if len(rows.sourceLogIDs) != 2 {
		t.Fatalf("rows = %d, want 2 (distinct entries preserved)", len(rows.sourceLogIDs))
	}
}

func TestPostgresNicknameProjectionWriteThroughCachesEmptyCompleteResult(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-empty-complete"

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 987654,
		query:                  testMissingNick,
		matches:                nil,
	}

	if err := store.WriteThrough(ctx, roomID, resp); err != nil {
		t.Fatalf("WriteThrough() error = %v", err)
	}

	var (
		asOf, head int64
		complete   bool
		status     string
	)

	if err := store.db.QueryRowContext(ctx,
		`SELECT as_of_source_log_id, iris_head_source_log_id, complete, status
         FROM nickname_projection_sync_state WHERE room_id = $1`, roomID,
	).Scan(&asOf, &head, &complete, &status); err != nil {
		t.Fatalf("read sync state: %v", err)
	}

	if asOf != 987654 || head != 987654 {
		t.Fatalf("as_of=%d head=%d, want both 987654", asOf, head)
	}

	if !complete || status != nicknameProjectionStatusFresh {
		t.Fatalf("complete=%v status=%q, want true/fresh", complete, status)
	}

	results, hit, err := store.Lookup(ctx, roomID, testMissingNick)
	if err != nil {
		t.Fatalf("Lookup() error = %v", err)
	}

	if !hit {
		t.Fatal("Lookup() after empty complete write-through hit = false, want true")
	}

	if len(results) != 0 {
		t.Fatalf("Lookup() results = %#v, want empty authoritative result", results)
	}
}

func TestPostgresNicknameProjectionWriteThroughBatchDeletesMatchedUsers(t *testing.T) {
	store := setupProjectionDB(t)

	const roomID = "room-batch-delete"

	seedProjectionWriteThroughBatchDeleteRows(t, store, roomID)
	rewriteProjectionMatchedUsers(t, store, roomID)
	assertProjectionBatchDeleteResult(t, store, roomID)
}

func seedProjectionWriteThroughBatchDeleteRows(t *testing.T, store *PostgresNicknameProjectionStore, roomID string) {
	t.Helper()

	seed := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		matches: []NicknameLookupResult{
			{
				UserID: "user-a",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "옛A1", NewNickname: "옛A2", Timestamp: 1000},
					{OldNickname: "옛A2", NewNickname: "옛A3", Timestamp: 1001},
				},
			},
			{
				UserID: "user-b",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "옛B1", NewNickname: "옛B2", Timestamp: 2000},
				},
			},
		},
	}

	if err := store.WriteThrough(t.Context(), roomID, seed); err != nil {
		t.Fatalf("seed WriteThrough() error = %v", err)
	}

	if _, err := store.db.ExecContext(t.Context(),
		`INSERT INTO nickname_projection_events
	             (room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms)
	         VALUES ($1, $2, $3, $4, $5, $6)`,
		roomID, int64(9999), " user-a ", "legacy-a", "legacy-a2", int64(9999),
	); err != nil {
		t.Fatalf("seed legacy raw user row: %v", err)
	}
}

func rewriteProjectionMatchedUsers(t *testing.T, store *PostgresNicknameProjectionStore, roomID string) {
	t.Helper()

	rewrite := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 200,
		matches: []NicknameLookupResult{
			{
				UserID: " user-a ",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "새A1", NewNickname: "새A2", Timestamp: 3000},
				},
			},
			{
				UserID: "user-a",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "새A2", NewNickname: "새A3", Timestamp: 3001},
				},
			},
		},
	}

	if err := store.WriteThrough(t.Context(), roomID, rewrite); err != nil {
		t.Fatalf("rewrite WriteThrough() error = %v", err)
	}
}

func assertProjectionBatchDeleteResult(t *testing.T, store *PostgresNicknameProjectionStore, roomID string) {
	t.Helper()

	assertProjectionEventCount(t, store, roomID, "user-a", 2)
	assertProjectionEventCount(t, store, roomID, " user-a ", 0)
	assertProjectionEventCount(t, store, roomID, "user-b", 1)

	if results, hit, err := store.Lookup(t.Context(), roomID, "옛A1"); err != nil || !hit || len(results) != 0 {
		t.Fatalf("Lookup(old user-a) results=%#v hit=%v err=%v, want authoritative empty hit", results, hit, err)
	}

	if results, hit, err := store.Lookup(t.Context(), roomID, "옛B1"); err != nil || !hit || len(results) != 1 || results[0].UserID != "user-b" {
		t.Fatalf("Lookup(user-b) results=%#v hit=%v err=%v, want preserved user-b hit", results, hit, err)
	}
}

func TestPostgresNicknameProjectionWriteThroughBatchUpsertsHistory(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-batch-upsert"

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 300,
		matches: []NicknameLookupResult{
			{
				UserID: "user-a",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "A0", NewNickname: "A1", Timestamp: 1000},
					{OldNickname: "A1", NewNickname: "A2", Timestamp: 1001},
					{OldNickname: "A2", NewNickname: "A3", Timestamp: 1002},
				},
			},
			{
				UserID: "user-b",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "B0", NewNickname: "B1", Timestamp: 2000},
					{OldNickname: "B1", NewNickname: "B2", Timestamp: 2001},
				},
			},
		},
	}

	if err := store.WriteThrough(ctx, roomID, resp); err != nil {
		t.Fatalf("WriteThrough() error = %v", err)
	}

	assertProjectionEventCount(t, store, roomID, "user-a", 3)
	assertProjectionEventCount(t, store, roomID, "user-b", 2)

	results, hit, err := store.Lookup(ctx, roomID, "A1")
	if err != nil {
		t.Fatalf("Lookup() error = %v", err)
	}

	if !hit || len(results) != 1 || results[0].UserID != "user-a" || len(results[0].History) != 3 {
		t.Fatalf("Lookup() results=%#v hit=%v, want user-a with three history rows", results, hit)
	}
}

func assertProjectionEventCount(t *testing.T, store *PostgresNicknameProjectionStore, roomID, userID string, want int) {
	t.Helper()

	var got int

	if err := store.db.QueryRowContext(t.Context(),
		`SELECT count(*) FROM nickname_projection_events WHERE room_id = $1 AND user_id = $2`,
		roomID, userID,
	).Scan(&got); err != nil {
		t.Fatalf("count projection events for user %q: %v", userID, err)
	}

	if got != want {
		t.Fatalf("event count for user %q = %d, want %d", userID, got, want)
	}
}
