package memoryv2

type PrunePolicy struct {
	ActiveCap   int
	InactiveCap int
}

func DefaultPrunePolicy() PrunePolicy {
	return PrunePolicy{ActiveCap: 24, InactiveCap: 8}
}

func PruneState(state *CanonicalState, policy PrunePolicy) {
	state.Facts = pruneItems(state.Facts, policy)
	state.Constraints = pruneItems(state.Constraints, policy)
	state.Decisions = pruneDecisionItems(state.Decisions, policy)
	state.OpenItems = pruneOpenItems(state.OpenItems, policy)
	state.Artifacts = pruneArtifactItems(state.Artifacts, policy)
}

func pruneItems(items []Item, policy PrunePolicy) []Item {
	return pruneByStatus(
		items,
		policy,
		sortItems,
		func(item *Item) string { return item.Status },
		func(item *Item) { item.Status = StatusArchived },
	)
}

func pruneDecisionItems(items []DecisionItem, policy PrunePolicy) []DecisionItem {
	return pruneByStatus(
		items,
		policy,
		sortDecisionItems,
		func(item *DecisionItem) string { return item.Status },
		func(item *DecisionItem) { item.Status = StatusArchived },
	)
}

func pruneOpenItems(items []OpenItem, policy PrunePolicy) []OpenItem {
	return pruneByStatus(
		items,
		policy,
		sortOpenItems,
		func(item *OpenItem) string { return item.Status },
		func(item *OpenItem) { item.Status = StatusArchived },
	)
}

func pruneArtifactItems(items []ArtifactItem, policy PrunePolicy) []ArtifactItem {
	return pruneByStatus(
		items,
		policy,
		sortArtifactItems,
		func(item *ArtifactItem) string { return item.Status },
		func(item *ArtifactItem) { item.Status = StatusArchived },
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
