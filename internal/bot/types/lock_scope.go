package types

type LockScope string

const (
	LockScopeAsk     LockScope = "ask"
	LockScopeImage   LockScope = "image"
	LockScopeDraw    LockScope = "draw"
	LockScopeSummary LockScope = "summary"
	LockScopeSession LockScope = "session"
)
