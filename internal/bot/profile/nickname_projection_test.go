package profile

import (
	"context"
	"testing"
	"time"
)

func setupProjectionDB(t *testing.T) *PostgresNicknameProjectionStore {
	t.Helper()

	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())

		for _, table := range []string{"nickname_projection_events", "nickname_projection_sync_state", "nickname_projection_negative_queries"} {
			if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS "+table); err != nil {
				t.Errorf("drop %s: %v", table, err)
			}
		}
	})

	if err := MigrateNicknameProjectionSchema(ctx, db); err != nil {
		t.Fatalf("migrate projection schema: %v", err)
	}

	return NewPostgresNicknameProjectionStore(db)
}

func seedSyncState(ctx context.Context, t *testing.T, store *PostgresNicknameProjectionStore, roomID string, asOf, head int64, complete bool, status string, expiresAt time.Time) {
	t.Helper()

	if _, err := store.db.ExecContext(ctx,
		`INSERT INTO nickname_projection_sync_state
             (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
         VALUES ($1, $2, $3, $4, now(), $5, $6, '')
         ON CONFLICT (room_id) DO UPDATE SET
             as_of_source_log_id = EXCLUDED.as_of_source_log_id,
             iris_head_source_log_id = EXCLUDED.iris_head_source_log_id,
             complete = EXCLUDED.complete,
             expires_at = EXCLUDED.expires_at,
             status = EXCLUDED.status`,
		roomID, asOf, head, complete, expiresAt, status,
	); err != nil {
		t.Fatalf("seed sync state: %v", err)
	}
}

func TestProjectionLookupNegativeResultMatrix(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	future := time.Now().Add(time.Hour)
	past := time.Now().Add(-time.Hour)

	cases := []struct {
		name      string
		seed      bool
		asOf      int64
		head      int64
		complete  bool
		status    string
		expiresAt time.Time
		wantHit   bool
	}{
		{name: "missing row", seed: false, wantHit: false},
		{name: "complete=false", seed: true, asOf: 100, head: 100, complete: false, status: nicknameProjectionStatusFresh, expiresAt: future, wantHit: false},
		{name: "expired", seed: true, asOf: 100, head: 100, complete: true, status: nicknameProjectionStatusFresh, expiresAt: past, wantHit: false},
		{name: "as_of<head", seed: true, asOf: 90, head: 100, complete: true, status: nicknameProjectionStatusFresh, expiresAt: future, wantHit: false},
		{name: "status!=fresh", seed: true, asOf: 100, head: 100, complete: true, status: "stale", expiresAt: future, wantHit: false},
		{name: "all four satisfied", seed: true, asOf: 100, head: 100, complete: true, status: nicknameProjectionStatusFresh, expiresAt: future, wantHit: true},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			roomID := "room-" + tc.name

			if tc.seed {
				seedSyncState(ctx, t, store, roomID, tc.asOf, tc.head, tc.complete, tc.status, tc.expiresAt)
			}

			results, hit, err := store.Lookup(ctx, roomID, "어떤닉")
			if err != nil {
				t.Fatalf("Lookup() error = %v", err)
			}

			if hit != tc.wantHit {
				t.Fatalf("Lookup() hit = %v, want %v", hit, tc.wantHit)
			}

			if tc.wantHit && results == nil {
				t.Fatal("Lookup() hit=true returned nil results, want non-nil authoritative empty slice")
			}

			if !tc.wantHit && results != nil {
				t.Fatalf("Lookup() hit=false returned results = %#v, want nil", results)
			}
		})
	}
}

func TestProjectionWriteThroughPopulatesSyncStateAndEvents(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-write-through"

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 165595,
		matches: []NicknameLookupResult{
			{
				UserID:   "123",
				Nickname: "카푸카푸",
				History: []NicknameHistoryEntry{
					{OldNickname: "카푸치노", NewNickname: "카푸카푸", Timestamp: 1778226335},
					{OldNickname: "초기닉", NewNickname: "카푸치노", Timestamp: 1778226000},
				},
			},
		},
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

	if asOf != 165595 || head != 165595 {
		t.Fatalf("as_of=%d head=%d, want both 165595", asOf, head)
	}

	if !complete || status != nicknameProjectionStatusFresh {
		t.Fatalf("complete=%v status=%q, want true/fresh", complete, status)
	}

	var eventCount int

	if err := store.db.QueryRowContext(ctx,
		`SELECT count(*) FROM nickname_projection_events WHERE room_id = $1`, roomID,
	).Scan(&eventCount); err != nil {
		t.Fatalf("count events: %v", err)
	}

	if eventCount != 2 {
		t.Fatalf("event count = %d, want 2", eventCount)
	}

	results, hit, err := store.Lookup(ctx, roomID, "카푸치노")
	if err != nil {
		t.Fatalf("Lookup() error = %v", err)
	}

	if !hit {
		t.Fatal("Lookup() after write-through hit = false, want true")
	}

	if len(results) != 1 || results[0].UserID != "123" {
		t.Fatalf("Lookup() results = %#v, want one match for user 123", results)
	}
}

func TestProjectionAdvanceHeadInvalidatesValidRow(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-advance-head"

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		matches: []NicknameLookupResult{
			{
				UserID:   "123",
				Nickname: "현재닉",
				History: []NicknameHistoryEntry{
					{OldNickname: "과거닉", NewNickname: "현재닉", Timestamp: 1778226335},
				},
			},
		},
	}

	if err := store.WriteThrough(ctx, roomID, resp); err != nil {
		t.Fatalf("WriteThrough() error = %v", err)
	}

	if _, hit, err := store.Lookup(ctx, roomID, "과거닉"); err != nil || !hit {
		t.Fatalf("pre-invalidate Lookup() hit=%v err=%v, want hit=true", hit, err)
	}

	if err := store.AdvanceHead(ctx, roomID, 200); err != nil {
		t.Fatalf("AdvanceHead() error = %v", err)
	}

	results, hit, err := store.Lookup(ctx, roomID, "과거닉")
	if err != nil {
		t.Fatalf("post-invalidate Lookup() error = %v", err)
	}

	if hit {
		t.Fatal("post-invalidate Lookup() hit = true, want false (as_of < head => stale)")
	}

	if results != nil {
		t.Fatalf("post-invalidate Lookup() results = %#v, want nil (fallback signal)", results)
	}

	var complete bool

	if err := store.db.QueryRowContext(ctx,
		`SELECT complete FROM nickname_projection_sync_state WHERE room_id = $1`, roomID,
	).Scan(&complete); err != nil {
		t.Fatalf("read complete after advance: %v", err)
	}

	if !complete {
		t.Fatal("AdvanceHead must not clear complete (it only raises head); GREATEST head bump keeps row but invalidates via as_of<head")
	}
}

func TestProjectionAdvanceHeadDoesNotSetComplete(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-advance-fresh"

	if err := store.AdvanceHead(ctx, roomID, 50); err != nil {
		t.Fatalf("AdvanceHead() error = %v", err)
	}

	var (
		complete bool
		status   string
	)

	if err := store.db.QueryRowContext(ctx,
		`SELECT complete, status FROM nickname_projection_sync_state WHERE room_id = $1`, roomID,
	).Scan(&complete, &status); err != nil {
		t.Fatalf("read sync state: %v", err)
	}

	if complete {
		t.Fatal("AdvanceHead on fresh row set complete=true, want false (webhook cannot prove completeness)")
	}

	if _, hit, err := store.Lookup(ctx, roomID, "anything"); err != nil || hit {
		t.Fatalf("Lookup() after webhook-only AdvanceHead hit=%v err=%v, want hit=false", hit, err)
	}
}
