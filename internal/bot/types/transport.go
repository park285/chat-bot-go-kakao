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
	Mention         *MentionTarget
}

type MarkdownReplyCommand struct {
	RoomID          string
	Markdown        string
	ClientRequestID string
	ThreadID        string
	Mention         *MentionTarget
	OpenChat        bool
	// Plaintext는 일반채팅·방 유형 미확인 답변과 rich_text 이전 저장 요청을 평문으로 보낸다.
	// 카카오 일반채팅은 RichText 서식을 표시하지 않으므로 저장 시점의 방 유형으로 고정한 값을 쓴다.
	Plaintext bool
}
