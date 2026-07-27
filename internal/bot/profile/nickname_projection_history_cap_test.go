package profile

import (
	"fmt"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

func TestLookupCapsPerUserHistory(t *testing.T) {
	store := setupProjectionDB(t)
	ctx := t.Context()

	const (
		roomID  = "room-history-cap"
		userID  = "u-cap"
		total   = nicknameProjectionHistoryLimit + 10
		baseTS  = int64(1000)
		queried = "alice"
	)

	history := make([]chatstats.NicknameHistoryEntry, 0, total)
	for i := range total {
		history = append(history, chatstats.NicknameHistoryEntry{
			OldNickname: queried,
			NewNickname: fmt.Sprintf("nick-%03d", i),
			Timestamp:   baseTS + int64(i),
		})
	}

	resp := irisNicknameSearchResult{
		complete:               true,
		durableHeadSourceLogID: 900,
		query:                  queried,
		matches:                []NicknameLookupResult{{UserID: userID, History: history}},
	}

	if err := store.WriteThrough(ctx, roomID, resp); err != nil {
		t.Fatalf("WriteThrough() error = %v", err)
	}

	results, hit, err := store.Lookup(ctx, roomID, queried)
	if err != nil {
		t.Fatalf("Lookup() error = %v", err)
	}

	if !hit || len(results) != 1 {
		t.Fatalf("Lookup() hit=%v results=%d, want hit with single user", hit, len(results))
	}

	got := results[0].History
	if len(got) != nicknameProjectionHistoryLimit {
		t.Fatalf("history len = %d, want capped at %d", len(got), nicknameProjectionHistoryLimit)
	}

	wantNewest := baseTS + int64(total-1)
	if got[0].Timestamp != wantNewest {
		t.Fatalf("history[0].Timestamp = %d, want newest %d", got[0].Timestamp, wantNewest)
	}

	wantOldestKept := baseTS + int64(total-nicknameProjectionHistoryLimit)
	if got[len(got)-1].Timestamp != wantOldestKept {
		t.Fatalf("history tail Timestamp = %d, want %d (newest %d entries kept)",
			got[len(got)-1].Timestamp, wantOldestKept, nicknameProjectionHistoryLimit)
	}
}
