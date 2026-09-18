package types

import "context"

// ImageReplyCommand는 방·스레드·멱등 ID와 불변 전송 이미지 바이트를 전달하는 공용 명령이다.
type ImageReplyCommand struct {
	RoomID          string
	ImageData       []byte
	MIMEType        string
	ClientRequestID string
	ThreadID        string
	ThreadScope     int
}

// ReplySender는 단일 이미지 명령을 발송한다. 구현이 durable handoff와 오류 의미를 보존한다.
type ReplySender interface {
	SendImageReply(ctx context.Context, command ImageReplyCommand) error
}

// OrderedImageReplySender는 여러 명령을 하나의 image_multiple 앨범으로 순서대로 발송한다.
type OrderedImageReplySender interface {
	SendImageReplies(ctx context.Context, commands []ImageReplyCommand) error
}
