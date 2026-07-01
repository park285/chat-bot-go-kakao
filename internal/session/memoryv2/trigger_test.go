package memoryv2

import "testing"

func TestContextWindowForModel(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		model string
		want  int
	}{
		{name: "legacy spark", model: " gpt-5.3-codex-spark ", want: 272000},
		{name: "gpt-5.3 codex", model: "gpt-5.3-codex", want: 272000},
		{name: "gpt-5.3 family", model: "gpt-5.3", want: 272000},
		{name: testModelGPT54, model: testModelGPT54, want: 272000},
		{name: "gpt-5.4 mini", model: "gpt-5.4-mini", want: 272000},
		{name: modelGPT55, model: modelGPT55, want: 272000},
		{name: "gpt-5.5 snapshot", model: modelGPT55 + "-2026-04-23", want: 272000},
		{name: "gemini claude opus family", model: "gemini-claude-opus-4-6-thinking", want: 200000},
		{name: "claude opus family", model: "claude-opus-4-6-thinking", want: 200000},
		{name: "gemini claude sonnet family", model: "gemini-claude-sonnet-4-6", want: 200000},
		{name: "claude sonnet family", model: "claude-sonnet-4-5", want: 200000},
		{name: "unknown", model: "unknown-model", want: DefaultContextWindow},
	}

	for _, tt := range tests {
		if got := ContextWindowForModel(tt.model); got != tt.want {
			t.Fatalf("ContextWindowForModel(%s) = %d, want %d", tt.name, got, tt.want)
		}
	}
}

func TestContextWindowForModelEnvOverride(t *testing.T) {
	t.Setenv("CLIPROXY_MODEL_CONTEXT_WINDOWS", "gpt-5.4=222222,custom-model=654321")
	t.Setenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK", "54321")

	if got := ContextWindowForModel(testModelGPT54); got != 222222 {
		t.Fatalf("ContextWindowForModel(env override) = %d, want 222222", got)
	}

	if got := ContextWindowForModel("custom-model"); got != 654321 {
		t.Fatalf("ContextWindowForModel(custom env override) = %d, want 654321", got)
	}

	if got := ContextWindowForModel("unknown-model"); got != 54321 {
		t.Fatalf("ContextWindowForModel(env fallback) = %d, want 54321", got)
	}
}

func TestShouldCompactReturnsFalseBelowSoftBudget(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens:  10000,
		LastRequestOutputTokens: 300,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model")
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompact() = %#v, want skip below soft budget", decision)
	}
}

func TestShouldCompactReturnsTrueAboveSoftBudget(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens:  10500,
		LastRequestOutputTokens: 500,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model")
	if !decision.ShouldCompact || decision.Reason != "soft_budget" {
		t.Fatalf("ShouldCompact() = %#v, want soft_budget trigger", decision)
	}
}

func TestShouldCompactReturnsFalseWhenReplayBelowMinimum(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens: 12000,
		RecentReplayTokensEst:  999,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model")
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompact() = %#v, want skip below compact minimum", decision)
	}
}

func TestShouldCompactReturnsTrueWhenOverflowFlagSet(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens: 1,
		RecentReplayTokensEst:  0,
		OverflowFlag:           true,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model")
	if !decision.ShouldCompact || decision.Reason != "overflow" {
		t.Fatalf("ShouldCompact() = %#v, want overflow trigger", decision)
	}
}

func TestShouldCompactUsesProjectedNextInput(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens:  11000,
		LastRequestOutputTokens: 600,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model")
	if !decision.ShouldCompact || decision.Reason != "soft_budget" {
		t.Fatalf("ShouldCompact() = %#v, want projected soft_budget trigger", decision)
	}
}

func TestShouldCompactUsesFallbackWindowForUnknownModel(t *testing.T) {
	t.Setenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK", "54321")

	policy := DefaultBudgetPolicy()
	meta := &RecentMeta{
		LastRequestInputTokens: 1000,
		RecentReplayTokensEst:  1200,
	}

	decision := ShouldCompact(&policy, meta, "")
	if !decision.UsedFallbackWindow {
		t.Fatalf("ShouldCompact() = %#v, want fallback window marker", decision)
	}

	if decision.ContextWindow != 54321 {
		t.Fatalf("ContextWindow = %d, want %d", decision.ContextWindow, 54321)
	}
}

func TestShouldCompactCurrentInputUsesActualInputWithoutAddingReplayAgain(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	policy.SoftBudgetRatio = 0.50
	policy.SafetyMargin = 0
	policy.NonReasoningReserve = 0
	policy.SoftHeadroom = 0
	policy.EmergencyHeadroom = 1000
	policy.CompactMinReplayTokens = 1000

	meta := &RecentMeta{
		RecentReplayTokensEst:  5000,
		LastRequestInputTokens: 1,
	}

	decision := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 6000)
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want skip when current input itself is below soft budget", decision)
	}

	decision = ShouldCompactCurrentInput(&policy, meta, "unknown-model", 17000)
	if !decision.ShouldCompact || decision.Reason != "current_input_soft_budget" {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want current input soft-budget trigger", decision)
	}
}

func TestShouldCompactCurrentInputEmergencyIgnoresReplayMinimum(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	policy.SoftBudgetRatio = 0.50
	policy.SafetyMargin = 0
	policy.NonReasoningReserve = 0
	policy.SoftHeadroom = 0
	policy.EmergencyHeadroom = 1000
	policy.CompactMinReplayTokens = 1000

	meta := &RecentMeta{
		RecentReplayTokensEst: 999,
	}

	decision := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 31500)
	if !decision.ShouldCompact || decision.Reason != "current_input_emergency_budget" {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want emergency trigger even below replay minimum", decision)
	}
}

func TestShouldCompactCurrentInputPrefersCurrentModelOverSnapshotModel(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	policy.SoftBudgetRatio = 0.50
	policy.SafetyMargin = 0
	policy.NonReasoningReserve = 0
	policy.SoftHeadroom = 0
	policy.EmergencyHeadroom = 1000
	policy.CompactMinReplayTokens = 1000

	meta := &RecentMeta{
		LastModel:             "claude-opus-4-1",
		RecentReplayTokensEst: 999,
	}

	decision := ShouldCompactCurrentInput(&policy, meta, modelGPT55, 271800)
	if !decision.ShouldCompact || decision.Reason != "current_input_emergency_budget" {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want emergency trigger for current model", decision)
	}

	if decision.Model != modelGPT55 || decision.ContextWindow != 272000 {
		t.Fatalf("decision model/window = %q/%d, want gpt-5.5/272000", decision.Model, decision.ContextWindow)
	}
}
