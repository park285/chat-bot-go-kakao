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
}

type ReplyCommand struct {
	RoomID      string
	Message     string
	ThreadID    string
	ThreadScope int
}
