package types

import "strings"

// MessageContext는 수신 메시지에서 추출한 세션/라우팅 컨텍스트이다.
type MessageContext struct {
	RoomID               string
	ThreadID             string   // Iris reply용 실제 webhook thread
	ActiveSessionID      string   // 세션 연산용 session_id (resolveActiveSession 결과)
	ActiveThreadID       string   // 세션의 origin thread (메모리 연속성)
	SessionModel         string   // compatibility field; runtime always pins the configured primary model
	SessionTemperature   *float64 // compatibility field; runtime ignores persisted overrides
	ThreadScope          int
	ObservedThreadID     string
	ChatLogID            string
	RoomType             string
	RoomLinkID           string
	UserID               string
	SenderName           string
	Mentions             []IncomingMentionTarget
	MemoryEnabled        bool
	CanonicalMessageID   string
	ThreadRepliesEnabled bool
	ThreadRepliesKnown   bool

	// ExecutionPartition은 webhook admission에서 확정된 불변 실행 경계다.
	// handler 정규화 이후 room/thread 값으로 재계산하지 않는다.
	ExecutionPartition ExecutionPartition

	ThreadFromChatLogGraft bool
}

func (m *MessageContext) OutboundThread() (string, int) {
	if m == nil {
		return "", 0
	}

	if m.ThreadRepliesKnown && !m.ThreadRepliesEnabled {
		return "", 0
	}

	return strings.TrimSpace(m.ThreadID), m.ThreadScope
}

// SessionStoreKeys는 세션 저장소 조회에 사용하는 복합 키이다.
type SessionStoreKeys struct {
	RoomID   string
	ThreadID string
	UserID   string
}

func (m *MessageContext) SessionKeyArgs() SessionStoreKeys {
	if m == nil {
		return SessionStoreKeys{}
	}

	if m.ActiveSessionID != "" {
		return SessionStoreKeys{RoomID: m.ActiveSessionID}
	}

	return SessionStoreKeys{
		RoomID:   m.RoomID,
		ThreadID: m.SessionThreadKey(),
		UserID:   m.UserID,
	}
}

// CaptureThreadID는 메모리 캡처에 사용할 thread ID를 반환한다.
// 세션의 origin thread (ActiveThreadID)가 있으면 사용, 없으면 webhook thread를 사용한다.
func (m *MessageContext) CaptureThreadID() string {
	if m.ActiveThreadID != "" {
		return m.ActiveThreadID
	}

	return m.SessionThreadKey()
}

func (m *MessageContext) SessionThreadKey() string {
	if m == nil {
		return ""
	}

	if m.ThreadFromChatLogGraft {
		return ""
	}

	return strings.TrimSpace(m.ThreadID)
}
