package profile

import "testing"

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

	// AdvanceHead의 DELETE가 marker 기록과 race로 어긋나 marker가 살아남은 상황을, head bump만으로
	// 재현한다(AdvanceHead를 직접 부르면 DELETE가 marker를 지워 head 가드 자체를 검증할 수 없다).
	if _, err := store.db.ExecContext(ctx,
		`UPDATE nickname_projection_sync_state SET iris_head_source_log_id = 200 WHERE room_id = $1`,
		roomID,
	); err != nil {
		t.Fatalf("bump head: %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, testMissingNick); err != nil || hit {
		t.Fatalf("NegativeLookup after head advance hit=%v err=%v, want false (stale negative not honored)", hit, err)
	}
}

func TestNegativeMarkerExpires(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const roomID = "room-negative-expiry"

	if _, err := store.db.ExecContext(ctx,
		`INSERT INTO nickname_projection_negative_queries (room_id, query, expires_at)
         VALUES ($1, $2, now() - interval '1 second')`,
		roomID, "만료닉",
	); err != nil {
		t.Fatalf("seed expired negative marker: %v", err)
	}

	if hit, err := store.NegativeLookup(ctx, roomID, "만료닉"); err != nil || hit {
		t.Fatalf("NegativeLookup(expired) hit=%v err=%v, want false", hit, err)
	}
}
