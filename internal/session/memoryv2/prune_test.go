package memoryv2

import (
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestPruneStateArchivesOverflowingActiveItems(t *testing.T) {
	t.Parallel()

	state := memtypes.CanonicalState{
		Facts: []memtypes.Item{
			{ID: testFactID, Text: "가장 중요", Status: StatusActive, Priority: PriorityHigh, LastTouchedTurnID: 9},
			{ID: "fact_002", Text: "두 번째", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 8},
			{ID: "fact_003", Text: "세 번째", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 7},
			{ID: "fact_004", Text: "이미 해결", Status: StatusResolved, Priority: PriorityNormal, LastTouchedTurnID: 6},
		},
	}

	PruneState(&state, PrunePolicy{ActiveCap: 1, InactiveCap: 1})

	if len(state.Facts) != 2 {
		t.Fatalf("len(Facts) = %d, want 2", len(state.Facts))
	}

	if state.Facts[0].ID != testFactID || state.Facts[0].Status != StatusActive {
		t.Fatalf("Facts[0] = %#v, want retained active item", state.Facts[0])
	}

	if state.Facts[1].ID != "fact_004" || state.Facts[1].Status != StatusResolved {
		t.Fatalf("Facts[1] = %#v, want retained inactive item", state.Facts[1])
	}
}
