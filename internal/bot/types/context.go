package types

import (
	"strings"
	"time"
)

type MessageContext struct {
	RoomID                   string
	ThreadID                 string
	ActiveSessionID          string
	SessionOriginThreadID    string
	ThreadScope              int
	ObservedThreadID         string
	ChatLogID                string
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
	ThreadQuotePrompt        bool
	OwnQuestionPrompt        string
	ThreadRepliesEnabled     bool
	ThreadRepliesKnown       bool
	PersonaID                string
	PersonaKnown             bool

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

func (m *MessageContext) SessionThreadKey() string {
	if m == nil {
		return ""
	}

	if m.ThreadFromChatLogGraft {
		return ""
	}

	return strings.TrimSpace(m.ThreadID)
}
