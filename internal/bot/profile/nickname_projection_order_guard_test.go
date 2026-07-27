package profile

import (
	"fmt"
	"sync"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

const (
	testGuardQueryNick = "alice"
	testGuardFirstNick = "bob"
)

func projectionEventCount(t *testing.T, store *PostgresNicknameProjectionStore, roomID string) int {
	t.Helper()

	var n int

	if err := store.db.QueryRowContext(t.Context(),
		`SELECT count(*) FROM nickname_projection_events WHERE room_id = $1`, roomID,
	).Scan(&n); err != nil {
		t.Fatalf("count projection events: %v", err)
	}

	return n
}

func projectionSyncAsOf(t *testing.T, store *PostgresNicknameProjectionStore, roomID string) int64 {
	t.Helper()

	var asOf int64

	if err := store.db.QueryRowContext(t.Context(),
		`SELECT as_of_source_log_id FROM nickname_projection_sync_state WHERE room_id = $1`, roomID,
	).Scan(&asOf); err != nil {
		t.Fatalf("read sync state as_of: %v", err)
	}

	return asOf
}

func TestWriteThroughSkipsStaleHead(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-stale-head"

	fresh := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 200,
		query:                  testGuardQueryNick,
		matches: []NicknameLookupResult{{
			UserID: "u1",
			History: []chatstats.NicknameHistoryEntry{
				{OldNickname: testGuardQueryNick, NewNickname: testGuardFirstNick, Timestamp: 1000},
				{OldNickname: testGuardFirstNick, NewNickname: "carol", Timestamp: 2000},
			},
		}},
	}

	if err := store.WriteThrough(ctx, roomID, fresh); err != nil {
		t.Fatalf("WriteThrough(fresh) error = %v", err)
	}

	stale := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  testGuardQueryNick,
		matches: []NicknameLookupResult{{
			UserID: "u1",
			History: []chatstats.NicknameHistoryEntry{
				{OldNickname: testGuardQueryNick, NewNickname: testGuardFirstNick, Timestamp: 1000},
			},
		}},
	}

	if err := store.WriteThrough(ctx, roomID, stale); err != nil {
		t.Fatalf("WriteThrough(stale) error = %v", err)
	}

	if asOf := projectionSyncAsOf(t, store, roomID); asOf != 200 {
		t.Fatalf("as_of_source_log_id = %d, want 200 (stale write must be skipped)", asOf)
	}

	if n := projectionEventCount(t, store, roomID); n != 2 {
		t.Fatalf("projection events = %d, want 2 (stale write must not overwrite newer events)", n)
	}
}

func TestWriteThroughSameHeadStillRewrites(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-same-head"

	first := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 300,
		query:                  testGuardQueryNick,
		matches: []NicknameLookupResult{{
			UserID:  "u1",
			History: []chatstats.NicknameHistoryEntry{{OldNickname: testGuardQueryNick, NewNickname: testGuardFirstNick, Timestamp: 1000}},
		}},
	}

	if err := store.WriteThrough(ctx, roomID, first); err != nil {
		t.Fatalf("WriteThrough(first) error = %v", err)
	}

	second := first

	second.matches = []NicknameLookupResult{{
		UserID: "u1",
		History: []chatstats.NicknameHistoryEntry{
			{OldNickname: testGuardQueryNick, NewNickname: testGuardFirstNick, Timestamp: 1000},
			{OldNickname: testGuardFirstNick, NewNickname: "carol", Timestamp: 2000},
		},
	}}

	if err := store.WriteThrough(ctx, roomID, second); err != nil {
		t.Fatalf("WriteThrough(second) error = %v", err)
	}

	if n := projectionEventCount(t, store, roomID); n != 2 {
		t.Fatalf("projection events = %d, want 2 (equal-head rewrite must proceed)", n)
	}
}

func TestWriteThroughConcurrentSameRoomNoDeadlock(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const (
		roomID     = "room-concurrent"
		iterations = 6
	)

	orders := [][]string{{"u1", "u2"}, {"u2", "u1"}}

	var wg sync.WaitGroup

	errs := make(chan error, len(orders)*iterations)

	for worker, users := range orders {
		wg.Go(func() {
			for i := range iterations {
				matches := make([]NicknameLookupResult, 0, len(users))
				for j, user := range users {
					matches = append(matches, NicknameLookupResult{
						UserID: user,
						History: []chatstats.NicknameHistoryEntry{{
							OldNickname: testGuardQueryNick,
							NewNickname: fmt.Sprintf("n-%d-%d-%d", worker, i, j),
							Timestamp:   int64(1000 + worker*1000 + i*10 + j),
						}},
					})
				}

				resp := irisNicknameSearchResult{
					complete:               true,
					durableHeadSourceLogID: 500,
					query:                  testGuardQueryNick,
					matches:                matches,
				}

				if err := store.WriteThrough(ctx, roomID, resp); err != nil {
					errs <- fmt.Errorf("worker %d iter %d: %w", worker, i, err)

					return
				}
			}
		})
	}

	wg.Wait()
	close(errs)

	for err := range errs {
		t.Errorf("concurrent WriteThrough failed: %v", err)
	}
}
