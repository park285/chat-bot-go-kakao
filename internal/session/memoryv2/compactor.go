package memoryv2

import memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"

type CompactPrefix struct {
	Turns  []memtypes.Turn
	Replay int
}

func ChoosePrefixToCompact(recent []memtypes.Turn, targetTailExchanges, targetTailTokens, minReplay, maxReplay int) CompactPrefix {
	if len(recent) == 0 {
		return CompactPrefix{}
	}

	groups := groupTurnsByExchange(recent)
	if len(groups) == 0 {
		return CompactPrefix{}
	}

	tailStartGroup := findTailStartGroup(groups, targetTailExchanges, targetTailTokens)

	keepIndex := len(recent)
	if tailStartGroup < len(groups) {
		keepIndex = groups[tailStartGroup].start
	}

	prefix := append([]memtypes.Turn(nil), recent[:keepIndex]...)

	replay := sumReplayTokens(prefix)
	if replay < minReplay {
		return CompactPrefix{}
	}

	trimmed := trimPrefixGroupsToMax(prefix, replay, maxReplay)
	if len(trimmed.Turns) == 0 && len(recent) > 0 && recent[0].ReplayTokensEst > maxReplay {
		firstGroup := groups[0]
		return CompactPrefix{Turns: recent[firstGroup.start:firstGroup.end], Replay: firstGroup.tokens}
	}

	return trimmed
}

func findTailStartGroup(groups []exchangeGroup, targetTailExchanges, targetTailTokens int) int {
	keepGroups := normalizeKeepGroups(targetTailExchanges, len(groups))
	tailStartGroup := len(groups) - keepGroups
	tailTokens := sumGroupTokens(groups[tailStartGroup:])

	for tailStartGroup < len(groups) && tailTokens > targetTailTokens {
		tailTokens -= groups[tailStartGroup].tokens
		tailStartGroup++
	}

	return tailStartGroup
}

func normalizeKeepGroups(targetTailExchanges, totalGroups int) int {
	if targetTailExchanges <= 0 {
		return 1
	}

	if targetTailExchanges > totalGroups {
		return totalGroups
	}

	return targetTailExchanges
}

func trimPrefixGroupsToMax(prefix []memtypes.Turn, replay, maxReplay int) CompactPrefix {
	prefixGroups := groupTurnsByExchange(prefix)

	for len(prefixGroups) > 0 && replay > maxReplay {
		prefix, replay, prefixGroups = popLastPrefixGroup(prefix, replay, prefixGroups)
	}

	return CompactPrefix{Turns: prefix, Replay: replay}
}

func popLastPrefixGroup(prefix []memtypes.Turn, replay int, groups []exchangeGroup) ([]memtypes.Turn, int, []exchangeGroup) {
	last := groups[len(groups)-1]
	return prefix[:last.start], replay - last.tokens, groups[:len(groups)-1]
}

func sumReplayTokens(turns []memtypes.Turn) int {
	sum := 0

	for _, turn := range turns {
		sum += turn.ReplayTokensEst
	}

	return sum
}

type exchangeGroup struct {
	start  int
	end    int
	tokens int
}

func groupTurnsByExchange(turns []memtypes.Turn) []exchangeGroup {
	if len(turns) == 0 {
		return nil
	}

	groups := make([]exchangeGroup, 0, len(turns))
	start := 0
	tokens := 0
	currentExchangeID := turns[0].ExchangeID

	for i, turn := range turns {
		if turn.ExchangeID != currentExchangeID {
			groups = append(groups, exchangeGroup{
				start:  start,
				end:    i,
				tokens: tokens,
			})

			start = i
			tokens = 0
			currentExchangeID = turn.ExchangeID
		}

		tokens += turn.ReplayTokensEst
	}

	groups = append(groups, exchangeGroup{
		start:  start,
		end:    len(turns),
		tokens: tokens,
	})

	return groups
}

func sumGroupTokens(groups []exchangeGroup) int {
	sum := 0

	for _, group := range groups {
		sum += group.tokens
	}

	return sum
}
