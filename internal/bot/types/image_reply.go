package types

import "context"

type ImageReplyCommand struct {
	RoomID          string
	ImageData       []byte
	MIMEType        string
	ClientRequestID string
	ThreadID        string
}

type ReplySender interface {
	SendImageReply(ctx context.Context, command ImageReplyCommand) error
}

type OrderedImageReplySender interface {
	SendImageReplies(ctx context.Context, commands []ImageReplyCommand) error
}
