package memoryv2

import "strings"

type TriggerDecision struct {
	ShouldCompact      bool
	Reason             string
	Model              string
	ContextWindow      int
	SoftBudget         int
	Emergency          int
	LastInput          int
	ProjectedNextInput int
	UsedFallbackWindow bool
}

func ShouldCompact(policy *BudgetPolicy, meta *RecentMeta, fallbackModel string) TriggerDecision {
	decision := TriggerDecision{}

	if policy == nil || meta == nil {
		return decision
	}

	model := strings.TrimSpace(meta.LastModel)
	if model == "" {
		model = strings.TrimSpace(fallbackModel)
	}

	decision.Model = model

	window, source := LookupContextWindow(model)

	decision.ContextWindow = window
	decision.UsedFallbackWindow = source == ContextWindowSourceFallback

	if window <= 0 {
		return decision
	}

	_, soft, emergency := policy.Thresholds(window, modelUsesReasoningBudget(model))

	decision.SoftBudget = soft
	decision.Emergency = emergency
	decision.LastInput = meta.LastRequestInputTokens
	decision.ProjectedNextInput = ProjectedNextInput(
		meta.LastRequestInputTokens,
		meta.LastRequestOutputTokens,
		meta.RecentReplayTokensEst,
	)

	if meta.OverflowFlag {
		decision.ShouldCompact = true
		decision.Reason = "overflow"

		return decision
	}

	if meta.RecentReplayTokensEst < policy.CompactMinReplayTokens {
		return decision
	}

	if decision.ProjectedNextInput >= emergency {
		decision.ShouldCompact = true
		decision.Reason = "emergency_budget"

		return decision
	}

	if decision.ProjectedNextInput > soft {
		decision.ShouldCompact = true
		decision.Reason = "soft_budget"
	}

	return decision
}

func modelUsesReasoningBudget(model string) bool {
	normalized := strings.ToLower(strings.TrimSpace(model))
	if normalized == "" {
		return false
	}

	for _, hint := range []string{"thinking", "reasoning", "codex"} {
		if strings.Contains(normalized, hint) {
			return true
		}
	}

	return false
}
