package memoryv2

import memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"

type PrunePolicy struct {
	ActiveCap   int
	InactiveCap int
}

func DefaultPrunePolicy() PrunePolicy {
	return PrunePolicy{ActiveCap: 24, InactiveCap: 8}
}

func PruneState(state *memtypes.CanonicalState, policy PrunePolicy) {
	state.Facts = pruneItems(state.Facts, policy)
	state.Constraints = pruneItems(state.Constraints, policy)
	state.Decisions = pruneDecisionItems(state.Decisions, policy)
	state.OpenItems = pruneOpenItems(state.OpenItems, policy)
	state.Artifacts = pruneArtifactItems(state.Artifacts, policy)
}

func pruneItems(items []memtypes.Item, policy PrunePolicy) []memtypes.Item {
	return pruneByStatus(
		items,
		policy,
		sortItems,
		func(item *memtypes.Item) string { return item.Status },
		func(item *memtypes.Item) { item.Status = StatusArchived },
	)
}

func pruneDecisionItems(items []memtypes.DecisionItem, policy PrunePolicy) []memtypes.DecisionItem {
	return pruneByStatus(
		items,
		policy,
		sortDecisionItems,
		func(item *memtypes.DecisionItem) string { return item.Status },
		func(item *memtypes.DecisionItem) { item.Status = StatusArchived },
	)
}

func pruneOpenItems(items []memtypes.OpenItem, policy PrunePolicy) []memtypes.OpenItem {
	return pruneByStatus(
		items,
		policy,
		sortOpenItems,
		func(item *memtypes.OpenItem) string { return item.Status },
		func(item *memtypes.OpenItem) { item.Status = StatusArchived },
	)
}

func pruneArtifactItems(items []memtypes.ArtifactItem, policy PrunePolicy) []memtypes.ArtifactItem {
	return pruneByStatus(
		items,
		policy,
		sortArtifactItems,
		func(item *memtypes.ArtifactItem) string { return item.Status },
		func(item *memtypes.ArtifactItem) { item.Status = StatusArchived },
	)
}

func pruneByStatus[T any](
	items []T,
	policy PrunePolicy,
	sortFn func([]T) []T,
	status func(*T) string,
	archive func(*T),
) []T {
	split := splitByStatus(items, sortFn, status)

	active := split.active
	inactive := split.inactive

	if len(active) > policy.ActiveCap {
		for i := policy.ActiveCap; i < len(active); i++ {
			archive(&active[i])

			inactive = append(inactive, active[i])
		}

		active = active[:policy.ActiveCap]
	}

	if len(inactive) > policy.InactiveCap {
		inactive = inactive[:policy.InactiveCap]
	}

	return append(active, inactive...)
}

type statusSplit[T any] struct {
	active   []T
	inactive []T
}

func splitByStatus[T any](items []T, sortFn func([]T) []T, status func(*T) string) statusSplit[T] {
	sorted := sortFn(items)

	var split statusSplit[T]

	for i := range sorted {
		if status(&sorted[i]) == StatusActive {
			split.active = append(split.active, sorted[i])

			continue
		}

		split.inactive = append(split.inactive, sorted[i])
	}

	return split
}
