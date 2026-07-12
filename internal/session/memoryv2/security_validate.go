package memoryv2

import (
	"errors"
	"fmt"

	json "github.com/park285/shared-go/pkg/json"
	promptguard "github.com/park285/shared-go/pkg/promptguard"
)

const (
	OmittedSegmentSummary = "Instruction-like content omitted during compaction."
	OmittedChatContent    = "Instruction-like chat content omitted."
)

type Guard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type PatchFilterResult struct {
	Patch             Patch
	RejectedFields    int
	RejectedItems     int
	AggregateFallback bool
}

type ChatLogFilterResult struct {
	Turns            []Turn
	RejectedMessages int
}

func FilterPatchForPersistence(guard Guard, patch *Patch) (PatchFilterResult, error) {
	if guard == nil {
		return PatchFilterResult{}, promptguard.ErrGuardUnavailable
	}

	if patch == nil {
		return PatchFilterResult{}, ErrInvalidPatchSchema
	}

	result := PatchFilterResult{Patch: Patch{
		PatchSchemaVersion: patch.PatchSchemaVersion,
		MergeVersion:       patch.MergeVersion,
		SegmentSummary:     patch.SegmentSummary,
	}}
	if rejected, err := checkPatchFields(guard, patch.SegmentSummary); err != nil {
		return PatchFilterResult{}, fmt.Errorf("check patch segment summary: %w", err)
	} else if rejected > 0 {
		result.Patch.SegmentSummary = OmittedSegmentSummary

		result.RejectedFields += rejected
	}

	if err := filterPatchGoal(guard, patch, &result); err != nil {
		return PatchFilterResult{}, fmt.Errorf("filter patch goal: %w", err)
	}

	if err := filterPatchItems(guard, patch, &result); err != nil {
		return PatchFilterResult{}, fmt.Errorf("filter patch items: %w", err)
	}

	aggregate, err := json.Marshal(&result.Patch)
	if err != nil {
		return PatchFilterResult{}, promptguard.ErrGuardUnavailable
	}

	rejected, err := checkGuardText(guard, string(aggregate), promptguard.SourceSessionPatch)
	if err != nil {
		return PatchFilterResult{}, fmt.Errorf("check aggregate patch: %w", err)
	}

	if rejected {
		result.Patch = emptyPersistentPatch(patch)
		result.AggregateFallback = true
	}

	return result, nil
}

func FilterChatLogForCompaction(guard Guard, turns []Turn) (ChatLogFilterResult, error) {
	if guard == nil {
		return ChatLogFilterResult{}, promptguard.ErrGuardUnavailable
	}

	result := ChatLogFilterResult{Turns: append([]Turn(nil), turns...)}
	for i := range result.Turns {
		rejected, err := checkGuardText(guard, result.Turns[i].Content, promptguard.SourceChatLog)
		if err != nil {
			return ChatLogFilterResult{}, fmt.Errorf("check chat-log turn %d: %w", i, err)
		}

		if rejected {
			result.Turns[i].Content = OmittedChatContent
			result.RejectedMessages++
		}
	}

	return result, nil
}

func filterPatchGoal(guard Guard, patch *Patch, result *PatchFilterResult) error {
	if patch.SetSessionGoal == nil {
		return nil
	}

	goal := *patch.SetSessionGoal
	if goal.Text == nil {
		result.Patch.SetSessionGoal = &goal

		return nil
	}

	rejected, err := checkPatchFields(guard, *goal.Text)
	if err != nil {
		return fmt.Errorf("check session goal: %w", err)
	}

	result.RejectedFields += rejected
	if rejected > 0 {
		result.RejectedItems++

		return nil
	}

	result.Patch.SetSessionGoal = &goal

	return nil
}

func filterPatchItems(guard Guard, patch *Patch, result *PatchFilterResult) error {
	var err error

	result.Patch.UpsertFacts, err = filterPatchItemSlice(guard, patch.UpsertFacts, result)
	if err != nil {
		return fmt.Errorf("filter patch facts: %w", err)
	}

	result.Patch.UpsertConstraints, err = filterPatchItemSlice(guard, patch.UpsertConstraints, result)
	if err != nil {
		return fmt.Errorf("filter patch constraints: %w", err)
	}

	result.Patch.UpsertDecisions, err = filterPatchDecisionSlice(guard, patch.UpsertDecisions, result)
	if err != nil {
		return fmt.Errorf("filter patch decisions: %w", err)
	}

	result.Patch.UpsertOpenItems, err = filterPatchOpenItemSlice(guard, patch.UpsertOpenItems, result)
	if err != nil {
		return fmt.Errorf("filter patch open items: %w", err)
	}

	result.Patch.UpsertArtifacts, err = filterPatchArtifactSlice(guard, patch.UpsertArtifacts, result)
	if err != nil {
		return fmt.Errorf("filter patch artifacts: %w", err)
	}

	return nil
}

func filterPatchItemSlice(guard Guard, items []PatchItem, result *PatchFilterResult) ([]PatchItem, error) {
	filtered := make([]PatchItem, 0, len(items))
	for i := range items {
		rejected, err := checkPatchFields(guard, items[i].Text)
		if err != nil {
			return nil, fmt.Errorf("check patch item %d: %w", i, err)
		}

		result.RejectedFields += rejected
		if rejected > 0 {
			result.RejectedItems++
			continue
		}

		filtered = append(filtered, items[i])
	}

	return filtered, nil
}

func filterPatchDecisionSlice(guard Guard, items []PatchDecision, result *PatchFilterResult) ([]PatchDecision, error) {
	filtered := make([]PatchDecision, 0, len(items))
	for i := range items {
		rejected, err := checkPatchFields(guard, items[i].Text, items[i].Topic, items[i].Decision)
		if err != nil {
			return nil, fmt.Errorf("check patch decision %d: %w", i, err)
		}

		result.RejectedFields += rejected
		if rejected > 0 {
			result.RejectedItems++
			continue
		}

		filtered = append(filtered, items[i])
	}

	return filtered, nil
}

func filterPatchOpenItemSlice(guard Guard, items []PatchOpenItem, result *PatchFilterResult) ([]PatchOpenItem, error) {
	filtered := make([]PatchOpenItem, 0, len(items))
	for i := range items {
		rejected, err := checkPatchFields(guard, items[i].Text, items[i].Owner)
		if err != nil {
			return nil, fmt.Errorf("check patch open item %d: %w", i, err)
		}

		result.RejectedFields += rejected
		if rejected > 0 {
			result.RejectedItems++
			continue
		}

		filtered = append(filtered, items[i])
	}

	return filtered, nil
}

func filterPatchArtifactSlice(guard Guard, items []PatchArtifact, result *PatchFilterResult) ([]PatchArtifact, error) {
	filtered := make([]PatchArtifact, 0, len(items))
	for i := range items {
		rejected, err := checkPatchFields(guard, items[i].Text, items[i].Name, items[i].Kind, items[i].Value)
		if err != nil {
			return nil, fmt.Errorf("check patch artifact %d: %w", i, err)
		}

		result.RejectedFields += rejected
		if rejected > 0 {
			result.RejectedItems++
			continue
		}

		filtered = append(filtered, items[i])
	}

	return filtered, nil
}

func checkPatchFields(guard Guard, fields ...string) (int, error) {
	rejected := 0

	for _, field := range fields {
		blocked, err := checkGuardText(guard, field, promptguard.SourceSessionPatch)
		if err != nil {
			return 0, fmt.Errorf("check patch field: %w", err)
		}

		if blocked {
			rejected++
		}
	}

	return rejected, nil
}

func checkGuardText(guard Guard, text string, source promptguard.Source) (bool, error) {
	if guard == nil {
		return false, promptguard.ErrGuardUnavailable
	}

	_, err := guard.Check(promptguard.CheckRequest{
		Text:        text,
		Source:      source,
		Enforcement: promptguard.EnforcementPersistent,
	})
	if err == nil {
		return false, nil
	}

	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		return true, nil
	}

	return false, promptguard.ErrGuardUnavailable
}

func emptyPersistentPatch(source *Patch) Patch {
	return Patch{
		PatchSchemaVersion: source.PatchSchemaVersion,
		MergeVersion:       source.MergeVersion,
		SegmentSummary:     OmittedSegmentSummary,
	}
}
