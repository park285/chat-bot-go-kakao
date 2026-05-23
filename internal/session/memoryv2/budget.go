package memoryv2

func DefaultBudgetPolicy() BudgetPolicy {
	return BudgetPolicy{
		SoftBudgetRatio:          DefaultSoftBudgetRatio,
		SafetyMargin:             DefaultSafetyMargin,
		ReasoningReserve:         DefaultReasoningReserve,
		NonReasoningReserve:      DefaultNonReasoningReserve,
		SoftHeadroom:             DefaultSoftHeadroom,
		EmergencyHeadroom:        DefaultEmergencyHeadroom,
		TargetTailExchanges:      DefaultTargetTailExchanges,
		TargetTailTokens:         DefaultTargetTailTokens,
		CompactMinReplayTokens:   DefaultCompactMinReplayTokens,
		CompactMaxReplayTokens:   DefaultCompactMaxReplayTokens,
		MaxSequentialCompactions: DefaultMaxSequentialCompaction,
	}
}

func ProjectedNextInput(lastInput, lastOutput, currentUserReplay int) int {
	return lastInput + lastOutput + currentUserReplay
}

func minInt(a, b int) int {
	if a < b {
		return a
	}

	return b
}
