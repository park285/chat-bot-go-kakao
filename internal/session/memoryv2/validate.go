package memoryv2

import (
	"errors"
	"fmt"
	"strings"
)

var (
	ErrInvalidPatchSchema   = errors.New("invalid patch schema")
	ErrInvalidPatchEvidence = errors.New("invalid patch evidence")
	ErrInvalidPatchTarget   = errors.New("invalid patch target")
)

const (
	patchSchemaVersionCurrent = 1
	patchMergeVersionCurrent  = 1
	maxPatchTextLen           = 4000
	maxPatchSummaryLen        = 6000
	maxPatchItemsPerSection   = 64
)

func ValidatePatch(patch *Patch, state *CanonicalState, turns []Turn) error {
	if err := validateSchema(patch); err != nil {
		return fmt.Errorf("validate patch schema: %w", err)
	}

	if err := validateEvidence(patch, turns); err != nil {
		return fmt.Errorf("validate patch evidence: %w", err)
	}

	if err := validateTargets(patch, state); err != nil {
		return fmt.Errorf("validate patch targets: %w", err)
	}

	return nil
}

func validateSchema(patch *Patch) error {
	if err := validatePatchHeader(patch); err != nil {
		return fmt.Errorf("patch header: %w", err)
	}

	if err := validateGoalPatchSchema(patch.SetSessionGoal); err != nil {
		return fmt.Errorf("goal patch: %w", err)
	}

	if err := validateFactPatchesSchema(patch.UpsertFacts); err != nil {
		return fmt.Errorf("fact patches: %w", err)
	}

	if err := validateConstraintPatchesSchema(patch.UpsertConstraints); err != nil {
		return fmt.Errorf("constraint patches: %w", err)
	}

	if err := validateDecisionPatchesSchema(patch.UpsertDecisions); err != nil {
		return fmt.Errorf("decision patches: %w", err)
	}

	if err := validateOpenItemPatchesSchema(patch.UpsertOpenItems); err != nil {
		return fmt.Errorf("open item patches: %w", err)
	}

	if err := validateArtifactPatchesSchema(patch.UpsertArtifacts); err != nil {
		return fmt.Errorf("artifact patches: %w", err)
	}

	return nil
}

func validatePatchHeader(patch *Patch) error {
	if patch == nil {
		return fmt.Errorf("%w: nil patch", ErrInvalidPatchSchema)
	}

	if patch.PatchSchemaVersion != patchSchemaVersionCurrent {
		return fmt.Errorf("%w: missing patch_schema_version", ErrInvalidPatchSchema)
	}

	if patch.MergeVersion != patchMergeVersionCurrent {
		return fmt.Errorf("%w: invalid merge_version", ErrInvalidPatchSchema)
	}

	if len(strings.TrimSpace(patch.SegmentSummary)) > maxPatchSummaryLen {
		return fmt.Errorf("%w: segment_summary too long", ErrInvalidPatchSchema)
	}

	if len(patch.UpsertFacts) > maxPatchItemsPerSection ||
		len(patch.UpsertConstraints) > maxPatchItemsPerSection ||
		len(patch.UpsertDecisions) > maxPatchItemsPerSection ||
		len(patch.UpsertOpenItems) > maxPatchItemsPerSection ||
		len(patch.UpsertArtifacts) > maxPatchItemsPerSection {
		return fmt.Errorf("%w: too many patch items", ErrInvalidPatchSchema)
	}

	return nil
}

func validateGoalPatchSchema(goal *GoalPatch) error {
	if goal == nil {
		return nil
	}

	if goal.Text != nil && strings.TrimSpace(*goal.Text) == "" {
		return fmt.Errorf("%w: empty goal text", ErrInvalidPatchSchema)
	}

	if len(goal.EvidenceTurnIDs) == 0 {
		return fmt.Errorf("%w: missing goal evidence_turn_ids", ErrInvalidPatchSchema)
	}

	if !validPriority(goal.Priority) {
		return fmt.Errorf("%w: invalid goal priority=%q", ErrInvalidPatchSchema, goal.Priority)
	}

	return nil
}

func validateFactPatchesSchema(items []PatchItem) error {
	if err := validatePatchItemViews("fact", len(items), func(i int) patchItemView {
		return items[i].patchItemView()
	}); err != nil {
		return fmt.Errorf("validate fact patch items: %w", err)
	}

	return nil
}

func validateConstraintPatchesSchema(items []PatchItem) error {
	if err := validatePatchItemViews("constraint", len(items), func(i int) patchItemView {
		return items[i].patchItemView()
	}); err != nil {
		return fmt.Errorf("validate constraint patch items: %w", err)
	}

	return nil
}

func validateDecisionPatchesSchema(items []PatchDecision) error {
	if err := validatePatchItemViews("decision", len(items), func(i int) patchItemView {
		return items[i].patchItemView()
	}); err != nil {
		return fmt.Errorf("validate decision patch items: %w", err)
	}

	for i := range items {
		if strings.TrimSpace(items[i].Decision) == "" {
			return fmt.Errorf("%w: decision[%d] empty decision", ErrInvalidPatchSchema, i)
		}
	}

	return nil
}

func validateOpenItemPatchesSchema(items []PatchOpenItem) error {
	if err := validatePatchItemViews("open_item", len(items), func(i int) patchItemView {
		return items[i].patchItemView()
	}); err != nil {
		return fmt.Errorf("validate open item patch items: %w", err)
	}

	for i := range items {
		if !validOwner(items[i].Owner) {
			return fmt.Errorf("%w: open_item[%d] invalid owner=%q", ErrInvalidPatchSchema, i, items[i].Owner)
		}
	}

	return nil
}

func validateArtifactPatchesSchema(items []PatchArtifact) error {
	if err := validatePatchItemViews("artifact", len(items), func(i int) patchItemView {
		return items[i].patchItemView()
	}); err != nil {
		return fmt.Errorf("validate artifact patch items: %w", err)
	}

	for i := range items {
		if strings.TrimSpace(items[i].Kind) == "" {
			return fmt.Errorf("%w: artifact[%d] empty kind", ErrInvalidPatchSchema, i)
		}

		if strings.TrimSpace(items[i].Value) == "" {
			return fmt.Errorf("%w: artifact[%d] empty value", ErrInvalidPatchSchema, i)
		}
	}

	return nil
}

func validatePatchItemViews(section string, count int, viewAt func(int) patchItemView) error {
	for i := range count {
		item := viewAt(i)
		if err := validatePatchItem(&item, section); err != nil {
			return fmt.Errorf("%s[%d]: %w", section, i, err)
		}
	}

	return nil
}

func validateEvidence(patch *Patch, turns []Turn) error {
	allowed := make(map[int64]struct{}, len(turns))
	for _, turn := range turns {
		allowed[turn.TurnID] = struct{}{}
	}

	for _, ids := range patchEvidenceIDs(patch) {
		for _, id := range ids {
			if _, ok := allowed[id]; !ok {
				return fmt.Errorf("%w: turn_id=%d", ErrInvalidPatchEvidence, id)
			}
		}
	}

	return nil
}

func validateTargets(patch *Patch, state *CanonicalState) error {
	facts := stateItemIndex(state.Facts)
	constraints := stateItemIndex(state.Constraints)
	decisions := stateDecisionIndex(state.Decisions)
	openItems := stateOpenItemIndex(state.OpenItems)
	artifacts := stateArtifactIndex(state.Artifacts)

	if err := validateItemTargets("fact", len(patch.UpsertFacts), facts, func(i int) *string {
		return patch.UpsertFacts[i].TargetID
	}); err != nil {
		return fmt.Errorf("validate fact patch targets: %w", err)
	}

	if err := validateItemTargets("constraint", len(patch.UpsertConstraints), constraints, func(i int) *string {
		return patch.UpsertConstraints[i].TargetID
	}); err != nil {
		return fmt.Errorf("validate constraint patch targets: %w", err)
	}

	if err := validateItemTargets("decision", len(patch.UpsertDecisions), decisions, func(i int) *string {
		return patch.UpsertDecisions[i].TargetID
	}); err != nil {
		return fmt.Errorf("validate decision patch targets: %w", err)
	}

	if err := validateItemTargets("open_item", len(patch.UpsertOpenItems), openItems, func(i int) *string {
		return patch.UpsertOpenItems[i].TargetID
	}); err != nil {
		return fmt.Errorf("validate open item patch targets: %w", err)
	}

	if err := validateItemTargets("artifact", len(patch.UpsertArtifacts), artifacts, func(i int) *string {
		return patch.UpsertArtifacts[i].TargetID
	}); err != nil {
		return fmt.Errorf("validate artifact patch targets: %w", err)
	}

	return nil
}

func validateItemTargets(section string, count int, index map[string]struct{}, targetIDAt func(int) *string) error {
	for i := range count {
		if err := validateTargetInIndex(section, targetIDAt(i), index); err != nil {
			return fmt.Errorf("%s[%d]: %w", section, i, err)
		}
	}

	return nil
}

type patchItemView struct {
	TargetID        *string
	Text            string
	Status          string
	Priority        string
	EvidenceTurnIDs []int64
}

func (p *PatchItem) patchItemView() patchItemView     { return patchItemView(*p) }
func (p *PatchDecision) patchItemView() patchItemView { return p.PatchItem.patchItemView() }
func (p *PatchOpenItem) patchItemView() patchItemView { return p.PatchItem.patchItemView() }
func (p *PatchArtifact) patchItemView() patchItemView { return p.PatchItem.patchItemView() }

func validatePatchItem(item *patchItemView, section string) error {
	if strings.TrimSpace(item.Text) == "" {
		return fmt.Errorf("%w: %s empty text", ErrInvalidPatchSchema, section)
	}

	if len(strings.TrimSpace(item.Text)) > maxPatchTextLen {
		return fmt.Errorf("%w: %s text too long", ErrInvalidPatchSchema, section)
	}

	if !validStatus(item.Status) {
		return fmt.Errorf("%w: %s invalid status=%q", ErrInvalidPatchSchema, section, item.Status)
	}

	if !validPriority(item.Priority) {
		return fmt.Errorf("%w: %s invalid priority=%q", ErrInvalidPatchSchema, section, item.Priority)
	}

	if len(item.EvidenceTurnIDs) == 0 {
		return fmt.Errorf("%w: %s missing evidence_turn_ids", ErrInvalidPatchSchema, section)
	}

	for _, id := range item.EvidenceTurnIDs {
		if id <= 0 {
			return fmt.Errorf("%w: %s invalid evidence_turn_id=%d", ErrInvalidPatchSchema, section, id)
		}
	}

	if item.TargetID != nil && strings.TrimSpace(*item.TargetID) == "" {
		return fmt.Errorf("%w: %s empty target_id", ErrInvalidPatchSchema, section)
	}

	return nil
}

func validateTargetInIndex(section string, targetID *string, index map[string]struct{}) error {
	if targetID == nil {
		return nil
	}

	trimmed := strings.TrimSpace(*targetID)
	if trimmed == "" {
		return nil
	}

	if _, ok := index[trimmed]; !ok {
		return fmt.Errorf("%w: %s target_id=%s", ErrInvalidPatchTarget, section, trimmed)
	}

	return nil
}

func patchEvidenceIDs(patch *Patch) [][]int64 {
	ids := make([][]int64, 0, 1+len(patch.UpsertFacts)+len(patch.UpsertConstraints)+len(patch.UpsertDecisions)+len(patch.UpsertOpenItems)+len(patch.UpsertArtifacts))
	if patch.SetSessionGoal != nil {
		ids = append(ids, patch.SetSessionGoal.EvidenceTurnIDs)
	}

	for i := range patch.UpsertFacts {
		ids = append(ids, patch.UpsertFacts[i].EvidenceTurnIDs)
	}

	for i := range patch.UpsertConstraints {
		ids = append(ids, patch.UpsertConstraints[i].EvidenceTurnIDs)
	}

	for i := range patch.UpsertDecisions {
		ids = append(ids, patch.UpsertDecisions[i].EvidenceTurnIDs)
	}

	for i := range patch.UpsertOpenItems {
		ids = append(ids, patch.UpsertOpenItems[i].EvidenceTurnIDs)
	}

	for i := range patch.UpsertArtifacts {
		ids = append(ids, patch.UpsertArtifacts[i].EvidenceTurnIDs)
	}

	return ids
}

func stateItemIndex(items []Item) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func stateDecisionIndex(items []DecisionItem) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func stateOpenItemIndex(items []OpenItem) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func stateArtifactIndex(items []ArtifactItem) map[string]struct{} {
	index := make(map[string]struct{}, len(items))
	for i := range items {
		index[items[i].ID] = struct{}{}
	}

	return index
}

func validStatus(status string) bool {
	switch strings.TrimSpace(status) {
	case StatusActive, StatusSuperseded, StatusResolved, StatusArchived:
		return true
	default:
		return false
	}
}

func validPriority(priority string) bool {
	switch strings.TrimSpace(priority) {
	case PriorityHigh, PriorityNormal:
		return true
	default:
		return false
	}
}

func validOwner(owner string) bool {
	switch strings.TrimSpace(owner) {
	case OwnerUser, OwnerAssistant, OwnerShared, OwnerUnknown:
		return true
	default:
		return false
	}
}
