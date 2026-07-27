package profile

import (
	"math"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

// 구 해시(절대값)/신 구현(마스킹) 어느 쪽에서도 성립하도록 후보 역산값을 실제 함수로 검증해 충돌 timestamp를 결정적으로 구성한다.
func collidingTimestamp(t *testing.T, roomID, userA, userB string, tsA int64) int64 {
	t.Helper()

	target := projectionEventSourceLogID(roomID, userA, 0, chatstats.NicknameHistoryEntry{Timestamp: tsA})
	zero := projectionEventSourceLogID(roomID, userB, 0, chatstats.NicknameHistoryEntry{Timestamp: 0})

	bases := []int64{zero, -zero, zero + math.MinInt64}
	wants := []int64{target, -target, target + math.MinInt64}

	for _, base := range bases {
		for _, want := range wants {
			ts := want - base
			if ts == tsA {
				continue
			}

			if projectionEventSourceLogID(roomID, userB, 0, chatstats.NicknameHistoryEntry{Timestamp: ts}) == target {
				return ts
			}
		}
	}

	t.Fatal("could not construct colliding timestamp")

	return 0
}

func TestProjectionEventSourceLogIDNeverNegative(t *testing.T) {
	t.Parallel()

	const (
		roomID = "room-min64"
		userID = "user-min64"
	)

	zero := projectionEventSourceLogID(roomID, userID, 0, chatstats.NicknameHistoryEntry{Timestamp: 0})

	for _, ts := range []int64{math.MinInt64 - zero, math.MinInt64 + zero, math.MinInt64 + zero + math.MinInt64} {
		if got := projectionEventSourceLogID(roomID, userID, 0, chatstats.NicknameHistoryEntry{Timestamp: ts}); got < 0 {
			t.Fatalf("projectionEventSourceLogID(ts=%d) = %d, want non-negative", ts, got)
		}
	}
}

func TestCollectProjectionEventRowsKeepsCrossUserCollision(t *testing.T) {
	t.Parallel()

	const (
		roomID = "room-cross-collide"
		userA  = "user-a"
		userB  = "user-b"
		tsA    = int64(1000)
	)

	tsB := collidingTimestamp(t, roomID, userA, userB, tsA)

	matches := []NicknameLookupResult{
		{UserID: userA, History: []chatstats.NicknameHistoryEntry{{OldNickname: "a1", NewNickname: "a2", Timestamp: tsA}}},
		{UserID: userB, History: []chatstats.NicknameHistoryEntry{{OldNickname: "b1", NewNickname: "b2", Timestamp: tsB}}},
	}

	rows := collectProjectionEventRows(roomID, matches)

	if len(rows.userIDs) != 2 {
		t.Fatalf("rows = %d, want 2 (cross-user hash collision must not merge events)", len(rows.userIDs))
	}

	seen := map[string]string{}

	for i := range rows.userIDs {
		seen[rows.userIDs[i]] = rows.currentNames[i]
	}

	if seen[userA] != "a2" || seen[userB] != "b2" {
		t.Fatalf("event attribution = %v, want per-user rows preserved", seen)
	}
}

func TestWriteThroughPreservesCrossUserCollidingEvents(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const (
		roomID = "room-db-collide"
		userA  = "user-a"
		userB  = "user-b"
		tsA    = int64(1000)
	)

	tsB := collidingTimestamp(t, roomID, userA, userB, tsA)

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 700,
		query:                  "a1",
		matches: []NicknameLookupResult{
			{UserID: userA, History: []chatstats.NicknameHistoryEntry{{OldNickname: "a1", NewNickname: "a2", Timestamp: tsA}}},
			{UserID: userB, History: []chatstats.NicknameHistoryEntry{{OldNickname: "b1", NewNickname: "b2", Timestamp: tsB}}},
		},
	}

	if err := store.WriteThrough(ctx, roomID, resp); err != nil {
		t.Fatalf("WriteThrough() error = %v", err)
	}

	rows, err := store.db.QueryContext(ctx,
		`SELECT user_id, current_display_name FROM nickname_projection_events WHERE room_id = $1 ORDER BY user_id`, roomID)
	if err != nil {
		t.Fatalf("query events: %v", err)
	}

	defer func() { _ = rows.Close() }()

	got := map[string]string{}

	for rows.Next() {
		var userID, current string

		if scanErr := rows.Scan(&userID, &current); scanErr != nil {
			t.Fatalf("scan event: %v", scanErr)
		}

		got[userID] = current
	}

	if rows.Err() != nil {
		t.Fatalf("iterate events: %v", rows.Err())
	}

	if len(got) != 2 || got[userA] != "a2" || got[userB] != "b2" {
		t.Fatalf("persisted events = %v, want both colliding users preserved", got)
	}
}
