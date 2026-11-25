package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"math"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type turnWindow struct {
	turns, replay, exchanges int
	lastTurn, lastExchange   int64
}

func validRecentCounters(m *memtypes.RecentMeta) bool {
	return m.TurnSeq > 0 && m.TurnSeq%2 == 0 && m.ExchangeSeq == m.TurnSeq/2 &&
		m.RecentTurnsExact >= 0 && int64(m.RecentTurnsExact) <= m.TurnSeq && m.RecentTurnsExact%2 == 0 &&
		m.RecentExchangesExact == m.RecentTurnsExact/2 && m.RecentReplayTokensEst >= 0 &&
		m.LastRequestInputTokens >= 0 && m.LastRequestOutputTokens >= 0 && m.LastRequestCachedInputTokens >= 0
}

func (s *turnWindow) acceptTurn(raw []byte) (memtypes.Turn, error) {
	var turn memtypes.Turn

	if err := jsonv2.Unmarshal(raw, &turn, jsonv2.RejectUnknownMembers(true)); err != nil {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	if turn.TurnID <= 0 || turn.ExchangeID != (turn.TurnID-1)/2+1 || turn.CreatedAt.IsZero() ||
		turn.ReplayTokensEst < 0 || turn.ReplayTokensEst > math.MaxInt-s.replay ||
		(s.turns > 0 && turn.TurnID != s.lastTurn+1) {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	if s.turns%2 == 0 {
		if turn.Role != memtypes.RoleUser || turn.TurnID%2 != 1 {
			return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
		}

		s.exchanges++
	} else if turn.Role != memtypes.RoleAssistant {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	s.lastTurn = turn.TurnID
	s.lastExchange = turn.ExchangeID
	s.turns++

	s.replay += turn.ReplayTokensEst

	return turn, nil
}
