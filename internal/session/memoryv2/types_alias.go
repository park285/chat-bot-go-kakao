package memoryv2

import "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"

type (
	Role           = memtypes.Role
	Turn           = memtypes.Turn
	RecentMeta     = memtypes.RecentMeta
	CanonicalState = memtypes.CanonicalState
	GoalField      = memtypes.GoalField
	Item           = memtypes.Item
	DecisionItem   = memtypes.DecisionItem
	OpenItem       = memtypes.OpenItem
	ArtifactItem   = memtypes.ArtifactItem
	StateMeta      = memtypes.StateMeta
	Snapshot       = memtypes.Snapshot
	RequestUsage   = memtypes.RequestUsage
	BudgetPolicy   = memtypes.BudgetPolicy
	Patch          = memtypes.Patch
	GoalPatch      = memtypes.GoalPatch
	PatchItem      = memtypes.PatchItem
	PatchDecision  = memtypes.PatchDecision
	PatchOpenItem  = memtypes.PatchOpenItem
	PatchArtifact  = memtypes.PatchArtifact
	ExistingIndex  = memtypes.ExistingIndex
	IndexEntry     = memtypes.IndexEntry
)

const (
	RoleUser      = memtypes.RoleUser
	RoleAssistant = memtypes.RoleAssistant
	RoleTool      = memtypes.RoleTool
)
