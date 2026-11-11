package memoryv2

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	whitespaceOnlyTestValue = "   "
	testContextWindow       = 32000
)

func TestShouldCompactReturnsFalseBelowSoftBudget(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens:  10000,
		LastRequestOutputTokens: 300,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, testContextWindow))
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompact() = %#v, want skip below soft budget", decision)
	}
}

func TestShouldCompactReturnsTrueAboveSoftBudget(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens:  10500,
		LastRequestOutputTokens: 500,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, testContextWindow))
	if !decision.ShouldCompact || decision.Reason != "soft_budget" {
		t.Fatalf("ShouldCompact() = %#v, want soft_budget trigger", decision)
	}
}

func TestShouldCompactReturnsFalseWhenReplayBelowMinimum(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens: 12000,
		RecentReplayTokensEst:  999,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, testContextWindow))
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompact() = %#v, want skip below compact minimum", decision)
	}
}

func TestShouldCompactReturnsTrueWhenOverflowFlagSet(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens: 1,
		RecentReplayTokensEst:  0,
		OverflowFlag:           true,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, testContextWindow))
	if !decision.ShouldCompact || decision.Reason != "overflow" {
		t.Fatalf("ShouldCompact() = %#v, want overflow trigger", decision)
	}
}

func TestShouldCompactUsesProjectedNextInput(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens:  11000,
		LastRequestOutputTokens: 600,
		RecentReplayTokensEst:   1000,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, testContextWindow))
	if !decision.ShouldCompact || decision.Reason != "soft_budget" {
		t.Fatalf("ShouldCompact() = %#v, want projected soft_budget trigger", decision)
	}
}

func TestShouldCompactUsesFallbackWindowForUnknownModel(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens: 1000,
		RecentReplayTokensEst:  1200,
	}

	decision := ShouldCompact(&policy, meta, "", ai.NewContextWindowResolver(nil, 54321))
	if !decision.UsedFallbackWindow {
		t.Fatalf("ShouldCompact() = %#v, want fallback window marker", decision)
	}

	if decision.ContextWindow != 54321 {
		t.Fatalf("ContextWindow = %d, want %d", decision.ContextWindow, 54321)
	}
}

func TestShouldCompactBudgetNoopsWhenFallbackWindowIsZero(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens:  999999,
		LastRequestOutputTokens: 999999,
		RecentReplayTokensEst:   999999,
	}

	decision := ShouldCompact(&policy, meta, "unknown-model", ai.NewContextWindowResolver(nil, 0))
	if decision.ShouldCompact || decision.ContextWindow != 0 {
		t.Fatalf("ShouldCompact() = %#v, want budget no-op when window is 0", decision)
	}

	current := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 999999, ai.NewContextWindowResolver(nil, 0))
	if current.ShouldCompact || current.ContextWindow != 0 {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want budget no-op when window is 0", current)
	}
}

func TestOverflowFlagCompactsBeforeUnknownWindowReturn(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	meta := &memtypes.RecentMeta{
		LastRequestInputTokens: 1,
		OverflowFlag:           true,
	}
	unknownWindow := ai.NewContextWindowResolver(nil, 0)

	decision := ShouldCompact(&policy, meta, "unknown-model", unknownWindow)
	if !decision.ShouldCompact || decision.Reason != "overflow" || decision.ContextWindow != 0 {
		t.Fatalf("ShouldCompact() = %#v, want overflow trigger with unknown window", decision)
	}

	current := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 1, unknownWindow)
	if !current.ShouldCompact || current.Reason != "overflow" || current.ContextWindow != 0 {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want overflow trigger with unknown window", current)
	}
}

func TestShouldCompactGPT56TerraSoftBudgetBoundary(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	policy.SafetyMargin = 0
	policy.NonReasoningReserve = 0

	hard, soft, emergency := policy.Thresholds(257000, ai.ModelUsesReasoningBudget("gpt-5.6-terra"))

	if hard != 232000 || soft != 141350 || emergency != 230000 {
		t.Fatalf("Thresholds(257000, gpt-5.6-terra) = (%d, %d, %d), want (232000, 141350, 230000)", hard, soft, emergency)
	}

	meta := &memtypes.RecentMeta{
		LastRequestInputTokens: 140350,
		RecentReplayTokensEst:  1000,
	}

	decision := ShouldCompact(&policy, meta, "gpt-5.6-terra", ai.ContextWindowResolver{})
	if decision.ContextWindow != 257000 || decision.SoftBudget != 141350 || decision.ShouldCompact {
		t.Fatalf("ShouldCompact() at soft boundary = %#v, want window 257000, soft 141350, and no compaction", decision)
	}

	meta.LastRequestInputTokens++

	decision = ShouldCompact(&policy, meta, "gpt-5.6-terra", ai.ContextWindowResolver{})

	if !decision.ShouldCompact || decision.Reason != "soft_budget" || decision.ProjectedNextInput != 141351 {
		t.Fatalf("ShouldCompact() above soft boundary = %#v, want soft_budget at 141351", decision)
	}
}

func TestShouldCompactCurrentInputGPT56TerraEmergencyBoundary(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	policy.SafetyMargin = 0
	policy.NonReasoningReserve = 0

	meta := &memtypes.RecentMeta{RecentReplayTokensEst: policy.CompactMinReplayTokens - 1}

	decision := ShouldCompactCurrentInput(&policy, meta, "gpt-5.6-terra", 229999, ai.ContextWindowResolver{})
	if decision.ContextWindow != 257000 || decision.Emergency != 230000 || decision.ShouldCompact {
		t.Fatalf("ShouldCompactCurrentInput() below emergency = %#v, want window 257000, emergency 230000, and no compaction", decision)
	}

	decision = ShouldCompactCurrentInput(&policy, meta, "gpt-5.6-terra", 230000, ai.ContextWindowResolver{})
	if !decision.ShouldCompact || decision.Reason != reasonCurrentInputEmergencyBudget {
		t.Fatalf("ShouldCompactCurrentInput() at emergency = %#v, want current_input_emergency_budget", decision)
	}
}

func TestShouldCompactGPT56TerraUsesDefaultReasoningReserve(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()
	hard, soft, emergency := policy.Thresholds(257000, ai.ModelUsesReasoningBudget("gpt-5.6-terra"))

	if hard != 227904 || soft != 141350 || emergency != 225904 {
		t.Fatalf(
			"Thresholds(257000, gpt-5.6-terra) = (%d, %d, %d), want (227904, 141350, 225904)",
			hard,
			soft,
			emergency,
		)
	}

	meta := &memtypes.RecentMeta{RecentReplayTokensEst: policy.CompactMinReplayTokens - 1}
	decision := ShouldCompactCurrentInput(&policy, meta, "gpt-5.6-terra", 225903, ai.ContextWindowResolver{})

	if decision.ShouldCompact {
		t.Fatalf("ShouldCompactCurrentInput() below default emergency = %#v, want no compaction", decision)
	}

	decision = ShouldCompactCurrentInput(&policy, meta, "gpt-5.6-terra", 225904, ai.ContextWindowResolver{})
	if !decision.ShouldCompact || decision.Reason != reasonCurrentInputEmergencyBudget {
		t.Fatalf("ShouldCompactCurrentInput() at default emergency = %#v, want emergency compaction", decision)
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

	meta := &memtypes.RecentMeta{
		RecentReplayTokensEst:  5000,
		LastRequestInputTokens: 1,
	}

	windows := ai.NewContextWindowResolver(nil, testContextWindow)

	decision := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 6000, windows)
	if decision.ShouldCompact {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want skip when current input itself is below soft budget", decision)
	}

	decision = ShouldCompactCurrentInput(&policy, meta, "unknown-model", 17000, windows)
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

	meta := &memtypes.RecentMeta{
		RecentReplayTokensEst: 999,
	}

	decision := ShouldCompactCurrentInput(&policy, meta, "unknown-model", 31500, ai.NewContextWindowResolver(nil, testContextWindow))
	if !decision.ShouldCompact || decision.Reason != reasonCurrentInputEmergencyBudget {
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

	meta := &memtypes.RecentMeta{
		LastModel:             "claude-opus-4-1",
		RecentReplayTokensEst: 999,
	}

	decision := ShouldCompactCurrentInput(&policy, meta, "gpt-5.5", 271800, ai.ContextWindowResolver{})
	if !decision.ShouldCompact || decision.Reason != reasonCurrentInputEmergencyBudget {
		t.Fatalf("ShouldCompactCurrentInput() = %#v, want emergency trigger for current model", decision)
	}

	if decision.Model != "gpt-5.5" || decision.ContextWindow != 272000 {
		t.Fatalf("decision model/window = %q/%d, want gpt-5.5/272000", decision.Model, decision.ContextWindow)
	}
}
