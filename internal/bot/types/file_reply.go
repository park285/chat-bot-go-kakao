package types

import "io"

type FileReplyCommand struct {
	RoomID          string
	FileName        string
	ContentType     string
	ByteLength      int64
	ReaderAt        io.ReaderAt
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}

type FilePathReplyCommand struct {
	RoomID          string
	Path            string
	ContentType     string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}
