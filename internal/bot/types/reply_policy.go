package types

// ReplyPolicy는 답변 전송 실패 시 로그 키를 담는 정책 타입이다.
type ReplyPolicy struct {
	FailureLog string
}

// LockScope는 사용자 잠금 적용 범위를 구분하는 타입이다.
type LockScope string

const (
	LockScopeAsk   LockScope = "ask"
	LockScopeImage LockScope = "image"
	LockScopeDraw  LockScope = "draw"
)
