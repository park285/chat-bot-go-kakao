package memoryv2

import (
	"context"
	"fmt"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
)

type stubPromptRenderer struct{}

func (stubPromptRenderer) Static(key string) (string, error) {
	return "system:" + key, nil
}

func (stubPromptRenderer) Render(_ string, data map[string]string) (string, error) {
	return data["existing_memory_state_json"] + "\n" + data["existing_index_json"] + "\n" + data["turns_to_compact_json"], nil
}

type stubCompletionClient struct {
	req CompletionRequest
}

func (c *stubCompletionClient) Complete(_ context.Context, req CompletionRequest) (CompletionResult, error) {
	c.req = req

	raw, err := json.Marshal(Patch{
		PatchSchemaVersion: 1,
		MergeVersion:       1,
		SegmentSummary:     "segment summary",
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("marshal patch stub: %w", err)
	}

	return CompletionResult{Text: string(raw)}, nil
}

func TestCLIProxyPatchGeneratorGeneratePatchBuildsStructuredOutputRequest(t *testing.T) {
	t.Parallel()

	client := &stubCompletionClient{}
	generator := &CLIProxyPatchGenerator{
		client:  client,
		prompts: stubPromptRenderer{},
		model:   "gpt-5.4-nano",
		timeout: time.Second,
		schema:  PatchSchemaJSON,
	}

	input := PatchGenInput{
		ExistingState: CanonicalState{
			Facts: []Item{{ID: "fact_001", Text: "Go 1.26.1 사용"}},
		},
		ExistingIndex: BuildExistingIndex(CanonicalState{
			Facts: []Item{{ID: "fact_001", Text: "Go 1.26.1 사용"}},
		}),
		Turns: []Turn{{TurnID: 10, ExchangeID: 5, Role: RoleUser, Content: "질문", ReplayTokensEst: 12}},
	}

	patch, err := generator.GeneratePatch(t.Context(), input)
	if err != nil {
		t.Fatalf("GeneratePatch() error = %v", err)
	}

	if patch.PatchSchemaVersion != 1 || patch.MergeVersion != 1 {
		t.Fatalf("GeneratePatch() patch = %#v", patch)
	}

	if client.req.Model != "gpt-5.4-nano" || client.req.ReasoningEffort != "none" {
		t.Fatalf("CompletionRequest = %#v", client.req)
	}

	if client.req.StructuredOutput == nil || !client.req.StructuredOutput.Strict {
		t.Fatalf("StructuredOutput = %#v, want strict structured output", client.req.StructuredOutput)
	}

	if string(client.req.StructuredOutput.Schema) != string(PatchSchemaJSON) {
		t.Fatalf("StructuredOutput.Schema = %q, want embedded schema", string(client.req.StructuredOutput.Schema))
	}

	if len(client.req.Messages) != 2 || !strings.Contains(client.req.Messages[1].Content, "\"turn_id\":10") {
		t.Fatalf("Messages = %#v", client.req.Messages)
	}
}

func TestCLIProxyPatchGeneratorGeneratePatchDefensivelyCopiesSchema(t *testing.T) {
	t.Parallel()

	client := &stubCompletionClient{}

	schema := append([]byte(nil), PatchSchemaJSON...)
	generator := NewCLIProxyPatchGenerator(client, stubPromptRenderer{}, "gpt-5.4-nano", time.Second, schema)

	copy(schema, `{"type":"broken"}`)

	_, err := generator.GeneratePatch(t.Context(), PatchGenInput{})
	if err != nil {
		t.Fatalf("GeneratePatch() error = %v", err)
	}

	if string(client.req.StructuredOutput.Schema) != string(PatchSchemaJSON) {
		t.Fatalf("StructuredOutput.Schema = %q, want defensive copy of embedded schema", string(client.req.StructuredOutput.Schema))
	}
}

func TestBuildExistingIndexUsesNormalizedKeys(t *testing.T) {
	t.Parallel()

	index := BuildExistingIndex(CanonicalState{
		Facts: []Item{{ID: "fact_001", Text: " Go   1.26.1 사용 "}},
		Decisions: []DecisionItem{{
			Item:     Item{ID: "decision_001"},
			Topic:    "Patch Generator",
			Decision: "Structured Outputs",
		}},
		OpenItems: []OpenItem{{
			Item:  Item{ID: "open_001", Text: " smoke test 추가 "},
			Owner: OwnerAssistant,
		}},
	})

	if len(index.Facts) != 1 || index.Facts[0].Key != "go 1.26.1 사용" {
		t.Fatalf("Facts index = %#v", index.Facts)
	}

	if len(index.Decisions) != 1 || index.Decisions[0].Key != "patch generator|structured outputs" {
		t.Fatalf("Decisions index = %#v", index.Decisions)
	}

	if len(index.OpenItems) != 1 || index.OpenItems[0].Key != "assistant|smoke test 추가" {
		t.Fatalf("OpenItems index = %#v", index.OpenItems)
	}
}
