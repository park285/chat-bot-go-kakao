package types

import "time"

type IncomingMessage struct {
	Text        string
	Route       string
	RoomID      string
	UserID      string
	SenderName  string
	Mentions    []IncomingMentionTarget
	ChatLogID   string
	RoomType    string
	RoomLinkID  string
	ThreadID    string
	ThreadScope int
	Type        string
	IsMine      bool
	Attachment  string
	// MessageID와 source identity는 media capability를 검증하는 signed outer webhook 값이다.
	// CanonicalMessageID는 durable inbox 처리 identity이며 서로 대체하지 않는다.
	MessageID           string
	SourceCreatedAtMS   int64
	SourceGenerationID  *int64
	RawSourceLogID      *int64
	SourceLogID         *int64
	CanonicalMessageID  string
	InboxAdmittedAt     time.Time
	ProcessingStartedAt time.Time

	// ExecutionPartition은 webhook admission에서 한 번 판정한 불변 실행 경계다.
	// context.Value 대신 값으로 전달해 hot path 할당과 scope 재계산을 제거한다.
	ExecutionPartition ExecutionPartition
}

type IncomingMentionTarget struct {
	UserID   string
	Nickname string
	At       []int
	Len      int
}

type MentionTarget struct {
	UserID   int64
	Nickname string
}

type ReplyCommand struct {
	RoomID          string
	Message         string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
	Mention         *MentionTarget
}

type MarkdownReplyCommand struct {
	RoomID          string
	Markdown        string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
	Mention         *MentionTarget
	OpenChat        bool
	// LegacyPlaintext는 이미 저장된 구형 요청의 wire 형식만 보존한다.
	LegacyPlaintext bool
}
