package memoryv2

import (
	"errors"
	"strings"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestValidatePatchRejectsMissingSchemaVersion(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(&memtypes.Patch{}, &memtypes.CanonicalState{}, nil)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

func TestValidatePatchRejectsUnknownEvidenceTurnID(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(
		&memtypes.Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			SetSessionGoal: &memtypes.GoalPatch{
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{99},
			},
		},
		&memtypes.CanonicalState{},
		[]memtypes.Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchEvidence) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchEvidence)
	}
}

func TestValidatePatchRejectsUnknownTargetID(t *testing.T) {
	t.Parallel()

	targetID := "fact_999"

	err := ValidatePatch(
		&memtypes.Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertFacts: []memtypes.PatchItem{{
				TargetID:        &targetID,
				Text:            "새 텍스트",
				Status:          StatusActive,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{1},
			}},
		},
		&memtypes.CanonicalState{Facts: []memtypes.Item{{ID: testFactID}}},
		[]memtypes.Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchTarget) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchTarget)
	}
}

func TestValidatePatchRejectsCrossSectionTargetID(t *testing.T) {
	t.Parallel()

	targetID := testDecisionID

	err := ValidatePatch(
		&memtypes.Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertFacts: []memtypes.PatchItem{{
				TargetID:        &targetID,
				Text:            "새 팩트",
				Status:          StatusActive,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: []int64{1},
			}},
		},
		&memtypes.CanonicalState{Decisions: []memtypes.DecisionItem{{Item: memtypes.Item{ID: testDecisionID}}}},
		[]memtypes.Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchTarget) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchTarget)
	}
}

func TestValidatePatchRejectsInvalidOwner(t *testing.T) {
	t.Parallel()

	err := ValidatePatch(
		&memtypes.Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			UpsertOpenItems: []memtypes.PatchOpenItem{{
				PatchItem: memtypes.PatchItem{
					Text:            "후속 작업",
					Status:          StatusActive,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				},
				Owner: "nobody",
			}},
		},
		&memtypes.CanonicalState{},
		[]memtypes.Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

func TestValidatePatchRejectsSemanticSchemaViolations(t *testing.T) {
	t.Parallel()

	goalText := whitespaceOnlyTestValue

	for _, tc := range semanticSchemaViolationCases(goalText) {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			err := ValidatePatch(&tc.patch, &memtypes.CanonicalState{}, []memtypes.Turn{{TurnID: 1}})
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
		&memtypes.Patch{
			PatchSchemaVersion: 1,
			MergeVersion:       1,
			SetSessionGoal: &memtypes.GoalPatch{
				Text:            &goalText,
				Priority:        PriorityNormal,
				EvidenceTurnIDs: nil,
			},
		},
		&memtypes.CanonicalState{},
		[]memtypes.Turn{{TurnID: 1}},
	)
	if !errors.Is(err, ErrInvalidPatchSchema) {
		t.Fatalf("ValidatePatch() error = %v, want %v", err, ErrInvalidPatchSchema)
	}
}

//nolint:funlen,maintidx // 테스트 케이스를 한데 모아 schema 위반 매트릭스를 보존한다.
func semanticSchemaViolationCases(goalText string) []struct {
	name  string
	patch memtypes.Patch
} {
	return []struct {
		name  string
		patch memtypes.Patch
	}{
		{
			name: "segment summary too long",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				SegmentSummary:     strings.Repeat("a", 6001),
			},
		},
		{
			name: "too many fact items",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertFacts:        make([]memtypes.PatchItem, 65),
			},
		},
		{
			name: "empty goal text",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				SetSessionGoal: &memtypes.GoalPatch{
					Text:            &goalText,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				},
			},
		},
		{
			name: "decision empty decision",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertDecisions: []memtypes.PatchDecision{{
					PatchItem: memtypes.PatchItem{
						Text:            "결정",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Topic:    "주제",
					Decision: whitespaceOnlyTestValue,
				}},
			},
		},
		{
			name: "artifact empty kind",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertArtifacts: []memtypes.PatchArtifact{{
					PatchItem: memtypes.PatchItem{
						Text:            "아티팩트",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Name:  "이름",
					Kind:  whitespaceOnlyTestValue,
					Value: "값",
				}},
			},
		},
		{
			name: "artifact empty value",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertArtifacts: []memtypes.PatchArtifact{{
					PatchItem: memtypes.PatchItem{
						Text:            "아티팩트",
						Status:          StatusActive,
						Priority:        PriorityNormal,
						EvidenceTurnIDs: []int64{1},
					},
					Name:  "이름",
					Kind:  "kind",
					Value: whitespaceOnlyTestValue,
				}},
			},
		},
		{
			name: "text too long",
			patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				UpsertFacts: []memtypes.PatchItem{{
					Text:            strings.Repeat("a", 4001),
					Status:          StatusActive,
					Priority:        PriorityNormal,
					EvidenceTurnIDs: []int64{1},
				}},
			},
		},
	}
}
