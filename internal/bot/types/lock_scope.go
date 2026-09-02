package types

// LockScope는 사용자 잠금 적용 범위를 구분하는 타입이다. 잠금 키 형식과 paid scope 판정은 bot 패키지가 소유한다.
type LockScope string

const (
	LockScopeAsk     LockScope = "ask"
	LockScopeImage   LockScope = "image"
	LockScopeSim     LockScope = "sim"
	LockScopeDraw    LockScope = "draw"
	LockScopeSummary LockScope = "summary"
	LockScopeSession LockScope = "session"
)
