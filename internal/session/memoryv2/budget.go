package memoryv2

import memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"

func DefaultBudgetPolicy() memtypes.BudgetPolicy {
	return memtypes.BudgetPolicy{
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
