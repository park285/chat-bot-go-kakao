package memoryv2

import (
	"errors"
	"strings"
	"testing"
)

func TestValidatePatchRejectsMissingSchemaVersion(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(&Patch{}, &CanonicalState{}, nil)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

func TestValidatePatchRejectsUnknownEvidenceTurnID(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(
		&Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			SetSessionGoal: &GoalPatch{
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{99},
			},
		},
		&CanonicalState{},
		[]Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchEvidence) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchEvidence)
	}
}

func TestValidatePatchRejectsUnknownTargetID(t *testing.T) {
	t.Parallel()

	targetID := "fact_999"

	err := ValidatePatch(
		&Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertFacts: []PatchItem{{
				TargetID:        &targetID,
				Text:            "새 텍스트",
				Status:          StatusActive,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{1},
			}},
		},
		&CanonicalState{Facts: []Item{{ID: "fact_001"}}},
		[]Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchTarget) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchTarget)
	}
}

func TestValidatePatchRejectsCrossSectionTargetID(t *testing.T) {
	t.Parallel()

	targetID := "decision_001"

	err := ValidatePatch(
		&Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertFacts: []PatchItem{{
				TargetID:        &targetID,
				Text:            "새 팩트",
				Status:          StatusActive,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{1},
			}},
		},
		&CanonicalState{Decisions: []DecisionItem{{Item: Item{ID: "decision_001"}}}},
		[]Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchTarget) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchTarget)
	}
}

func TestValidatePatchRejectsInvalidOwner(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(
		&Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertOpenItems: []PatchOpenItem{{
				PatchItem: PatchItem{
					Text:            "후속 작업",
					Status:          StatusActive,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				},
				Owner: "nobody",
			}},
		},
		&CanonicalState{},
		[]Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

func TestValidatePatchRejectsSemanticSchemaViolations(t *testing.T) {
	t.Parallel()

	goalText := "   "

	for _, tc := range semanticSchemaViolationCases(goalText) {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			err := ValidatePatch(&tc.patch, &CanonicalState{}, []Turn{{TurnID: 1}})
			if !errors.Is(err, ErrInvalidPatchSchema) {
				t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
			}
		})
	}
}

func TestValidatePatchRejectsGoalWithoutEvidence(t *testing.T) {
	t.Parallel()

	goalText := "새 목표"

	err := ValidatePatch(
		&Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			SetSessionGoal: &GoalPatch{
				Text:            &goalText,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: nil,
			},
		},
		&CanonicalState{},
		[]Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

//nolint:funlen,maintidx // test cases stay together to preserve the schema-violation matrix.
func semanticSchemaViolationCases(goalText string) []struct {
	name  string
	patch Patch
} {
	return []struct {
		name  string
		patch Patch
	}{
		{
			name: "segment summary too long",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				SegmentSummary:     strings.Repeat("a", 6001),
			},
		},
		{
			name: "too many fact items",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertFacts:        make([]PatchItem, 65),
			},
		},
		{
			name: "empty goal text",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				SetSessionGoal: &GoalPatch{
					Text:            &goalText,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				},
			},
		},
		{
			name: "decision empty decision",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertDecisions: []PatchDecision{{
					PatchItem: PatchItem{
						Text:            "결정",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Topic:    "주제",
					Decision: "   ",
				}},
			},
		},
		{
			name: "artifact empty kind",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertArtifacts: []PatchArtifact{{
					PatchItem: PatchItem{
						Text:            "아티팩트",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Name:  "이름",
					Kind:  "   ",
					Value: "값",
				}},
			},
		},
		{
			name: "artifact empty value",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertArtifacts: []PatchArtifact{{
					PatchItem: PatchItem{
						Text:            "아티팩트",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Name:  "이름",
					Kind:  "kind",
					Value: "   ",
				}},
			},
		},
		{
			name: "text too long",
			patch: Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertFacts: []PatchItem{{
					Text:            strings.Repeat("a", 4001),
					Status:          StatusActive,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				}},
			},
		},
	}
}
