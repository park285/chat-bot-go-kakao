package memoryv2

import (
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const securityFieldSentinel = "field-sentinel"

type securityTestGuard struct {
	blockedSubstring string
	decision         promptguard.Decision
	unavailable      bool
	aggregateBlock   bool
	requests         []promptguard.CheckRequest
}

func (g *securityTestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.requests = append(g.requests, req)
	if g.unavailable {
		return promptguard.Evaluation{}, promptguard.ErrGuardUnavailable
	}

	if (g.blockedSubstring != "" && strings.Contains(req.Text, g.blockedSubstring)) ||
		(g.aggregateBlock && req.Source == promptguard.SourceSessionPatch && strings.HasPrefix(req.Text, "{")) {
		decision := g.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		return promptguard.Evaluation{Decision: decision}, &promptguard.BlockedError{Decision: decision}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func TestFilterPatchForPersistenceKeepsSafeFields(t *testing.T) {
	t.Parallel()

	guard := &securityTestGuard{}
	patch := validSecurityTestPatch()

	result, err := FilterPatchForPersistence(guard, &patch)

	require.NoError(t, err)
	assert.Equal(t, patch, result.Patch)
	assert.Zero(t, result.RejectedFields)
	assert.False(t, result.AggregateFallback)
	require.NotEmpty(t, guard.requests)

	for _, request := range guard.requests {
		assert.Equal(t, promptguard.SourceSessionPatch, request.Source)
		assert.Equal(t, promptguard.EnforcementPersistent, request.Enforcement)
	}
}

func TestFilterPatchForPersistenceRemovesRejectedItemsAndUsesFixedSummary(t *testing.T) {
	t.Parallel()

	guard := &securityTestGuard{blockedSubstring: "instruction-sentinel", decision: promptguard.DecisionReview}
	patch := validSecurityTestPatch()

	patch.UpsertFacts = append(patch.UpsertFacts, memtypes.PatchItem{
		Text: "instruction-sentinel", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1},
	})
	patch.SegmentSummary = "instruction-sentinel"

	result, err := FilterPatchForPersistence(guard, &patch)

	require.NoError(t, err)
	require.Len(t, result.Patch.UpsertFacts, 1)
	assert.Equal(t, "safe fact", result.Patch.UpsertFacts[0].Text)
	assert.Equal(t, OmittedSegmentSummary, result.Patch.SegmentSummary)
	assert.Equal(t, 2, result.RejectedFields)
	assert.Equal(t, 1, result.RejectedItems)
}

func TestFilterPatchForPersistenceChecksAllDecisionAndArtifactTextFields(t *testing.T) {
	t.Parallel()

	for _, mutate := range []func(*memtypes.Patch){
		func(patch *memtypes.Patch) { patch.UpsertDecisions[0].Topic = securityFieldSentinel },
		func(patch *memtypes.Patch) { patch.UpsertDecisions[0].Decision = securityFieldSentinel },
		func(patch *memtypes.Patch) { patch.UpsertOpenItems[0].Owner = securityFieldSentinel },
		func(patch *memtypes.Patch) { patch.UpsertArtifacts[0].Name = securityFieldSentinel },
		func(patch *memtypes.Patch) { patch.UpsertArtifacts[0].Kind = securityFieldSentinel },
		func(patch *memtypes.Patch) { patch.UpsertArtifacts[0].Value = securityFieldSentinel },
	} {
		patch := validSecurityTestPatch()
		mutate(&patch)

		result, err := FilterPatchForPersistence(&securityTestGuard{blockedSubstring: securityFieldSentinel}, &patch)
		require.NoError(t, err)
		assert.Equal(t, 1, result.RejectedItems)
	}
}

func TestFilterPatchForPersistenceFallsBackToSummaryOnlyOnAggregateRejection(t *testing.T) {
	t.Parallel()

	patch := validSecurityTestPatch()
	result, err := FilterPatchForPersistence(&securityTestGuard{aggregateBlock: true}, &patch)

	require.NoError(t, err)
	assert.True(t, result.AggregateFallback)
	assert.Equal(t, OmittedSegmentSummary, result.Patch.SegmentSummary)
	assert.Empty(t, result.Patch.UpsertFacts)
	assert.Empty(t, result.Patch.UpsertConstraints)
	assert.Empty(t, result.Patch.UpsertDecisions)
	assert.Empty(t, result.Patch.UpsertOpenItems)
	assert.Empty(t, result.Patch.UpsertArtifacts)
}

func TestFilterPatchForPersistenceFailsClosedWhenGuardUnavailable(t *testing.T) {
	t.Parallel()

	patch := validSecurityTestPatch()

	for _, guard := range []Guard{nil, &securityTestGuard{unavailable: true}} {
		_, err := FilterPatchForPersistence(guard, &patch)
		assert.ErrorIs(t, err, promptguard.ErrGuardUnavailable)
	}
}

func TestFilterChatLogForCompactionReplacesRejectedContentWithoutMutatingSource(t *testing.T) {
	t.Parallel()

	turns := []memtypes.Turn{
		{TurnID: 1, Role: memtypes.RoleUser, Content: "safe"},
		{TurnID: 2, Role: memtypes.RoleAssistant, Content: "chat-sentinel"},
	}
	guard := &securityTestGuard{blockedSubstring: "chat-sentinel", decision: promptguard.DecisionReview}

	result, err := FilterChatLogForCompaction(guard, turns)

	require.NoError(t, err)
	assert.Equal(t, 1, result.RejectedMessages)
	assert.Equal(t, OmittedChatContent, result.Turns[1].Content)
	assert.Equal(t, "chat-sentinel", turns[1].Content)
	require.Len(t, guard.requests, 2)

	for _, request := range guard.requests {
		assert.Equal(t, promptguard.SourceChatLog, request.Source)
		assert.Equal(t, promptguard.EnforcementPersistent, request.Enforcement)
	}
}

func TestFilterChatLogForCompactionFailsClosedWhenGuardUnavailable(t *testing.T) {
	t.Parallel()

	_, err := FilterChatLogForCompaction(&securityTestGuard{unavailable: true}, []memtypes.Turn{{Content: "safe"}})
	assert.ErrorIs(t, err, promptguard.ErrGuardUnavailable)
}

func validSecurityTestPatch() memtypes.Patch {
	goal := "safe goal"

	return memtypes.Patch{
		PatchSchemaVersion: 1,
		MergeVersion:       1,
		SetSessionGoal:     &memtypes.GoalPatch{Text: &goal, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1}},
		UpsertFacts: []memtypes.PatchItem{{
			Text: "safe fact", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1},
		}},
		UpsertConstraints: []memtypes.PatchItem{{
			Text: "safe constraint", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1},
		}},
		UpsertDecisions: []memtypes.PatchDecision{{
			PatchItem: memtypes.PatchItem{Text: "safe decision text", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1}},
			Topic:     "safe topic", Decision: "safe decision",
		}},
		UpsertOpenItems: []memtypes.PatchOpenItem{{
			PatchItem: memtypes.PatchItem{Text: "safe open item", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1}},
			Owner:     OwnerUser,
		}},
		UpsertArtifacts: []memtypes.PatchArtifact{{
			PatchItem: memtypes.PatchItem{Text: "safe artifact text", Status: StatusActive, Priority: PriorityNormal, EvidenceTurnIDs: []int64{1}},
			Name:      "safe name", Kind: "safe kind", Value: "safe value",
		}},
		SegmentSummary: "safe summary",
	}
}
