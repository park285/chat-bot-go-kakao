package profile

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

func TestNicknameCache_EmptyResultNoWipe_ab805d3f(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-empty-wipe"

	seed := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		matches: []NicknameLookupResult{
			{
				UserID:   "111",
				Nickname: "현재닉",
				History: []chatstats.NicknameHistoryEntry{
					{OldNickname: "과거닉", NewNickname: "현재닉", Timestamp: 1778226335},
				},
			},
		},
	}

	if err := store.WriteThrough(ctx, roomID, seed); err != nil {
		t.Fatalf("seed WriteThrough() error = %v", err)
	}

	if _, hit, err := store.Lookup(ctx, roomID, "과거닉"); err != nil || !hit {
		t.Fatalf("pre-empty Lookup(과거닉) hit=%v err=%v, want hit=true", hit, err)
	}

	emptyResult := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 100,
		query:                  "존재하지않는닉",
		matches:                nil,
	}

	if err := store.WriteThrough(ctx, roomID, emptyResult); err != nil {
		t.Fatalf("empty WriteThrough() error = %v", err)
	}

	results, hit, err := store.Lookup(ctx, roomID, "과거닉")
	if err != nil {
		t.Fatalf("post-empty Lookup(과거닉) error = %v", err)
	}

	if !hit {
		t.Fatal("post-empty Lookup(과거닉) hit = false; empty search wiped the room cache")
	}

	if len(results) != 1 || results[0].UserID != "111" {
		t.Fatalf("post-empty Lookup(과거닉) results = %#v, want preserved match for user 111", results)
	}

	var eventCount int

	if err := store.db.QueryRowContext(ctx,
		`SELECT count(*) FROM nickname_projection_events WHERE room_id = $1`, roomID,
	).Scan(&eventCount); err != nil {
		t.Fatalf("count events: %v", err)
	}

	if eventCount == 0 {
		t.Fatal("empty search deleted all cached events; room cache was wiped")
	}
}
