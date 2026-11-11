package memoryv2

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const reasonCurrentInputEmergencyBudget = "current_input_emergency_budget"

type TriggerDecision struct {
	ShouldCompact bool
	Reason        string
	Model         string
	ContextWindow int
	SoftBudget    int
	Emergency     int
	// AdmissionLimit는 압축할 대화가 없을 때도 지켜야 하는 전체 입력 상한이다.
	AdmissionLimit     int
	LastInput          int
	ProjectedNextInput int
	UsedFallbackWindow bool
}

func ShouldCompact(policy *memtypes.BudgetPolicy, meta *memtypes.RecentMeta, fallbackModel string, windows ai.ContextWindowResolver) TriggerDecision {
	decision := TriggerDecision{}

	if policy == nil || meta == nil {
		return decision
	}

	model := strings.TrimSpace(meta.LastModel)
	if model == "" {
		model = strings.TrimSpace(fallbackModel)
	}

	decision.Model = model

	window, source := windows.Lookup(model)

	decision.ContextWindow = window
	decision.UsedFallbackWindow = source == ai.ContextWindowSourceFallback
	decision.LastInput = meta.LastRequestInputTokens
	decision.ProjectedNextInput = ProjectedNextInput(
		meta.LastRequestInputTokens,
		meta.LastRequestOutputTokens,
		meta.RecentReplayTokensEst,
	)

	if window > 0 {
		_, decision.SoftBudget, decision.Emergency = policy.Thresholds(window, ai.ModelUsesReasoningBudget(model))
	}

	// provider가 보고한 overflow는 window를 몰라도 압축한다. window가 필요한 것은 아래 예산 판정뿐이다.
	if meta.OverflowFlag {
		decision.ShouldCompact = true
		decision.Reason = "overflow"

		return decision
	}

	if window <= 0 {
		return decision
	}

	if meta.RecentReplayTokensEst < policy.CompactMinReplayTokens {
		return decision
	}

	if decision.ProjectedNextInput >= decision.Emergency {
		decision.ShouldCompact = true
		decision.Reason = "emergency_budget"

		return decision
	}

	if decision.ProjectedNextInput > decision.SoftBudget {
		decision.ShouldCompact = true
		decision.Reason = "soft_budget"
	}

	return decision
}

func ShouldCompactCurrentInput(policy *memtypes.BudgetPolicy, meta *memtypes.RecentMeta, currentModel string, inputTokens int, windows ai.ContextWindowResolver) TriggerDecision {
	decision := TriggerDecision{}

	if policy == nil || meta == nil || inputTokens <= 0 {
		return decision
	}

	model := strings.TrimSpace(currentModel)
	if model == "" {
		model = strings.TrimSpace(meta.LastModel)
	}

	decision.Model = model

	window, source := windows.Lookup(model)

	decision.ContextWindow = window
	decision.UsedFallbackWindow = source == ai.ContextWindowSourceFallback
	decision.LastInput = inputTokens
	decision.ProjectedNextInput = inputTokens

	if window > 0 {
		_, decision.SoftBudget, decision.Emergency = policy.Thresholds(window, ai.ModelUsesReasoningBudget(model))
		decision.AdmissionLimit = admissionLimit(policy, model, windows)
	}

	// provider가 보고한 overflow는 window를 몰라도 압축한다. window가 필요한 것은 아래 예산 판정뿐이다.
	if meta.OverflowFlag {
		decision.ShouldCompact = true
		decision.Reason = "overflow"

		return decision
	}

	if window <= 0 {
		return decision
	}

	if inputTokens >= decision.Emergency {
		decision.ShouldCompact = true
		decision.Reason = reasonCurrentInputEmergencyBudget

		return decision
	}

	if meta.RecentReplayTokensEst < policy.CompactMinReplayTokens {
		return decision
	}

	if inputTokens > decision.SoftBudget {
		decision.ShouldCompact = true
		decision.Reason = "current_input_soft_budget"
	}

	return decision
}

// InputAdmissionLimit는 압축할 대화가 없어도 지켜야 하는 현재 입력 상한이며 context window를 모르면 0이다.
func InputAdmissionLimit(policy *memtypes.BudgetPolicy, model string, windows ai.ContextWindowResolver) int {
	if policy == nil {
		return 0
	}

	return admissionLimit(policy, model, windows)
}

func admissionLimit(policy *memtypes.BudgetPolicy, model string, windows ai.ContextWindowResolver) int {
	limit := windows.InputTokenLimit(model)
	if limit <= 0 {
		return 0
	}

	_, _, emergency := policy.Thresholds(limit, ai.ModelUsesReasoningBudget(model))

	return emergency
}
