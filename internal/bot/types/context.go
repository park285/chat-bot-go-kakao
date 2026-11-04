package types

import (
	"strings"
	"time"
)

// MessageContext는 수신 메시지에서 추출한 세션/라우팅 컨텍스트이다.
type MessageContext struct {
	RoomID                   string
	ThreadID                 string // outbound 답장 대상: 관찰된 thread 또는 ChatLogID graft
	ActiveSessionID          string // 질문 또는 비질문 resolver가 확정한 세션 연산용 session_id
	SessionOriginThreadID    string // 세션이 생성된 불변 origin thread
	ThreadScope              int
	ObservedThreadID         string // 실제 관찰된 inbound thread: outbound 설정과 무관한 대화 identity
	ChatLogID                string // 관찰된 thread가 없는 질문의 root identity 및 답장 대상
	RoomType                 string
	RoomLinkID               string
	UserID                   string
	SenderName               string
	Mentions                 []IncomingMentionTarget
	CanonicalMessageID       string
	SourceCreatedAtMS        int64
	InboxAdmittedAt          time.Time
	ProcessingStartedAt      time.Time
	QuestionProgressEligible bool
	// ThreadQuotePrompt는 봇이 스레드 원문을 질문 앞에 자동으로 합쳤음을 표시한다(직접 답장 인용은 제외).
	// 이때 OwnQuestionPrompt는 합치기 전 질문자 본인의 질문이며, guard 차단을 질문자에게 귀속할지 판단할 때만 쓴다.
	ThreadQuotePrompt    bool
	OwnQuestionPrompt    string
	ThreadRepliesEnabled bool
	ThreadRepliesKnown   bool
	PersonaID            string
	PersonaKnown         bool

	// ExecutionPartition은 webhook admission에서 확정된 불변 실행 경계다.
	// handler 정규화 이후 room/thread 값으로 재계산하지 않는다.
	ExecutionPartition ExecutionPartition

	ThreadFromChatLogGraft bool // ThreadID가 inbound thread가 아닌 현재 메시지의 ChatLogID에서 왔음을 보존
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

// SessionStoreKeys는 resolver가 확정한 관리형 session_id만 저장소에 전달한다.
type SessionStoreKeys struct {
	RoomID   string
	ThreadID string
	UserID   string
}

func (m *MessageContext) SessionKeyArgs() SessionStoreKeys {
	if m == nil {
		return SessionStoreKeys{}
	}

	return SessionStoreKeys{RoomID: m.ActiveSessionID}
}

// SessionThreadKey는 비질문 기능의 기존 scope를 반환한다. 질문 root 분리는 sessioncmd의 질문 resolver가 소유한다.
func (m *MessageContext) SessionThreadKey() string {
	if m == nil {
		return ""
	}

	if m.ThreadFromChatLogGraft {
		return ""
	}

	return strings.TrimSpace(m.ThreadID)
}
