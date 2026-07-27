package memoryv2

import (
	"os"
	"strings"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	testFactID     = "fact_001"
	testDecisionID = "decision_001"
	testModelGPT54 = "gpt-5.4"
)

func TestBriefRendererRenderMatchesGolden(t *testing.T) {
	t.Parallel()

	renderer := &BriefRenderer{}
	state := memtypes.CanonicalState{
		SessionGoal: &memtypes.GoalField{
			Text: "세션 메모리를 canonical state + delta patch 구조로 전환한다.",
		},
		Constraints: []memtypes.Item{
			{ID: "constraint_001", Text: "append path에서는 raw를 절대 trim하지 않는다.", Status: StatusActive, Priority: PriorityHigh, LastTouchedTurnID: 9},
			{ID: "constraint_002", Text: "같은 sid는 single-writer lane에서만 mutate한다.", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 8},
		},
		Decisions: []memtypes.DecisionItem{
			{
				Item:     memtypes.Item{ID: testDecisionID, Status: StatusActive, Priority: PriorityHigh, LastTouchedTurnID: 9},
				Decision: "recent list는 oldest -> newest로 저장한다.",
			},
			{
				Item:     memtypes.Item{ID: "decision_002", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 8},
				Decision: "patch generator는 Structured Outputs를 사용한다.",
			},
		},
		OpenItems: []memtypes.OpenItem{{
			Item:  memtypes.Item{ID: "open_001", Text: "real Valkey smoke test를 추가한다.", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 7},
			Owner: OwnerAssistant,
		}},
		Artifacts: []memtypes.ArtifactItem{
			{
				Item:  memtypes.Item{ID: "artifact_001", Status: StatusActive, Priority: PriorityHigh, LastTouchedTurnID: 9},
				Name:  "SESSION_MEMORY_SOFT_BUDGET_RATIO",
				Kind:  "config",
				Value: "0.55",
			},
			{
				Item:  memtypes.Item{ID: "artifact_002", Status: StatusActive, Priority: PriorityNormal, LastTouchedTurnID: 8},
				Name:  "chatbot:session:{sid}:recent",
				Kind:  "key",
				Value: "oldest->newest raw turns",
			},
		},
	}

	got := renderer.Render(&state)

	wantBytes, err := os.ReadFile("testdata/brief_golden.txt")
	if err != nil {
		t.Fatalf("ReadFile(testdata/brief_golden.txt) error = %v", err)
	}

	want := strings.TrimSpace(string(wantBytes))
	if got != want {
		t.Fatalf("Render() = %q, want %q", got, want)
	}
}
