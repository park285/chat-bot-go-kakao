package memoryv2

import (
	"fmt"
	"reflect"
	"slices"
	"strconv"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	syntheticEvidenceItemCount = 24
	syntheticEvidenceFirstID   = int64(100_000)
	syntheticEvidenceTurnID    = int64(200_000)
)

var syntheticEvidenceCounts = []int{1, 32, 256, 2048, 16384}

var evidenceRetentionPromptSink string

// 합성값은 active facts 24개에 같은 종류의 내용을 넣고 evidence ID 개수만 바꾼다.
// 16384는 cap 후보가 아니라 장기 누적 비용을 보기 위한 측정 지점이다.
func syntheticEvidenceState(evidenceCount int) memtypes.CanonicalState {
	evidenceIDs := syntheticEvidenceIDs(evidenceCount)
	lastEvidenceID := syntheticEvidenceFirstID + int64(evidenceCount-1)
	facts := make([]memtypes.Item, syntheticEvidenceItemCount)

	for i := range facts {
		facts[i] = memtypes.Item{
			ID:                fmt.Sprintf("fact_%03d", i+1),
			Text:              fmt.Sprintf("synthetic retention fact %02d", i+1),
			Status:            StatusActive,
			Priority:          PriorityNormal,
			LastTouchedTurnID: lastEvidenceID,
			EvidenceTurnIDs:   slices.Clone(evidenceIDs),
		}
	}

	return memtypes.CanonicalState{
		SchemaVersion: 1,
		Facts:         facts,
		Constraints:   []memtypes.Item{},
		Decisions:     []memtypes.DecisionItem{},
		OpenItems:     []memtypes.OpenItem{},
		Artifacts:     []memtypes.ArtifactItem{},
	}
}

func syntheticEvidenceIDs(count int) []int64 {
	ids := make([]int64, count)

	for i := range count {
		ids[i] = syntheticEvidenceFirstID + int64(i)
	}

	return ids
}

func syntheticEvidencePatch(evidenceID int64) memtypes.Patch {
	items := make([]memtypes.PatchItem, syntheticEvidenceItemCount)

	for i := range items {
		items[i] = memtypes.PatchItem{
			TargetID:        new(fmt.Sprintf("fact_%03d", i+1)),
			Text:            fmt.Sprintf("synthetic retention fact %02d", i+1),
			Status:          StatusActive,
			Priority:        PriorityNormal,
			EvidenceTurnIDs: []int64{evidenceID},
		}
	}

	return memtypes.Patch{
		PatchSchemaVersion: patchSchemaVersionCurrent,
		MergeVersion:       patchMergeVersionCurrent,
		UpsertFacts:        items,
	}
}

func syntheticEvidenceTurns() []memtypes.Turn {
	return []memtypes.Turn{{
		TurnID:          syntheticEvidenceTurnID,
		ExchangeID:      100_000,
		Role:            memtypes.RoleUser,
		Content:         "synthetic compaction turn",
		ReplayTokensEst: 12,
	}}
}

// 정책 후보의 입력 비용만 비교하기 위한 test-only projection이다. 저장 state와
// merge 결과를 바꾸지 않고 generator 입력에서 evidence_turn_ids만 생략한다.
func syntheticStateWithoutEvidence(state memtypes.CanonicalState) memtypes.CanonicalState {
	projected := cloneCanonicalState(&state)

	if projected.SessionGoal != nil {
		projected.SessionGoal.EvidenceTurnIDs = nil
	}

	for i := range projected.Facts {
		projected.Facts[i].EvidenceTurnIDs = nil
	}

	for i := range projected.Constraints {
		projected.Constraints[i].EvidenceTurnIDs = nil
	}

	for i := range projected.Decisions {
		projected.Decisions[i].EvidenceTurnIDs = nil
	}

	for i := range projected.OpenItems {
		projected.OpenItems[i].EvidenceTurnIDs = nil
	}

	for i := range projected.Artifacts {
		projected.Artifacts[i].EvidenceTurnIDs = nil
	}

	return projected
}

func syntheticEvidenceIDTotal(state memtypes.CanonicalState) int {
	total := 0

	if state.SessionGoal != nil {
		total += len(state.SessionGoal.EvidenceTurnIDs)
	}

	for _, item := range state.Facts {
		total += len(item.EvidenceTurnIDs)
	}

	for _, item := range state.Constraints {
		total += len(item.EvidenceTurnIDs)
	}

	for i := range state.Decisions {
		total += len(state.Decisions[i].EvidenceTurnIDs)
	}

	for _, item := range state.OpenItems {
		total += len(item.EvidenceTurnIDs)
	}

	for i := range state.Artifacts {
		total += len(state.Artifacts[i].EvidenceTurnIDs)
	}

	return total
}

type syntheticEvidencePromptMetrics struct {
	stateJSONBytes          int
	projectedStateJSONBytes int
	fullPromptBytes         int
	projectedPromptBytes    int
	evidenceIDTotal         int
}

func syntheticEvidencePromptMetricsFor(state memtypes.CanonicalState, turns []memtypes.Turn) (syntheticEvidencePromptMetrics, error) {
	fullData, err := renderPatchPromptData(PatchGenInput{
		ExistingState: state,
		ExistingIndex: BuildExistingIndex(state),
		Turns:         turns,
	})
	if err != nil {
		return syntheticEvidencePromptMetrics{}, fmt.Errorf("render full prompt data: %w", err)
	}

	fullPrompt, err := (EmbeddedPromptRenderer{}).Render("session.memory_v2.patch.user", fullData)
	if err != nil {
		return syntheticEvidencePromptMetrics{}, fmt.Errorf("render full prompt: %w", err)
	}

	projectedState := syntheticStateWithoutEvidence(state)

	projectedData, err := renderPatchPromptData(PatchGenInput{
		ExistingState: projectedState,
		ExistingIndex: BuildExistingIndex(projectedState),
		Turns:         turns,
	})
	if err != nil {
		return syntheticEvidencePromptMetrics{}, fmt.Errorf("render projected prompt data: %w", err)
	}

	projectedPrompt, err := (EmbeddedPromptRenderer{}).Render("session.memory_v2.patch.user", projectedData)
	if err != nil {
		return syntheticEvidencePromptMetrics{}, fmt.Errorf("render projected prompt: %w", err)
	}

	return syntheticEvidencePromptMetrics{
		stateJSONBytes:          len(fullData["existing_memory_state_json"]),
		projectedStateJSONBytes: len(projectedData["existing_memory_state_json"]),
		fullPromptBytes:         len(fullPrompt),
		projectedPromptBytes:    len(projectedPrompt),
		evidenceIDTotal:         syntheticEvidenceIDTotal(state),
	}, nil
}

func BenchmarkEvidenceRetentionCost(b *testing.B) {
	for _, evidenceCount := range syntheticEvidenceCounts {
		b.Run("facts24_ids"+strconv.Itoa(evidenceCount), func(b *testing.B) {
			base := syntheticEvidenceState(evidenceCount)
			turns := syntheticEvidenceTurns()
			newPatch := syntheticEvidencePatch(turns[0].TurnID)
			afterNew := MergePatch(&base, &newPatch)

			if err := ValidatePatch(&newPatch, &base, turns); err != nil {
				b.Fatalf("validate new evidence fixture: %v", err)
			}

			if err := ValidatePatch(&newPatch, &afterNew, turns); err != nil {
				b.Fatalf("validate duplicate replay fixture: %v", err)
			}

			metrics, err := syntheticEvidencePromptMetricsFor(afterNew, turns)
			if err != nil {
				b.Fatal(err)
			}

			cases := []struct {
				name  string
				state memtypes.CanonicalState
				patch memtypes.Patch
			}{
				{name: "new_evidence", state: base, patch: newPatch},
				{name: "duplicate_replay", state: afterNew, patch: newPatch},
			}

			for i := range cases {
				tc := &cases[i]

				b.Run(tc.name, func(b *testing.B) {
					index := BuildExistingIndex(tc.state)

					b.ReportAllocs()

					for b.Loop() {
						merged := MergePatch(&tc.state, &tc.patch)

						data, err := renderPatchPromptData(PatchGenInput{
							ExistingState: merged,
							ExistingIndex: index,
							Turns:         turns,
						})
						if err != nil {
							b.Fatal(err)
						}

						prompt, err := (EmbeddedPromptRenderer{}).Render("session.memory_v2.patch.user", data)
						if err != nil {
							b.Fatal(err)
						}

						evidenceRetentionPromptSink = prompt
					}

					b.ReportMetric(float64(metrics.stateJSONBytes), "state_json_bytes")
					b.ReportMetric(float64(metrics.projectedStateJSONBytes), "projected_state_json_bytes")
					b.ReportMetric(float64(metrics.fullPromptBytes), "full_prompt_bytes")
					b.ReportMetric(float64(metrics.projectedPromptBytes), "projected_prompt_bytes")
					b.ReportMetric(float64(metrics.evidenceIDTotal), "evidence_ids_total")
				})
			}
		})
	}
}

func TestSyntheticEvidenceReplayKeepsMergeSemantics(t *testing.T) {
	const evidenceCount = 32

	base := syntheticEvidenceState(evidenceCount)
	turns := syntheticEvidenceTurns()

	beforeJSON, err := marshalJSON(base)
	if err != nil {
		t.Fatalf("marshal source state: %v", err)
	}

	patch := syntheticEvidencePatch(turns[0].TurnID)

	afterNew := MergePatch(&base, &patch)
	afterReplay := MergePatch(&afterNew, &patch)

	if !reflect.DeepEqual(afterNew, afterReplay) {
		t.Fatalf("duplicate replay changed canonical state: new=%#v replay=%#v", afterNew, afterReplay)
	}

	if got, want := syntheticEvidenceIDTotal(afterNew), syntheticEvidenceItemCount*(evidenceCount+1); got != want {
		t.Fatalf("evidence ID total after new evidence = %d, want %d", got, want)
	}

	afterBaseJSON, err := marshalJSON(base)
	if err != nil {
		t.Fatalf("marshal source state after merge: %v", err)
	}

	if beforeJSON != afterBaseJSON {
		t.Fatal("MergePatch mutated the synthetic input state")
	}
}

func TestSyntheticEvidencePatchesSatisfyCurrentValidation(t *testing.T) {
	const evidenceCount = 32

	base := syntheticEvidenceState(evidenceCount)
	turns := syntheticEvidenceTurns()
	patch := syntheticEvidencePatch(turns[0].TurnID)

	if err := ValidatePatch(&patch, &base, turns); err != nil {
		t.Fatalf("ValidatePatch(new evidence) error = %v", err)
	}

	afterNew := MergePatch(&base, &patch)
	if err := ValidatePatch(&patch, &afterNew, turns); err != nil {
		t.Fatalf("ValidatePatch(duplicate replay) error = %v", err)
	}
}

func TestSyntheticEvidencePromptProjectionDoesNotMutateState(t *testing.T) {
	state := syntheticEvidenceState(32)
	projected := syntheticStateWithoutEvidence(state)
	turns := syntheticEvidenceTurns()
	beforeTurns := slices.Clone(turns)

	if got := syntheticEvidenceIDTotal(state); got != syntheticEvidenceItemCount*32 {
		t.Fatalf("source evidence ID total = %d, want %d", got, syntheticEvidenceItemCount*32)
	}

	if got := syntheticEvidenceIDTotal(projected); got != 0 {
		t.Fatalf("projected evidence ID total = %d, want 0", got)
	}

	if !reflect.DeepEqual(state.Facts[0].EvidenceTurnIDs, syntheticEvidenceIDs(32)) {
		t.Fatal("test-only projection mutated source evidence IDs")
	}

	metrics, err := syntheticEvidencePromptMetricsFor(state, turns)
	if err != nil {
		t.Fatalf("measure full and projected prompts: %v", err)
	}

	if metrics.projectedPromptBytes >= metrics.fullPromptBytes {
		t.Fatalf("projected prompt bytes = %d, full prompt bytes = %d; want projection to be smaller", metrics.projectedPromptBytes, metrics.fullPromptBytes)
	}

	if !reflect.DeepEqual(turns, beforeTurns) {
		t.Fatal("prompt projection mutated current turn IDs")
	}
}
