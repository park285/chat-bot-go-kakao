package types

import "time"

type IncomingMessage struct {
	Text                string
	Route               string
	RoomID              string
	UserID              string
	SenderName          string
	Mentions            []IncomingMentionTarget
	ChatLogID           string
	RoomType            string
	RoomLinkID          string
	ThreadID            string
	ThreadScope         int
	Type                string
	IsMine              bool
	Attachment          string
	MessageID           string
	SourceCreatedAtMS   int64
	SourceGenerationID  *int64
	RawSourceLogID      *int64
	SourceLogID         *int64
	CanonicalMessageID  string
	InboxAdmittedAt     time.Time
	ProcessingStartedAt time.Time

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
	Plaintext       bool
}
