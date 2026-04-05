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

type ImageReplyCommand struct {
	RoomID      string
	ImageData   []byte
	ThreadID    string
	ThreadScope int
}

type MarkdownReplyCommand struct {
	RoomID      string
	Markdown    string
	ThreadID    string
	ThreadScope int
}
