package sim

import (
	"strings"
	"testing"
)

func TestParseSimulationStateUpdateFallsBackToEmbeddedJSONObject(t *testing.T) {
	t.Parallel()

	raw := "```json\n{\"version\":1,\"session\":{\"turn\":1},\"protagonist\":{},\"world\":{\"locationName\":\"서울\"},\"narrative\":{\"summary\":[\"요약\"],\"inventory\":[],\"openThreads\":[],\"flags\":{}}}\n```"

	got, err := parseSimulationStateUpdate(raw)
	if err != nil {
		t.Fatalf("parseSimulationStateUpdate() error = %v", err)
	}

	if !strings.Contains(got.World.LocationName, "서울") && got.World.LocationName != "서울" {
		t.Fatalf("parseSimulationStateUpdate() = %#v, want parsed embedded object", got)
	}
}

func TestParseSimulationStateUpdateNormalizesEmbeddedJSONObject(t *testing.T) {
	t.Parallel()

	raw := "```json\n{\"version\":1,\"session\":{\"turn\":1},\"protagonist\":{},\"world\":{},\"narrative\":{\"summary\":\"요약\",\"inventory\":\"로프\",\"openThreads\":\"단서\",\"flags\":[\"alert=true\",\"긴급도:중\"]}}\n```"

	got, err := parseSimulationStateUpdate(raw)
	if err != nil {
		t.Fatalf("parseSimulationStateUpdate() error = %v", err)
	}

	if len(got.Narrative.Summary) != 1 || got.Narrative.Summary[0] != "요약" {
		t.Fatalf("Narrative.Summary = %#v, want normalized string slice", got.Narrative.Summary)
	}

	if got.Narrative.Flags["alert"] != narrativeFlagEnabledValue || got.Narrative.Flags["긴급도"] != "중" {
		t.Fatalf("Narrative.Flags = %#v, want normalized flags map", got.Narrative.Flags)
	}
}
