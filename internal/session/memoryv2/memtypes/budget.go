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

func (p *BudgetPolicy) Thresholds(contextWindow int, reasoning bool) (int, int, int) {
	reserve := p.NonReasoningReserve
	if reasoning && p.ReasoningReserve > reserve {
		reserve = p.ReasoningReserve
	}

	hard := contextWindow - reserve - p.SafetyMargin
	soft := min(int(float64(contextWindow)*p.SoftBudgetRatio), hard-p.SoftHeadroom)
	emergency := hard - p.EmergencyHeadroom

	return hard, soft, emergency
}
