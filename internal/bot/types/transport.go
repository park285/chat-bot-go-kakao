package types

type IncomingMessage struct {
	Text               string
	Route              string
	RoomID             string
	UserID             string
	SenderName         string
	Mentions           []IncomingMentionTarget
	ChatLogID          string
	RoomType           string
	RoomLinkID         string
	ThreadID           string
	ThreadScope        int
	Type               string
	IsMine             bool
	Attachment         string
	CanonicalMessageID string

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
}
