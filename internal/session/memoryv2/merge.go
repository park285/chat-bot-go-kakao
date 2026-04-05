package memoryv2

import (
	"fmt"
	"slices"
	"strconv"
	"strings"
)

func MergePatch(state *CanonicalState, patch *Patch) CanonicalState {
	next := *state

	if patch.SetSessionGoal != nil {
		next.SessionGoal = applyGoal(next.SessionGoal, patch.SetSessionGoal)
	}

	next.Facts = upsertItems("fact", next.Facts, patch.UpsertFacts)
	next.Constraints = upsertItems("constraint", next.Constraints, patch.UpsertConstraints)
	next.Decisions = upsertDecisions(next.Decisions, patch.UpsertDecisions)
	next.OpenItems = upsertOpenItems(next.OpenItems, patch.UpsertOpenItems)
	next.Artifacts = upsertArtifacts(next.Artifacts, patch.UpsertArtifacts)

	return next
}

func applyGoal(current *GoalField, patch *GoalPatch) *GoalField {
	if patch == nil {
		return current
	}

	if current == nil {
		current = &GoalField{}
	}

	if patch.Text != nil {
		current.Text = *patch.Text
	}

	current.Priority = patch.Priority
	current.EvidenceTurnIDs = unionInt64(current.EvidenceTurnIDs, patch.EvidenceTurnIDs)
	current.UpdatedTurnID = maxInt64(current.UpdatedTurnID, maxEvidence(patch.EvidenceTurnIDs))

	return current
}

func upsertItems(prefix string, items []Item, patches []PatchItem) []Item {
	nextSeq := nextSequenceForItems(items)

	for _, patch := range patches {
		idx := locateItem(items, patch.TargetID, normalizeKey(patch.Text))
		if idx >= 0 {
			items[idx].Text = patch.Text
			items[idx].Status = patch.Status
			items[idx].Priority = patch.Priority
			items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
			items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))

			continue
		}

		nextSeq++

		items = append(items, Item{
			ID:                nextID(prefix, nextSeq),
			Text:              patch.Text,
			Status:            patch.Status,
			Priority:          patch.Priority,
			EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
			LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
		})
	}

	return items
}

func upsertDecisions(items []DecisionItem, patches []PatchDecision) []DecisionItem {
	nextSeq := nextSequenceForDecisions(items)

	for _, patch := range patches {
		idx := locateDecision(items, patch.TargetID, compositeKey(patch.Topic, patch.Decision))
		if idx >= 0 {
			items[idx].Text = patch.Text
			items[idx].Status = patch.Status
			items[idx].Priority = patch.Priority
			items[idx].Topic = patch.Topic
			items[idx].Decision = patch.Decision
			items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
			items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))

			continue
		}

		nextSeq++

		items = append(items, DecisionItem{
			Item: Item{
				ID:                nextID("decision", nextSeq),
				Text:              patch.Text,
				Status:            patch.Status,
				Priority:          patch.Priority,
				EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
				LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
			},
			Topic:    patch.Topic,
			Decision: patch.Decision,
		})
	}

	return items
}

func upsertOpenItems(items []OpenItem, patches []PatchOpenItem) []OpenItem {
	nextSeq := nextSequenceForOpenItems(items)

	for _, patch := range patches {
		idx := locateOpenItem(items, patch.TargetID, compositeKey(patch.Owner, patch.Text))
		if idx >= 0 {
			items[idx].Text = patch.Text
			items[idx].Status = patch.Status
			items[idx].Priority = patch.Priority
			items[idx].Owner = patch.Owner
			items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
			items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))

			continue
		}

		nextSeq++

		items = append(items, OpenItem{
			Item: Item{
				ID:                nextID("open", nextSeq),
				Text:              patch.Text,
				Status:            patch.Status,
				Priority:          patch.Priority,
				EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
				LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
			},
			Owner: patch.Owner,
		})
	}

	return items
}

func upsertArtifacts(items []ArtifactItem, patches []PatchArtifact) []ArtifactItem {
	nextSeq := nextSequenceForArtifacts(items)

	for i := range patches {
		patch := &patches[i]

		idx := locateArtifact(items, patch.TargetID, compositeKey(patch.Kind, patch.Name, patch.Value))
		if idx >= 0 {
			items[idx].Text = patch.Text
			items[idx].Status = patch.Status
			items[idx].Priority = patch.Priority
			items[idx].Name = patch.Name
			items[idx].Kind = patch.Kind
			items[idx].Value = patch.Value
			items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
			items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))

			continue
		}

		nextSeq++

		items = append(items, ArtifactItem{
			Item: Item{
				ID:                nextID("artifact", nextSeq),
				Text:              patch.Text,
				Status:            patch.Status,
				Priority:          patch.Priority,
				EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
				LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
			},
			Name:  patch.Name,
			Kind:  patch.Kind,
			Value: patch.Value,
		})
	}

	return items
}

func locateItem(items []Item, targetID *string, key string) int {
	return locateByKey(
		items,
		targetID,
		key,
		func(item *Item) string { return item.ID },
		func(item *Item) string { return normalizeKey(item.Text) },
		func(item *Item) string { return item.Status },
	)
}

var (
	decisionID     = func(item *DecisionItem) string { return item.ID }
	decisionKey    = func(item *DecisionItem) string { return compositeKey(item.Topic, item.Decision) }
	decisionStatus = func(item *DecisionItem) string { return item.Status }

	openItemID     = func(item *OpenItem) string { return item.ID }
	openItemKey    = func(item *OpenItem) string { return compositeKey(item.Owner, item.Text) }
	openItemStatus = func(item *OpenItem) string { return item.Status }
)

func locateDecision(items []DecisionItem, targetID *string, key string) int {
	return locateByKey(items, targetID, key, decisionID, decisionKey, decisionStatus)
}

func locateOpenItem(items []OpenItem, targetID *string, key string) int {
	return locateByKey(items, targetID, key, openItemID, openItemKey, openItemStatus)
}

func locateArtifact(items []ArtifactItem, targetID *string, key string) int {
	return locateByKey(
		items,
		targetID,
		key,
		func(item *ArtifactItem) string { return item.ID },
		func(item *ArtifactItem) string { return compositeKey(item.Kind, item.Name, item.Value) },
		func(item *ArtifactItem) string { return item.Status },
	)
}

func nextID(prefix string, n int) string {
	return fmt.Sprintf("%s_%03d", prefix, n)
}

func nextSequenceForItems(items []Item) int {
	maxSeq := 0

	for i := range items {
		maxSeq = maxInt(maxSeq, parseIDSequence(items[i].ID))
	}

	return maxSeq
}

func nextSequenceForDecisions(items []DecisionItem) int {
	maxSeq := 0

	for i := range items {
		maxSeq = maxInt(maxSeq, parseIDSequence(items[i].ID))
	}

	return maxSeq
}

func nextSequenceForOpenItems(items []OpenItem) int {
	maxSeq := 0

	for i := range items {
		maxSeq = maxInt(maxSeq, parseIDSequence(items[i].ID))
	}

	return maxSeq
}

func nextSequenceForArtifacts(items []ArtifactItem) int {
	maxSeq := 0

	for i := range items {
		maxSeq = maxInt(maxSeq, parseIDSequence(items[i].ID))
	}

	return maxSeq
}

func parseIDSequence(id string) int {
	parts := strings.Split(strings.TrimSpace(id), "_")
	if len(parts) < 2 {
		return 0
	}

	seq, err := strconv.Atoi(parts[len(parts)-1])
	if err != nil {
		return 0
	}

	return seq
}

func normalizeKey(value string) string {
	value = strings.ToLower(strings.TrimSpace(value))
	value = strings.Join(strings.Fields(value), " ")

	return value
}

func compositeKey(parts ...string) string {
	normalized := make([]string, 0, len(parts))
	for _, part := range parts {
		normalized = append(normalized, normalizeKey(part))
	}

	return strings.Join(normalized, "|")
}

func unionInt64(left, right []int64) []int64 {
	out := append([]int64(nil), left...)

	out = append(out, right...)

	return uniqueSortedInt64(out)
}

func uniqueSortedInt64(values []int64) []int64 {
	if len(values) == 0 {
		return nil
	}

	out := append([]int64(nil), values...)
	slices.Sort(out)

	out = slices.Compact(out)

	return out
}

func maxEvidence(ids []int64) int64 {
	var out int64

	for _, id := range ids {
		if id > out {
			out = id
		}
	}

	return out
}

func maxInt64(left, right int64) int64 {
	if left > right {
		return left
	}

	return right
}

func maxInt(left, right int) int {
	if left > right {
		return left
	}

	return right
}

func locateByKey[T any](
	items []T,
	targetID *string,
	key string,
	id func(*T) string,
	keyOf func(*T) string,
	status func(*T) string,
) int {
	normalizedTargetID := ""

	if targetID != nil {
		normalizedTargetID = strings.TrimSpace(*targetID)
	}

	for i := range items {
		if normalizedTargetID != "" && id(&items[i]) == normalizedTargetID {
			return i
		}

		if normalizedTargetID == "" && keyOf(&items[i]) == key && status(&items[i]) == StatusActive {
			return i
		}
	}

	return -1
}
