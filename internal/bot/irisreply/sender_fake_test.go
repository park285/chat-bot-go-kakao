package irisreply

import (
	"context"
	"fmt"
	"syscall"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (f *fakeIrisClient) SendMessage(_ context.Context, room, message string, opts ...iris.SendOption) error {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	if err := f.nextSendMessageErr(); err != nil {
		return fmt.Errorf("send fake iris message: %w", err)
	}

	return nil
}

func (f *fakeIrisClient) SendMessageAccepted(_ context.Context, room, message string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	accepted, err := f.sendAcceptedMessage(room, message, f.nextSendMessageErr, "message", opts...)
	if err != nil {
		return nil, fmt.Errorf("send fake iris message accepted: %w", err)
	}

	return accepted, nil
}

func (f *fakeIrisClient) SendImage(_ context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	f.sentImages = append(f.sentImages, fakeSentImage{room: room, imageData: append([]byte(nil), imageData...), opts: opts})

	if err := f.nextSendImageErr(); err != nil {
		return nil, fmt.Errorf("send fake iris image: %w", err)
	}

	return f.sendAccepted, nil
}

func (f *fakeIrisClient) SendMultipleImages(_ context.Context, room string, images [][]byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	copiedImages := make([][]byte, len(images))
	for i, image := range images {
		copiedImages[i] = append([]byte(nil), image...)
	}

	f.sentMultipleImages = append(f.sentMultipleImages, fakeSentMultipleImage{room: room, images: copiedImages, opts: opts})

	if err := f.nextSendImageErr(); err != nil {
		return nil, fmt.Errorf("send fake iris multiple images: %w", err)
	}

	return f.sendAccepted, nil
}

func (f *fakeIrisClient) SendMarkdown(_ context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	accepted, err := f.sendAcceptedMessage(room, markdown, f.nextSendMarkdownErr, replyKindMarkdown, opts...)
	if err != nil {
		return nil, fmt.Errorf("send fake iris markdown accepted: %w", err)
	}

	return accepted, nil
}

func (f *fakeIrisClient) sendAcceptedMessage(
	room string,
	message string,
	nextErr func() error,
	replyKind string,
	opts ...iris.SendOption,
) (*iris.ReplyAcceptedResponse, error) {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	if err := nextErr(); err != nil {
		return nil, fmt.Errorf("send fake iris %s: %w", replyKind, err)
	}

	return f.sendAccepted, nil
}

func (f *fakeIrisClient) nextSendMessageErr() error {
	if len(f.sendMessageErrs) == 0 {
		return f.sendErr
	}

	err := f.sendMessageErrs[0]

	f.sendMessageErrs = f.sendMessageErrs[1:]

	return err
}

func (f *fakeIrisClient) nextSendMarkdownErr() error {
	if len(f.sendMarkdownErrs) == 0 {
		return f.sendErr
	}

	err := f.sendMarkdownErrs[0]

	f.sendMarkdownErrs = f.sendMarkdownErrs[1:]

	return err
}

func (f *fakeIrisClient) nextSendImageErr() error {
	if len(f.sendImageErrs) == 0 {
		return f.sendErr
	}

	err := f.sendImageErrs[0]

	f.sendImageErrs = f.sendImageErrs[1:]

	return err
}

func (f *fakeIrisClient) GetReplyStatus(_ context.Context, requestID string) (*iris.ReplyStatusSnapshot, error) {
	f.statusRequests = append(f.statusRequests, requestID)

	if f.statusErr != nil {
		return nil, f.statusErr
	}

	if len(f.statuses) > 0 {
		status := f.statuses[0]
		if len(f.statuses) > 1 {
			f.statuses = f.statuses[1:]
		}

		return status, nil
	}

	return f.status, nil
}

func transientReplyConnectionRefusedErr() error {
	return fmt.Errorf("post /reply: %w", &iris.TransportError{
		Op:  "dial",
		URL: "/reply",
		Err: syscall.ECONNREFUSED,
	})
}

func setupConnectionRefusedReplyAttempt(fake *fakeIrisClient, replyKind string) {
	errs := []error{transientReplyConnectionRefusedErr(), nil}

	fake.sendAccepted = &iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  "handoff_completed",
		RequestID: "req-retry",
		Room:      captureTestRoomID,
	}
	fake.status = &iris.ReplyStatusSnapshot{RequestID: "req-retry", State: "handoff_completed"}

	switch replyKind {
	case replyKindMessage:
		fake.sendMessageErrs = errs
	case replyKindMarkdown:
		fake.sendMarkdownErrs = errs
	case testReplyKindImage:
		fake.sendImageErrs = errs
	}
}

func sendTestReply(ctx context.Context, sender *Sender, replyKind string) error {
	switch replyKind {
	case replyKindMessage:
		if _, err := sender.SendReplyConfirmed(ctx, bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello}); err != nil {
			return fmt.Errorf("send test message reply: %w", err)
		}
	case replyKindMarkdown:
		if _, err := sender.SendMarkdownReplyConfirmed(ctx, bottypes.MarkdownReplyCommand{RoomID: captureTestRoomID, Markdown: "**hello**"}); err != nil {
			return fmt.Errorf("send test markdown reply: %w", err)
		}
	case testReplyKindImage:
		if err := sender.SendImageReply(ctx, draw.ImageReplyCommand{RoomID: captureTestRoomID, ImageData: []byte("image")}); err != nil {
			return fmt.Errorf("send test image reply: %w", err)
		}
	default:
		return fmt.Errorf("unknown test reply kind: %s", replyKind)
	}

	return nil
}

func fakeReplyAttempts(fake *fakeIrisClient, replyKind string) int {
	switch replyKind {
	case testReplyKindImage:
		return len(fake.sentImages)
	default:
		return len(fake.sentMessages)
	}
}

func newFastRetryIrisReplySender(fake *fakeIrisClient) *Sender {
	sender := NewSender(fake)

	sender.retry = retryPolicy{maxAttempts: 2}

	return sender
}
