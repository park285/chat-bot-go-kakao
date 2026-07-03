package memoryv2

import "testing"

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
