package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"

type IncomingMessage struct {
	Text        string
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
	Attachment  string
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

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand struct {
	RoomID          string
	Markdown        string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}
