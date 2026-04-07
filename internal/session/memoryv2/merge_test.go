package memoryv2

import (
	"reflect"
	"testing"
)

//nolint:funlen,gocyclo,maintidx // 하나의 proof에서 merge 핵심 경로를 함께 검증한다.
func TestMergePatchUpdatesExistingEntriesAndCreatesNewOnes(t *testing.T) {
	t.Parallel()

	state := CanonicalState{
		SessionGoal: &GoalField{
			Text:            "기존 목표",
			Priority:        PriorityNormal,
			UpdatedTurnID:   2,
			EvidenceTurnIDs: []int64{2},
		},
		Facts: []Item{{
			ID:                "fact_001",
			Text:              "Go 1.26.1 사용",
			Status:            StatusActive,
			Priority:          PriorityNormal,
			LastTouchedTurnID: 2,
			EvidenceTurnIDs:   []int64{2},
		}},
	}

	targetID := "fact_001"
	goalText := "세션 메모리 v2 도입"
	patch := Patch{
		SetSessionGoal: &GoalPatch{
			Text:            &goalText,
			Priority:        PriorityHigh,
			EvidenceTurnIDs: []int64{5, 3},
		},
		UpsertFacts: []PatchItem{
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
		UpsertDecisions: []PatchDecision{{
			PatchItem: PatchItem{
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

	if got.Facts[0].ID != "fact_001" || got.Facts[0].Text != "Go 1.26.1 유지" || got.Facts[0].LastTouchedTurnID != 4 {
		t.Fatalf("Facts[0] = %#v", got.Facts[0])
	}

	if !reflect.DeepEqual(got.Facts[0].EvidenceTurnIDs, []int64{2, 3, 4}) {
		t.Fatalf("Facts[0].EvidenceTurnIDs = %#v, want %#v", got.Facts[0].EvidenceTurnIDs, []int64{2, 3, 4})
	}

	if got.Facts[1].ID != "fact_002" || got.Facts[1].Text != "append path에서는 raw를 trim하지 않는다" {
		t.Fatalf("Facts[1] = %#v", got.Facts[1])
	}

	if len(got.Decisions) != 1 || got.Decisions[0].ID != "decision_001" {
		t.Fatalf("Decisions = %#v, want generated decision_001", got.Decisions)
	}
}

func TestMergePatchAssignsNextIDAfterMaxExistingSequence(t *testing.T) {
	t.Parallel()

	state := CanonicalState{
		Facts: []Item{
			{ID: "fact_001", Text: "기존 1", Status: StatusActive, Priority: PriorityNormal},
			{ID: "fact_003", Text: "기존 3", Status: StatusActive, Priority: PriorityNormal},
		},
	}

	patch := Patch{
		UpsertFacts: []PatchItem{{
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
	state := CanonicalState{
		Facts: []Item{{
			ID:              "fact_001",
			Text:            "기존 팩트",
			Status:          StatusActive,
			Priority:        PriorityNormal,
			EvidenceTurnIDs: []int64{1},
		}},
	}

	patch := Patch{
		UpsertFacts: []PatchItem{{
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
