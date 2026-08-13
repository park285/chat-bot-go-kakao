package memoryv2

import (
	"reflect"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

//nolint:maintidx // 하나의 proof에서 merge 핵심 경로를 함께 검증한다.
func TestMergePatchUpdatesExistingEntriesAndCreatesNewOnes(t *testing.T) {
	t.Parallel()

	state := memtypes.CanonicalState{
		SessionGoal: &memtypes.GoalField{
			Text:            "기존 목표",
			Priority:        PriorityNormal,
			UpdatedTurnID:   2,
			EvidenceTurnIDs: []int64{2},
		},
		Facts: []memtypes.Item{{
			ID:                testFactID,
			Text:              "Go 1.26.1 사용",
			Status:            StatusActive,
			Priority:          PriorityNormal,
			LastTouchedTurnID: 2,
			EvidenceTurnIDs:   []int64{2},
		}},
	}

	targetID := testFactID
	goalText := "세션 메모리 v2 도입"
	patch := memtypes.Patch{
		SetSessionGoal: &memtypes.GoalPatch{
			Text:            &goalText,
			Priority:        PriorityHigh,
			EvidenceTurnIDs: []int64{5, 3},
		},
		UpsertFacts: []memtypes.PatchItem{
			{
				TargetID:        &targetID,
				Text:            "Go 1.26.1 유지",
				Status:          StatusActive,
				Priority:        PriorityHigh,
				EvidenceTurnIDs: []int64{4, 3},
			},
			{
				Text:            "append path에서는 raw를 trim하지 않는다",
				Status:          StatusActive,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{5},
			},
		},
		UpsertDecisions: []memtypes.PatchDecision{{
			PatchItem: memtypes.PatchItem{
				Text:            "Structured Outputs를 사용한다",
				Status:          StatusActive,
				Priority:        PriorityHigh,
				EvidenceTurnIDs: []int64{5},
			},
			Topic:    "patch generator",
			Decision: "Structured Outputs를 사용한다",
		}},
	}

	got := MergePatch(&state, &patch)

	if got.SessionGoal == nil {
		t.Fatal("SessionGoal = nil, want updated goal")
	}

	if got.SessionGoal.Text != goalText || got.SessionGoal.Priority != PriorityHigh || got.SessionGoal.UpdatedTurnID != 5 {
		t.Fatalf("SessionGoal = %#v", got.SessionGoal)
	}

	if !reflect.DeepEqual(got.SessionGoal.EvidenceTurnIDs, []int64{2, 3, 5}) {
		t.Fatalf("SessionGoal.EvidenceTurnIDs = %#v, want %#v", got.SessionGoal.EvidenceTurnIDs, []int64{2, 3, 5})
	}

	if len(got.Facts) != 2 {
		t.Fatalf("len(Facts) = %d, want 2", len(got.Facts))
	}

	if got.Facts[0].ID != testFactID || got.Facts[0].Text != "Go 1.26.1 유지" || got.Facts[0].LastTouchedTurnID != 4 {
		t.Fatalf("Facts[0] = %#v", got.Facts[0])
	}

	if !reflect.DeepEqual(got.Facts[0].EvidenceTurnIDs, []int64{2, 3, 4}) {
		t.Fatalf("Facts[0].EvidenceTurnIDs = %#v, want %#v", got.Facts[0].EvidenceTurnIDs, []int64{2, 3, 4})
	}

	if got.Facts[1].ID != "fact_002" || got.Facts[1].Text != "append path에서는 raw를 trim하지 않는다" {
		t.Fatalf("Facts[1] = %#v", got.Facts[1])
	}

	if len(got.Decisions) != 1 || got.Decisions[0].ID != testDecisionID {
		t.Fatalf("Decisions = %#v, want generated decision_001", got.Decisions)
	}
}

func TestMergePatchAssignsNextIDAfterMaxExistingSequence(t *testing.T) {
	t.Parallel()

	state := memtypes.CanonicalState{
		Facts: []memtypes.Item{
			{ID: testFactID, Text: "기존 1", Status: StatusActive, Priority: PriorityNormal},
			{ID: "fact_003", Text: "기존 3", Status: StatusActive, Priority: PriorityNormal},
		},
	}

	patch := memtypes.Patch{
		UpsertFacts: []memtypes.PatchItem{{
			Text:            "새 팩트",
			Status:          StatusActive,
			Priority:        PriorityNormal,
			EvidenceTurnIDs: []int64{7},
		}},
	}

	got := MergePatch(&state, &patch)
	if len(got.Facts) != 3 {
		t.Fatalf("len(Facts) = %d, want 3", len(got.Facts))
	}

	if got.Facts[2].ID != "fact_004" {
		t.Fatalf("Facts[2].ID = %q, want %q", got.Facts[2].ID, "fact_004")
	}
}

func TestMergePatchTrimsTargetIDWhenMatchingExistingItem(t *testing.T) {
	t.Parallel()

	targetID := " fact_001 "
	state := memtypes.CanonicalState{
		Facts: []memtypes.Item{{
			ID:              testFactID,
			Text:            "기존 팩트",
			Status:          StatusActive,
			Priority:        PriorityNormal,
			EvidenceTurnIDs: []int64{1},
		}},
	}

	patch := memtypes.Patch{
		UpsertFacts: []memtypes.PatchItem{{
			TargetID:        &targetID,
			Text:            "수정된 팩트",
			Status:          StatusActive,
			Priority:        PriorityHigh,
			EvidenceTurnIDs: []int64{2},
		}},
	}

	got := MergePatch(&state, &patch)
	if len(got.Facts) != 1 {
		t.Fatalf("len(Facts) = %d, want 1", len(got.Facts))
	}

	if got.Facts[0].Text != "수정된 팩트" {
		t.Fatalf("Facts[0] = %#v, want updated existing item", got.Facts[0])
	}
}

// 값 반환 시그니처는 순수성을 암시하지만 upsert들은 슬라이스를 제자리 변경하고 여유 용량에
// append한다. 복제가 없으면 입력 state와 직전 반환값이 함께 덮인다.
func TestMergePatchLeavesTheInputStateAndPriorResultIntact(t *testing.T) {
	t.Parallel()

	goal := memtypes.GoalField{Text: "원래 목표"}
	// cap이 len과 같으면 clone이 없어도 upsert의 append가 반드시 재할당돼 마지막 단언이
	// 항진명제가 된다. 공유 backing array를 실제로 만들려면 여유 용량이 있어야 한다.
	state := memtypes.CanonicalState{
		SessionGoal: &goal,
		Facts:       append(make([]memtypes.Item, 0, 4), memtypes.Item{ID: "fact_001", Text: "원래 사실"}),
	}

	first := MergePatch(&state, &memtypes.Patch{
		SetSessionGoal: &memtypes.GoalPatch{Text: new("바뀐 목표")},
		UpsertFacts: []memtypes.PatchItem{
			{TargetID: new("fact_001"), Text: "덮인 사실"},
			{Text: "추가 A"},
		},
	})

	if state.Facts[0].Text != "원래 사실" {
		t.Fatalf("input state.Facts[0].Text = %q, want it untouched", state.Facts[0].Text)
	}

	if goal.Text != "원래 목표" {
		t.Fatalf("input goal.Text = %q, want it untouched", goal.Text)
	}

	MergePatch(&state, &memtypes.Patch{UpsertFacts: []memtypes.PatchItem{{Text: "추가 B"}}})

	if last := first.Facts[len(first.Facts)-1]; last.Text != "추가 A" {
		t.Fatalf("first result last fact = %q, want %q; a later merge rewrote it", last.Text, "추가 A")
	}
}
