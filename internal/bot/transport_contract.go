package bot

type IncomingMessage struct {
	Text        string
	RoomID      string
	UserID      string
	ChatLogID   string
	RoomType    string
	RoomLinkID  string
	ThreadID    string
	ThreadScope int
	Type        string
	Attachment  string
}

type ReplyCommand struct {
	RoomID      string
	Message     string
	ThreadID    string
	ThreadScope int
}

// ImageReplyCommand는 이미지 발송 명령이다.
type ImageReplyCommand struct {
	RoomID      string
	ImageBase64 string
	ThreadID    string
	ThreadScope int
}
