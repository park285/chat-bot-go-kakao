package memoryv2

import (
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestChoosePrefixToCompactKeepsRecentTailExchanges(t *testing.T) {
	t.Parallel()

	recent := []memtypes.Turn{
		{TurnID: 1, ExchangeID: 1, ReplayTokensEst: 400},
		{TurnID: 2, ExchangeID: 1, ReplayTokensEst: 200},
		{TurnID: 3, ExchangeID: 2, ReplayTokensEst: 500},
		{TurnID: 4, ExchangeID: 2, ReplayTokensEst: 300},
		{TurnID: 5, ExchangeID: 3, ReplayTokensEst: 400},
		{TurnID: 6, ExchangeID: 3, ReplayTokensEst: 300},
	}

	result := ChoosePrefixToCompact(recent, 2, 1500, 500, 2000)
	if len(result.Turns) != 2 || result.Turns[0].TurnID != 1 || result.Turns[1].TurnID != 2 {
		t.Fatalf("ChoosePrefixToCompact() prefix = %#v, want first exchange only", result.Turns)
	}

	if result.Replay != 600 {
		t.Fatalf("ChoosePrefixToCompact() replay = %d, want 600", result.Replay)
	}
}

func TestChoosePrefixToCompactReturnsSingleOversizedTurn(t *testing.T) {
	t.Parallel()

	recent := []memtypes.Turn{
		{TurnID: 1, ExchangeID: 1, ReplayTokensEst: 6000},
		{TurnID: 2, ExchangeID: 2, ReplayTokensEst: 300},
		{TurnID: 3, ExchangeID: 2, ReplayTokensEst: 300},
	}

	result := ChoosePrefixToCompact(recent, 1, 1000, 1000, 5000)
	if len(result.Turns) != 1 || result.Turns[0].TurnID != 1 || result.Replay != 6000 {
		t.Fatalf("ChoosePrefixToCompact() = (%#v, %d), want oversized first turn", result.Turns, result.Replay)
	}
}

// AppendExchange는 user/assistant 두 턴을 한 exchange로 쓰므로 프로덕션의 oversized head는
// 언제나 여러 턴이다. 폴백이 턴 1개만 검사하면 각 턴은 상한 이하인데 합만 초과하는 선두
// exchange가 어떤 경로로도 LTRIM되지 못해 compaction이 영구 정지한다.
func TestChoosePrefixToCompactReturnsOversizedFirstExchange(t *testing.T) {
	t.Parallel()

	recent := []memtypes.Turn{
		{TurnID: 1, ExchangeID: 1, ReplayTokensEst: 2600},
		{TurnID: 2, ExchangeID: 1, ReplayTokensEst: 2600},
		{TurnID: 3, ExchangeID: 2, ReplayTokensEst: 300},
		{TurnID: 4, ExchangeID: 2, ReplayTokensEst: 300},
	}

	result := ChoosePrefixToCompact(recent, 1, 1000, 1000, 5000)
	if len(result.Turns) != 2 || result.Turns[0].TurnID != 1 || result.Replay != 5200 {
		t.Fatalf("ChoosePrefixToCompact() = (%#v, %d), want the oversized first exchange", result.Turns, result.Replay)
	}
}
