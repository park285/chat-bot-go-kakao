package memoryv2

import (
	"cmp"
	"slices"
	"strings"
)

type BriefRenderer struct{}

func (r *BriefRenderer) Render(state *CanonicalState) string {
	var builder strings.Builder

	if state.SessionGoal != nil && strings.TrimSpace(state.SessionGoal.Text) != "" {
		builder.WriteString("[세션 목표]\n")
		builder.WriteString("- ")
		builder.WriteString(strings.TrimSpace(state.SessionGoal.Text))
		builder.WriteString("\n\n")
	}

	renderItems := func(title string, lines []string) {
		if len(lines) == 0 {
			return
		}

		builder.WriteString(title)
		builder.WriteString("\n")

		for _, line := range lines {
			builder.WriteString("- ")
			builder.WriteString(line)
			builder.WriteString("\n")
		}

		builder.WriteString("\n")
	}

	renderItems("[활성 제약]", activeTextLines(state.Constraints, 10))
	renderItems("[확정 결정]", activeDecisionLines(state.Decisions, 10))
	renderItems("[열린 항목]", activeOpenItemLines(state.OpenItems, 10))
	renderItems("[중요 기술 식별자]", activeArtifactLines(state.Artifacts, 10))

	return strings.TrimSpace(builder.String())
}

func activeTextLines(items []Item, limit int) []string {
	items = sortItems(items)

	lines := make([]string, 0, minInt(limit, len(items)))
	for i := range items {
		if items[i].Status != StatusActive {
			continue
		}

		lines = append(lines, items[i].Text)
		if len(lines) >= limit {
			break
		}
	}

	return lines
}

func activeDecisionLines(items []DecisionItem, limit int) []string {
	items = sortDecisionItems(items)

	lines := make([]string, 0, minInt(limit, len(items)))
	for i := range items {
		if items[i].Status != StatusActive {
			continue
		}

		if strings.TrimSpace(items[i].Topic) != "" {
			lines = append(lines, items[i].Topic+": "+items[i].Decision)
		} else {
			lines = append(lines, items[i].Decision)
		}

		if len(lines) >= limit {
			break
		}
	}

	return lines
}

func activeOpenItemLines(items []OpenItem, limit int) []string {
	items = sortOpenItems(items)

	lines := make([]string, 0, minInt(limit, len(items)))
	for i := range items {
		if items[i].Status != StatusActive {
			continue
		}

		if strings.TrimSpace(items[i].Owner) != "" {
			lines = append(lines, "("+items[i].Owner+") "+items[i].Text)
		} else {
			lines = append(lines, items[i].Text)
		}

		if len(lines) >= limit {
			break
		}
	}

	return lines
}

func activeArtifactLines(items []ArtifactItem, limit int) []string {
	items = sortArtifactItems(items)

	lines := make([]string, 0, minInt(limit, len(items)))
	for i := range items {
		if items[i].Status != StatusActive {
			continue
		}

		if strings.TrimSpace(items[i].Name) != "" {
			lines = append(lines, items[i].Name+" ("+items[i].Kind+"): "+items[i].Value)
		} else {
			lines = append(lines, items[i].Value)
		}

		if len(lines) >= limit {
			break
		}
	}

	return lines
}

func sortItems(items []Item) []Item {
	return sortByRank(items,
		func(item *Item) string { return item.Priority },
		func(item *Item) int64 { return item.LastTouchedTurnID },
		func(item *Item) string { return item.ID },
	)
}

func sortDecisionItems(items []DecisionItem) []DecisionItem {
	return sortByRank(items,
		func(item *DecisionItem) string { return item.Priority },
		func(item *DecisionItem) int64 { return item.LastTouchedTurnID },
		func(item *DecisionItem) string { return item.ID },
	)
}

func sortOpenItems(items []OpenItem) []OpenItem {
	return sortByRank(items,
		func(item *OpenItem) string { return item.Priority },
		func(item *OpenItem) int64 { return item.LastTouchedTurnID },
		func(item *OpenItem) string { return item.ID },
	)
}

func sortArtifactItems(items []ArtifactItem) []ArtifactItem {
	return sortByRank(items,
		func(item *ArtifactItem) string { return item.Priority },
		func(item *ArtifactItem) int64 { return item.LastTouchedTurnID },
		func(item *ArtifactItem) string { return item.ID },
	)
}

func sortByRank[T any](items []T, priority func(*T) string, touched func(*T) int64, id func(*T) string) []T {
	cp := append([]T(nil), items...)
	slices.SortStableFunc(cp, func(left, right T) int {
		if priority(&left) != priority(&right) {
			if priority(&left) == PriorityHigh {
				return -1
			}

			return 1
		}

		if touched(&left) != touched(&right) {
			return cmp.Compare(touched(&right), touched(&left))
		}

		return cmp.Compare(id(&left), id(&right))
	})

	return cp
}
