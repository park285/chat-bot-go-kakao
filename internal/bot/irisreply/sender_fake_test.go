package irisreply

import (
	"context"
	"errors"
	"fmt"
	"syscall"

	iris "github.com/park285/iris-client-go/v5/iris"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var (
	errFakeIrisImageSend    = errors.New("irisreply fake: unexpected image send")
	errFakeIrisMarkdownSend = errors.New("irisreply fake: unexpected markdown send")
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

func (f *fakeIrisClient) SendRichText(_ context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return f.sendAcceptedMessage(room, markdown, f.nextSendMessageErr, "richtext", opts...)
}

// irisreply는 이미지를 보내지 않는다(이미지 답장은 image.ConfirmedIrisImageReplySender 소유). 두 메서드는
// Client(iris.Sender) 계약을 채우기 위해서만 있고, 호출되면 오류로 드러낸다.
func (f *fakeIrisClient) SendImage(context.Context, string, []byte, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return nil, errFakeIrisImageSend
}

func (f *fakeIrisClient) SendMultipleImages(context.Context, string, [][]byte, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return nil, errFakeIrisImageSend
}

// 네이티브 Markdown은 사용하지 않지만 Client 인터페이스를 구현해야 한다.
func (f *fakeIrisClient) SendMarkdown(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return nil, errFakeIrisMarkdownSend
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
		// 운영 sender는 항상 clientRequestId를 붙이므로 SDK가 같은 오류를 재시도 가능으로 표시한다.
		Idempotent: true,
	})
}

func setupConnectionRefusedReplyAttempt(fake *fakeIrisClient) {
	errs := []error{transientReplyConnectionRefusedErr(), nil}

	fake.sendAccepted = &iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  "handoff_completed",
		RequestID: "req-retry",
		Room:      captureTestRoomID,
	}
	fake.status = &iris.ReplyStatusSnapshot{RequestID: "req-retry", State: "handoff_completed"}

	fake.sendMessageErrs = errs
}

func sendTestReply(ctx context.Context, sender *Sender) error {
	if _, err := sender.SendReplyConfirmed(ctx, bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID}); err != nil {
		return fmt.Errorf("send test message reply: %w", err)
	}

	return nil
}

func newFastRetryIrisReplySender(fake *fakeIrisClient) *Sender {
	sender := NewSender(fake)

	sender.retry = retryPolicy{maxAttempts: 2}

	return sender
}
