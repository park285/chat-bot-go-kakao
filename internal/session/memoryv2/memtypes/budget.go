package memtypes

type BudgetPolicy struct {
	SoftBudgetRatio          float64
	SafetyMargin             int
	ReasoningReserve         int
	NonReasoningReserve      int
	SoftHeadroom             int
	EmergencyHeadroom        int
	TargetTailExchanges      int
	TargetTailTokens         int
	CompactMinReplayTokens   int
	CompactMaxReplayTokens   int
	MaxSequentialCompactions int
}

//nolint:gocritic // 세 임계값을 한 번에 반환하는 계산 API를 유지한다.
func (p *BudgetPolicy) Thresholds(contextWindow int, reasoning bool) (int, int, int) {
	reserve := p.NonReasoningReserve
	if reasoning && p.ReasoningReserve > reserve {
		reserve = p.ReasoningReserve
	}

	hard := contextWindow - reserve - p.SafetyMargin
	soft := minInt(int(float64(contextWindow)*p.SoftBudgetRatio), hard-p.SoftHeadroom)
	emergency := hard - p.EmergencyHeadroom

	return hard, soft, emergency
}

func minInt(a, b int) int {
	if a < b {
		return a
	}

	return b
}
