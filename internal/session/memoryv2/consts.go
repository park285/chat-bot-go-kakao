package memoryv2

import "time"

const (
	DefaultSoftBudgetRatio         = 0.55
	DefaultSafetyMargin            = 4096
	DefaultReasoningReserve        = 25000
	DefaultNonReasoningReserve     = 12000
	DefaultSoftHeadroom            = 4000
	DefaultEmergencyHeadroom       = 2000
	DefaultTargetTailExchanges     = 6
	DefaultTargetTailTokens        = 2500
	DefaultCompactMinReplayTokens  = 1000
	DefaultCompactMaxReplayTokens  = 5000
	DefaultMaxSequentialCompaction = 2
	DefaultRecentEmergencyCeiling  = 400
)

const (
	StatusActive     = "active"
	StatusSuperseded = "superseded"
	StatusResolved   = "resolved"
	StatusArchived   = "archived"
)

const (
	PriorityHigh   = "high"
	PriorityNormal = "normal"
)

const (
	OwnerUser      = "user"
	OwnerAssistant = "assistant"
	OwnerShared    = "shared"
	OwnerUnknown   = "unknown"
)

const DefaultLaneIdleTTL = 30 * time.Minute
