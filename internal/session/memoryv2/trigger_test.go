package memoryv2

import "testing"

func TestContextWindowForModel(t *testing.T) {
	t.Parallel()

	if got := ContextWindowForModel(" gpt-5.3-codex-spark "); got != 272000 {
		t.Fatalf("ContextWindowForModel(legacy spark) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gpt-5.3-codex"); got != 272000 {
		t.Fatalf("ContextWindowForModel(gpt-5.3-codex) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gpt-5.3"); got != 272000 {
		t.Fatalf("ContextWindowForModel(gpt-5.3 family) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gpt-5.4"); got != 272000 {
		t.Fatalf("ContextWindowForModel(gpt-5.4) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gpt-5.4-mini"); got != 272000 {
		t.Fatalf("ContextWindowForModel(gpt-5.4-mini) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gpt-5.5"); got != 272000 {
		t.Fatalf("ContextWindowForModel(gpt-5.5) = %d, want 272000", got)
	}

	if got := ContextWindowForModel("gemini-claude-opus-4-6-thinking"); got != 200000 {
		t.Fatalf("ContextWindowForModel(gemini claude opus family) = %d, want 200000", got)
	}

	if got := ContextWindowForModel("claude-opus-4-6-thinking"); got != 200000 {
		t.Fatalf("ContextWindowForModel(claude opus family) = %d, want 200000", got)
	}

	if got := ContextWindowForModel("gemini-claude-sonnet-4-6"); got != 200000 {
		t.Fatalf("ContextWindowForModel(gemini claude sonnet family) = %d, want 200000", got)
	}

	if got := ContextWindowForModel("claude-sonnet-4-5"); got != 200000 {
		t.Fatalf("ContextWindowForModel(claude sonnet family) = %d, want 200000", got)
	}

	if got := ContextWindowForModel("unknown-model"); got != DefaultContextWindow {
		t.Fatalf("ContextWindowForModel(unknown) = %d, want %d", got, DefaultContextWindow)
	}
}

func TestContextWindowForModelEnvOverride(t *testing.T) {
	t.Setenv("CLIPROXY_MODEL_CONTEXT_WINDOWS", "gpt-5.4=222222,custom-model=654321")
	t.Setenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK", "54321")

	if got := ContextWindowForModel("gpt-5.4"); got != 222222 {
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
